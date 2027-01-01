class Twitter {
    int timestamp;
    Map<Integer, List<Tweet>> tweets;
    Map<Integer, Set<Integer>> following;


    public Twitter() {
        this.timestamp = 0;
        this.tweets = new HashMap<>();
        this.following = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        this.tweets.computeIfAbsent(userId, u -> new ArrayList<>()).add(new Tweet(tweetId, this.timestamp++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> result = new ArrayList<>();

        Set<Integer> users = new HashSet<>(
            following.getOrDefault(userId, Collections.emptySet())
        );
        users.add(userId);

        PriorityQueue<FeedEntry> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.tweet.timestamp, a.tweet.timestamp)
        );

        for (int user : users) {
            if (tweets.containsKey(user)) {
                List<Tweet> usersTweet = tweets.get(user);
                int idx = usersTweet.size() - 1;

                Tweet tweet = usersTweet.get(idx);
                FeedEntry entry = new FeedEntry(user, idx, tweet);
                heap.offer(entry);
            }
        }

        while (!heap.isEmpty() && result.size() < 10) {
            FeedEntry entry = heap.poll();
            result.add(entry.tweet.id);

            int nextIdx = entry.index - 1;

            if (nextIdx >= 0) {
                Tweet nextTweet = tweets.get(entry.userId).get(nextIdx);

                heap.offer(new FeedEntry(
                    entry.userId, nextIdx, nextTweet
                ));
            }
        }

        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        this.following.computeIfAbsent(followerId, u -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }

    class Tweet {
        int id, timestamp;
        Tweet(int id, int timestamp){
            this.id=id;
            this.timestamp=timestamp;
        }
    }

    class FeedEntry {
        int userId;
        int index;
        Tweet tweet;

        FeedEntry(int userId, int index, Tweet tweet) {
            this.userId = userId;
            this.index = index;
            this.tweet = tweet;
        }
    }
}

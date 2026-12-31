class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for(char task : tasks){
            freq[task - 'A']++;
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0){
                heap.offer(freq[i]);
            }
        }
        Queue<int[]> cooldown = new ArrayDeque<>();
        //execution part
        int cycles = 0;
        while(heap.size()>0 || cooldown.size()>0){
            if(cooldown.size()>0 && cooldown.peek()[1]<=cycles){
                heap.offer(cooldown.poll()[0]);
            }
            if(heap.size()>0){
                int count = heap.poll();
                count--;
                if(count>0){
                    cooldown.offer(new int[]{count, cycles+n+1});
                }
            } 
            cycles++;
        }
        return cycles;
    }
}

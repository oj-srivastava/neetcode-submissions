class LRUCache {
    class Node{
        int key, value;
        Node prev, next;

        Node(int key, int value){
            this.key=key;
            this.value=value;
        }
    }
    int capacity;
    Map<Integer, Node> cache = new HashMap<>();
    Node left, right;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        this.left = new Node(0,0);
        this.right=new Node(0,0);
        left.next = right;
        right.prev = left;
    }
    
    public int get(int key) {
        Node oldNode = cache.get(key);
        if (oldNode == null) {
            return -1;
        }
        oldNode.prev.next = oldNode.next;
        oldNode.next.prev = oldNode.prev;
        oldNode.prev = this.right.prev;
        oldNode.next = this.right;
        this.right.prev.next = oldNode;
        this.right.prev = oldNode;
        return oldNode.value;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            Node oldNode = cache.get(key);
            oldNode.prev.next = oldNode.next;
            oldNode.next.prev = oldNode.prev;
        }
        Node newNode = new Node(key, value);
        Node tmp = this.right.prev;
        tmp.next = newNode;
        newNode.prev = tmp;
        newNode.next = right;
        this.right.prev = newNode;
        cache.put(key, newNode);
        if(cache.size()>this.capacity){
            Node lru = this.left.next;
            lru.prev.next = lru.next;
            lru.next.prev = lru.prev;
            cache.remove(lru.key);
        }
    }
}

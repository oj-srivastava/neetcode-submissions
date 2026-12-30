class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> Integer.compare(distance(a), distance(b)));
        for(int[] point : points){
            heap.offer(point);
        }
        int[][] result = new int[k][2];
        int i=0;
        while(i<k){
            result[i] = heap.poll();
            i++;
        }
        return result;
    }

    public int distance(int[] point){
        return point[0]*point[0] + point[1]*point[1];
    }
}

class MedianFinder {
    Queue<Integer> minHeap ;
    Queue<Integer> maxHeap ;
    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
    }
    
    public void addNum(int num) {
        if(minHeap.size()<maxHeap.size()){
            if(num<maxHeap.peek()){
                int t = maxHeap.remove();
                maxHeap.offer(num);
                minHeap.offer(t);
            }else{
                minHeap.offer(num);
            } 
        }else{
            if(minHeap.size()!=0 && num>minHeap.peek()){
                int t = minHeap.remove();
                minHeap.offer(num);
                maxHeap.offer(t);
            }else{
                maxHeap.offer(num);
            } 
        }
    }
    
    public double findMedian() {
        if(minHeap.size()==maxHeap.size()){
            return (minHeap.peek()+maxHeap.peek())/2.0d;
        }
        return maxHeap.peek();
    }
}

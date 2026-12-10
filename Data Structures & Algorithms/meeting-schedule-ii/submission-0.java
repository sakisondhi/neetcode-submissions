/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a, b) -> {
            return Integer.compare(a.start, b.start);
        });

        Queue<Integer> pq = new PriorityQueue<>();

        for(Interval li : intervals){
            if(pq.isEmpty()){
                pq.add(li.end);
            }else{
                if(pq.peek() <= li.start){
                    pq.remove();
                }

                pq.add(li.end);
            }
        }
        
        return pq.size();
    }
}

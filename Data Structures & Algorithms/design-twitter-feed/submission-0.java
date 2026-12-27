class Twitter {
    Integer time;
    Map<Integer, Set<Integer>> userFolloweeMap;
    Map<Integer, List<Integer[]>> userTweetMap;
    public Twitter() {
        userFolloweeMap = new HashMap<>();
        userTweetMap = new HashMap<>();
        time=0;
    }
    
    public void postTweet(int userId, int tweetId) {
        time++;
        userTweetMap.computeIfAbsent(userId, k->new ArrayList<>())
                    .add(new Integer[]{time, tweetId});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        time++;
        Queue<Integer[]> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(b[0], a[0]);
        });
        List<Integer[]> userTweets = userTweetMap.getOrDefault(userId, new ArrayList());
        for(int i=userTweets.size()-1; i>=Math.max(0,userTweets.size()-10); i--){
            pq.add(userTweets.get(i));
        }


        Set<Integer> followeeSet = userFolloweeMap.getOrDefault(userId, new HashSet<>());
        for(int followee: followeeSet){
            List<Integer[]> followeeTweets = userTweetMap.getOrDefault(followee, new ArrayList());
            for(int i=followeeTweets.size()-1; i>=Math.max(0,followeeTweets.size()-10); i--){
                pq.add(followeeTweets.get(i));
            }
        }

        List<Integer> res = new ArrayList<>();

        int i=0;
        while(!pq.isEmpty() && i<10){
            res.add(pq.peek()[1]);
            pq.remove();
            i++;
        }
        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        time++;
        userFolloweeMap.computeIfAbsent(followerId, k->new HashSet<>())
                        .add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        time++;
        userFolloweeMap.computeIfAbsent(followerId, k->new HashSet<>())
                        .remove(followeeId);
    }
}

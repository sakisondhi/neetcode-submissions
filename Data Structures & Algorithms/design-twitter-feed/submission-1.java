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
        Queue<Integer[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        Set<Integer> followees = userFolloweeMap
            .computeIfAbsent(userId, k -> new HashSet<>());

        followees.add(userId);

        for (int followee : followees) {
            List<Integer[]> tweets = userTweetMap
                .getOrDefault(followee, Collections.emptyList());

            for (int i = tweets.size() - 1;
                i >= Math.max(0, tweets.size() - 10);
                i--) {

                pq.offer(tweets.get(i));

                if (pq.size() > 10) {
                    pq.poll();
                }
            }
        }

        List<Integer> res = new ArrayList<>();

        while (!pq.isEmpty()) {
            res.add(pq.poll()[1]);
        }

        Collections.reverse(res);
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

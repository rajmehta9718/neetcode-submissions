class Twitter {
    PriorityQueue<int[]> maxheap;
    Map<Integer,Set<Integer>> followMap;
    private int timestamp;
    public Twitter() {
        maxheap = new PriorityQueue<>((a,b)->b[2]-a[2]);
        followMap = new HashMap<>();
        timestamp = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        timestamp++;
        maxheap.add(new int[]{userId,tweetId,timestamp});
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> helper = new PriorityQueue<>((a,b)->b[2]-a[2]);
        int i = 0;
        Set<Integer> following = followMap.get(userId);
        if(following == null){
            following = new HashSet();
        }
        following.add(userId);
        List<Integer> res = new ArrayList<>();
        while(i<10 && !maxheap.isEmpty()){
            int[] mostRecent = maxheap.poll();
            int followingId = mostRecent[0];
                if(following.contains(followingId)){
                res.add(mostRecent[1]);
                i++;
                }
                helper.add(mostRecent);
            }
    
            while(!helper.isEmpty()){
                maxheap.add(helper.poll());
            }
        following.remove(userId);
        return res;
        }
    
    
    public void follow(int followerId, int followeeId) {
        Set<Integer> following = followMap.get(followerId);
        if(following==null){
            following = new HashSet();
        }
        following.add(followeeId);
        followMap.put(followerId,following);
    }
    
    public void unfollow(int followerId, int followeeId) {
        Set<Integer> following = followMap.get(followerId);
        if(following!=null && following.contains(followeeId))following.remove(followeeId);
    }
}

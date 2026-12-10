class Twitter {
    private static int timestamp = 0;
    private Map<Integer, Set<Integer>> followMap = new HashMap<>();
    private Map<Integer, List<Tweet>> tweetsMap = new HashMap<>();

    private class Tweet {
        int tweetId;
        int time;
        Tweet(int id, int time) {
            this.tweetId = id;
            this.time = time;
        }
    }

    public void postTweet(int userId, int tweetId) {
        tweetsMap.putIfAbsent(userId, new ArrayList<>());
        tweetsMap.get(userId).add(new Tweet(tweetId, timestamp++));
    }

    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.time - a.time);
        followMap.putIfAbsent(userId, new HashSet<>());
        Set<Integer> followees = new HashSet<>(followMap.get(userId));
        followees.add(userId); // include self

        for (int uid : followees) {
            List<Tweet> tweets = tweetsMap.get(uid);
            if (tweets != null) {
                for (int i = tweets.size() - 1; i >= 0 && i >= tweets.size() - 10; i--) {
                    pq.offer(tweets.get(i));
                }
            }
        }

        List<Integer> res = new ArrayList<>();
        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            res.add(pq.poll().tweetId);
            count++;
        }
        return res;
    }

    public void follow(int followerId, int followeeId) {
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (followMap.containsKey(followerId) && followeeId != followerId) {
            followMap.get(followerId).remove(followeeId);
        }
    }
}
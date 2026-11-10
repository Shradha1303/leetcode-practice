class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        TreeSet<Integer> available_servers = new TreeSet<>();
        for(int i = 0; i < k; i++){
            available_servers.add(i);
        }
        PriorityQueue<int[]> status_busy = new PriorityQueue<>(
            (a,b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1])
        );
        int countOfReq[] = new int[k];
        
        for(int i = 0; i < arrival.length; i++){
            int time = arrival[i];

            while(!status_busy.isEmpty() && status_busy.peek()[0] <= time){
               int server = status_busy.poll()[1];
               available_servers.add(server);
            }

            if(available_servers.isEmpty()){
                continue;
            }

            int target = i % k;
            Integer server = available_servers.ceiling(target);

            if(server == null){
                server = available_servers.first();
            }
            available_servers.remove(server);

            status_busy.offer(new int[]{time + load[i],server});
            countOfReq[server]++;
        }

        int maxReqCount = 0;
        for(int freq: countOfReq){
            maxReqCount = Math.max(maxReqCount, freq);
        }

        List<Integer> arrayList = new ArrayList<>();
        for(int i = 0; i < k; i++){
            if(countOfReq[i] == maxReqCount){
                arrayList.add(i);
            }
        }
        return arrayList;
    }

}
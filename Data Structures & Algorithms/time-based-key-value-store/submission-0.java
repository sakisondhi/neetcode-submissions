class TimeMap {
    Map<String, List<List<String>>> keyValTSMap;
    public TimeMap() {
        keyValTSMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        
        List<String> singleValTS = new ArrayList<>();
        singleValTS.add(Integer.toString(timestamp));
        singleValTS.add(value);

        List<List<String>> valTS = keyValTSMap.getOrDefault(key, new ArrayList<>());
        valTS.add(singleValTS);

        keyValTSMap.put(key, valTS);
    }
    
    public String get(String key, int timestamp) {
        List<List<String>> valTS = keyValTSMap.getOrDefault(key, new ArrayList<>());
        int left = 0, right = valTS.size()-1;

        String result = "";

        while(left <= right){
            int mid = left + (right-left)/2;
            int midTS = Integer.parseInt(valTS.get(mid).get(0));
            if(midTS== timestamp) return valTS.get(mid).get(1);

            else if(midTS > timestamp){
                right=mid-1;
            }
            else{
                result =  valTS.get(mid).get(1);
                left = mid+1;
            }
            
        }

        return result;
    }
}

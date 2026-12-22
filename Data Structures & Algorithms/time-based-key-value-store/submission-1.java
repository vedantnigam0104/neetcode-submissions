class TimeMap {
    Map<String,TreeMap<Integer,String>> map;
    public TimeMap() {
        map=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key))
        {
            map.put(key,new TreeMap<>());
        }

        TreeMap<Integer,String> treemap=map.get(key);

        treemap.put(timestamp,value);

        return;
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key))
        {
            return "";
        }

        TreeMap<Integer,String> treemap=map.get(key);

        Integer small=treemap.floorKey(timestamp);

        if(small==null)
          return "";

        return treemap.get(small);

    }
}

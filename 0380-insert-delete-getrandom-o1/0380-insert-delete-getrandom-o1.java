class RandomizedSet {
    public HashMap<Integer, Integer> map;
    public List<Integer> list;

    public RandomizedSet() {
        map = new HashMap<>();
        list = new ArrayList<>();
    }
    
    public boolean insert(int val) {
        if(map.containsKey(val)) return false;

        list.add(val);
        map.put(val, list.size() - 1);
        System.out.println(list.size() + "add");
        return true;
    }
    
    public boolean remove(int val) {
        if(!map.containsKey(val)) return false;

        int temp = map.get(val);
        list.set(temp, list.get(list.size()-1));
        map.put(list.get(temp), temp);
        list.remove(list.size()-1);
        map.remove(val);
        System.out.println(list.size() + "pop");
        return true;
    }
    
    public int getRandom() {
        Random rand = new Random();
        System.out.println(list.size());
        int idx = rand.nextInt(list.size());
        return list.get(idx);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
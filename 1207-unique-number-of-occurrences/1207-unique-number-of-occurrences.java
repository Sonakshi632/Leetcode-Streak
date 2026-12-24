class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>(); // kitni bar aya
        for(int x : arr){
            map.put(x,map.getOrDefault(x,0) + 1);
        }
        HashSet<Integer> set = new HashSet<>(); //unique count dalenge map ki values ka
        for(int count : map.values()){
            if(set.contains(count)) return false;
            set.add(count);
        }
        return true;
    }
}
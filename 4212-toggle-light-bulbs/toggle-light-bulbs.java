class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();

        for(int i = 0; i < bulbs.size(); i++){
            int bulb = bulbs.get(i);
            if(set.contains(bulb)){
                set.remove(bulb);
            }else{
                set.add(bulb);
            }
        }

        List<Integer> result = new ArrayList<>(set);
        Collections.sort(result);
        return result;
    }
}
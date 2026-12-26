class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();

        for(Integer bulb : bulbs) {
            if(set.contains(bulb)) {
                set.remove(bulb);
            } else {
                set.add(bulb);
            }
        }

        List<Integer> res = new ArrayList<>();
        for(int bulb : set) {
            res.add(bulb);
        }

        return res;
    }
}
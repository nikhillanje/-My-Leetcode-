class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        ArrayList<Integer> switchOn = new ArrayList<>();

        for(int i = 0 ; i < bulbs.size(); i++){

            int ele = bulbs.get(i);

            if(switchOn.contains(ele)){
                switchOn.remove(Integer.valueOf(ele));
            }
            else{
                switchOn.add(bulbs.get(i));
            }
        }

        Collections.sort(switchOn);

        return switchOn;

    }
}
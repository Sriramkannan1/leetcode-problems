class Solution {
    public boolean isBalloon(char a){
        if (a=='a'||a=='b'||a=='o'||a=='l'||a=='n'){
            return true;
        }
        return false;
    }
    public boolean bcheck(HashMap<Character, Integer> map) {
        if (map.get('b') <= 0 && map.get('a') <= 0 && map.get('l') <= 0 && map.get('o') <= 0 && map.get('n') <= 0) {
            return true;
        }
        return false;
    }
    public int maxNumberOfBalloons(String text) {
        HashMap<Character,Integer>map=new HashMap<>();
        char[]arr={'b','a','l','l','o','o','n'};
        for(char a:arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        HashMap<Character, Integer> temp = new HashMap<>(map);
        int  count=0,i=0;
        while (i<text.length()){
            char a=text.charAt(i);
            if (!isBalloon(a)){
                i++;
                continue;
            }
                temp.put(a, temp.get(a) - 1);
            if (bcheck(temp)){
                for (char key : map.keySet()) {
                    temp.put(key, temp.get(key) + map.get(key));
                }
                count++;
            }
            i++;
        }
        return count;
        
    }
}
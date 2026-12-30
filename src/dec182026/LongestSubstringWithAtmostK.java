package dec182026;

import java.util.HashMap;

public class LongestSubstringWithAtmostK {
    public static void main(String[] args) {
        String s = "eceba";
        int k = 2;
        HashMap<Character,Integer>map=new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right =0;right<s.length();right++){
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c,0)+1);
            while (map.size()>k){
                char d = s.charAt(left++);
                map.put(d, map.get(d)-1);
                if(map.get(d)==0){
                    map.remove(d);
                }
            }
            best=Math.max(best,right-left+1);
        }
        System.out.println(best);
    }
}

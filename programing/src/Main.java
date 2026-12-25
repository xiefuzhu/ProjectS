import java.util.HashMap;

class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> characterMap1= new HashMap<>();
        HashMap<Character,Integer> characterMap2= new HashMap<>();
        for (char c : s.toCharArray()) {
            if (characterMap1.containsKey(c)){
                characterMap1.put(c,characterMap1.get(c)+1);
            }
            else characterMap1.put(c,1);
        }
        for (char c : t.toCharArray()) {
            if (characterMap2.containsKey(c)){
                characterMap2.put(c,characterMap2.get(c)+1);
            }
            else characterMap2.put(c,1);
        }
        return characterMap1.equals(characterMap2);

    }
}
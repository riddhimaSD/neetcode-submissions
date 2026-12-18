class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<order.length();i++){
            char ch = order.charAt(i);
            map.put(ch,i);
        }

        for(int i = 0;i<words.length-1;i++){
            String word1 = words[i];
            String word2 = words[i+1];

            if(word2.length()<word1.length() && word1.startsWith(word2)){
                return false;
            }

            int len = Math.min(word1.length(),word2.length());

            for(int j = 0;j<len;j++){
                if(map.get(word1.charAt(j))<map.get(word2.charAt(j))) 
                    break;
                else if(map.get(word1.charAt(j))>map.get(word2.charAt(j)))
                    return false;
            }

        }
        return true;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(beginWord.equals(endWord)) return 1;

        Set<String> set = new HashSet<>();
        for(String s:wordList){
            set.add(s);
        }

        if(!set.contains(endWord)) return 0;

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        set.remove(beginWord);
        int ans = 1;

        while(!q.isEmpty()){
            int size = q.size();
            for(int i = 0;i<size;i++){
                String curr = q.poll();
                if(curr.equals(endWord)) return ans;

                char[] word = curr.toCharArray();
                for(int k = 0;k<curr.length();k++){
                    char org = word[k];
                    for(int j = 0;j<26;j++){
                        word[k] = (char)(j+'a');
                        String newWord = new String(word);

                        if(set.contains(newWord)){
                            q.offer(newWord);
                            set.remove(newWord);
                        }
                        word[k] = org;
                    }
                }
            }
            ans++;
        }

        return 0;
    }
}

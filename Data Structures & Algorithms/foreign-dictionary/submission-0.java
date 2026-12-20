class Solution {
    public String foreignDictionary(String[] words) {
      List<Set<Integer>> adj= new ArrayList<>();
      for(int i=0; i<26; i++){
        adj.add(new HashSet<>());
      }
      int indeg[]= new int[26];
      boolean[] present = new boolean[26];
      int totalchars=0;
      for(String word : words){
        for(char c : word.toCharArray()){
            if(!present[c-'a']){
                present[c-'a']=true;
                totalchars++;
            }
        }
      }
      for(int i=0; i<words.length-1; i++){
        String first = words[i];
        String second = words[i+1];
        int len= Math.min(first.length(), second.length());
        int j=0;
        while(j<len && first.charAt(j)==second.charAt(j)){
            j++;
        }
        if(j==len){
            if(first.length()>second.length()){
                return "";
            }
            continue;
        }
        int u=first.charAt(j)-'a';
        int v=second.charAt(j)-'a';
        if(adj.get(u).add(v)){
            indeg[v]++;
        }
      }
      Queue<Integer> queue = new LinkedList<>();
      for(int i=0; i<26; i++){
        if(present[i] && indeg[i]==0){
            queue.offer(i);
        }
      }
      StringBuilder ans = new StringBuilder();
      while(!queue.isEmpty()){
        int curr = queue.poll();
        ans.append((char)(curr+'a'));
        for(int neighbor : adj.get(curr)){
            indeg[neighbor]--;
            if(indeg[neighbor]==0){
                queue.offer(neighbor);
            }
        }
      }
      if(ans.length()!= totalchars){
        return "";
        
              }
              return ans.toString();
    }
}

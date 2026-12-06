class Solution {
    static class Pair {
        Trie node;
        String prefix;
        public Pair(Trie node,String prefix){
            this.node=node;
            this.prefix=prefix;
        }
    }
    static class Trie{
        Trie children[];
        boolean end;
        public Trie(){
            this.children=new Trie[26];
            this.end=false;
        }
        static void insert(Trie root,String s){
            Trie curr=root;
            for(int i=0;i<s.length();i++){
                int c=s.charAt(i)-'a';
                if(curr.children[c]==null){
                    curr.children[c]=new Trie();
                }
                curr=curr.children[c];
            }
            curr.end=true;
        }
        static String bfs(Trie root){
            Queue<Pair>q=new LinkedList<>();
            q.add(new Pair(root,""));
            while(!q.isEmpty()){
                Pair p=q.poll();
                for(int i=0;i<26;i++){
                    char c=(char)('a'+i);
                    if(p.node.children[i]!=null){
                        q.add(new Pair(p.node.children[i],p.prefix+c));
                    }
                    else{
                        return p.prefix+c;
                    }
                }
            }
            return "";
        }
    }
    public String lexSmallestStr(String s) {
         Trie root=new Trie();
         for(int i=0;i<s.length();i++){
             StringBuilder str=new StringBuilder();
             for(int j=i;j<s.length();j++){
                 str.append(s.charAt(j));
                 Trie.insert(root,str.toString());
             }
         }
         return Trie.bfs(root);
    }
}
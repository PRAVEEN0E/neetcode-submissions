class Solution {
    public String longestCommonPrefix(String[] strs) {
     String a=strs[0];  
     String result="";
     for(int i =0;i<strs.length;i++){
        if(strs[i].length()<a.length()){
            a=strs[i];
        }
     }
     int p=a.length();
     for(int i=0;i<strs.length;i++){
        String w=strs[i];
        for(int j=0;j<a.length();j++){
            if(w.charAt(j)!=a.charAt(j)){
                a = a.substring(0, j);
            }
        }
     }
  return a;
    }
}
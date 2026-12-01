class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>>ans=new ArrayList<>();
        List<String> app = new ArrayList<>();
        func(0,s,ans,app);
        return ans;

    }
    public void func(int index,String s,List<List<String>>ans,List<String>app){
        if(index==s.length()){
            ans.add(new ArrayList<>(app));
            return;
        }
        for(int i=index;i<s.length();i++){
            String sub=s.substring(index,i+1);
            if(isPalindrome(sub)){
                app.add(sub);
                func(i+1,s,ans,app);
                app.remove(app.size()-1);
            }
        }
    }
    public boolean isPalindrome(String sub){
        int i=0;
        int j=sub.length()-1;
        while(i<=j){
            if(sub.charAt(i)!=sub.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
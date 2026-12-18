class Solution {
    public String reverseWords(String s) {
        s=s+" ";
        String p= "";
        String r = "";
        int i;
        for( i=0;i<s.length();i++)
        {
            if(s.charAt(i)==' ')
            {
                if(p.length()==0)
                    r+=p;
                else 
                {
                    r=p+" "+r;
                    p="";
                }
            }
            else 
                p+=s.charAt(i);
        }
        r=r.substring(0,r.length()-1); 
        return r;
    }
}
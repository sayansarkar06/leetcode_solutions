class Solution {
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        s = s.toLowerCase();
        while (i<=j) {
            if(Character.isLetterOrDigit(s.charAt(i))==false)
                i++;
            else if(Character.isLetterOrDigit(s.charAt(j))==false)
                j--;
            else if (s.charAt(i)!=s.charAt(j))    
                return false ;
            else if(s.charAt(i)==s.charAt(j)) {
                i++;
                j--;
            }
        }
        
        return true;
    }
    }

     /*while (i < j && !Character.isLetterOrDigit(s.charAt(i))) {
                i++;
            }
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) {
                j--;
            }
            
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
*/    
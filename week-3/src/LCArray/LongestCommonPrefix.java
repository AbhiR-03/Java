package LCArray;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] strs = {"dog","racecar","car"};
        System.out.println(brute(strs));
        skipChar("","abhirama");
    }

    static String brute(String[] strs){
        if (strs == null || strs.length == 0) {
            return "";
        }
        String s = strs[0];
        for (int i = 1; i <strs.length; i++) {
           int j = 0;
           while(j < s.length() && j < strs[i].length() && s.charAt(j) == strs[i].charAt(j)){
                j++;
            }
           s = s.substring(0,j);
           if(s.isEmpty())
               return "";
        }
        return s;
    }

    //kunals similar ques
    static void skipChar(String p,String up){ //processed,unProcessed
        if(up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        if(ch == 'a')
            skipChar(p,up.substring(1));
        else
            skipChar(p+ch,up.substring(1));
    }

}

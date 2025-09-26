package BasicRecursion;

public class Palindrome {
    public static void main(String[] args) {
        String s = "abcdscba";
        System.out.println(isPalindrome(s,0));
    }
    static boolean isPalindrome(String str,int start){

        if(start >= str.length()/2)
            return true;

        if(str.charAt(start)!=str.charAt(str.length()-start-1))
            return false;

        return isPalindrome(str,start+1);
    }
}
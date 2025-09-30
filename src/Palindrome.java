/*
მოცემულია სტრინგი s რომელიც შეიცავს მხოლოდ პატარა ლათინურ ასოებს.
დააბრუნეთ “YES” იმ შემთხვევაში თუ მაქსიმუმ 1 სიმბოლოს წაშლით სტრინგი
შეიძლება გახდეს პალინდრომი. თუარადა “NO”
მაგ: s=”afga” შედეგი=”YES” რადგანაც g ს წაშლით afa პალინდრომია.
 */

public class Palindrome {

    public String checkPalindrome(String s) {
        int n = s.length();

        if (isPalindrome(s)) {
            return "YES";
        }

        for (int i = 0; i < n; i++) {
            String part1 = s.substring(0, i);
            String part2 = s.substring(i + 1);
            String newString = part1 + part2;

            if (isPalindrome(newString)) {
                return "YES";
            }
        }
        return "NO";
    }

    private boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main (String[] args) {
        Palindrome palindrome = new Palindrome();

        System.out.println(palindrome.checkPalindrome("afga"));
        System.out.println(palindrome.checkPalindrome("afgra"));
    }
}
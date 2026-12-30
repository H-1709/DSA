
import java.util.HashMap;

public class string {

    // Reverse string using two pointers
    public static String reverseString(String str) {

        char[] strList = str.toCharArray();

        int left = 0;
        int right = strList.length - 1;

        while (left < right) {
            char temp = strList[left];
            strList[left] = strList[right];
            strList[right] = temp;

            left++;
            right--;
        }

        return new String(strList);
    }

    // Reverse string using StringBuilder
    public static String reverseString1(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    // Check palindrome
    public static boolean palindromeCheck(String str) {
        String lower = str.toLowerCase();
        String reversed = reverseString1(lower);

        return lower.equals(reversed);
    }

    // Check anagram
    public static boolean anagramCheck(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        HashMap<Character, Integer> hashmap = new HashMap<>();

        for (int i = 0; i < str1.length(); i++) {

            char ch1 = str1.charAt(i);
            char ch2 = str2.charAt(i);

            hashmap.put(ch1, hashmap.getOrDefault(ch1, 0) + 1);
            hashmap.put(ch2, hashmap.getOrDefault(ch2, 0) - 1);
        }

        for (int count : hashmap.values()) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        // Reverse string tests
        assert reverseString("Maulik").equals("kiluaM");
        assert reverseString1("Maulik").equals("kiluaM");

        assert reverseString("ABCDEF").equals("FEDCBA");
        assert reverseString1("ABCDEF").equals("FEDCBA");

        // Palindrome tests
        assert palindromeCheck("Maulik") == false;
        assert palindromeCheck("madam") == true;
        assert palindromeCheck("abba") == true;
        assert palindromeCheck("racecar") == true;

        // Anagram tests
        assert anagramCheck("anagram", "nagaram") == true;
        assert anagramCheck("listen", "silent") == true;

        System.out.println("All test cases passed!");
    }
}

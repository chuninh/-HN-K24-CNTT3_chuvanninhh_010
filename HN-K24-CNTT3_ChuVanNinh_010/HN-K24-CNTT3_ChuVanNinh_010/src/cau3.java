import java.util.Scanner;
import java.util.Stack;

public class cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String str = sc.nextLine();

        if (str.isEmpty()) {
            System.out.println("Lỗi:chuỗi ko hợp lệ");
            return;
        }
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        boolean isPalindrome = true;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }
        if (isPalindrome) {
            System.out.println("palindrome:"+isPalindrome);
        } else {
            System.out.println("palindrome:"+isPalindrome);
        }
    }
}

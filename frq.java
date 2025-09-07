import java.util.Scanner;

public class frq {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the text");
        String s1 = sc.nextLine(); 
        if (isValadadate(s1) == true) {
            System.out.println("it is valadadate");
        }else{
            System.out.println("it is not valadadate");
        }
        sc.close();
    }
    private static boolean isValadadate(String s1) {
        if (s1 == null || s1.isEmpty()) {
            return false;
        }
        if (!Character.isLetter(s1.charAt(0)) && s1.charAt(0) != '_'){
            return false;
        }
        for (int i = 1; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        return true;
    }
}
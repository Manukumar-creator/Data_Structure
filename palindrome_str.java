package Data_Structure;

public class palindrome_str {

    public static void main(String[] args) {

        String str = "Madam";
        String reverse = "";   // no space

        for (int i = str.length() - 1; i >= 0; i--) {

            char ch = str.charAt(i);
            reverse = reverse + ch;

        }

        if (str.equalsIgnoreCase(reverse)) {
            System.out.println("It is palindrome: " + reverse);
        } 
        else {
            System.out.println("Not a palindrome: " + str);
        }
    }
}

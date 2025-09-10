import java.util.Scanner;
import java.util.SequencedCollection;

public class Loop_07 {
    public static void main(String[] args) {
        // palindrome program
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : "); // taking number from user
        int number = sc.nextInt();
        int original = number;  // storing the number in another variable
        int reverse = 0;
        while (number>0){
           int  lastDigit = number%10;  // extracting last digit
            reverse= reverse*10+lastDigit;
            number/=10;
        }
        System.out.println(reverse);
        if (reverse==original){   // checking if the number is palindrome or not
            System.out.println("number is palindrome ");
        } else {
            System.out.println("not palindrome");
        }

        // palindrome string check
        System.out.println("Enter string (number/word)");
        String string = sc.nextLine();
        StringBuilder sb = new StringBuilder(string);
        StringBuilder sb1 = new StringBuilder();
       for (int i = string.length()-1 ; i>=0;i--){
            Character lastChar = sb.charAt(i);
            sb1.append(lastChar);
        }
        if (string.equals(sb1.toString())){
            System.out.println("PALINDROME");
        }else {
            System.out.println("Not palindrome");
        }


        // sum of numbers
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int sum = 0;
        while(num>0){
            int last = num%10;  // extracts last digit
            sum+=last;  // adds number
            num/=10;
        }
        System.out.println(sum);

        // vowels and consonants
        System.out.print("Enter the word : ");
        String word = sc.nextLine();
        int length = word.length();
        int vowelAdd = 0;
        int consonant = 0;
        for (int i = word.length()-1;i>=0;i--){
            Character last = word.charAt(i);
            if (last.equals('a') || last.equals('e') || last.equals('i') || last.equals('o') || last.equals('u') ||
                last.equals('A') || last.equals('E') || last.equals('I') || last.equals('O') || last.equals('U')){
                vowelAdd++;
            }
        }
        consonant+= length-vowelAdd;
        System.out.println("Consonants = "+consonant);
        System.out.println("Vowels = "+vowelAdd);

    }
}


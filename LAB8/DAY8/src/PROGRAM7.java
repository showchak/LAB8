import java.util.Scanner;
public class PROGRAM7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String str = sc.nextLine();
        str = str.trim();
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev = rev + str.charAt(i);
        }
        if(str.equalsIgnoreCase(rev)){
            System.out.println("It is a Palindrome");
        }
        else{
            System.out.println("It is not a Palindrome ");
        }
    }
}

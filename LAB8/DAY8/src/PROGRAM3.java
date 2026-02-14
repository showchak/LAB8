import java.util.Scanner;
public class PROGRAM3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String 1 : ");
        String str1 = sc.nextLine();
        System.out.println("Enter the String 2 : ");
        String str2 = sc.nextLine();
        if(str1.equalsIgnoreCase(str2)){
            System.out.println("The Strings are Equal : ");
        }
        else {
            System.out.println("They are not Equal ");
        }
    }
}

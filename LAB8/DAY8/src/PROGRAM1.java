import java.util.Scanner;
public class PROGRAM1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        System.out.println("Original String : "+str);
        System.out.println("LowerCase String: "+str.toLowerCase());
        System.out.println("UpperCase String: "+str.toUpperCase());
    }
}

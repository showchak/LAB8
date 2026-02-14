import java.util.Scanner;
public class PROGRAM2 {
    public static void main(String[] args){
        //Reversing without any pre-existing function
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev = rev + str.charAt(i);
        }
        System.out.println("Reversed string without using pre-existing function : "+rev);
        //Reversing with using a pre-defined function
        StringBuffer sb = new StringBuffer(str);
        sb.reverse();
        System.out.println("Reversed string using pre-existing function : "+sb);

    }
}

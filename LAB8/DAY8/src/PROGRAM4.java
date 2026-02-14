import java.util.Scanner;
public class PROGRAM4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        System.out.println("Enter the String to be inserted :");
        String inst = sc.nextLine();
        System.out.println("Enter the Position from which you want to insert : ");
        int pos = sc.nextInt();
        StringBuffer sb = new StringBuffer(str);
        sb.insert(pos,inst);
        System.out.println("Modified String : "+sb);
    }
}

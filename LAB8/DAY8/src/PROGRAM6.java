import java.util.Scanner;
public class PROGRAM6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String str = sc.nextLine();
        System.out.println("Enter the Character to be checked if present or not : ");
        char ch = sc.next().charAt(0);
        int pos = -1;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)==ch){
               pos = i;
            }


        }
        if(pos>=0){
            System.out.println("Character is Present in the String at position : "+pos);
        }
        else {
            System.out.println("Not Present in the String : ");
        }
    }
}

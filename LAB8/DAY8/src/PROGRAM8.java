import java.util.Scanner;
public class PROGRAM8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Sentence: ");
        String str = sc.nextLine();
        int vowels = 0;
        int consonants = 0;
        int words =0;
        str = str + " ";
        String temp = str.toLowerCase();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' '){
                words++;
            }
        }
        for(int i=0;i<str.length();i++){
            if(temp.charAt(i)=='a'||temp.charAt(i)=='e'||temp.charAt(i)=='i'||temp.charAt(i)=='o'||temp.charAt(i)=='u')
            {
                vowels++;
            }
            else {
                consonants++;
            }
        }
        System.out.println("The number of words are : "+words);
        System.out.println("The Number of Vowels : "+vowels);
        System.out.println("The Number of Consonants : "+consonants);
    }
}

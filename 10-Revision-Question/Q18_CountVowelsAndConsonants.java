import java.util.Scanner;
public class Q18_CountVowelsAndConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Take a string and count its vowels and consonants. Ignore spaces, digits and special characters.

        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        int count = 0;
        int vowel = 0;

        for(int i=0;str.length()-1>=i;i++){
            if(Character.isLetter(str.charAt(i))){
                if(str.charAt(i)=='a'||str.charAt(i)=='A'||
                    str.charAt(i)=='e'||str.charAt(i)=='E'||
                    str.charAt(i)=='i'||str.charAt(i)=='I'||
                    str.charAt(i)=='o'||str.charAt(i)=='O'||
                    str.charAt(i)=='U'||str.charAt(i)=='u'){
                        vowel = vowel + 1;
                        continue;
                    }else{
                        count = count + 1;
                    }
            }
        }
        System.out.println("Consonant = "+count);
        System.out.println("Vowel = "+vowel);


        sc.close();
    }
}

public class Main{
    public static void  main(){

        //The palindrome check
        String name = "Iconsoul";
        boolean isPalindrome = true;

        int start = 0;
        int end = name.length() - 1;

        while (start < end){
            if(name.charAt(start) != name.charAt(end)){
                isPalindrome = false;

                break;
            }
            start++;
            end--;
        }
        if (isPalindrome){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a Palindrome");
        }

        //Counting vowels
        int count =0;

        name = name.toLowerCase();
        for(int i =0; i < name.length(); i++){
            char ch = name.charAt(i);

            if(ch== 'a' || ch== 'e' || ch== 'i' || ch== 'o' || ch== 'u'){
                count++;
            }
        }
        System.out.println("Total number of vowels are: " + count);

        //Reversing the string
        String str = "Iconsoul";
        String reversed = "";

        for(int i = str.length() - 1; i >= 0; i--){
            reversed += str.charAt(i);
        }
        System.out.println("Reversed string is: " + reversed);
    }
}
public class Main {
    public static void main (){
        int [] Numbers = {34,67,78,56,98};
        int sum = 0;
        int max = Numbers[0];

        //Concatentation
        String name = "Maxwell".concat(" Okoth");
        System.out.println("This work has been done by " + name);

        //Substring
        String text = "Maxwell";
        System.out.println("The short name can be " + text.substring(0,3));

       //charAt
        char letter = text.charAt(2);
        System.out.println(letter);

        //Traversing the array or going through each element
        System.out.println("The numbers are as follows : ");
        for (int i = 0; i < Numbers.length; i++) {
            System.out.println(Numbers[i]);
        }

        //Finding the maximum value
        for (int i = 1; i < Numbers.length; i++) {
            if (Numbers[i] > max) {
                max = Numbers[i];
            }
        }
        System.out.println("Maximum value: " + max);

        //Reversing the array
        int start = 0;
        int end = Numbers.length - 1;

        while(start < end){
            int temp = Numbers[start];
            Numbers[start] = Numbers[end];
            Numbers[end] = temp;

            start++;
            end--;
        }
        System.out.println("The reversed numbers are: ");
        for (int num : Numbers){
            System.out.println(num + " ");
        }

        String[] names = {"Vickee","Oti","Yuder","Grammo"};

        //changing an array element
        names [2] = "Frankie";
        String[] cars = new String[5];

        cars[0] = "BMW";
        cars[1] = "Audi";
        System.out.println(cars[0] + " and " + cars[1] + " are among the fastest cars");

        //Access the elements of the array
        System.out.println(Numbers[1]);
        System.out.println(names[2]);

        //count number of names and numbers
        System.out.println("Total Names=" +  names.length);
        System.out.println("Total Numbers=" + Numbers.length);

        //loop through an array
        for (int i = 0; i < names.length; i++) {
            System.out.println( "He calls himself " + names[i]);

        }

        //Calculating the sum of numbers
        for (int n = 0; n < Numbers.length; n++ ){
           sum += Numbers[n];
        }
        System.out.println("The sum is = " + sum);

    }
}
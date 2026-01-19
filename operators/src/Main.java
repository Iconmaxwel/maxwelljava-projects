public class Main {
    public static void main (String[]args){
        boolean amMax = true;
        int age =20;
        int m=50;
        int n=45;

        if(age<m||age>n){
            System.out.println("yes,one condition is true:");
        }

        if(age>20){
            System.out.println("he is getting old");
        }else{
            System.out.println("he is still young");
        }

        if(amMax){
            System.out.println("he is the best!");
        }else{
            System.out.println("that is not him");
        }
        System.out.println(Math.min(56,10));
        System.out.println(Math.max(3,5));

    }
}
package Basics;


import java.util.stream.IntStream;

public class Practice {
    public static void main(String[] args) {
 /*        TakingInputsFromUser
     try {
         addition();
     }
     catch (Exception e) {
         System.out.println("Arithmetic Exception occurs");
     }

        finally {
           System.out.println("Operation Successful");
     }
    }
        public static void addition() throws Exception {


                System.out.println("Taking Inputs from user");
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter value for a");
                int a = sc.nextInt();
                System.out.println("Enter value for b");
                int b = sc.nextInt();

                int c = a + b;
                System.out.println("The sum of a & b is:" + c);


      } */

        //ReverseString
        String input = "fsewbdho jevjvgc";
        String reversed = reverse(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed);

        /* ReverseStringUsingStreamOrJava8 */
        String reversedbystream = IntStream.range(0, input.length())
                .mapToObj(i -> input.charAt(input.length() - i - 1))
                .collect(StringBuilder::new,
                        StringBuilder::append,
                        StringBuilder::append)
                .toString();

       // System.out.println("Original: " + input);
        System.out.println("Reversed by Stream: " + reversedbystream);

    }

        //ReverseStringWithCoreJava
    public static String reverse(String input) {
        StringBuilder reversed = new StringBuilder();
        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }
        return reversed.toString();
    }


}
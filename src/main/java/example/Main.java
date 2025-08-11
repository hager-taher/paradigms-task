package main.java.example;
public class Main {
     public static void main(String[] args) {
    
        // Function As Arguments
        FunctionAsArgument funcAsArg = new FunctionAsArgument();
        funcAsArgs.register("Hager", funcAsArgs.sendWelcomeMail);

        // Function as a return type
        FunctionAsReturnType funcAsReturnType = new FunctionAsReturnType();
        System.out.println(funcAsReturnType.multiplyBy
                .apply(10)
                .apply(20));
    }
}

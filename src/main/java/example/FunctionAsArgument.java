package main.java.example;
import java.util.function.Consumer;
public class FunctionAsArgument {
    void register(String name, Consumer<String> callback) {
 // some logic here
 callback.accept(name + "domain.com");
}
Consumer<String> sendWelcomeMail = mail ->
 System.out.println("MAILING " + mail);
}

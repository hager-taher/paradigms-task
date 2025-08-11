package main.java.example;
import java.util.function.Function;
public class FunctionAsReturnType {
    Function<Integer, Function<Integer,Integer>> multiplyBy = (a) -> (b) -> a * b;
}

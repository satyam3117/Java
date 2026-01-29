import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Streamnew {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        //Everytime we need to convert collection to stream to do Decleratice and Functional Programing
        Stream<Integer> num = numbers.stream();

        //What is Stream -> Sequence of elements from a source that supports Decleratice and Functional Programing
        //numbers.stream().forEach(System.out::println);

        numbers.stream().filter(x -> x % 2 == 0);

        String[] names = {"Alice", "Bob", "Charlie", "David"};
        
        Stream<String> nameStream = Stream.of(names);
        
        Stream<String> nameStream2 = Arrays.stream(names);

        Stream<Integer> numberStream = Stream.of(10, 20, 30, 40, 50);

        Stream<Integer> infiniteStream = Stream.generate(()-> 1);;
        Stream<Integer> infiniteStream2 = Stream.generate(()->1).limit(10).limit(6);
        infiniteStream2.forEach(System.out::println);

        Stream.iterate(1, x-> x+1).limit(10).forEach(System.out::println);
        
        

    }

    
}

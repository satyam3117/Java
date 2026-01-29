import java.util.List;
import java.util.stream.Collectors;

public class LazyEvaluation {
    
    public static void main(String[] args) {
        
        //Lazy Evaluation in Streams

        //Intermediate operations are lazy, meaning they are not executed until a terminal operation is invoked.
        //This allows for optimization, as the stream can be processed in a single pass.

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        //No terminal operation invoked yet, so no processing occurs
        var evenNumbersStream = numbers.stream()
                                       .filter(n -> {
                                           System.out.println("Filtering: " + n);
                                           return n % 2 == 0;
                                       })
                                       .map(n -> {
                                           System.out.println("Mapping: " + n);
                                           return n * n;
                                       });

        System.out.println("Stream created, but no processing done yet.");

        //Terminal operation invoked, triggering the processing
        List<Integer> evenSquares = evenNumbersStream.collect(Collectors.toList());

        System.out.println("Even Squares: " + evenSquares);  
    }
}

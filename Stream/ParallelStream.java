import java.util.List;
import java.util.stream.Stream;

public class ParallelStream {
    
    public static void main(String[] args) {
        
        //Parallel Streams in Java
        //Parallel streams allow for concurrent processing of data, leveraging multiple CPU cores for improved performance on large datasets.

        
        List<Integer> numbers = Stream.iterate(1, x-> x+1).limit(10000).toList();        //Using parallelStream() to create a parallel stream
        
        //Using sequential stream
        long startTime = System.currentTimeMillis();
        int sumbyStream = numbers.stream()
                                  .map(n -> n + n)
                                  .reduce(0, Integer::sum);
                                  
        System.out.println("Sum of Squares (Sequential Stream): " + sumbyStream);
        long endTime = System.currentTimeMillis();

        System.out.println("Time taken (Sequential Stream): " + (endTime - startTime) + " ms");

        
        //Using parallelStream() to create a parallel stream
        long startTimeParallel = System.currentTimeMillis();    
        int sumOfSquares = numbers.parallelStream()
                                  .map(n -> n + n)
                                  .reduce(0, Integer::sum);
        long endTimeParallel = System.currentTimeMillis();
        System.out.println("Time taken (Parallel Stream): " + (endTimeParallel - startTimeParallel) + " ms");    

        System.out.println("Sum of Squares (Parallel Stream): " + sumOfSquares);

        //Parallel streams can significantly reduce processing time for large datasets by utilizing multiple threads.
        //indipendent and stateless operations are ideal for parallel processing to avoid issues like race conditions.  
        //

        //sequential() can be used to switch back to sequential processing if needed.   
            numbers.parallelStream().sequential().forEach(System.out::println);
            
    }
}

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOps {
    
    public static void main(String[] args) {
        
        //Terminal Operations are operations that produce a result or a side-effect and mark the end of the stream processing.
        // MEANING -> They do not return a Stream, but rather a concrete value or perform an action.

        //forEach -> Used to perform an action for each element in the stream.
        
        List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Eve", "Frank");
        //Example of forEach terminal operation
        names.stream().forEach(name -> System.out.println(name));

        //collect -> Used to accumulate the elements of the stream into a collection or a single value.
        
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        //Example of collect terminal operation
        List<Integer> squaredNumbers = numbers.stream()
                                              .map(n -> n * n)
                                              .collect(Collectors.toList());
        List<String> longNames = names.stream()
                                      .filter(name -> name.length() > 4).toList();


        
        //reduce -> Used to combine the elements of the stream into a single value.
        
        List<Integer> nums = List.of(1, 2, 3, 4, 5);
        //Example of reduce terminal operation
        int sum = nums.stream()
                      .reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);

        Optional<Integer> product = nums.stream()
                                     .reduce((a, b) -> a * b);
                product.get();
        System.out.println("Product: " + product.orElse(0));

        //count -> Used to count the number of elements in the stream.
        
        List<String> fruits = List.of("apple", "banana", "cherry", "date");
        //Example of count terminal operation
        long count = fruits.stream()
                           .filter(fruit -> fruit.length() > 5)
                           .count();
        System.out.println("Count of fruits with length > 5: " + count);

        //anyMatch -> Used to check if any elements in the stream match a given predicate.  
        List<Integer> values = List.of(1, 2, 3, 4, 5);    
        //Example of anyMatch terminal operation
        boolean hasEven = values.stream()
                                .anyMatch(x -> x % 2 == 0);

        //allMatch -> Used to check if all elements in the stream match a given predicate.
        boolean allPositive = values.stream()
                                    .allMatch(x -> x > 0);   
        //noneMatch -> Used to check if no elements in the stream match a given predicate.
        boolean noneNegative = values.stream()
                                     .noneMatch(x -> x < 0);    


        //findFirst -> Used to find the first element in the stream.
        List<String> cities = List.of("New York", "Los Angeles", "Chicago", "Houston", "Phoenix");
        //Example of findFirst terminal operation           
        Optional<String> firstCity = cities.stream()
                                           .findFirst();    


        //findAny -> Used to find any element in the stream.
        Optional<String> anyCity = cities.stream()  
                                        .findAny();         

        //stateful vs stateless terminal operations
        //Stateful terminal operations require maintaining state information about the elements processed so far.   
        //Examples: collect, reduce, count
        //Stateless terminal operations do not require maintaining any state information about the elements processed.  
        //Examples: forEach, anyMatch, allMatch, noneMatch, findFirst, findAny
        
    }
}

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOps {

    public static void main(String[] args) {
    
    //Intermediate Operations are operations that return a Stream itself, allowing for method chaining 
    // MEANING -> Transforming a stream into another stream.

    //They are lazy in nature, meaning they are not executed until a terminal operation is invoked on the stream.

    //filter -> Used to select elements based on a condition.
    
    List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Eve", "Frank");
    //Example of filter intermediate operation
    Stream s = names.stream().filter(name -> name.length() <= 4);

    names.stream().filter(name -> name.length() <= 4).limit(2).forEach(System.out::println);

    //map -> Used to transform each element in the stream.
    
    List<Integer> numbers = List.of(1, 2, 3, 4, 5);
    //Example of map intermediate operation
    Stream squaredNumbers = numbers.stream().map(n -> n * n);
    squaredNumbers.forEach(System.out::println);

    //sorted -> Used to sort the elements in the stream.
    
    List<Integer> unsortedNumbers = List.of(5, 3, 1, 4, 2);
    //Example of sorted intermediate operation
    Stream sortedStream = unsortedNumbers.stream().sorted();
    sortedStream.forEach(System.out::println);

    //custom sorting
    List<String> fruits = List.of("banana", "apple", "kiwi", "cherry");
    fruits.stream().sorted((f1, f2) -> f1.length() - f2.length()).forEach(System.out::println); 
    fruits.stream().sorted(Comparator.comparingInt(String::length));

    //distinct -> Used to remove duplicate elements from the stream.
    List<Integer> numsWithDuplicates = List.of(1, 2, 2, 3, 4, 4, 5);
    //Example of distinct intermediate operation
    Stream distinctStream = numsWithDuplicates.stream().distinct();
    distinctStream.forEach(System.out::println);

    //limit -> Used to limit the number of elements in the stream.
    List<Integer> manyNumbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    //Example of limit intermediate operation
    Stream limitedStream = manyNumbers.stream().limit(3);
    limitedStream.forEach(System.out::println);

    Stream.iterate(100, x-> x-1).limit(10).forEach(System.out::println);


    //skip -> Used to skip a specified number of elements in the stream.
    List<Integer> moreNumbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    //Example of skip intermediate operation
    Stream skippedStream = moreNumbers.stream().skip(5);
    skippedStream.forEach(System.out::println);

    //peak -> Used to perform an action on each element as it passes through the stream, mainly for debugging purposes.
    List<String> colors = List.of("Red", "Green", "Blue", "Yellow");
    //Example of peek intermediate operation        
    Stream peekedStream = colors.stream()
                                .peek(color -> System.out.println("Processing color: " + color))
                                .map(String::toUpperCase);

    peekedStream.forEach(System.out::println);


    //toArray -> Used to convert the stream into an array.
    List<String> animals = List.of("Dog", "Cat", "Elephant", " Tiger");
    //Example of toArray intermediate operation
    String[] animalArray = animals.stream().toArray(String[]::new);
    for (String animal : animalArray) {
        System.out.println(animal); 
    }


    //min /max -> Used to find the minimum or maximum element in the stream based on a given comparator.
    List<Integer> values = List.of(5, 3, 8, 1, 4);
    //Example of min intermediate operation 
    Integer minValue = values.stream()
                             .min(Integer::compareTo)
                             .orElse(null);

    System.out.println("Min Value: " + minValue);
    //Example of max intermediate operation
    Integer maxValue = values.stream()
                             .max(Integer::compareTo)
                             .orElse(null); 
    System.out.println("Max Value: " + maxValue);


    //flatMap -> Used to flatten a stream of collections into a single stream of elements.
    List<List<String>> listOfLists = List.of(
        List.of("Acc", "Bcv"),
        List.of("C", "Dcc"),
        List.of("E", "F")
    );      
    //Example of flatMap intermediate operation
    Stream flatMappedStream = listOfLists.stream()
                                        .flatMap(List::stream).map(String::toUpperCase); 
    flatMappedStream.forEach(System.out::println);



    //forEachOrdered -> Similar to forEach, but maintains the encounter order of the stream elements.
    List<String> cities = List.of("New York", "Los Angeles", "Chicago", "Houston", "Phoenix");
    //Example of forEachOrdered intermediate operation  
    cities.parallelStream()
          .forEachOrdered(city -> System.out.println(city)); 
          
          
          





    




      
    }
    
}

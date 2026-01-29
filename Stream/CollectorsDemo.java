import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsDemo {
    
    public static void main(String[] args) {
        
        //Collectors in Java Streams

        //Collectors are used to accumulate elements of a stream into a summary result such as a List, Set, Map, or other data structures.

        List<String> items = List.of("apple", "banana", "cherry", "date", "elderberry", "fig", "grape");

        //Collecting to a List
        List<String> itemList = items.stream()
                                     .filter(item -> item.length() > 4)
                                     .collect(Collectors.toList());
        System.out.println("Items with length > 4: " + itemList);

        //Collecting to a Set
        Set<String> itemSet = items.stream()
                                   .filter(item -> item.contains("e"))
                                   .collect(Collectors.toSet());
        System.out.println("Items containing 'e': " + itemSet);

        //Collecting to a Map
        Map<String, Integer> itemMap = items.stream()
                                            .collect(Collectors.toMap(
                                                item -> item,
                                                item -> item.length()
                                            ));
        System.out.println("Item lengths: " + itemMap);

        //Other useful collectors include:
        //Collectors.joining() - to concatenate strings
        String joinedItems = items.stream()
                                  .collect(Collectors.joining(", "));
        System.out.println("Joined Items: " + joinedItems);

        //Collectors.groupingBy() - to group elements based on a classifier
        Map<Integer, List<String>> groupedByLength = items.stream()
                                                          .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by Length: " + groupedByLength);
        //tree map
        Map<Integer, List<String>> groupedByLengthTree = items.stream()
                                                          .collect(Collectors.groupingBy(String::length, java.util.TreeMap::new, Collectors.toList()));
        System.out.println("Grouped by Length (TreeMap): " + groupedByLengthTree);

        //Collectors.partitioningBy() - to partition elements based on a predicate
        Map<Boolean, List<String>> partitionedByE = items.stream()
                                                         .collect(Collectors.partitioningBy(item -> item.contains("e")));
        System.out.println("Partitioned by presence of 'e': " + partitionedByE);

        //summarizing collectors
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        var stats = numbers.stream()
                         .collect(Collectors.summarizingInt(x -> x));
        System.out.println("Summary Statistics: " + stats);

        //Calculating average
        double average = numbers.stream()
                                .collect(Collectors.averagingInt(x -> x));
        System.out.println("Average: " + average);


        //Collecting to a specific collection type
        List<String> linkedList = items.stream()
                                       .filter(item -> item.startsWith("b"))
                                       .collect(Collectors.toCollection(java.util.LinkedList::new));    
        //arraydeque
        ArrayDeque<String> arrayDeque = items.stream()
                                      .filter(item -> item.startsWith("d"))
                                      .collect(Collectors.toCollection(java.util.ArrayDeque::new));

    //Mapping and Collecting
    Map<Integer, Set<String>> lengthToItemsSet = items.stream()
                                                      .collect(Collectors.mapping(
                                                          item -> item,
                                                          Collectors.groupingBy(
                                                              String::length,
                                                              Collectors.toSet()
                                                          )
                                                      ));

    }
}

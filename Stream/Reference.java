import java.util.List;
import java.util.stream.Collectors;

public class Reference {
    
    public static void main(String[] args) {
        //Method Reference Example
        List<String> items = List.of("apple", "banana", "cherry");
        items.forEach(item -> System.out.println(item));
        items.forEach(System.out::println);

       //Constructor Reference Example
        List<Mobile> mobilePhones = items.stream().map(Mobile::new).collect(Collectors.toList());
        mobilePhones.forEach(mobile -> System.out.println(mobile.name));


         



    }
}

class Mobile {
    String name; 

    public Mobile(String name) {
        this.name = name;
    }
}

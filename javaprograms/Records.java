import java.util.Arrays;
import java.util.List;
import java.util.stream.*;
public class Records{
    public static void main(String[] args){
         record Person(String name,int age){};
         List<Person>records = Arrays.asList(new Person("Alice",30),new Person("Sonny",45),new Person("John",18),new Person("Meera",16));
         List<Person>ans = records.stream().filter(p->p.age()>18).collect(Collectors.toList());
         ans.forEach(System.out::println);
         ans.forEach(p->System.out.println(p));
                  

    }
}
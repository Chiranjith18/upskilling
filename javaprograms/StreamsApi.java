import java.util.Arrays;
import java.util.List;
import java.util.stream.*;
public class StreamsApi{
    public static void main(String[] args){
        List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7);
       List<Integer>ans = numbers.stream().filter(n->n%2==0).collect(Collectors.toList());
       for(int x:ans){
        System.out.print(x+" ");
       }

    }
}
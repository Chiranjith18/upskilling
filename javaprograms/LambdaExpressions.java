import java.util.Arrays;
import java.util.Collections;
import java.util.List;
class LambdaExpressions{
    public static void main(String[] args){
        List<String>l = Arrays.asList("Banana","Apple","Orange","Mango");
        Collections.sort(l,(a,b)->{
            return a.compareTo(b);
        });
        for(String x:l){
            System.out.print(x+" ");
        }


    }
}
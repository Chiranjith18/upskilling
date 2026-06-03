
import java.io.FileReader;
import java.io.IOException;

public class FileReading{
    public static void main(String[] args){
        try(FileReader fr = new FileReader("output.txt")){
         int data;
          while((data=fr.read())!=-1){
            System.out.print((char)data+" ");
           
          }
        }
        catch(IOException e){
            System.out.println(e.getMessage());

        }
        
    }
}
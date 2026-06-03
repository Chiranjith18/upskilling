import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class FileWriting{
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the content to write to the file:");
        while(s.hasNextLine()){
            String content = s.nextLine();
        try{
        FileWriter writer = new FileWriter("output.txt",true);
        writer.write(content+"\n");
        System.out.println("Content written successfully");
        writer.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }

        }
        

    }
}
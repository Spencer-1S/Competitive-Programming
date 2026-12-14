import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {
    public static void main(String[] args) {
        Path path=Path.of("Day2.txt");
        try(BufferedReader br=Files.newBufferedReader(path))
        {
            String line=br.readLine();
            String pat="roygbv";
            int cindex=0;
            int dist=0;
            for(int i=0;i<line.length();i++)
            {
                char c=line.charAt(i);
                int delta=(pat.indexOf(c)-cindex+6)%6;
                cindex=pat.indexOf(c);
                dist+=delta==0?6:delta;
            }
            System.out.println(dist);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }    
}

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.Map.Entry;
public class Day1 {
    public static void main(String[] args) {
        
        Path path=Path.of("Day1.txt");

        try(BufferedReader br=Files.newBufferedReader(path))
        {
            Map<Integer, Integer> map=new HashMap<>();
            String line;
            while((line=br.readLine())!=null)
            {
                Integer val=Integer.parseInt(line);
                map.merge(val, 1, Integer::sum);
            }
            List<Entry<Integer, Integer>> list=new ArrayList<>(map.entrySet());
            list.sort(Entry.<Integer, Integer>comparingByValue().reversed());
            long pro=1;
            for(int i=0;i<3;i++)
                pro*=list.get(i).getKey();
            System.out.println(pro);
            pro=1;
            for(int i=list.size()-1;i>=list.size()-3;i--)
                pro*=list.get(i).getKey();
            System.out.println(pro);
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }

    }
}

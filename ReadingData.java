import java.io.File;
import java.util.Scanner;
import java.io.IOException;

public class ReadingData {
    public static void main(String [] args) {
        try {
            Scanner in = new Scanner(new File("songs 2025-2026 (1).csv"));
            while (in.hasNext()) {
                System.out.println(in.nextLine());
            }
            in.close();
        } catch (IOException e) {
            System.out.println("Error in reading file");
        }
    }

    public Song [] read() {

        Scanner in;
        Song [] songs = new Song[28372];
        try{
            int count = 0;
            in = new Scanner (new File("songs 2025-2026 ANSI.csv"));
            while(in.hasNext()){
                String line = in.nextLine();
                String artist = line.split(";")[0];
                String title = line.split(";")[1];
                int year = Integer.parseInt(line.split(";")[2]);
                String genre = line.split(";")[3];
                int length = Integer.parseInt(line.split(";")[4]);
                double shakeability = Double.parseDouble(line.split(";")[5]);
                double obscene = Double.parseDouble(line.split(";")[6]);
                double danceability = Double.parseDouble(line.split(";")[7]);
                double loudness = Double.parseDouble(line.split(";")[8]);
                String topic = line.split(";")[9];


                songs[count] = new Song(artist, title, genre, year, obscene, length, topic, shakeability, danceability, loudness);

                count++;
            }
            System.out.println(songs[298].getTitle());
            in.close();
        }
        catch(IOException e){
            System.out.println("Error in file reading");
        }
        return songs;
}
public String getLongestTitle(Song [] array)
    {
        String longest = "";
        for (int i = 0; i < 28371; i ++)
        {
            String title = array[i].getTitle();
            if(title.length() > longest.length())
            {
                longest = title;
            }
        }

        return longest;
    }
}
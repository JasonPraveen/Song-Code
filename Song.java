public class Song {
    private String artist, title, genre, topic;
    private int year, length;
    private double obscene, shakeability, danceability, loudness;

    public Song(String artist, String title, String genre, int year, double obscene, int length, String topic, double shakeability, double danceability, double loudness)
    {
        this.artist = artist;
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.obscene = obscene;
        this.topic = topic;
        this.loudness = loudness;
        this.length = length;
        this.shakeability = shakeability;
        this.danceability = danceability;
       
    }


    public String getArtist()
    {
        return artist;
    }

    public String getTitle()
    {
        return title;
    }

    public int getYear()
    {
        return year;
    }

    public String getGenre()
    {
        return genre;
    }
    
    public double getLoudness()
    {
        return loudness;
    }
    
    public double getDanceability()
    {
        return danceability;
    }

    public double getObscene()
    {
        return obscene;
    }

    public double getShakeability()
    {
        return shakeability;
    }

    public int getLength()
    {
        return length;
    }
}

public class Driver {

    public static void main(String [] args)
    {
        ReadingData r = new ReadingData();
        Song [] mySongs = r.read();
        System.out.println(r.getLongestTitle(mySongs));
    }
}
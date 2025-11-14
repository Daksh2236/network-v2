
/**
 * Write a description of class Eventpost here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Eventpost extends Post
{   
    // instance variables - replace the example below with your own
    private int x;
    private String message;

    /**
     * Constructor for objects of class Eventpost
     */
    public Eventpost(String author, String event, String text)
    {
        super(author);
        message = text;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
        public void printShortSummary()
    {
        System.out.println("Event post from " + getUserName());
    }
}

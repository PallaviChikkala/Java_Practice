// Online Learning System (Using Abstract Class)
abstract class Course
{
    abstract void calculateDuration();

    void showCourse()
    {
        System.out.println("-------------Course Information-------------");
    }
}
class VideoCourse extends Course 
{
    int numberOfVideos, DurationPerVideo;
    VideoCourse(int numberOfVideos, int DurationPerVideo)
    {
        this.numberOfVideos = numberOfVideos;
        this.DurationPerVideo = DurationPerVideo;
    }

    @Override
    void calculateDuration()
    {
        System.out.println("Total duration of video course : " +(numberOfVideos * DurationPerVideo)+"hours.");
    }
}
class TextCourse extends Course
{
    int numberOfModules, DurationPerModule;
    TextCourse(int numberOfModules, int DurationPerModule)
    {
        this.numberOfModules = numberOfModules;
        this.DurationPerModule = DurationPerModule;
    }
    @Override
    void calculateDuration()
    {
        System.out.println("Total duration of text course : "+(numberOfModules * DurationPerModule)+" hours." );
    }
}
public class Abstract6
{
    public static void main(String[] args) 
    {
        VideoCourse vc = new VideoCourse(3, 5);
        TextCourse tc = new TextCourse(3, 4);
        vc.showCourse();
        vc.calculateDuration();
        
        tc.showCourse();
        tc.calculateDuration();
    }
}
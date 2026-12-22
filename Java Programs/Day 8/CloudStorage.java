abstract class CloudFile {
    final String fileName;
    double size;
    static final double MAX_SIZE = 100;
    CloudFile(String name, double size) {
        fileName = name;
        this.size = size;
    }
    void validate() {
        if (size <= MAX_SIZE)
            System.out.println("File Valid");
        else
            System.out.println("File Size Exceeded");
    }
    abstract void calculateCost();
}
class ImageFile extends CloudFile {
    ImageFile(String name, double size) {
        super(name, size);
    }
    void calculateCost() {
        System.out.println("Image Storage Cost: " + (size * 2));
    }
}
class VideoFile extends CloudFile {
    VideoFile(String name, double size) {
        super(name, size);
    }
    void calculateCost() {
        System.out.println("Video Storage Cost: " + (size * 5));
    }
}
class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) {
        super(name, size);
    }
    void calculateCost() {
        System.out.println("Document Storage Cost: " + (size * 1));
    }
}
public class CloudStorage {
    public static void main(String[] args) {
        CloudFile f1 = new ImageFile("photo.jpg", 10);
        f1.validate();
        f1.calculateCost();
        CloudFile f2 = new VideoFile("movie.mp4", 20);
        f2.validate();
        f2.calculateCost();
        CloudFile f3 = new DocumentFile("notes.pdf", 5);
        f3.validate();
        f3.calculateCost();
    }
}

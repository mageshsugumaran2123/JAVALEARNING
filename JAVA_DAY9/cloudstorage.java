abstract class CloudFile {

    static final double MAX_SIZE = 1000;

    double size;

    CloudFile(double size) {
        this.size = size;
    }

    double getSize() {
        return size;
    }

    final boolean validate() {
        return size > 0 && size <= MAX_SIZE;
    }

    abstract double calculateCost();

    void display() {
        if (validate()) {
            System.out.println("Size: " + getSize() + " MB");
            System.out.println("Cost: " + calculateCost());
        } else {
            System.out.println("Invalid file size");
        }
    }
}

class ImageFile extends CloudFile {

    ImageFile(double size) {
        super(size);
    }

    @Override
    double calculateCost() {
        return size * 0.5;
    }
}

class VideoFile extends CloudFile {

    VideoFile(double size) {
        super(size);
    }

    @Override
    double calculateCost() {
        return size * 2;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double size) {
        super(size);
    }

    @Override
    double calculateCost() {
        return size * 0.2;
    }
}

public class cloudstorage {
    public static void main(String[] args) {

        CloudFile f1 = new ImageFile(100);
        CloudFile f2 = new VideoFile(500);
        CloudFile f3 = new DocumentFile(50);

        f1.display();
        f2.display();
        f3.display();
    }
}
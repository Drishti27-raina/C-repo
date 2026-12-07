import java.io.*;

class FileProcessor {

    void process() throws IOException {

        System.out.println("Processing file");
    }

    // Overloaded method
    void process(String filename) throws IOException {

        System.out.println("Processing: " + filename);

        FileReader file = new FileReader(filename);

        file.close();
    }

    // Overloaded method
    void process(String filename, String mode)
            throws IOException {

        System.out.println(
            "File: " + filename + " | Mode: " + mode
        );

        FileReader file = new FileReader(filename);

        file.close();
    }
}

class TextProcessor extends FileProcessor {

    @Override
    void process() throws FileNotFoundException {

        System.out.println("Processing text file");
    }
}

class ImageProcessor extends FileProcessor {

    @Override
    void process() throws FileNotFoundException{

        

            System.out.println("Processing image file");

       
    }
}

public class S3p9 {

    public static void main(String[] args) {

        FileProcessor p1 = new TextProcessor();

        FileProcessor p2 = new ImageProcessor();

        try {

            p1.process();

            p2.process();

            p1.process("data.txt");

            p1.process("image.jpg", "Read");

        } catch (IOException e) {

            System.out.println(
                "File error: " + e.getMessage()
            );
        }
    }
}

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileScan {
    public static void main(String[] args) {
        File file;
        if (args.length > 0) {
            file = new File(args[0]);
        } else {
            JFileChooser chooser = new JFileChooser(new File("."));
            int choice = chooser.showOpenDialog(null);
            if (choice != JFileChooser.APPROVE_OPTION) {
                return;
            }
            file = chooser.getSelectedFile();
        }

        int lines = 0;
        int words = 0;
        int characters = 0;

        try {
            Scanner input = new Scanner(file);
            while (input.hasNextLine()) {
                String line = input.nextLine();
                System.out.println(line);
                lines = lines + 1;
                characters = characters + line.length();

                Scanner wordInput = new Scanner(line);
                while (wordInput.hasNext()) {
                    wordInput.next();
                    words = words + 1;
                }
                wordInput.close();
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not open " + file.getName());
            return;
        }

        System.out.println();
        System.out.println("File: " + file.getName());
        System.out.println("Lines: " + lines);
        System.out.println("Words: " + words);
        System.out.println("Characters: " + characters);
    }
}

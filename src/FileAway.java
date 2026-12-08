import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileAway {
    public static void main(String[] args) throws FileNotFoundException
    {
        // Prompt for the input file using dialogue box
        Scanner console = new Scanner(System.in);
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();
            Scanner in = new Scanner(selectedFile);

             //Declarations
            String Filename = selectedFile.getName();
            int lines = 0;
            int words = 0;
            int chars = 0;

            //Reads each line and counts the lines, words, and characters on the line
            while (in.hasNextLine())
            {
                String currentLine = in.nextLine();
                lines++;
                chars += currentLine.length();
                String[] wordsArray = currentLine.split(" ");
                words += wordsArray.length;
            }

            //Closes the file and prints the results to the console
            in.close();
            System.out.println("Your file is named " + Filename + ".");
            System.out.println("It contains " + lines + " lines, " + words + " words, and " + chars + " characters.");
        }
    }
}
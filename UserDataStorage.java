import java.io.*;
import java.util.Scanner;

public class UserDataStorage {

    static final String FILE_NAME = "userdata.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Create file if it does not exist
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                file.createNewFile();
            }

            System.out.println("----- User Data Storage System -----");
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();

            // Write data (append mode)
            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("Name: " + name);
            bw.newLine();
            bw.write("Email: " + email);
            bw.newLine();
            bw.write("Phone: " + phone);
            bw.newLine();
            bw.write("----------------------------");
            bw.newLine();

            bw.close();
            fw.close();

            System.out.println("\nData saved successfully!\n");

            // Read file contents
            System.out.println("----- Stored User Records -----");
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        sc.close();
    }
}

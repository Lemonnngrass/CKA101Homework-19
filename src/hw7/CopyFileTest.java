package hw7;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileTest {

    public static void copyFile(String source, String target) {

        try {

            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(target);

            int data;

            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            fis.close();
            fos.close();

            System.out.println("複製完成!");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {

        copyFile("Data.txt", "DataCopy.txt");

    }

}
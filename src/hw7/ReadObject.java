package hw7;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ReadObject {

    public static void main(String[] args) {

        try {

            ObjectInputStream ois =
                    new ObjectInputStream(
                            new FileInputStream("C:\\data\\Object.ser"));

            for (int i = 0; i < 4; i++) {

                Speakable sp = (Speakable) ois.readObject();

                sp.speak();

            }

            ois.close();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

    }

}
package hw7;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class WriteObject {

    public static void main(String[] args) {

        // 建立 C:\data 資料夾
        File dir = new File("C:\\data");

        if (!dir.exists()) {
            dir.mkdir();
            System.out.println("建立 C:\\data 資料夾成功");
        }

        try {

            ObjectOutputStream oos =
                    new ObjectOutputStream(
                            new FileOutputStream("C:\\data\\Object.ser"));

            oos.writeObject(new Dog("Dog1"));
            oos.writeObject(new Dog("Dog2"));
            oos.writeObject(new Cat("Cat1"));
            oos.writeObject(new Cat("Cat2"));

            oos.close();

            System.out.println("Object.ser 寫入完成！");

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
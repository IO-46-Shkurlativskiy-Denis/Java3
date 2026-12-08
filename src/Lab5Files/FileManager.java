package Lab5Files;

import Model.Shape;
import java.io.*;

public class FileManager {
    public static void saveShapes(Shape[] shapes, String fileName) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName));
            oos.writeObject(shapes);
            System.out.println("Об'єкти збережено у файл "+fileName);
        }catch (IOException e){
            System.out.println("Помилка збереження "+e.getMessage());
        }
    }

    public static Shape[] loadShapes(String fileName) {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName));
            Shape[] shapes = (Shape[]) ois.readObject();
            System.out.println("Об'єкти завантажено з файлу "+fileName);
            return shapes;

        }catch (IOException | ClassNotFoundException e){
            System.out.println("Помилка завантаження "+e.getMessage());
            return null;
        }
    }
}

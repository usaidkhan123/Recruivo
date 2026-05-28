package com.mycompany.recruivo1.utils;

import java.io.*;

/**
 * Utility class for handling file operations.
 */
public class FileHandler {

    /**
     * Saves data to a file using Java Serialization.
     */
    public static void saveData(String filename, Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads data from a file using Java Serialization.
     */
    public static Object loadData(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            return null;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return ois.readObject();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Saves an offer letter as a text file.
     */
    public static void saveOfferLetter(String name, String content) {
        String fileName = "output/offers/" + name.replace(" ", "_") + "_OfferLetter.txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.print(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

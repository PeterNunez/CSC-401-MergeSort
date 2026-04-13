package sorting;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MergeSortMain {
    public static void main(String[] args) {
        //int[] array = {8, 2, 5, 3, 4, 7, 5, 1, 15, 15};
        String d1000fileName = "duplicates_1000-3.txt";
        String d10000fileName = "duplicates_10000-2.txt";
        String n1000fileName = "nearly_1000-2.txt";
        String n10000fileName = "nearly_10000-2.txt";
        String ran1000fileName = "random_1000-2.txt";
        String ran10000fileName = "random_10000-2.txt";
        String rev1000fileName = "reverse_1000-2.txt";
        String rev10000fileName = "reverse_10000-2.txt";

        int[] duplicates1000Array = createArray(d1000fileName);
        int[] duplicates10000Array = createArray(d10000fileName);
        int[] nearly1000Array = createArray(n1000fileName);
        int[] nearly10000Array = createArray(n10000fileName);
        int[] random1000Array = createArray(ran1000fileName);
        int[] random10000Array = createArray(ran10000fileName);
        int[] reverse1000Array = createArray(rev1000fileName);
        int[] reverse10000Array = createArray(rev10000fileName);

        mergeSort(duplicates1000Array);
        mergeSort(duplicates10000Array);
        mergeSort(nearly1000Array);
        mergeSort(nearly10000Array);
        mergeSort(random1000Array);
        mergeSort(random10000Array);
        mergeSort(reverse1000Array);
        mergeSort(reverse10000Array);

        createOutputFile(duplicates1000Array, d1000fileName);
        createOutputFile(duplicates10000Array, d10000fileName);
        createOutputFile(nearly1000Array, n1000fileName);
        createOutputFile(nearly10000Array, n10000fileName);
        createOutputFile(random1000Array, ran1000fileName);
        createOutputFile(random10000Array, ran10000fileName);
        createOutputFile(reverse1000Array, rev1000fileName);
        createOutputFile(reverse10000Array, rev10000fileName);
    }

    public static int[] createArray(String filename) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            int numberOfLines = 0;
            while (reader.readLine() != null) { 
                numberOfLines++;
            }
            reader.close();
            int[] array = new int[numberOfLines];
            reader = new BufferedReader(new FileReader(filename));
            for (int i = 0; i < numberOfLines; i++) {
                array[i] = Integer.parseInt(reader.readLine());
            }
            reader.close();
            return array;
        }
        catch (IOException e) {
            System.out.println(e);
            return null;
        }
    }

    public static void createOutputFile(int[] array, String fileName) {
        String nameNoType = fileName.replace(".txt", "");
        String newFileName = nameNoType + "-sorted.txt";
        try {
            File file = new File(newFileName);
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            }
            else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(newFileName))) {
            for (int n : array) {
                writer.write(Integer.toString(n));
                writer.newLine();
            }
        }
        catch (IOException e) {

        }
    }

    public static void mergeSort(int[] array) {
        int n = array.length;

        if (n <= 1) {
            return;
        }

        int mid = n / 2;
        int[] leftArray = new int[mid];
        int[] rightArray = new int[n - mid];

        int i = 0;
        int j = 0;

        for (; i < n; i++) {
            if (i < mid) {
                leftArray[i] = array[i];
            }
            else {
                rightArray[j] = array[i];
                j++;
            }
        }
        mergeSort(leftArray);
        mergeSort(rightArray);
        merge(leftArray, rightArray, array);
    }
    public static void merge(int[] leftArray, int[] rightArray, int[] array) {
        int leftSize = leftArray.length;
        int rightSize = rightArray.length;
        int i = 0, l = 0, r = 0; 
        while (l < leftSize && r < rightSize) {
            if (leftArray[l] <= rightArray[r]) {
                array[i] = leftArray[l];
                i++;
                l++;
            }
            else {
                array[i] = rightArray[r];
                i++;
                r++;
            }
        }
        while (l < leftSize) {
            array[i] = leftArray[l];
            i++;
            l++;
        }
        while (r < rightSize) {
            array[i] = rightArray[r];
            i++;
            r++;
        }
    }
}

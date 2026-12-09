package ch.zhaw.its.lab.secretkey;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class EntropyCalculator {
    public static void main(String[] args) {
        if (args.length < 1) {
            throw new IllegalArgumentException("No filepaths provided");
        }

        for (String filepath : args) {
            File file = new File(filepath);
            double entropy = calculateEntropy(file);    
            System.out.println(filepath + " : " + entropy);            
        }
    }

    public static double calculateEntropy(File file){
        double entropy = -1;

        try (FileInputStream fin = new FileInputStream(file)) {
            byte fileContent[] = new byte[(int) file.length()];

            // Read data into the byte array
            fin.read(fileContent);

            // create array to keep track of frequency of bytes
            int[] frequency_array = new int[256];
            int fileContentLength = fileContent.length - 1;

            // count frequency of occuring bytes
            for (int i = 0; i < fileContentLength; i++) {
                byte byteValue = fileContent[i];
                frequency_array[Byte.toUnsignedInt(byteValue)]++;
            }

            entropy = 0;
            // calculate entropy
            for (int i = 0; i < frequency_array.length; i++) {
                if (frequency_array[i] != 0) {
                    // calculate the probability of a particular byte occuring
                    double probabilityOfByte = (double) frequency_array[i] / (double) fileContentLength;

                    // calculate the next value to sum to previous entropy calculation
                    double value = probabilityOfByte * (Math.log(probabilityOfByte) / Math.log(2));
                    entropy = entropy + value;
                }
            }

            entropy *= -1;
        } catch (FileNotFoundException e) {
            System.out.println("File not found" + e);
        } catch (IOException ioe) {
            System.out.println("Exception while reading file " + ioe);
        }

        return entropy;
    }
}
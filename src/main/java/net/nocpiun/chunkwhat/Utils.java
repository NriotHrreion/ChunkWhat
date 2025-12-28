package net.nocpiun.chunkwhat;

import java.util.Random;

public class Utils {
    public static int generateRandomInt(int min, int max) {
        if(min > max) {
            throw new IllegalArgumentException("Min number cannot be larger than the max number.");
        }

        Random rand = new Random();
        return rand.nextInt(max - min + 1) + min;
    }

    public static <T> T getRandomItemFromArray(T[] array) {
        if(array.length == 0) {
            throw new IllegalArgumentException("Array to get random item should not be empty.");
        }

        final int index = generateRandomInt(0, array.length - 1);
        return array[index];
    }
}

package io.github.ratewio.volatileatomichomework;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    private static AtomicInteger niceName3 = new AtomicInteger(0);
    private static AtomicInteger niceName4 = new AtomicInteger(0);
    private static AtomicInteger niceName5 = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        String[] texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }

        Thread thread1 = new Thread(() -> {
            for (String text : texts) {
                if (isPalindrome(text)) {
                    switch (text.length()) {
                        case 3 -> niceName3.getAndIncrement();
                        case 4 -> niceName4.getAndIncrement();
                        case 5 -> niceName5.getAndIncrement();
                    }
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (String text : texts) {
                if (isOneLetter(text)) {
                    switch (text.length()) {
                        case 3 -> niceName3.getAndIncrement();
                        case 4 -> niceName4.getAndIncrement();
                        case 5 -> niceName5.getAndIncrement();
                    }
                }
            }
        });

        Thread thread3 = new Thread(() -> {
            for (String text : texts) {
                if (isIncreasingLetters(text)) {
                    switch (text.length()) {
                        case 3 -> niceName3.getAndIncrement();
                        case 4 -> niceName4.getAndIncrement();
                        case 5 -> niceName5.getAndIncrement();
                    }
                }
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();

        thread1.join();
        thread2.join();
        thread3.join();

        System.out.println("Красивых слов с длиной 3: " + niceName3.get());
        System.out.println("Красивых слов с длиной 4: " + niceName4.get());
        System.out.println("Красивых слов с длиной 5: " + niceName5.get());
    }

    public static boolean isPalindrome(String text) {
        int length = text.length();
        if (length <= 1) {
            return true;
        }
        int end = length - 1;
        int count = length / 2;
        for (int i = 0; i != count; ++i) {
            if (text.charAt(i) != text.charAt(end - i)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOneLetter(String text) {
        int length = text.length();
        if (length <= 1) {
            return true;
        }
        char firstLetter = text.charAt(0);
        for (int i = 1; i != length; ++i) {
            if (text.charAt(i) != firstLetter) {
                return false;
            }
        }
        return true;
    }

    public static boolean isIncreasingLetters(String text) {
        int length = text.length();
        if (length <= 1) {
            return true;
        }
        char prev = text.charAt(0);
        for (int i = 1; i != length; ++i) {
            char curr = text.charAt(i);
            if (curr < prev) {
                return false;
            }
            prev = curr;
        }
        return true;
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}

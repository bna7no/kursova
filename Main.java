package rsa;

import java.math.BigInteger;
import java.util.List;
import java.util.Scanner;

public class Main {

    static RSAKeyPair keys;
    static List<BigInteger> encryptedText;
    static String originalText = "";

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            showMenu();

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createKeys();
                    break;
                case "2":
                    encryptText();
                    break;
                case "3":
                    decryptText();
                    break;
                case "4":
                    showKeys();
                    break;
                case "5":
                    RSATester.runTests();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }

        System.out.println("Кінець програми.");
    }

    static void showMenu() {

        System.out.println("\n===== RSA МЕНЮ =====");
        System.out.println("1. Згенерувати ключі");
        System.out.println("2. Зашифрувати текст");
        System.out.println("3. Розшифрувати текст");
        System.out.println("4. Показати ключі");
        System.out.println("5. Запустити тест");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }

    static void createKeys() {

        System.out.println("\n1 - 512 біт");
        System.out.println("2 - 1024 біт");
        System.out.println("3 - 2048 біт");
        System.out.print("Виберіть розмір ключа: ");

        String ch = scanner.nextLine();

        int bits = 512;

        if (ch.equals("2")) {
            bits = 1024;
        }

        if (ch.equals("3")) {
            bits = 2048;
        }

        long start = System.currentTimeMillis();

        keys = RSAService.generateKeys(bits);

        long end = System.currentTimeMillis();

        System.out.println("Ключі створено.");
        System.out.println("Розмір: " + bits + " біт");
        System.out.println("Час: " + (end - start) + " мс");
    }

    static void encryptText() {

        if (keys == null) {
            System.out.println("Спочатку створіть ключі.");
            return;
        }

        System.out.print("Введіть текст: ");

        originalText = scanner.nextLine();

        encryptedText = RSAService.encrypt(originalText, keys.getE(), keys.getN());

        System.out.println("\nЗашифрований текст:");
        System.out.println(RSAService.cipherToString(encryptedText));
    }

    static void decryptText() {

        if (keys == null) {
            System.out.println("Ключі ще не створені.");
            return;
        }

        if (encryptedText == null) {
            System.out.println("Спочатку зашифруйте текст.");
            return;
        }

        String result = RSAService.decrypt(encryptedText, keys.getD(), keys.getN());

        System.out.println("\nРозшифрований текст:");
        System.out.println(result);

        System.out.println("Перевірка: " + result.equals(originalText));
    }

    static void showKeys() {

        if (keys == null) {
            System.out.println("Ключі ще не створені.");
            return;
        }

        System.out.println("\nВідкритий ключ:");
        System.out.println("e = " + keys.getE());
        System.out.println("n = " + keys.getN());

        System.out.println("\nЗакритий ключ:");
        System.out.println("d = " + keys.getD());
        System.out.println("n = " + keys.getN());
    }
}
package com.Medium;

import java.util.*;

class BrainTrainer {

    private int score = 0;
    private Scanner sc = new Scanner(System.in);
    private Random random = new Random();

    public void startGame() {

        System.out.println("🧠 Brain Trainer Game");

        memoryGame();
        mathGame();
        typingGame();

        System.out.println("\n🎉 Final Score: " + score);
    }

    // 1️⃣ Memory Game
    private void memoryGame() {

        System.out.println("\n🧠 Memory Game");
        int number = random.nextInt(9000) + 1000;

        System.out.println("Remember this number: " + number);

        try { Thread.sleep(3000); } catch (Exception e) {}

        System.out.println("\nNow enter the number:");
        int user = sc.nextInt();

        if (user == number) {
            System.out.println("✅ Correct!");
            score += 10;
        } else {
            System.out.println("❌ Wrong! It was " + number);
        }
    }

    // 2️⃣ Math Game
    private void mathGame() {

        System.out.println("\n➕ Math Game");

        int a = random.nextInt(10);
        int b = random.nextInt(10);

        System.out.println(a + " + " + b + " = ?");
        int ans = sc.nextInt();

        if (ans == a + b) {
            System.out.println("✅ Correct!");
            score += 10;
        } else {
            System.out.println("❌ Wrong!");
        }
    }

    // 3️⃣ Typing Game
    private void typingGame() {

        sc.nextLine(); // clear buffer

        System.out.println("\n⌨️ Typing Game");
        String word = "java";

        System.out.println("Type this word: " + word);

        long start = System.currentTimeMillis();
        String input = sc.nextLine();
        long end = System.currentTimeMillis();

        double time = (end - start) / 1000.0;

        if (input.equals(word)) {
            System.out.println("⚡ Time: " + time + " sec");
            score += 10;
        } else {
            System.out.println("❌ Wrong word!");
        }
    }
}

public class BrainGame {
    public static void main(String[] args) {

        BrainTrainer game = new BrainTrainer();
        game.startGame();
    }
}
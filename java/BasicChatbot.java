import java.util.Scanner;
import java.util.HashMap;

public class BasicChatbot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Chatbot: Hello! I am your bro. What's your name?");
        System.out.print("You: ");
        String name = scanner.nextLine();
        
        System.out.println("Chatbot: Nice to meet you, " + name + "! How can I help you today?");
        
        boolean isRunning = true;
        
        while (isRunning) {
            System.out.print("You: ");
            String input = scanner.nextLine().toLowerCase();
            
            if (input.contains("hello") || input.contains("hi")) {
                System.out.println("Chatbot: Greetings! Hope you're having a great day.");
            } 
            else if (input.contains("time")) {
                System.out.println("Chatbot: It's always a good time to code in Java!");
            }
            else if (input.contains("who are you")) {
                System.out.println("Chatbot: I'm a simple Java program designed to chat with you.");
            }
            else if (input.contains("bye") || input.contains("exit")) {
                System.out.println("Chatbot: Goodbye, " + name + "! Have a productive day.");
                isRunning = false;
            } 
            else {
                System.out.println("Chatbot: I'm not sure I understand that. Could you rephrase?");
            }
        }
        
        scanner.close();
    }
}
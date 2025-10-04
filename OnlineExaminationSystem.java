 import java.util.*;
 class Node {
    String name;
    int score;
    Node left, right;
    Node(String name, int score) {
        this.name = name;
        this.score = score;
        }
    }
 public class OnlineExaminationSystem {
    static HashMap<String, String> questions = new HashMap<>();
    static Node root = null;
    public static void main(String[] args) {
        questions.put("2 + 2 = ?", "4");
        questions.put("Capital of India?", "Delhi");
        questions.put("Java is ___ language?", "Object-Oriented");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        int score = 0;
        for (String q : questions.keySet()) {
            System.out.println(q);
            String ans = sc.nextLine();
            if (ans.equalsIgnoreCase(questions.get(q))) score++;
        }
        System.out.println(name + " scored " + score);
        root = insert(root, name, score);
        System.out.println("\nLeaderboard (High to Low): ");
        printLeaderboard(root);
    }
    static Node insert(Node root, String name, int score) {
        if (root == null) return new Node(name, score);
        if (score > root.score) root.left = insert(root.left, name, score);
        else root.right = insert(root.right, name, score);
        return root;
    }
    static void printLeaderboard(Node root) {
        if (root != null) {
            printLeaderboard(root.left);
            System.out.println(root.name + " - " + root.score);
            printLeaderboard(root.right);
        }
   
    }
}


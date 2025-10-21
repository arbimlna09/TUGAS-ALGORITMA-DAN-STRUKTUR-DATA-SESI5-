import java.util.Scanner;
import java.util.Stack;

public class Pembalikata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        // ⿡ Input kata dari user
        System.out.print("Masukkan kata: ");
        String kata = input.nextLine();

        // ⿢ Gunakan perulangan untuk push setiap karakter ke stack
        for (int i = 0; i < kata.length(); i++) {
            stack.push(kata.charAt(i));
        }

        // ⿣ Gunakan perulangan untuk pop setiap karakter dan membentuk kata terbalik
        String hasil = "";
        while (!stack.isEmpty()) {
            hasil += stack.pop();
        }

        // ⿤ Tampilkan hasil
        System.out.println("Kata terbalik: " + hasil);
    }
}
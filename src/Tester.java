public class Tester {
    public static void main(String[] args) {
        CharStack<Character> charStack = new CharStack<>(2);
        charStack.push('H');
        charStack.push('M');
        charStack.push('N');

        charStack.display();

        System.out.println("===================");
        Character removed = charStack.pop();
        System.out.println("Removed Element: " + removed);
        System.out.println("Top Element Now: " + charStack.peek());
        System.out.println("Current Size: " + charStack.size());
        System.out.println("Is Stack Empty: " + charStack.isEmpty());
    }
}

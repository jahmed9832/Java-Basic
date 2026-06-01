public class MathDemo {
    public static void main(String[] args) {
        System.out.println(Math.max(10, 20)); // বড় সংখ্যাটি বের করা (Output: 20)
        System.out.println(Math.min(10, 20)); // ছোট সংখ্যাটি বের করা (Output: 10)
        System.out.println(Math.sqrt(16)); // বর্গমূল (Square root) (Output: 4.0)
        System.out.println(Math.abs(-5)); // পরম মান (Absolute value) (Output: 5)
        System.out.println(Math.random()); // 0.0 - 1.0 random number
        // ০ থেকে ৯ এর মধ্যে পেতে:
        int randomZeroToNine = (int) (Math.random() * 10); // 0 - 9 random number

        int randomOneToTen = (int) (Math.random() * 10) + 1; // 1-10 random number

        System.out.println(randomOneToTen); // 1 - 10 random number
        int randomNumber = (int) (Math.random() * 51) + 50;
        System.out.println("Random Number: " + randomNumber);// 50 - 100 random number
    }
}
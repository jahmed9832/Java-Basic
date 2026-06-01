public class string {
    public static void main(String[] args) {
        String text = "  Java Programming  ";

        System.out.println(text.length()); // দৈর্ঘ্য বের করা (Output: 20)
        System.out.println(text.trim()); // দুই পাশের খালি জায়গা বাদ দেওয়া (Python-এর strip())
        System.out.println(text.toLowerCase()); // সব ছোট হাতের করা
        System.out.println(text.toUpperCase()); // সব বড় হাতের করা
        System.out.println(text.contains("Java")); // কোনো শব্দ আছে কি না চেক করা (True/False)
        System.out.println(text.substring(2, 6)); // নির্দিষ্ট অংশ কেটে নেওয়া (Slicing)
    }
}

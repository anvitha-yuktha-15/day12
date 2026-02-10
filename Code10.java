public class Code10 {
    public static void main(String[] args) {
        String s = "banana";
        boolean[] seen = new boolean[256];
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (!seen[c]) {
                seen[c] = true;
                result.append(c);
            }
        }

        System.out.println(result);
    }
}

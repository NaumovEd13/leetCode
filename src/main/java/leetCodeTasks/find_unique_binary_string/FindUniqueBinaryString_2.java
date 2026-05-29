package leetCodeTasks.find_unique_binary_string;

public class FindUniqueBinaryString_2 {
    public static void main(String[] args) {
        System.out.println(findUniqueBinaryString(new String[]{"111","011","001"}));
    }

    private static String findUniqueBinaryString(String[] args) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < args.length; i++) {
            char ch = args[i].charAt(i);
            char newChar = ch == '0' ? '1' : '0';
            sb.append(newChar);
        }

        return sb.toString();
    }
}

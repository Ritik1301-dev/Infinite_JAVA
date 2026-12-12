package Solution.Clq_Questions.Clg;
public class LongestCommonPrefix {
    public static void main(String[] args) {

        String[] str = {"apple", "ape", "april"};

        String prefix = str[0];

        for (int i = 1; i < str.length; i++) {

            while (!str[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }

        System.out.println("Longest Common Prefix: " + prefix);
    }
}


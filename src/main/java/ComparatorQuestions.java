import java.util.Arrays;
import java.util.List;

public class ComparatorQuestions {

    public static List<String> sortStrings(List<String> input)
    {
        input.sort((s1, s2) -> {
            if(s1.length() != s2.length())
                return s2.length() - s1.length();
            else
                return s1.compareTo(s2);
        });

        return input;
    }

    public static List<Pair> sortPairs(List<Pair> input)
    {
        input.sort((p1, p2) -> {
            if(p1.b != p2.b)
                return p2.b - p1.b;
            else
                return p1.a - p2.a;
        });

        return input;
    }

    public static class Pair {
        int a;
        int b;

        public Pair(int a, int b) {
            this.a = a;
            this.b = b;
        }

        @Override
        public String toString() {
            return "{a=" + a +
                    ", b=" + b +
                    '}';
        }
    }

    public static String largestNumber(int[] nums) {
        StringBuilder res = new StringBuilder();
        String[] numsString = new String[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            numsString[i] = String.valueOf(nums[i]);
        }
        Arrays.sort(numsString, (a, b) -> (b+a).compareTo(a+b));

        if(numsString[0].equals("0"))
            return "0";

        for(String s:numsString)
            res.append(s);

        return res.toString();
    }
}


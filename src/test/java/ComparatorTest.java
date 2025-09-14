import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ComparatorTest {
    @Test
    public void testComparator()
    {
        List<String> inputQ1 = Arrays.asList("abc", "o", "tdc", "zx", "d", "za");
        System.out.println(ComparatorQuestions.sortStrings(inputQ1));

        List<ComparatorQuestions.Pair> inputQ2 = new ArrayList<>();
        inputQ2.add(new ComparatorQuestions.Pair(11,11));
        inputQ2.add(new ComparatorQuestions.Pair(3,13));
        inputQ2.add(new ComparatorQuestions.Pair(5,13));
        inputQ2.add(new ComparatorQuestions.Pair(5,18));
        inputQ2.add(new ComparatorQuestions.Pair(25, 7));
        ComparatorQuestions.sortPairs(inputQ2).forEach(p -> System.out.println(p.toString()));

        int[] inputQ3 = {3,30,34,5,9};
        System.out.println(ComparatorQuestions.largestNumber(inputQ3));
    }
}

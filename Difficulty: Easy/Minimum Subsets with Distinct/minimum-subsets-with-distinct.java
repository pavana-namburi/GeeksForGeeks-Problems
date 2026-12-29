import java.util.*;
import java.util.stream.Collectors;
class Solution {
    public int minSubsets(int[] arr) {
        // code here
        return Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                .values()
                .stream()
                .mapToLong(x->(long)x)
                .mapToInt(x->(int)x)
                .max()
                .orElse(1);
    }
}
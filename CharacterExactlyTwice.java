import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CharacterExactlyTwice {
    static int helper(int []arr){
        List<Integer> ans = new ArrayList<>();
        Arrays.sort(arr);
        for(int x:arr){


        }
        return ans.get(0);
    }
    static void main() {
int [] arr = {1,2,3,4,5,5,5,6,6,2,5};
int ans =helper(arr);
        System.out.println(ans);
    }
}

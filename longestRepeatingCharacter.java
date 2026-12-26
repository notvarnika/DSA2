public class longestRepeatingCharacter {

    public static int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {

        int n = queryIndices.length;
        int [] res = new int[n];
        char [] str = s.toCharArray();
        for (int i =0;i<n;i++){

            str[queryIndices[i]]= queryCharacters.charAt(i);
            int maxLen = 1;
            int cur = 1;
            for (int j =1;j<str.length; j++){
                if(str[j] == str[j-1]){
                    cur++;
                }else{
                    cur=1;
                }
                maxLen = Math.max(maxLen, cur);

            }
            res[i] = maxLen;

        }
        return res;
    }



    public static void main(String[] args){
        String s = "babacc";
        String queryCharacters ="bcb";
        int[] queryIndices ={1,3,3};
        int [] ans =longestRepeating(s,queryCharacters, queryIndices);

        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}

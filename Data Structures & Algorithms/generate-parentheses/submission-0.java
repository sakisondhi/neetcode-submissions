class Solution {
    Set<String> res;
    public void combinations(int num, int front, String s, int n){
        if(num==0 && front==0){
            res.add(s);
            return;
        }
        if(num>0){
            combinations(num-1, front+1, s+"(", n);
        }
        if(front>0){
            combinations(num, front-1, s+")", n);
        }
    }
    public List<String> generateParenthesis(int n) {
        res=new HashSet<>();
        combinations(n, 0, "", n);

        List<String> finalResult = new ArrayList<>();

        for(String s: res){
            finalResult.add(s);
        }
        return finalResult;
    }
}

class Solution {
    public void solve(int num, int n, List<Integer> result){
        if(num>n) return;

        result.add(num);
        for(int append = 0;append < 10; append++){
            int newNum = num*10+append;
            if(newNum>n) return;

            solve(newNum,n,result);
        }
    }
    public List<Integer> lexicalOrder(int n) {
        List<Integer> result = new ArrayList<>();
        for(int startNum = 1; startNum<10;startNum++){
            solve(startNum, n, result);
        }
        return result;
    }
}
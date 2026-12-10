class Solution {
    public boolean check(int i, int currSum, String s, int num){
        if(i == s.length()){
            return currSum == num;
        }

        if(currSum > num) return false;

        boolean possible = false;
        for(int j=i;j<s.length();j++){
            String sub = s.substring(i, j+1);
            int val = Integer.parseInt(sub);

            possible = possible || check(j+1, currSum+val, s, num);
            if(possible == true){
                return true;
            }
        }
        return false;
    }
    public int punishmentNumber(int n) {
        int punishNum = 0;
        for(int num = 1; num <= n; num++){
            int sq = num*num;

            String st = String.valueOf(sq);
            if(check(0, 0, st, num)){
                punishNum += sq;
            }
        }
        return punishNum;
    }
}
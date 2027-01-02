class Solution {
    public int secondHighest(String s) {
        int count = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch-0 > 47 && ch-0 < 58){
                count++;
            }
        }
        int[] arr = new int[count];
        int n = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch-0 > 47 && ch-0 < 58){
                arr[n++] = ch-48;
            }
        }
        Set<Integer> set = new  TreeSet<>(Collections.reverseOrder());
        for(int i: arr){
            set.add(i);
        }
        System.out.println(set.toString());
        return set.stream().skip(1).findFirst().orElse(-1);
    }
}
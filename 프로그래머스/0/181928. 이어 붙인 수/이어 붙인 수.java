class Solution {
    public int solution(int[] num_list) {
        int answer = 0;
        int num = 0;
        String odd = "";
        String even = "";
        for(int i=0; i<num_list.length; i++){
            num = num_list[i];
            if (num%2!=0){
                odd += num;
                
            }else
                even += num;
        }
        Integer.parseInt(odd);
        Integer.parseInt(even);
        answer = Integer.parseInt(odd) + Integer.parseInt(even);
        return answer;
    }
}
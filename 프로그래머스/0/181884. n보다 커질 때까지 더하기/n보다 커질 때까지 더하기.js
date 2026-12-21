function solution(numbers, n) {
    var answer = 0;
    for(var i=0; i<numbers.length; i++)
        {
            answer += numbers[i];
            if(n<answer){
                return answer;
            }
        }
    
    return answer;
}
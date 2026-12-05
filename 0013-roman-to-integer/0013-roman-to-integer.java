class Solution {
    public int romanToInt(String s) {
        int i =0;
        int ans = 0;
        int len = s.length();
        while(i<len){
            if(s.charAt(i)=='I'){
                if(i+1 <len && (s.charAt(i+1)=='V' || s.charAt(i+1)=='X')){
                    ans -= 1;
                }
                else ans += 1;
                i++;
            }
            else if(s.charAt(i)== 'V'){
                ans += 5;
                i++;
            }
            else if (s.charAt(i)=='X'){
                if(i+1 < len && (s.charAt(i+1)=='L' || s.charAt(i+1)=='C')){
                    ans -= 10;
                }
                else ans += 10;
                i++;
            }
            else if (s.charAt(i)=='L'){
                ans += 50;
                i++;
            }
            else if (s.charAt(i)=='C'){
                if(i+1 < len && (s.charAt(i+1)=='D' || s.charAt(i+1)=='M')){
                    ans -= 100;
                }
                else ans += 100;
                i++;
            }
            else if(s.charAt(i)=='D'){
                ans += 500;
                i++;
            }
            else {
                ans += 1000;
                i++;
            }
        }
        return ans;
    }
}
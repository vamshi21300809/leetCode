class Solution {
    public int romanToInt(String s) {
        int romanNumber = 0;
        HashMap<Character,Integer> hm = new HashMap<>();
        hm.put('I',1);
        hm.put('V',5);
        hm.put('X',10);
        hm.put('L',50);
        hm.put('C',100);
        hm.put('D',500);
        hm.put('M',1000);

        for(int i=0;i<s.length()-1;i++){
            if(hm.get(s.charAt(i)) < hm.get(s.charAt(i+1))){
                romanNumber -= hm.get(s.charAt(i));
            }
            else{
                romanNumber += hm.get(s.charAt(i));
            }
        }

        // int i = 1;
        // int v = 5;
        // int x = 10;
        // int l = 50;
        // int c = 100;
        // int d = 500;
        // int m = 1000;
        // for(int j=0;j<s.length();j++){
        //     char ch = s.charAt(j);
        //     if(ch == 'I'){
        //         romanNumber += i;
        //     }
        //     else if(ch == 'V'){
        //         romanNumber += v;
        //     }
        //     else if(ch == 'X'){
        //         romanNumber += x;
        //     }
        //     else if(ch == 'L'){
        //         romanNumber += l;
        //     }
        //     else if(ch == 'C'){
        //         romanNumber += c;
        //     }
        //     else if(ch == 'D'){
        //         romanNumber += d;
        //     }
        //     else if(ch == 'M'){
        //         romanNumber += m;
        //     }           
        // }
        return romanNumber + hm.get(s.charAt(s.length() - 1));
    }
}
class Solution {
    public int romanToInt(String s) {
        int romanNumber = 0;
        // HashMap<Character,Integer> hm = new HashMap<>();
        // hm.put('I',1);
        // hm.put('V',5);
        // hm.put('X',10);
        // hm.put('L',50);
        // hm.put('C',100);
        // hm.put('D',500);
        // hm.put('M',1000);

        for(int i=0;i<s.length()-1;i++){
            if(getValue(s.charAt(i)) < getValue(s.charAt(i+1))){
                romanNumber -= getValue(s.charAt(i));
            }
            else{
                romanNumber += getValue(s.charAt(i));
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
        return romanNumber + getValue(s.charAt(s.length() - 1));
    }

    public int getValue(char ch){
        switch(ch){
            case 'I' : return 1;
            case 'V' : return 5;
            case 'X' : return 10;
            case 'L' : return 50;
            case 'C' : return 100;
            case 'D' : return 500;
            case 'M' : return 1000;
        }
        return 0;
    }
}
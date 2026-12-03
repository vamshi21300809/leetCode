// class Solution {
//     public int romanToInt(String s) {
//         int romanNumber = 0;
//         int length = s.length();

//         for(int i=0;i<length;i++){
//             int rm1 = getValue(s.charAt(i));
//             if(i < length - 1 && rm1 < getValue(s.charAt(i+1))){
//                 romanNumber -= rm1;
//             }
//             else{
//                 romanNumber += rm1;
//             }
//         }

//         // int i = 1;
//         // int v = 5;
//         // int x = 10;
//         // int l = 50;
//         // int c = 100;
//         // int d = 500;
//         // int m = 1000;
//         // for(int j=0;j<s.length();j++){
//         //     char ch = s.charAt(j);
//         //     if(ch == 'I'){
//         //         romanNumber += i;
//         //     }
//         //     else if(ch == 'V'){
//         //         romanNumber += v;
//         //     }
//         //     else if(ch == 'X'){
//         //         romanNumber += x;
//         //     }
//         //     else if(ch == 'L'){
//         //         romanNumber += l;
//         //     }
//         //     else if(ch == 'C'){
//         //         romanNumber += c;
//         //     }
//         //     else if(ch == 'D'){
//         //         romanNumber += d;
//         //     }
//         //     else if(ch == 'M'){
//         //         romanNumber += m;
//         //     }           
//         // }
//         return romanNumber;
//     }

//     public int getValue(char ch){
//         switch(ch){
//             case 'I' : return 1;
//             case 'V' : return 5;
//             case 'X' : return 10;
//             case 'L' : return 50;
//             case 'C' : return 100;
//             case 'D' : return 500;
//             case 'M' : return 1000;
//         }
//         return 0;
//     }
// }
















class Solution {
    public int romanToInt(String s) {
        int total = 0;
        int length = s.length();
        
        for (int i = 0; i < length; i++) {
            int currentVal = getVal(s.charAt(i));
            
            // If the current value is less than the next value, subtract it
            if (i < length - 1 && currentVal < getVal(s.charAt(i + 1))) {
                total -= currentVal;
            } else {
                total += currentVal;
            }
        }
        
        return total;
    }
    
    // Using a switch-case is faster than Map lookup in Java
    private int getVal(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}
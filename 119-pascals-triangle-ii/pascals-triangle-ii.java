class Solution {

    public int ncr(int row,int col){
        long ans = 1;
        if(col > row - col){
            col = row - col;
        }
        for(int i=0;i<col;i++){
            ans *= (row - i);
            ans /= (i+1);
        }
        return (int)ans;
    }
    public List<Integer> getRow(int rowIndex) {
        List<Integer> l = new ArrayList<>();
        for(int i=0;i<=rowIndex;i++){    
            l.add(ncr(rowIndex,i));
        }
        return l;
    }
}
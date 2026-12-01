class Solution {

    public int ncr(int row,int col){
        int ans = 1;
        if(col > row - col){
            col = row - col; 
        }
        for(int i=0;i<col;i++){
            ans = ans * (row - i);
            ans /= (i+1);
        }
        return (int)ans;
    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> l = new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer> l1 = new ArrayList<>();
            for(int j=0;j<=i;j++){
                l1.add(ncr(i,j));
            }
            l.add(l1);
        }
        return l;
    }
}
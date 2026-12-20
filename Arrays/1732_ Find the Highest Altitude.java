class Solution {
    public int largestAltitude(int[] gain) {
        int constant=0;
        int max=0;
        for(int i=0;i<gain.length;i++)
        {
            constant=constant+gain[i];
            if(max<constant)
            {
                max=constant;
            }
        }
        return max;
    }
}

class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        Arrays.sort(capacity);
        int apple_sum=0;
        int l=0;
        for(int s:apple){
            apple_sum+=s;
        }
            for(int j=capacity.length-1;j>=0;j--){
                    apple_sum-=capacity[j];
                    l++;
                
                if(apple_sum<=0){
                    return l;
                }
            }
            return l;
    }
}
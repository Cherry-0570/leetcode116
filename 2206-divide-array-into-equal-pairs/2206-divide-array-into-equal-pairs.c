bool divideArray(int* nums, int numsSize) {
        int freq[501]={0};
        for(int i=0;i<numsSize;i++)
        {
            freq[nums[i]]++;
        }
        for(int j=0;j<numsSize;j++)
        {
            if(freq[nums[j]]%2!=0)
            {
                return false;
            }
        }
        return true;

    
}
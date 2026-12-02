class Solution {
    public int trap(int[] height) {
        int l=0;
        int r=height.length-1;
        int water =0;
        int l1=0;
        int r1=0;

        while(l<r){
            if(height[r]>height[l]){
                if(l1<=height[l]){
                        l1=height[l];     
                }
                else{
                
                     water+=l1-height[l];           
                }
                l++;
            }
            else{
                if (height[r] >= r1){
                     r1=height[r];
                    
                }
                else{
                    water+=r1-height[r];
               
                }
                r--;
            }
        }
        return water;
    }
}
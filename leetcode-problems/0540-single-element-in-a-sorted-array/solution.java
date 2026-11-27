class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n - 1;
       
        
        
        while(s<=e) {
            int mid = s + (e-s)/2;
            int curr = nums[mid];
            int prev = -1;
            if(mid - 1 >= 0) {
                prev = nums[mid - 1];
            }

            int next = -1;
            if(mid + 1 < n) {
                next = nums[mid + 1];
            }

            //if curr is not equal to both prev and next then it is our answer
            if(curr != prev && curr != next) {
                return curr;
            }

            if(curr == prev && curr != next){
                int endIndexOfPair = mid;
            
                if((endIndexOfPair & 1) == 1) {
                    //if ending index of pair is odd then the answer is on right side of curr
                    s = mid + 1;
                }else{
                    //if ending index of pair is even then the answer is on left side of curr
                    e = mid - 1;
                }
            }   

            if( curr != prev && curr == next ) {
                int startIndexOfPair = mid;
            
                if((startIndexOfPair & 1) == 1) {
                    //if starting index of pair is odd then the answer is on the  left side of curr
                    e = mid - 1;
                }else{
                //if starting index of pair is even then the answer is on the  right side of curr
                    s = mid + 1;
                }
            }
        }
        
        return -1;
    }
}

package Programs;

class SolutionLongestMonotonicSubarray {
	
    public int longestMonotonicSubarray(int[] nums) {
      
    	int maxh=0;
    	int maxl=0;
    	for(int i =0;i<nums.length;i++) {
    		
//    		if(i == nums.length-1) {
//    			if(nums[i] > nums[nums.length-1]) {
//        			
//        			maxl++;
//        			
//        		}
//
//        		if(nums[i] < nums[nums.length-1]) {
//        			
//        			maxh++;
//        			
//        		}
//        		
//    		}
//    		else {
    			if(nums[i] > nums[i+1]) {
        			
        			maxl++;
        			
        		}

        		if(nums[i] < nums[i+1]) {
        			
        			maxh++;
        			
        		}
//    		}
    		
    	}
    	System.out.println("maxh = "+maxh);
    	System.out.println("maxl = "+maxl);
    	
    	System.out.println(nums[nums.length-1]);
    	if(maxh> maxl) {
			maxl=maxh;
		}
    	
    	return maxl;  
    }
}

public class LongestStrictlyIncreasingorStrictlyDecreasingSubarray {

	public static void main(String[] args) {
		
		SolutionLongestMonotonicSubarray sol = new SolutionLongestMonotonicSubarray();
		int nums[] = {3,2,1};
		sol.longestMonotonicSubarray(nums);
		
	}
	
}

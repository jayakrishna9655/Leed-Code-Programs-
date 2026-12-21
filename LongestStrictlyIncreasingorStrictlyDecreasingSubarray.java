package Programs;

class SolutionLongestMonotonicSubarray {
	
    public int longestMonotonicSubarray(int[] nums) {
      
    	int maxh=1;
    	int maxl=1;
    	int max=1;
    	if(nums.length ==0){
    		return 0;
    	}
    	for(int i =1;i<nums.length;i++) {
    		
    			if(nums[i-1] > nums[i]) {
        			
        			maxl++;
        			maxh=1;
        		}

    			else if(nums[i-1] < nums[i]) {
        			
        			maxh++;
        			maxl=1;
        			
        		}
    			
    			else {
    				 maxh=1;
    		    	 maxl=1;
    			}
    			
    			max = Math.max(max, Math.max(maxh, maxl));
    		
    	}
    	System.out.println("maxh = "+maxh);
    	System.out.println("maxl = "+maxl);
    	System.out.println("max = "+max);
    	return max;  
    }
}

public class LongestStrictlyIncreasingorStrictlyDecreasingSubarray {

	public static void main(String[] args) {
		
		SolutionLongestMonotonicSubarray sol = new SolutionLongestMonotonicSubarray();
		int nums[] = {3,2,1};
		sol.longestMonotonicSubarray(nums);
		
	}
	
}

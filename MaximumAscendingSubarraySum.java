package Programs;
class SolutionMaxAscendingSum {
    public int maxAscendingSum(int[] nums) {

    	int max=nums[0];
    	int temp=nums[0];
    	if(nums.length ==0) {
    		return max;
    	}
    	for(int i=1;i<nums.length;i++) {
    		
    		if(nums[i-1] < nums[i]) {
    			temp +=nums[i];
    		}
    		else {
    			temp=nums[i];
    		}
    		if(max<temp) {
    			max=temp;
    		}
    	}
    	System.out.println("max = "+max);
    	return max;
    	
    }
}
public class MaximumAscendingSubarraySum {

	public static void main(String[] args) {
		int[] nums= {100,10,5};
		SolutionMaxAscendingSum sol = new SolutionMaxAscendingSum();
		sol.maxAscendingSum(nums);
	}
	
}

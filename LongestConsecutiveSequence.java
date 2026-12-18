package Programs;

import java.util.HashSet;

class SolutionLongestConsecutive {
    public int longestConsecutive(int[] nums) {
    	
    	HashSet<Integer> set = new HashSet<Integer>();
    	
    	for(int num : nums) {
    		set.add(num);
    	}
    	int max=0;
    	for(int num : set) {
    		
    		if(!set.contains(num-1)) {
    			
    			int count=1;
    	    	int current=num;
    	    	
    			while(set.contains(current+1)) {
    				count++;
    				current++;
    			}
    			
    			if(max<count) {
    				max= count;
    			}
    			
    		}
    		
    		
    		
    	}
    	
    	System.out.println(max);
		return max;
    }
}

public class LongestConsecutiveSequence {

	public static void main(String[] args) {
		
		int nums[] = {100,4,200,1,3,2};

		SolutionLongestConsecutive sol = new SolutionLongestConsecutive();
		
		sol.longestConsecutive(nums);
		
	}
	
}

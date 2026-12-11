package Programs;

class SolutionNextGreaterElement {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) { //int[] nums1 = {2,4}, nums2 = {1,2,3,4};
    	int[] result = new int[nums1.length];
    	
    	for(int i=0;i<nums1.length;i++) {
    		boolean istrue=false;
    		for(int j=0;j<nums2.length;j++) {
    			
    			if(nums1[i] == nums2[j]) {
    				istrue=true;
    			}
    			
    			if(istrue) {
    				if(nums2[j] > nums1[i]) {
        				result[i]=nums2[j];
        				break;
            		}
    				else {
    					result[i]=-1;
    				}
    			}
    		}
    	}
    	for(int i:result) {
    		System.out.println(i);
    	}
		return result;
    }
}

public class NextGreaterElement {

	public static void main(String[] args) {
		
		SolutionNextGreaterElement sol = new SolutionNextGreaterElement();
		
		int[] nums1 = {4,1,2}, nums2 = {1,3,4,2};
		
		sol.nextGreaterElement(nums1, nums2);
		
	}
	
}

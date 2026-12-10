package Programs;

import java.util.HashMap;

class SolutionMajorityElement {
    public int majorityElement(int[] nums) {
    	
    	int temp=0;
    	int sum=0;
    	HashMap<Integer, Integer> map1 = new HashMap<Integer, Integer>();
    	for(int i=0;i<nums.length;i++) {
    		
    		 int count = map1.getOrDefault(nums[i], 0) + 1;
    		
    		map1.put(nums[i],count);
    		if(map1.get(nums[i])>temp) {
    			temp=map1.get(nums[i]);
    			sum=nums[i];
    		}
    		
    	}
    	System.out.println(map1.toString());
		
		
		HashMap<Integer, String> map =new HashMap<Integer, String>();
		map.put(101, "Jai");
		map.put(102, "Ravi");
		map.put(103, "Kumar");
		
		System.out.println(map.get(102));
		map.put(102, "Krishna");
		System.out.println(map.get(102));
		System.out.println(map.containsKey(104));
		System.out.println(map.toString());
		
		return sum;
    }
}

public class MajorityElement {

	public static void main(String[] args) {
		
		SolutionMajorityElement sol = new SolutionMajorityElement();
		
		int[] nums = {5,5,1,1,5,5};
		
		System.out.println(sol.majorityElement(nums));
		
	}
	
}

//i need to think i this jai
//int candidate=0;
//int count=0;
//for(int i=0;i<nums.length;i++){
//    if(count==0){
//        candidate=nums[i];
//    }
//    if(nums[i]==candidate){
//        count++;
//    }
//    else{
//        count--;
//    }
//}
//return candidate;

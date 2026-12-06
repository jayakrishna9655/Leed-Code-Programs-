package Programs;

class SolutionCanPlaceFlowers {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
    	
    	if(flowerbed.length ==1) {
    		if(flowerbed[0]==0) {
    			if(n==1) {
    				return true;
    			}
    		}
    	}
    	
    	for(int i=0;i<flowerbed.length;i++) {
    		
    		if(n==0) {
    			return true;
    		}
    		
    		if(flowerbed[i]==0) {
    			if(i !=0) {
    				if(i != flowerbed.length-1) {
    					if(flowerbed[i-1] != 1 && flowerbed[i+1] !=1) {
    						flowerbed[i]=1;
        					n--;
    					}
    				}
    				else {
    					if(flowerbed[i-1] != 1) {
    						flowerbed[i]=1;
        					n--;
    					}
    				}
    			}
    			else{
    				if(flowerbed[i+1] !=1) {
    					flowerbed[i]=1;
    					n--;
    				}
    			}
    		}
    		
    		if(n==0) {
    			return true;
    		}
    		
    	}
    	for(int i:flowerbed) {
    		System.out.print(i);
    	}
    	System.out.println();
    	System.out.println("n "+n);
		return false;
    }
}

public class CanPlaceFlowers {

	public static void main(String[] args) {
		
		int flowerbed[] = {0,0,1,0,0,0,0,0,1,0,0};
		int n = 4;
		
		SolutionCanPlaceFlowers sol = new SolutionCanPlaceFlowers();
		
		System.out.println(sol.canPlaceFlowers(flowerbed, n));
		
	}
	
}

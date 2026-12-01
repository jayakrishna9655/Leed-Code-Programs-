package Programs;

import java.util.HashSet;

class SolutionNumUniqueEmails {
    public int numUniqueEmails(String[] emails) {
    	
    	HashSet<String> set = new HashSet<String>();
    	for(int i=0;i<emails.length;i++) {
    		
    		String[] words = emails[i].split("@");
    		
    		String local= words[0];
    		String domain = words[1];
    		
    		local=local.split("\\+")[0];
    		
    		local=local.replace(".", "");
    		String temp = local +"@"+ domain;
    		set.add(temp);
    		
    	}
    	System.out.println(set.toString());
		return set.size();
    }
}

public class UniqueEmailAddresses {

	public static void main(String[] args) {
		
		String[] emails = {"test.email+alex@leetcode.com", "test.e.mail+bob.cathy@leetcode.com", "testemail+david@lee.tcode.com"};
		
		SolutionNumUniqueEmails sol = new SolutionNumUniqueEmails();
		
		System.out.println(sol.numUniqueEmails(emails));
		
	}
	
}

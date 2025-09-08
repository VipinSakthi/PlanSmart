import java.util.Scanner;

public class UserInterface {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//Fill the code here
		System.out.println("Enter the network provider name:");
		String providerName=sc.nextLine();	
		System.out.println("Enter the plan name:");
		String planName=sc.nextLine();
		System.out.println("Enter the talk time plan:");
		String talkTime=sc.nextLine();
		System.out.println("Enter the data plan(in GB):");
		int data=sc.nextInt();
		System.out.println("Enter the SMS plan(per/day):");
		int smsPerDay=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the plan type:");
		String planType=sc.nextLine();
		
	    if(planType.equalsIgnoreCase("prepaidplan")) {
	    	
	    	System.out.println("Enter the validity(in days):");
	    	int validity=sc.nextInt();
	    	System.out.println("Enter the extra data provide(in GB):");
	    	double extraData=sc.nextDouble();
	    	
	    	PrepaidPlan plan=new PrepaidPlan(providerName,planName,talkTime,data,smsPerDay,planType,validity,extraData);
	    	double res=plan.findPlanAmount();
	    	
	    	if(res==-1) {
	    		System.out.println("Invalid prepaid plan Details");
	    		
	    	}
	    	else {
	    		System.out.println("Provider Name-"+plan.getProviderName());
	    		System.out.println("Plan Name-"+plan.getPlanName());
	    		System.out.println("Talk Time-"+plan.getTalkTime());
	    		System.out.println("Data for the plan (per day)-"+plan.getData()+" GB");
	    		System.out.println("SMS for the plan-"+plan.getSmsPerDay()+" SMS per day");
	    		System.out.println("Plan type-"+plan.getPlanType());
	    		System.out.println("Validity for the plan-"+plan.getValidity()+" days");
	    		System.out.printf("Extra data for the plan-%.1f GB\n", extraData);
	    		System.out.printf("Plan Amount to be paid for "+plan.getPlanName()+" plan is Rs %.2f\n", res);    		
	    	}
	    	
	     }
	    else if(planType.equalsIgnoreCase("postpaidplan")) {
	    	System.out.println("Do you want to roll over unused data");
	    	String dataCarryOver=sc.nextLine();
	    	
	    	PostpaidPlan plan=new PostpaidPlan(providerName,planName,talkTime,data,smsPerDay,planType,dataCarryOver);
	    	double res=plan.findPlanAmount();
	    	          
	    	if(res==-1) {
	    		System.out.println("Invalid postpaid plan Details");
	    	}
	    	else {
	    		System.out.println("Provider Name-"+plan.getProviderName());
	    		System.out.println("Plan Name-"+plan.getPlanName());
	    		System.out.println("Talk Time-"+plan.getTalkTime());
	    		System.out.println("Data for the plan (per day)-"+plan.getData()+" GB");
	    		System.out.println("SMS for the plan-"+plan.getSmsPerDay()+" SMS per day");
	    		System.out.println("Plan type-"+plan.getPlanType());
	    		System.out.println("want to roll over unused data-"+plan.getDataCarryOver());
	    		System.out.println("Subscription for the plan-"+plan.getSubscription());
	    		System.out.printf("Plan Amount to be paid for "+plan.getPlanName()+" plan is Rs %.2f\n", res);
	    		}
	    }else {
	    	System.out.println("Please provide a valid plan details");
	    }
	    sc.close();
	}
}

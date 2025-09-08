
public class PostpaidPlan extends PhonePlan {
	private String dataCarryOver;
	private String subscription;

	//Include seven-argument constructor
	public PostpaidPlan(String providerName,String planName,String talkTime,int data,int smsPerDay,String planType,String dataCarryOver) {
		super(providerName,planName,talkTime,data,smsPerDay,planType);
		this.dataCarryOver=dataCarryOver;
	}

	//Fill the code here



	public String getDataCarryOver() {
		return dataCarryOver;
	}

	public void setDataCarryOver(String dataCarryOver) {
		this.dataCarryOver = dataCarryOver;
	}

	public String getSubscription() {
		return subscription;
	}

	public void setSubscription(String subscription) {
		this.subscription = subscription;
	}


	public double findPlanAmount()
	{
		String pName=providerName.toLowerCase();
		String pPlan=planName.toLowerCase();
		
		double total=-1;
		if(pName.equals("airtel")){
			if(pName.equals("regular-postpay")) {
				total=399;
				subscription="Wynk Music";
			}
			else if(pPlan.equals("family plan for 2")) {
				total=599;
				subscription="Wynk Music,Prime";
			}
			else if(pPlan.equals("family plan for 5")) {
				total=999;
				subscription="Wynk Music,Prime,Extra 5GB data";
			}
			else if(pPlan.equals("family plan for 8")) {
				total=1599;
				subscription="Wynk Music,Prime,Netflix,Extra 5GB data";
				
			}
		}
		else if(pName.equals("jio")) {
			if(pName.equals("regular-postpay")) {
				total=500;
				subscription="Jio Saavn";
			}
			else if(pPlan.equals("family plan for 2")) {
				total=720;
				subscription="Jio Saavn,Amazon Prime,Extra 3GB data";
			}
			else if(pPlan.equals("family plan for 5")) {
				total=980;
				subscription="Jio Saavn,Amazon Prime,Jio Apps,Extra 5GB data";
			}
			else if(pPlan.equals("family plan for 8")) {
				total=1650;
				subscription="Jio Saavn,Amazon Prime,Netflix,Jio Apps,Extra 10GB data";
				
			}
			
		}
		
		return total;
	}


}


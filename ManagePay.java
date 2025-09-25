// Class to manage total amount user has inserted
public class ManagePay {
	private int totalInserted;
    
	public ManagePay(){
		this.totalInserted = 0;
	}
	
	public int getTotalInserted(){
		return totalInserted;
	}
	public void insertCoin(int coinValue){
		totalInserted += coinValue;
	}
	public void resetTotal(){
		totalInserted = 0;
	}
}

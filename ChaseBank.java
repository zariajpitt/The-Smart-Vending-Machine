public class ChaseBank implements PaymentInterface{
    
    public boolean validatePayment(String cardNumber, int price){
        System.out.println("Connecting with Chase Bank");
        if(cardNumber.length() == 16){
            return true;
        }
        return false;
    }
} 
    


// Coin Enum with different coin values
public enum Coin {
    QUARTER(25), DIME(10), NICKEL(5), PENNY(1); 

    private int value;

    private Coin(int value){
        this.value = value;
    }
    public int getValue(){
        return value;
    }
}

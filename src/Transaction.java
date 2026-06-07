import java.time.LocalDateTime;

public class Transaction {
    private final String type;
    private final double amount;
    private final LocalDateTime dateTime;

    // Constructor
    public Transaction(String type, double amount){
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    @Override
    public String toString(){
        return dateTime + " | " + type + " | " + amount;
    }
}
package entity;

public class Transaction {
    private String transactionId;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Transaction(String transactionId, int amount, String type) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.type = type;
    }

    private int amount;
    private String type;

}

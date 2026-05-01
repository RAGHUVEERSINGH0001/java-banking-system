package entity;
import java.util.concurrent.locks.ReentrantLock;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.concurrent.ThreadLocalRandom;

@Entity
@Data
@NoArgsConstructor

public class Account {
    @Getter
    private ReentrantLock lock = new ReentrantLock();
    private String holderName;

    @Id
    private String AccountNumber ;

    public Account(String accountNumber, String holderName, int pin, int avlBal) {
        this.holderName = holderName;
        AccountNumber = accountNumber;
        this.pin = pin;
        this.avlBal = avlBal;
    }

    public void generateacn(){
        long number = ThreadLocalRandom.current().nextLong(10000000000L, 100000000000L);
    }
   private int pin;

    private int avlBal;






        // your existing fields (accountNumber, pin, avlBal, etc.)
    }


package entity;

import java.util.List;

public class Customers {
    public String getName() {
        return name;
    }

    public Customers(String name, String id, List<Account> accounts) {
        this.name = name;
        this.id = id;
        this.accounts = accounts;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    private String name;
    private String id;
    private List<Account> accounts;
}

package com.mycompany.myapp.modules.account.domain.model;

public class Account {
    private Long id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;

    public Account(Long id, String email, String password, String firstName, String lastName) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static Account create(String email, String password, String firstName, String lastName) {
        return new Account(null, email, password, firstName, lastName);
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}

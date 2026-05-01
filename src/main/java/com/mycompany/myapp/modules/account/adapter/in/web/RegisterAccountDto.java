package com.mycompany.myapp.modules.account.adapter.in.web;

public class RegisterAccountDto {
    private String email;
    private String password;
    private String firstName;
    private String lastName;

    // Constructeurs, Getters et Setters
    public RegisterAccountDto() {}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}

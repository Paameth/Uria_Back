package com.mycompany.myapp.modules.account.application.service;

import com.mycompany.myapp.modules.account.application.port.in.RegisterAccountCommand;
import com.mycompany.myapp.modules.account.application.port.in.RegisterAccountUseCase;
import com.mycompany.myapp.modules.account.application.port.out.AccountRepositoryPort;
import com.mycompany.myapp.modules.account.domain.exception.EmailAlreadyUsedException;
import com.mycompany.myapp.modules.account.domain.model.Account;
import org.springframework.stereotype.Service;

@Service
public class RegisterAccountService implements RegisterAccountUseCase {

    private final AccountRepositoryPort accountRepositoryPort;

    public RegisterAccountService(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public void execute(RegisterAccountCommand command) {
        if (accountRepositoryPort.existsByEmail(command.getEmail())) {
            throw new EmailAlreadyUsedException(command.getEmail());
        }

        // Ici on hacherait le mot de passe via un port de sécurité dans le futur
        Account account = Account.create(
                command.getEmail(),
                command.getPassword(), // À hacher plus tard
                command.getFirstName(),
                command.getLastName()
        );

        accountRepositoryPort.save(account);
    }
}

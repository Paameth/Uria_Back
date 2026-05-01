package com.mycompany.myapp.modules.account.adapter.in.web;

import com.mycompany.myapp.modules.account.application.port.in.RegisterAccountCommand;
import com.mycompany.myapp.modules.account.application.port.in.RegisterAccountUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final RegisterAccountUseCase registerAccountUseCase;

    public AccountController(RegisterAccountUseCase registerAccountUseCase) {
        this.registerAccountUseCase = registerAccountUseCase;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@RequestBody RegisterAccountDto dto) {
        RegisterAccountCommand command = new RegisterAccountCommand(
                dto.getEmail(),
                dto.getPassword(),
                dto.getFirstName(),
                dto.getLastName()
        );
        registerAccountUseCase.execute(command);
    }
}

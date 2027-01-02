package app.saddleup.user.adapter.web;

import app.saddleup.user.application.RegistrationCommand;
import app.saddleup.user.application.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponse> register(
            @Valid @RequestBody RegistrationRequest request
    ) {
        var command = new RegistrationCommand(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.phoneNumber(),
                request.password(),
                request.role()
        );

        var userId = registrationService.register(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new RegistrationResponse(userId.value()));
    }
}
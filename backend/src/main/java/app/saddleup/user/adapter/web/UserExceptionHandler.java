package app.saddleup.user.adapter.web;

import app.saddleup.user.application.RegistrationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice(basePackageClasses = RegistrationController.class)
class UserExceptionHandler {

    @ExceptionHandler(RegistrationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleRegistrationException(
            RegistrationException exception
    ) {
        return Map.of("message", exception.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public void handleIllegalArgumentException(
            IllegalArgumentException exception
    ) {
    }
}
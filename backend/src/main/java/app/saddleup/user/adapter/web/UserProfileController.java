package app.saddleup.user.adapter.web;

import app.saddleup.user.application.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
class UserProfileController {

    private final UserProfileService userProfileService;

    @GetMapping("/me")
    public UserProfileResponse getProfile(Principal principal) {
        var profile = userProfileService.getProfile(principal.getName());

        return new UserProfileResponse(
                profile.id().value(),
                profile.firstName(),
                profile.lastName(),
                profile.email(),
                profile.phoneNumber(),
                profile.role(),
                profile.version()
        );
    }
}
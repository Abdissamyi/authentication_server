package net.ibbaali.jwtauthentication.controller;


import net.ibbaali.jwtauthentication.dto.RegisterRequest;
import net.ibbaali.jwtauthentication.service.user.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService ;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        userService.registerUser(request) ;

    return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

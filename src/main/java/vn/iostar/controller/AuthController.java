package vn.iostar.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import vn.iostar.auth.AuthRequest;
import vn.iostar.auth.AuthResponse;
import vn.iostar.service.JwtService;



@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password())
        );
        var user = userDetailsService.loadUserByUsername(req.username());
        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }
}
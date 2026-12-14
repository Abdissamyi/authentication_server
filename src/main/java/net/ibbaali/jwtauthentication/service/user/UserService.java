package net.ibbaali.jwtauthentication.service.user;


import net.ibbaali.jwtauthentication.dto.RegisterRequest;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public interface UserService extends UserDetailsService {

    void registerUser(RegisterRequest registerRequest);

}

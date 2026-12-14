package net.ibbaali.jwtauthentication.service.user;


import lombok.RequiredArgsConstructor;
import net.ibbaali.jwtauthentication.dto.RegisterRequest;
import net.ibbaali.jwtauthentication.exception.UserAlreadyExsitsExeception;
import net.ibbaali.jwtauthentication.model.AppUser;
import net.ibbaali.jwtauthentication.repo.AppUserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final AppUserRepo appUserRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void registerUser(RegisterRequest  request) {
        //Check wether a user exist or not
        final var exists = appUserRepo.existsByUsername(request.username()) ;

        if(exists) throw new UserAlreadyExsitsExeception("Username %s Already present");

        var newUser = AppUser.builder()
                .fullName(request.fullName())
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .createdAt(Instant.now())
                .roles(List.of(AppUser.UserRoles.ROLE_USER.toString()))
                .build();

        appUserRepo.save(newUser);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return null;
    }
}

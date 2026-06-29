package com.practice.eventbooking.service;

import com.practice.eventbooking.dto.AuthDto;
import com.practice.eventbooking.entity.AppUser;
import com.practice.eventbooking.repository.AppUserRepo;
import com.practice.eventbooking.exception.UsernameNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class UserInfoService implements UserDetailsService {

    private final AppUserRepo repository;
    private final PasswordEncoder encoder;

    @Autowired
    public UserInfoService(AppUserRepo repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    // Method to load user details by username (email)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Fetch user from the database by email (username)
        Optional<AppUser> userInfo = repository.findByUsername(username);

        if (userInfo.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }

        // Convert UserInfo to UserDetails (UserInfoDetails)
        AppUser user = userInfo.get();
        return new User(user.getUsername(), user.getPassword(),
                Collections.singleton(
                        new SimpleGrantedAuthority(user.getRole())
                )
        );
    }

    // Add any additional methods for registering or managing users
    public String addUser(AppUser userInfo) {
        // Encrypt password before saving
        userInfo.setPassword(encoder.encode(userInfo.getPassword()));
        repository.save(userInfo);
        return "User added successfully!";
    }

    @Autowired
    private JwtService jwtService;

    public String login(AuthDto authDto) throws UsernameNotFoundException {
        System.out.println("in login");
        // 1. Fetch user from DB
        Optional<AppUser> user = repository.findByUsername(authDto.getUsername());
        if(!user.isPresent() || user.isEmpty()){
            throw new UsernameNotFoundException("Invalid username or password.");
        }
        AppUser appUser = user.get();
        // 2. Verify password
        if (!encoder.matches(authDto.getPassword(), appUser.getPassword())) {
            throw new UsernameNotFoundException("Invalid username or password");
        }

        // 3. Generate UserDetails (required for JWT)
        UserDetails userDetails = new User(
                appUser.getUsername(),
                appUser.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority(appUser.getRole()))
        );

        // 4. Generate JWT token
        String token = jwtService.generateToken(userDetails.getUsername());

        // 5. Return token
        return token;
    }
}

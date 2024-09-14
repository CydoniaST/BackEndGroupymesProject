package net.groupymes.gpy.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailsRepositoryService implements UserDetailsService {

    @Value("${security.admin}")
    private String adminUsername;

    @Value("${security.adminEncodedPassword}")
    private String adminEncodedPassword;

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        if (username.equals(adminUsername)) {
            return User.builder()
                    .username(adminUsername)
                    .password(adminEncodedPassword)
                    .roles("ADMIN")
                    .build();
        }else{	 net.groupymes.gpy.model.User user = userRepository.findByUsername(username);

            List<GrantedAuthority> roles = new ArrayList<>();
            for (String role : user.getRoles()) {
                roles.add(new SimpleGrantedAuthority("ROLE_" + role));
            }




            return new org.springframework.security.core.userdetails.User(user.getUsername(),
                    user.getEncodedPassword(), roles);}


    }
}
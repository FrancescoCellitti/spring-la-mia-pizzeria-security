package pizzeria.spring_la_mia_pizzeria_crud.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import pizzeria.spring_la_mia_pizzeria_crud.model.User;
import pizzeria.spring_la_mia_pizzeria_crud.repository.UserRepository;

public class DatabaseUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    
        Optional<User> userAttempt = userRepository.findByUsername(username);

        if(userAttempt.isEmpty()){
            throw new UsernameNotFoundException("Unimplemented method 'loadUserByUsername'");
        }

        return new DatabaseUserDetails(userAttempt.get());
        
    }

}

package pizzeria.spring_la_mia_pizzeria_crud.security;


import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import pizzeria.spring_la_mia_pizzeria_crud.model.Role;
import pizzeria.spring_la_mia_pizzeria_crud.model.User;

public class DatabaseUserDetails implements UserDetails {
    public Integer getId() {
        return Id;
    }

    private final Integer Id;
    private final String username;
    private final String password;
    private final Set<GrantedAuthority> authorities;
    

    public DatabaseUserDetails(User user){
        this.Id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPassword();

        this.authorities = new HashSet<GrantedAuthority>();
        
        for(Role userRole : user.getRoles()){
            authorities.add(new SimpleGrantedAuthority(userRole.getName()));
        }
    }

   

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }



    public Set<GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired(){
        return true;
    }
    @Override
    public boolean isAccountNonLocked(){
        return true;
    }
    @Override
    public boolean isCredentialsNonExpired(){
        return true;
    }
    @Override
    public boolean isEnabled(){
        return true;
    }

}

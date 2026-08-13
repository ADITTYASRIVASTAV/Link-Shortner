package com.Aditya.LinkShortnerApp.Service;

import com.Aditya.LinkShortnerApp.Entity.UserEntity;
import com.Aditya.LinkShortnerApp.Repository.UserRepository;
import com.Aditya.LinkShortnerApp.ServiceImpl.UserDetailImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService
{

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException
    {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(()-> new UsernameNotFoundException("User Not Found : " + email));


        return UserDetailImpl.build(user);
    }
}

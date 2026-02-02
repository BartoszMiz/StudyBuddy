package site.studybuddy.web.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import site.studybuddy.web.MyUserDetails;
import site.studybuddy.web.repository.StudentRepository;

public class MyUserDetailsService implements UserDetailsService {
    private final StudentRepository studentRepository;

    public MyUserDetailsService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var student = studentRepository.findByUsername(username);
        if (student.isEmpty()) {
            throw new UsernameNotFoundException(username);
        }

        return new MyUserDetails(student.get());
    }
}

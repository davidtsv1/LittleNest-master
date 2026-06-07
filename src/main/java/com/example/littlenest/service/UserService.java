package com.example.littlenest.service;

import com.example.littlenest.models.User;
import com.example.littlenest.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public void updateProfile(User user) {
        userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) throw new UsernameNotFoundException("User not found: " + username);
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles("USER")
                .build();
    }

    public List<UserMatch> findMatches(User current) {
        List<User> all = userRepository.findAll();
        List<UserMatch> matches = new ArrayList<>();
        for (User other : all) {
            if (other.getId().equals(current.getId()) || !other.isProfileComplete()) continue;
            int score = score(current, other);
            matches.add(new UserMatch(other, score));
        }
        matches.sort(Comparator.comparingInt(UserMatch::getScore).reversed());
        return matches;
    }

    private int score(User a, User b) {
        int score = 0;
        if (a.getSleepSchedule() != null && a.getSleepSchedule().equals(b.getSleepSchedule())) score += 2;
        if (a.getCleanliness() != null && a.getCleanliness().equals(b.getCleanliness())) score += 2;
        if (a.getNoiseLevel() != null && a.getNoiseLevel().equals(b.getNoiseLevel())) score += 2;
        if (a.getSmokingOk() != null && a.getSmokingOk().equals(b.getSmokingOk())) score += 1;
        if (a.getPetsOk() != null && a.getPetsOk().equals(b.getPetsOk())) score += 1;
        if (a.getLocation() != null && b.getLocation() != null &&
                a.getLocation().equalsIgnoreCase(b.getLocation())) score += 2;
        if (a.getBudget() != null && b.getBudget() != null) {
            int diff = Math.abs(a.getBudget() - b.getBudget());
            int avg = (a.getBudget() + b.getBudget()) / 2;
            if (avg > 0 && (double) diff / avg <= 0.20) score += 2;
        }
        return score;
    }

    public static class UserMatch {
        private final User user;
        private final int score;

        public UserMatch(User user, int score) {
            this.user = user;
            this.score = score;
        }

        public User getUser() { return user; }
        public int getScore() { return score; }

        public int getPercent() {
            return Math.min(100, (score * 100) / 12);
        }
    }
}

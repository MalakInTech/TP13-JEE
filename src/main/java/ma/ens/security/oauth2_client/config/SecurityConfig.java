package ma.ens.security.oauth2_client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Règles d'accès
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login**", "/css/**").permitAll()  // pages publiques
                        .anyRequest().authenticated()                              // tout le reste → login requis
                )
                // 2. Activer OAuth2 Login
                .oauth2Login(oauth2 -> oauth2
                        .defaultSuccessUrl("/profile", true)  // après login → /profile
                )
                // 3. Configurer le logout
                .logout(logout -> logout
                        .logoutSuccessUrl("/")          // après logout → page d'accueil
                        .invalidateHttpSession(true)    // détruire la session
                        .clearAuthentication(true)      // effacer l'authentification
                        .deleteCookies("JSESSIONID")    // supprimer le cookie de session
                );

        return http.build();
    }
}

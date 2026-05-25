package day1;


// obvisouly here we also have the @Configuration and @Bean we will be configuring it
// @Configuration and @EnableWebSecurity
// public class SecurityConfif
// Application Properties karke ek file banyi hai 
// now create a bean securityFilterChain filterChain(HttpSecurity http)
/*
http.cors() --> cors ko handle karna ho
.csrf (AbstractHttpConfigurer::disable) -- csrf ko disable karne ka 
.sessionManagement(s-> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) -- stateless hi rakhna hoga
.httpBasic(withDefaults())
.exceptionHandling(withDefaults) --> jo bhi hai woh sab by default
.securityMatcher("/api/**")
    .authorizeHttpRequests(authorize -> authorize
                        .anyRequest().permitAll())
                .addFilterBefore(new AuthenticationFilter(applicationProperties), UsernamePasswordAuthenticationFilter.class);
*/

// return http.build();



class SecurityConfig {
    public static void main(String[] args) {
        
    }
    
}
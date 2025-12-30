package com.infy.usermstest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.modelmapper.ModelMapper;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.infy.userms.dto.UserRegistrationDTO;
import com.infy.userms.entity.User;
import com.infy.userms.exception.EmailAlreadyExistsException;
import com.infy.userms.repository.UserRepository;
import com.infy.userms.service.UserService;

@SpringBootTest
class UserServiceTest {

   @Mock
   private UserRepository userRepository;

   @Mock
   private ModelMapper modelMapper;

   @Mock
   private PasswordEncoder passwordEncoder;

   @InjectMocks
   private UserService userService;

   private UserRegistrationDTO registrationDTO;
   private User user;

   @BeforeEach
   void setUp() {
       registrationDTO = new UserRegistrationDTO();
       registrationDTO.setFirstName("John");
       registrationDTO.setLastName("Doe");
       registrationDTO.setEmail("john.doe@example.com");
       registrationDTO.setPassword("Password123!");
       registrationDTO.setConfirmPassword("Password123!");

       user = new User();
       user.setId(1L);
       user.setFirstName("John");
       user.setLastName("Doe");
       user.setEmail("john.doe@example.com");
       user.setPassword("encodedPassword");
   }

   @Test
   void testRegister_Success() {
       when(userRepository.existsByEmail(registrationDTO.getEmail())).thenReturn(false);
       when(modelMapper.map(registrationDTO, User.class)).thenReturn(user);
       when(passwordEncoder.encode(registrationDTO.getPassword())).thenReturn("encodedPassword");
       when(userRepository.save(any(User.class))).thenReturn(user);

       var result = userService.register(registrationDTO);

       assertTrue(result.isSuccess());
       assertEquals("Registration successful", result.getMessage());
       verify(userRepository, times(1)).save(any(User.class));
   }

   @Test
   void testRegister_EmailAlreadyExists() {
       when(userRepository.existsByEmail(registrationDTO.getEmail())).thenReturn(true);

       assertThrows(EmailAlreadyExistsException.class, () -> {
           userService.register(registrationDTO);
       });
   }

   @Test
   void testRegister_PasswordsDoNotMatch() {
       registrationDTO.setConfirmPassword("DifferentPassword123!");

       assertThrows(Exception.class, () -> {
           userService.register(registrationDTO);
       });
   }
}
 
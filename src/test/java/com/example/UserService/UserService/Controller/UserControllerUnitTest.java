//package com.example.UserService.UserService.Controller;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import com.example.UserService.UserService.Service.UserService;
//import com.example.UserService.UserService.dto.User;
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class UserControllerUnitTest {
//
//    @Mock
//    private UserService userService;
//
//    @InjectMocks
//    private UserController userController;
//
//    private User sampleUser;
//
//    @BeforeEach
//    void setUp() {
//        sampleUser = new User();
//        sampleUser.setUserId("usr-123");
//        sampleUser.setName("John Doe");
//        sampleUser.setEmail("john.doe@example.com");
//    }
//
//    @Test
//    void createUser_ShouldReturnCreatedUser() {
//        // Arrange
//        when(userService.saveUser(any(User.class))).thenReturn(sampleUser);
//
//        // Act
//        ResponseEntity<User> response = userController.createUser(sampleUser);
//
//        // Assert
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
//        assertThat(response.getBody()).isNotNull();
//        assertThat(response.getBody().getUserId()).isEqualTo("usr-123");
//        assertThat(response.getBody().getName()).isEqualTo("John Doe");
//
//        // Verify interaction with service layer
//        verify(userService).saveUser(sampleUser);
//    }
//
//    @Test
//    void getSingleUser_WhenUserExists_ShouldReturnUser() {
//        // Arrange
//        String userId = "usr-123";
//        when(userService.getUser(userId)).thenReturn(sampleUser);
//
//        // Act
//        ResponseEntity<User> response = userController.getSingleUser(userId);
//
//        // Assert
//        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(response.getBody()).isNotNull();
//        assertThat(response.getBody().getUserId()).isEqualTo(userId);
//
//        // Verify interaction with service layer
//        verify(userService).getUser(userId);
//    }
//}
//

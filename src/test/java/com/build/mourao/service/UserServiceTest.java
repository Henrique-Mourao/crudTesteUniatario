package com.build.mourao.service;

import com.build.mourao.controller.CreateUserDto;
import com.build.mourao.entity.User;
import com.build.mourao.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // TODO: Implementar testes unitários para UserService
    // Arrange - preparar o ambiente de teste
    // Act - executar o método a ser testado
    // Assert - verificar se o resultado é o esperado


    @Mock // Simula o comportamento do UserRepository
    private UserRepository userRepository;

    @InjectMocks // Injeta o mock do UserRepository no UserService
    private UserService userService;

    @Captor // Captura os argumentos passados para o método mockado
    private ArgumentCaptor <User> userArgumentCaptor ;

    @Nested // Agrupa testes relacionados ao método createUser
    class  createUser {

        @Test // Indica que este é um método de teste
        @DisplayName(" Should create a user successfully ")
            // Descrição do teste
        void shouldCreateAUserWithSucess() {

            // Arrange
            var user = new User(
                    1L,
                    "username",
                    "email@gmail.com",
                    "password",
                    Instant.now(),
                    null
            );

            doReturn(user).when(userRepository).save(userArgumentCaptor.capture()); // Configura o comportamento do mock
            var input = new CreateUserDto(
                    "testuser",
                    "test@gmail.com"
                    , "password123"
            );

            // Act
            var output = userService.createUser(input);

            // Assert
            assertNotNull(output);
            var userCaptured = userArgumentCaptor.getValue();

            assertEquals(input.username(), userCaptured.getUsername());
            assertEquals(input.email(), userCaptured.getEmail());
            assertEquals(input.password(), userCaptured.getPassword());

        }
    }

    @Nested
    class  getUserById {
        @Test
        @DisplayName("Should throw exception when errors occurs")
        void shouldThrowExceptionWhenErrorsOccurs() {

            // Arrange
            doThrow(new RuntimeException()).when(userRepository).save(any());
            var input = new CreateUserDto(
                    "testuser",
                    "test@gmail.com"
                    , "password123"
            );

            // Act & Assert
            assertThrows(RuntimeException.class, () -> userService.createUser(input)); // Verifica se a exceção é lançada


        }

        @Test
        @DisplayName(" Should get user by id successfully ")
        void shoulGetUserByIdWithSuccess(){

            // Arrange
            var user = new User(
                    1L,
                    "username",
                    "email@gmail.com",
                    "password",
                    Instant.now(),
                    null
            );

            doReturn(Optional.of(user)).when(userRepository).findById(user.getUserId()); // Configura o comportamento do mock

            // Act
            var output = userService.getUsedById(user.getUserId());

            // Assert
            assertTrue(output.isPresent());
            assertEquals(user.getUserId(), output.get().getUserId());

        }

        @Test
        @DisplayName(" Should get user by id successfully when optional is empty ")
        void shoulGetUserByIdWithSuccessWhenOptionalIsEmpty(){

            // Arrange
            var userId = 999L;

            doReturn(Optional.empty()).when(userRepository).findById(userId); // Retorna vazio

            // Act
            var output = userService.getUsedById(userId);

            // Assert
            assertTrue(output.isEmpty());
        }

    }

    @Nested
    class  listUsers{

        @Test
        @DisplayName(" Should return all users with success ")
        void shouldReturnAllUsersWithSuccess() {

            //Arrange
            var user = new User(
                    1L,
                    "username",
                    "email@gmail.com",
                    "password",
                    Instant.now(),
                    null
            );

            var userList = List.of(user);
            doReturn(userList)
                    .when(userRepository)
                    .findAll();

            // Act
            var output = userService.listUsers();

            // Assert
            assertNotNull(output);
            assertEquals(1, output.size());// Verifica se a lista contém um usuário

        }

    }

}
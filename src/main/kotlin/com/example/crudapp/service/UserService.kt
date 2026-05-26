package com.example.crudapp.service

import com.example.crudapp.model.User
import com.example.crudapp.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun getAllUsers(): List<User> = userRepository.findAll()

    fun getUserById(id: Long): User = userRepository.findById(id)
        .orElseThrow { RuntimeException("User not found with id: $id") }

    fun createUser(user: User): User = userRepository.save(user)

    fun updateUser(id: Long, updatedUser: User): User {
        val existingUser = getUserById(id)
        existingUser.name = updatedUser.name
        existingUser.email = updatedUser.email
        return userRepository.save(existingUser)
    }

    fun deleteUser(id: Long) {
        if (!userRepository.existsById(id)) {
            throw RuntimeException("User not found with id: $id")
        }
        userRepository.deleteById(id)
    }
}
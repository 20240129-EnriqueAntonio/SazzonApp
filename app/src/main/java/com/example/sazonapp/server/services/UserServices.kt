package com.example.sazonapp.server.services

import com.example.sazonapp.server.MissingParamsException
import com.example.sazonapp.server.model.User
import com.example.sazonapp.server.repositories.UserRepository
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class UserServices : KoinComponent {
    private val UserRepository by inject<UserRepository>()

    fun userList(): List<User> = UserRepository.userList()

    fun removeUser(id: Int): User = UserRepository.removeUser(id)

    fun addUser(user: User): User {
        if(user.name == null){
            throw MissingParamsException("name")
        }
        if(user.age == null)
            throw MissingParamsException("age")

        return UserRepository.addUser(user)
    }
}
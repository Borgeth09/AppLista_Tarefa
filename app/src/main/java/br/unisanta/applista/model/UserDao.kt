package br.unisanta.applista.model

interface UserDao {
    fun postUser(user: User)
    fun getUser():List<User>
}
package br.unisanta.applista.model

class UserDapImpl : UserDao {
    companion object {
        private val users = mutableListOf<User>()
    }
    override fun postUser(user: User) {
        users.add(user)
    }

    override fun getUser(): List<User> {
        return  users
    }

}
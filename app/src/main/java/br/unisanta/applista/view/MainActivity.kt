package br.unisanta.applista.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.applista.R
import br.unisanta.applista.model.User
import br.unisanta.applista.model.UserDao
import br.unisanta.applista.model.UserDapImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    private val dao = UserDapImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNome = findViewById<EditText>(R.id.edt_Cadastrar)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val edtDescricao = findViewById<EditText>(R.id.edt_Descricao)
        val fabList = findViewById<FloatingActionButton>(R.id.fab_lista)

        btnCadastrar.setOnClickListener{
            val user = User(edtNome.text.toString(), edtDescricao.text.toString())
            dao.postUser(user)
            Toast.makeText(this, "Cadstro OK", Toast.LENGTH_SHORT).show()
            edtNome.text.clear()
            edtDescricao.text.clear()
        }

        fabList.setOnClickListener{
            val intent = Intent(this,ListaActivity::class.java)
            startActivity(intent)
        }

    }
}
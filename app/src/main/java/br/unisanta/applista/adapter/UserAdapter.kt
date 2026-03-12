package br.unisanta.applista.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.applista.R
import br.unisanta.applista.model.User

class UserAdapter(private val users: List<User>) : RecyclerView.Adapter<UserAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txvNomeContato: TextView = itemView.findViewById(R.id.txv_nome_contato)
        val txvDescricao: TextView = itemView.findViewById(R.id.txv_Descricao)
        val txvStatus: TextView = itemView.findViewById(R.id.txv_Marcar)
        val btnMarcar: Button = itemView.findViewById(R.id.btn_Marcar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return users.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val user = users[position]

        holder.txvNomeContato.text = user.name
        holder.txvDescricao.text = user.descricao
        holder.txvStatus.text = user.marcar


        holder.btnMarcar.setOnClickListener {
            if (user.marcar == "Pendente") {
                user.marcar = "Feito"
            } else {
                user.marcar = "Pendente"
            }


            notifyItemChanged(position)
        }
    }
}
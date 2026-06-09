package com.example.myapplicationproyecto

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplicationproyecto.databinding.ItemPostBinding

class MuroAdapter(private val posts: List<Post>)
    : RecyclerView.Adapter<MuroAdapter.MuroViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MuroViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return MuroViewHolder(
            layoutInflater.inflate(R.layout.item_post, parent, false)
        )
    }

    override fun getItemCount(): Int = posts.size

    override fun onBindViewHolder(holder: MuroViewHolder, position: Int) {
        holder.bind(posts[position], position)
    }

    class MuroViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val b = ItemPostBinding.bind(view)
        fun bind(post: Post, position: Int) {
            val numeroAnonimo = position + 1

            b.tvTituloPostItem.text = post.title
            b.tvAnonimoNombreItem.text = "Nabi $numeroAnonimo"
            b.tvContenidoPostItem.text = post.content

            itemView.setOnClickListener {
                val intent = Intent(itemView.context, DetalleMuroActivity::class.java)
                intent.putExtra("EXTRA_ID_POST", post.id)
                intent.putExtra("EXTRA_NUMERO_ANONIMO", numeroAnonimo)
                itemView.context.startActivity(intent)
            }
        }
    }
}
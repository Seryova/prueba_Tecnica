package com.example.login

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.login.databinding.ItemStatementBinding
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

class StatementAdapter : RecyclerView.Adapter<StatementAdapter.ViewHolder>() {

    private val items = mutableListOf<Statement>()

    @SuppressLint("NotifyDataSetChanged")
    fun submitList(newItems: List<Statement>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    class ViewHolder(val binding: ItemStatementBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStatementBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        val context = holder.itemView.context
        val isDebit = item.type.equals("DEBIT", ignoreCase = true)

        holder.binding.tvDescription.text = item.description
        holder.binding.tvDate.text = formatDate(item.date)

        val sign = if (isDebit) "-" else "+"
        holder.binding.tvAmount.text = "$sign $ ${formatAmount(item.amount)}"
        holder.binding.tvAmount.setTextColor(
            ContextCompat.getColor(context, if (isDebit) R.color.debit else R.color.credit)
        )
    }

    // "2019-12-20T12:07:32.000-0600"  ->  "20/12/2019 - 12:07"
    private fun formatDate(raw: String): String = try {
        val input = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US)
        val output = SimpleDateFormat("dd/MM/yyyy - HH:mm", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("GMT-06:00")
        }
        output.format(input.parse(raw)!!)
    } catch (e: Exception) {
        raw // si la fecha viene en otro formato, se muestra tal cual
    }

    // "2800.00"  ->  "2,800.00"
    private fun formatAmount(raw: String): String {
        val value = raw.toDoubleOrNull() ?: return raw
        return String.format(Locale.US, "%,.2f", value)
    }
}
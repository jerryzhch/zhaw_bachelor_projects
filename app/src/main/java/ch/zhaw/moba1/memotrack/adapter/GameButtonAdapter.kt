package ch.zhaw.moba1.memotrack.adapter


import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView
import ch.zhaw.moba1.memotrack.R


class GameButtonAdapter(data: Array<String>) :
    RecyclerView.Adapter<GameButtonAdapter.ViewHolder>() {
    private val mData: Array<String> = data

    // inflates the cell layout from xml when needed
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val mInflater: LayoutInflater = LayoutInflater.from(parent.context)
        val view: View = mInflater.inflate(R.layout.gamebutton_cell, parent, false)
        return ViewHolder(view)
    }

    // binds the data to the TextView in each cell
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.name.text = mData[position]
        Log.i("GameButtonAdapter", position.toString())
    }

    // total number of cells
    override fun getItemCount(): Int {
        return mData.size
    }

    class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
        val name: Button = itemView.findViewById(R.id.gameButton)
    }


}
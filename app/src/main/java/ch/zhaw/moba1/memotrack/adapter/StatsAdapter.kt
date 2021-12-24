package ch.zhaw.moba1.memotrack.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.annotation.NonNull
import androidx.recyclerview.widget.RecyclerView
import ch.zhaw.moba1.memotrack.R

class StatsAdapter internal constructor(context: Context?, data: MutableList<Pair<String, Long>>) :
    RecyclerView.Adapter<StatsAdapter.ViewHolder?>() {
    private val mData: List<Pair<String, Long>>
    private val buttonCollection: ArrayList<TextView>
    private val mInflater: LayoutInflater

    // inflates the cell layout from xml when needed
    @NonNull
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View = mInflater.inflate(R.layout.statsrow_cell, parent, false)
        return ViewHolder(view)
    }

    // binds the data to the TextView in each cell
    override fun onBindViewHolder(@NonNull holder: ViewHolder, position: Int) {
        holder.statsRowRank.text = (position + 1).toString()
        holder.statsRowPlayer.text = mData[position].first
        holder.statsRowAvgTime.text = mData[position].second.toString() + " ms"
    }

    // total number of cells
    override fun getItemCount(): Int {
        return mData.size
    }

    // stores and recycles views as they are scrolled off screen
    inner class ViewHolder internal constructor(itemView: View) : RecyclerView.ViewHolder(itemView),
        View.OnClickListener, View.OnLongClickListener {
        var statsRowPlayer: Button
        var statsRowRank: Button
        var statsRowAvgTime: Button

        init {
            statsRowPlayer = itemView.findViewById(R.id.player)
            statsRowRank = itemView.findViewById(R.id.rank)
            statsRowAvgTime = itemView.findViewById(R.id.avgTime)
        }

        override fun onClick(v: View?) {
            TODO("Not yet implemented")
        }

        override fun onLongClick(v: View?): Boolean {
            TODO("Not yet implemented")
        }

    }

    // data is passed into the constructor
    init {
        mInflater = LayoutInflater.from(context)
        mData = data
        buttonCollection = ArrayList(mData.size)
    }
}
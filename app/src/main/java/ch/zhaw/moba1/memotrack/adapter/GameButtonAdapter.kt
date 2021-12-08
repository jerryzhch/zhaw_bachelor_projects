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
import org.w3c.dom.Text


class GameButtonAdapter internal constructor(context: Context?, data: Array<String>) :
    RecyclerView.Adapter<GameButtonAdapter.ViewHolder?>() {
    private val mData: Array<String>
    val buttonCollection: ArrayList<TextView>
    private val mInflater: LayoutInflater
    private var mClickListener: ItemClickListener? = null

    // inflates the cell layout from xml when needed
    @NonNull
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view: View = mInflater.inflate(R.layout.gamebutton_cell, parent, false)
        return ViewHolder(view)
    }

    // binds the data to the TextView in each cell
    override fun onBindViewHolder(@NonNull holder: ViewHolder, position: Int) {
        holder.gameButton.setText(mData[position])
        //holder.onClick(holder.itemView)
    }

    // total number of cells
    override fun getItemCount(): Int {
        return mData.size
    }

    // stores and recycles views as they are scrolled off screen
    inner class ViewHolder internal constructor(itemView: View) : RecyclerView.ViewHolder(itemView),
        View.OnClickListener, View.OnLongClickListener {
        var gameButton: Button

        init {
            gameButton = itemView.findViewById(R.id.gameButton)
            gameButton.setOnClickListener(this)
            gameButton.setOnLongClickListener(this)
            buttonCollection.add(gameButton)
        }

        override fun onClick(view: View?) {
            mClickListener!!.onItemClick(view, adapterPosition, gameButton)
        }

        override fun onLongClick(view: View?): Boolean {
            mClickListener!!.onItemLongClick(view, adapterPosition, gameButton)
            return false;
        }
    }

    // convenience method for getting data at click position
    fun getItem(id: Int): String {
        return mData[id]
    }

    // allows clicks events to be caught
    fun setClickListener(itemClickListener: ItemClickListener) {
        mClickListener = itemClickListener
    }

    // parent activity will implement this method to respond to click events
    interface ItemClickListener {
        fun onItemClick(view: View?, position: Int, gameButton: TextView)
        fun onItemLongClick(view: View?, position: Int, gameButton: TextView)
    }

    // data is passed into the constructor
    init {
        mInflater = LayoutInflater.from(context)
        mData = data
        buttonCollection = ArrayList(mData.size)
    }
}
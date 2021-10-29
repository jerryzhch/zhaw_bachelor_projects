package ch.zhaw.moba1.listview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import ch.zhaw.moba1.listview.databinding.StockCellBinding

class StockAdapter(var persons: MutableList<Stock>,
                    val context : Context
) : BaseAdapter() {
    var layoutInflater: LayoutInflater
    private var _binding: StockCellBinding? = null
    private val binding get() = _binding!!
    private var bindings = mutableMapOf<View, StockCellBinding>()

    init {
        layoutInflater = LayoutInflater.from(context)
    }

    override fun getCount(): Int { //number of elements to display
        return persons.size
    }

    override fun getItem(index: Int): Stock { //item at index
        return persons.get(index)
    }

    override fun getItemId(index: Int): Long { //itemId for index
        return index.toLong()
    }

    override fun getView(
        index: Int, oldView: View?,
        viewGroup: ViewGroup?
    ): View {
        var view: View
        if (oldView == null) { //check if we get a view to recycle
            _binding = StockCellBinding.inflate(
                layoutInflater,
                viewGroup, false
            )
            view = binding.root;bindings[binding.root] = binding
        } else { //if yes, use the oldview
            view = oldView
            _binding = bindings[view]
        }
        val person = getItem(index) //get the data for this index
        binding.name.text = person.name
        binding.value.text = person.value.toString()
        return view
    }
}
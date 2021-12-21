package com.example.stockapp

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.beust.klaxon.Klaxon
import com.example.stockapp.databinding.ActivityMainBinding
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var adapter: StockAdapter
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        adapter = StockAdapter(mutableListOf(), baseContext)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        loadStockAdapterDataIfExists()

        binding.buttonAdd.setOnClickListener {
            val symbol = binding.inputSymbol.text.toString().uppercase(Locale.getDefault())
            val requestQueue = Volley.newRequestQueue(this)
            val url = "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=$symbol&apikey=REDACTED_API_KEY"

            val request = StringRequest(Request.Method.GET, url, { response ->
                try {
                    val result = Klaxon().parse<StockKlaxonBase>(response)
                    addStock(result!!.globalQuote)
                    saveStockToSharedPreferences(result.globalQuote)
                } catch (e: Exception) {
                    Toast.makeText(this, "Invalid symbol", Toast.LENGTH_LONG).show()
                }
            }, {
                Toast.makeText(this, "Stock could not be fetched", Toast.LENGTH_LONG).show()
            })
            requestQueue.add(request)
        }
    }

    private fun addStock(stock: Stock) {
        adapter.addStock(stock)
        binding.stockList.adapter = adapter
    }

    private fun loadStockAdapterDataIfExists() {
        val savedStocks = this.getSharedPreferences("stockAppStocks", Context.MODE_PRIVATE)
        val loadedStocks = mutableListOf<Stock>()
        if(savedStocks.all?.isNotEmpty() == true) {
            savedStocks.all?.forEach {
               loadedStocks.add(Stock(it.key, it.value as String))
            }
            adapter = StockAdapter(loadedStocks, baseContext)
            binding.stockList.adapter = adapter
        }
    }

    private fun saveStockToSharedPreferences(stockToSave: Stock) {
        val savedStocks = this.getSharedPreferences("stockAppStocks", Context.MODE_PRIVATE)
        val editor = savedStocks.edit()

        editor.putString(stockToSave.symbol, stockToSave.price)
        editor.apply()
    }
}
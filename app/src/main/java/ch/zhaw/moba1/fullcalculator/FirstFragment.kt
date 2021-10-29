package ch.zhaw.moba1.fullcalculator

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import ch.zhaw.moba1.fullcalculator.databinding.FragmentFirstBinding
import net.objecthunter.exp4j.Expression
import net.objecthunter.exp4j.ExpressionBuilder


/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private var numberPresed: Boolean = false;
    private var calculateQuery: String = "";

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val numbersButton = mutableListOf<Button>(
            binding.number0,
            binding.number01,
            binding.number02,
            binding.number03,
            binding.number04,
            binding.number05,
            binding.number06,
            binding.number07,
            binding.number08,
            binding.number09,
        )
        for (i in 0 until numbersButton.size) {
            numbersButton[i].setOnClickListener {
                if (!numberPresed )
                    emptyResult();
                numberPresed = true;
                appendingToResult((i).toString())
                calculateQuery += (i).toString();
            }
        }
        binding.clear.setOnClickListener {
            binding.result.text = "";
            calculateQuery = "";
        }

        binding.divide.setOnClickListener {
            if (numberPresed) {
                numberPresed = false;
                appendingToResult("/")
                calculateQuery += "/";
            }
        }
        binding.minus.setOnClickListener {

            numberPresed = false;
            appendingToResult("-")
            calculateQuery += "-";

        }
        binding.plus.setOnClickListener {
            if (numberPresed) {
                numberPresed = false;
                appendingToResult("+")
                calculateQuery += "+";
            }
        }
        binding.multiply.setOnClickListener {
            if (numberPresed) {
                numberPresed = false;
                appendingToResult("*")
                calculateQuery += "*";
            }
        }

        binding.equals.setOnClickListener {
            val e = ExpressionBuilder(calculateQuery)
                .build()
            val result = e.evaluate()
            binding.result.text = result.toString()
            numberPresed = true;
            calculateQuery = result.toString()
        }
    }

    private fun emptyResult() {
        binding.result.text = "";
    }

    private fun appendingToResult(s: String) {
        binding.result.text = binding.result.text.toString() + s
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
package com.example.numberlist
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    private lateinit var edtNumber: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var lvResult: ListView
    private lateinit var tvEmpty: TextView
    private lateinit var adapter: ArrayAdapter<Int>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Ánh xạ view
        edtNumber = findViewById(R.id.edtNumber)
        radioGroup = findViewById(R.id.radioGroup)
        lvResult = findViewById(R.id.lvResult)
        tvEmpty = findViewById(R.id.tvEmpty)
        // Adapter cho ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf())
        lvResult.adapter = adapter
        // Khi nhập số -> cập nhật danh sách
        edtNumber.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = updateList()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
        // Khi chọn loại số -> cập nhật danh sách
        radioGroup.setOnCheckedChangeListener { _, _ -> updateList() }
    }
    private fun updateList() {
        val n = edtNumber.text.toString().toIntOrNull() ?: 0
        if (n <= 1) {
            adapter.clear()
            tvEmpty.text = "Không có số nào thỏa mãn"
            tvEmpty.visibility = TextView.VISIBLE
            return
        }
        val list = (1 until n).filter { checkType(it) }
        adapter.clear()
        if (list.isEmpty()) {
            tvEmpty.text = "Không có số nào thỏa mãn"
            tvEmpty.visibility = TextView.VISIBLE
        } else {
            tvEmpty.visibility = TextView.GONE
            adapter.addAll(list)
        }
    }
    private fun checkType(x: Int): Boolean {
        return when (radioGroup.checkedRadioButtonId) {
            R.id.rOdd -> x % 2 != 0
            R.id.rEven -> x % 2 == 0
            R.id.rPrime -> isPrime(x)
            R.id.rPerfect -> isPerfect(x)
            R.id.rSquare -> isSquare(x)
            R.id.rFibo -> isFibo(x)
            else -> false
        }
    }
    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }
    private fun isPerfect(n: Int): Boolean {
        if (n <= 1) return false
        var sum = 1
        for (i in 2..n / 2) {
            if (n % i == 0) sum += i
        }
        return sum == n
    }
    private fun isSquare(n: Int): Boolean {
        val s = Math.sqrt(n.toDouble()).toInt()
        return s * s == n
    }
    private fun isFibo(n: Int): Boolean {
        fun isPerfectSquare(x: Int): Boolean {
            val s = Math.sqrt(x.toDouble()).toInt()
            return s * s == x
        }
        return isPerfectSquare(5 * n * n + 4) || isPerfectSquare(5 * n * n - 4)
    }
}

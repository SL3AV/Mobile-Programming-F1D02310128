package nanang.riski.tugaskuliahpember

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputnama = findViewById<TextInputEditText>(R.id.inputnama)
        val btnhelo = findViewById<Button>(R.id.btnhelo)
        val textView4 = findViewById<TextView>(R.id.textView4)

        btnhelo.setOnClickListener {

            val str = inputnama.text.toString()

            textView4.text = "Halo $str"

        }
    }
}
package com.example.tradingai

import android.os.Bundle
import android.graphics.Color
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root=LinearLayout(this).apply {
            orientation=LinearLayout.VERTICAL
            setPadding(28,28,28,28)
        }
        fun label(t:String,size:Float=18f)=TextView(this).apply {
            text=t; textSize=size; setTextColor(Color.BLACK)
            setPadding(0,10,0,10)
        }
        root.addView(label("TRADING AI",30f))
        root.addView(label("WAITING FOR MT5",24f))
        root.addView(label("BALANCE: --"))
        root.addView(label("EQUITY: --"))
        root.addView(label("SIGNAL: WAITING",24f))
        root.addView(label("TRADES PER SIGNAL: 3"))
        root.addView(label("AUTO LOT: ON"))
        root.addView(Button(this).apply { text="START ROBOT" })
        root.addView(Button(this).apply { text="STOP ROBOT" })
        root.addView(Button(this).apply { text="CLOSE ALL TRADES" })
        root.addView(EditText(this).apply { hint="Ask the AI about the robot or signal..." })
        root.addView(Button(this).apply { text="ASK AI" })
        setContentView(root)
    }
}

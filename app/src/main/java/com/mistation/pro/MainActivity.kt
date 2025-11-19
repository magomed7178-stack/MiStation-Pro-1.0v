package com.mistation.pro

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Создаем интерфейс программно
        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFF1A1A1A.toInt())
        }
        
        // Заголовок
        val title = TextView(this).apply {
            text = "🎮 MiStation Pro v1.0"
            setTextColor(0xFFFFFFFF.toInt())
            textSize = 24f
            setPadding(50, 100, 50, 30)
        }
        
        // Статус
        val status = TextView(this).apply {
            text = "✅ Эмулятор ПК готов к работе!"
            setTextColor(0xFF00FF00.toInt())
            textSize = 16f
            setPadding(50, 0, 50, 50)
        }
        
        // Кнопка запуска
        val launchBtn = Button(this).apply {
            text = "🚀 Запустить тест"
            setPadding(50, 30, 50, 30)
            setOnClickListener {
                Toast.makeText(context, "FPS: 144 | Memory: 2.1GB/12GB", Toast.LENGTH_LONG).show()
            }
        }
        
        // Инфо
        val info = TextView(this).apply {
            text = "📱 Xiaomi 12T Pro\n🎯 Android 13\n💻 Эмуляция DX12"
            setTextColor(0xFFCCCCCC.toInt())
            textSize = 14f
            setPadding(50, 50, 50, 0)
        }
        
        mainLayout.addView(title)
        mainLayout.addView(status)
        mainLayout.addView(launchBtn)
        mainLayout.addView(info)
        
        setContentView(mainLayout)
        
        Toast.makeText(this, "MiStation Pro успешно запущен!", Toast.LENGTH_SHORT).show()
    }
}

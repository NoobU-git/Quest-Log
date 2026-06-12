package com.NoobUProject.questlog

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.PriorityQueue

class MainActivity : AppCompatActivity() {

    private val questQueue = PriorityQueue(QuestComparator())
    private lateinit var questAdapter: QuestAdapter
    private var questIdCounter = 1

    private lateinit var tvEmptyState: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etQuestTitle = findViewById<EditText>(R.id.etQuestTitle)
        val etDeadline = findViewById<EditText>(R.id.etDeadline)
        val btnAddQuest = findViewById<Button>(R.id.btnAddQuest)
        val rvQuests = findViewById<RecyclerView>(R.id.rvQuests)
        val rgPriority = findViewById<RadioGroup>(R.id.rgPriority)
        tvEmptyState = findViewById(R.id.tvEmptyState)

        // Menerima aksi hapus dari Adapter
        questAdapter = QuestAdapter(emptyList()) { questToDelete ->
            // Menghapus Quest dari antrean algoritma
            questQueue.remove(questToDelete)
            // Memperbarui UI dan Menyimpan perubahan ke memori
            refreshAndSaveData()
            Toast.makeText(this, "Quest dihapus", Toast.LENGTH_SHORT).show()
        }

        rvQuests.layoutManager = LinearLayoutManager(this)
        rvQuests.adapter = questAdapter

        loadData()

        btnAddQuest.setOnClickListener {
            val title = etQuestTitle.text.toString()
            val deadlineInput = etDeadline.text.toString()
            val selectedOptionId = rgPriority.checkedRadioButtonId

            var isImportant = false
            var isUrgent = false

            when (selectedOptionId) {
                R.id.rbQ1 -> { isImportant = true; isUrgent = true }
                R.id.rbQ2 -> { isImportant = true; isUrgent = false }
                R.id.rbQ3 -> { isImportant = false; isUrgent = true }
                R.id.rbQ4 -> { isImportant = false; isUrgent = false }
            }

            if (title.isBlank()) {
                Toast.makeText(this, "Judul Quest tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var timestamp = System.currentTimeMillis()
            val displayDeadline = if (deadlineInput.isNotBlank()) deadlineInput else "Tidak ditentukan"

            if (deadlineInput.isNotBlank()) {
                try {
                    val sdf = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                    val date = sdf.parse(deadlineInput)
                    if (date != null) timestamp = date.time
                } catch (e: Exception) {}
            }

            val newQuest = Quest(
                id = questIdCounter++,
                title = title,
                isImportant = isImportant,
                isUrgent = isUrgent,
                deadline = timestamp,
                deadlineText = displayDeadline
            )

            questQueue.add(newQuest)
            refreshAndSaveData()
            etQuestTitle.text.clear()
            etDeadline.text.clear()
            rgPriority.check(R.id.rbQ1)

            Toast.makeText(this, "Quest Ditambahkan!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun refreshAndSaveData() {
        val sortedList = questQueue.sortedWith(QuestComparator())
        questAdapter.updateData(sortedList)

        if (questQueue.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
        } else {
            tvEmptyState.visibility = View.GONE
        }

        val sharedPreferences = getSharedPreferences("QuestLogPrefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        val gson = Gson()
        val jsonString = gson.toJson(sortedList)

        editor.putString("saved_quest", jsonString)
        editor.putInt("id_counter_state", questIdCounter)
        editor.apply()
    }
    private fun loadData() {
        val sharedPreferences = getSharedPreferences("QuestLogPrefs", Context.MODE_PRIVATE)
        val jsonString = sharedPreferences.getString("saved_quest", "[]")
        val gson = Gson()

        val type = object : TypeToken<List<Quest>>() {}.type
        val savedList: List<Quest> = gson.fromJson(jsonString, type)

        questQueue.clear()
        questQueue.addAll(savedList)

        questIdCounter = sharedPreferences.getInt("id_counter_state", 1)

        val sortedList = questQueue.sortedWith(QuestComparator())
        questAdapter.updateData(sortedList)

        if (questQueue.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
        } else {
            tvEmptyState.visibility = View.GONE
        }
    }
}
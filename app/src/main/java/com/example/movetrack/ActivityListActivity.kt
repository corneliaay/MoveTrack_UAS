
package com.example.movetrack

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.card.MaterialCardView

// MODEL DATA AKTIVITAS
data class ActivityItem(
    val title: String,
    val type: String,
    val date: String,
    val time: String,
    val duration: Int,
    val intensity: String,
    val icon: String
)

class ActivityListActivity : AppCompatActivity() {

    private lateinit var searchInput: EditText
    private lateinit var typeSpinner: Spinner
    private lateinit var intensitySpinner: Spinner
    private lateinit var listContainer: LinearLayout
    private lateinit var tvCount: TextView

    // DATA SIMULASI
    private val activityItems = listOf(

        ActivityItem(
            "Morning Walk", "Walking",
            "10 Dec 2026", "07:15",
            30, "Low", "🚶"
        ),

        ActivityItem(
            "Yoga Session", "Yoga",
            "09 Dec 2026", "17:30",
            45, "Low", "🧘"
        ),

        ActivityItem(
            "Evening Cycling", "Cycling",
            "08 Dec 2026", "16:20",
            40, "Moderate", "🚴"
        ),

        ActivityItem(
            "Easy Run", "Running",
            "07 Dec 2026", "06:45",
            25, "High", "🏃"
        ),

        ActivityItem(
            "Park Walk", "Walking",
            "06 Dec 2026", "07:00",
            35, "Moderate", "🚶"
        ),

        ActivityItem(
            "Stretch & Yoga", "Yoga",
            "05 Dec 2026", "18:00",
            20, "Low", "🧘"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_list)

        // MENGHUBUNGKAN XML DENGAN KOTLIN
        searchInput = findViewById(R.id.etSearchActivity)
        typeSpinner = findViewById(R.id.spinnerActivityType)
        intensitySpinner = findViewById(R.id.spinnerIntensity)
        listContainer = findViewById(R.id.activityListContainer)
        tvCount = findViewById(R.id.tvActivityListCount)

        setupSpinner()
        setupSearch()
        setupBackButton()

        renderActivities()
    }

    // MENYIAPKAN PILIHAN FILTER
    private fun setupSpinner() {

        val typeOptions = listOf(
            "All types",
            "Walking",
            "Running",
            "Cycling",
            "Yoga"
        )

        val intensityOptions = listOf(
            "All intensity",
            "Low",
            "Moderate",
            "High"
        )

        val typeAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            typeOptions
        )

        typeAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        val intensityAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            intensityOptions
        )

        intensityAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        typeSpinner.adapter = typeAdapter
        intensitySpinner.adapter = intensityAdapter

        val filterListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    renderActivities()
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) {
                }
            }

        typeSpinner.onItemSelectedListener = filterListener
        intensitySpinner.onItemSelectedListener = filterListener
    }

    // FITUR PENCARIAN
    private fun setupSearch() {

        searchInput.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    renderActivities()
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )
    }

    // TOMBOL KEMBALI
    private fun setupBackButton() {

        findViewById<TextView>(R.id.btnBack)
            .setOnClickListener {
                finish()
            }
    }

    // MENAMPILKAN DAN MEMFILTER AKTIVITAS
    private fun renderActivities() {

        val keyword = searchInput.text.toString()
            .trim()
            .lowercase()

        val selectedType =
            typeSpinner.selectedItem?.toString() ?: "All types"

        val selectedIntensity =
            intensitySpinner.selectedItem?.toString()
                ?: "All intensity"

        val filteredItems = activityItems.filter { item ->

            val matchesSearch =
                item.title.lowercase().contains(keyword) ||
                        item.type.lowercase().contains(keyword)

            val matchesType =
                selectedType == "All types" ||
                        item.type == selectedType

            val matchesIntensity =
                selectedIntensity == "All intensity" ||
                        item.intensity == selectedIntensity

            matchesSearch && matchesType && matchesIntensity
        }

        listContainer.removeAllViews()

        tvCount.text = "${filteredItems.size} records"

        if (filteredItems.isEmpty()) {

            val emptyText = TextView(this).apply {
                text = "No activities found.\nTry another keyword or filter."
                textSize = 14f
                gravity = Gravity.CENTER
                setTextColor(
                    ContextCompat.getColor(
                        this@ActivityListActivity,
                        R.color.muted
                    )
                )
                setPadding(20, 40, 20, 40)
            }

            listContainer.addView(emptyText)
            return
        }

        filteredItems.forEach { item ->
            listContainer.addView(createActivityCard(item))
        }
    }

    // MEMBUAT KARTU AKTIVITAS
    private fun createActivityCard(item: ActivityItem): View {

        val card = MaterialCardView(this).apply {

            radius = dp(18).toFloat()
            cardElevation = dp(2).toFloat()

            setCardBackgroundColor(
                ContextCompat.getColor(
                    this@ActivityListActivity,
                    R.color.white
                )
            )

            strokeWidth = dp(1)

            setStrokeColor(
                ContextCompat.getColor(
                    this@ActivityListActivity,
                    R.color.line
                )
            )

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = dp(12)
            }

            setOnClickListener {
                Toast.makeText(
                    this@ActivityListActivity,
                    item.title,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL

            setPadding(
                dp(14),
                dp(15),
                dp(14),
                dp(15)
            )
        }

        // ICON AKTIVITAS
        val icon = TextView(this).apply {

            text = item.icon
            textSize = 22f
            gravity = Gravity.CENTER

            setBackgroundResource(
                when (item.type) {
                    "Walking" -> R.drawable.bg_icon_mint
                    "Running" -> R.drawable.bg_icon_pink
                    "Cycling" -> R.drawable.bg_icon_blue
                    else -> R.drawable.bg_icon_orange
                }
            )

            layoutParams = LinearLayout.LayoutParams(
                dp(48),
                dp(48)
            )
        }

        // INFORMASI AKTIVITAS
        val details = LinearLayout(this).apply {

            orientation = LinearLayout.VERTICAL

            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
            ).apply {
                marginStart = dp(12)
            }
        }

        val title = TextView(this).apply {

            text = item.title
            textSize = 14f

            setTextColor(
                ContextCompat.getColor(
                    this@ActivityListActivity,
                    R.color.ink
                )
            )

            setTypeface(
                null,
                android.graphics.Typeface.BOLD
            )
        }

        val subtitle = TextView(this).apply {

            text = "${item.type} • ${item.date} • ${item.time}"
            textSize = 10f

            setTextColor(
                ContextCompat.getColor(
                    this@ActivityListActivity,
                    R.color.muted
                )
            )

            setPadding(0, dp(5), 0, dp(7))
        }

        val intensity = TextView(this).apply {

            text = item.intensity
            textSize = 10f

            setTextColor(
                ContextCompat.getColor(
                    this@ActivityListActivity,
                    R.color.purple_primary
                )
            )

            setBackgroundResource(R.drawable.bg_pill)

            setPadding(
                dp(9),
                dp(5),
                dp(9),
                dp(5)
            )
        }

        // DURASI
        val duration = TextView(this).apply {

            text = "${item.duration} min"
            textSize = 12f

            setTextColor(
                ContextCompat.getColor(
                    this@ActivityListActivity,
                    R.color.purple_primary
                )
            )

            setTypeface(
                null,
                android.graphics.Typeface.BOLD
            )

            gravity = Gravity.END
        }

        details.addView(title)
        details.addView(subtitle)
        details.addView(intensity)

        row.addView(icon)
        row.addView(details)
        row.addView(duration)

        card.addView(row)

        return card
    }

    // KONVERSI DP
    private fun dp(value: Int): Int {
        return (
                value * resources.displayMetrics.density
                ).toInt()
    }
}

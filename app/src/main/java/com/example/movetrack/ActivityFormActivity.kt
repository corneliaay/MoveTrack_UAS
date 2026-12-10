
package com.example.movetrack

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ActivityFormActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etDuration: EditText
    private lateinit var etNotes: EditText

    private lateinit var spType: Spinner
    private lateinit var spIntensity: Spinner

    private lateinit var btnDate: MaterialButton
    private lateinit var btnTime: MaterialButton
    private lateinit var btnSave: MaterialButton

    private var selectedDate = Calendar.getInstance()
    private var selectedHour = selectedDate.get(Calendar.HOUR_OF_DAY)
    private var selectedMinute = selectedDate.get(Calendar.MINUTE)

    private var isEditMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_form)

        initializeViews()
        setupSpinners()
        setupDatePicker()
        setupTimePicker()
        setupBackButton()
        checkEditMode()
        setupSaveButton()
    }

    // MENGHUBUNGKAN XML DENGAN KOTLIN
    private fun initializeViews() {

        etName = findViewById(R.id.etActivityName)
        etDuration = findViewById(R.id.etDuration)
        etNotes = findViewById(R.id.etNotes)

        spType = findViewById(R.id.spFormActivityType)
        spIntensity = findViewById(R.id.spFormIntensity)

        btnDate = findViewById(R.id.btnSelectDate)
        btnTime = findViewById(R.id.btnSelectTime)
        btnSave = findViewById(R.id.btnSaveActivity)
    }

    // PILIHAN JENIS AKTIVITAS DAN INTENSITAS
    private fun setupSpinners() {

        val activityTypes = listOf(
            "Walking",
            "Running",
            "Cycling",
            "Yoga"
        )

        val intensities = listOf(
            "Low",
            "Moderate",
            "High"
        )

        val typeAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            activityTypes
        )

        typeAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        val intensityAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            intensities
        )

        intensityAdapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spType.adapter = typeAdapter
        spIntensity.adapter = intensityAdapter
    }

    // MEMILIH TANGGAL
    private fun setupDatePicker() {

        updateDateText()

        btnDate.setOnClickListener {

            val year = selectedDate.get(Calendar.YEAR)
            val month = selectedDate.get(Calendar.MONTH)
            val day = selectedDate.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->

                    selectedDate.set(
                        selectedYear,
                        selectedMonth,
                        selectedDay
                    )

                    updateDateText()
                },
                year,
                month,
                day
            ).show()
        }
    }

    private fun updateDateText() {

        val format = SimpleDateFormat(
            "dd MMM yyyy",
            Locale("id", "ID")
        )

        btnDate.text = format.format(selectedDate.time)
    }

    // MEMILIH JAM
    private fun setupTimePicker() {

        updateTimeText()

        btnTime.setOnClickListener {

            TimePickerDialog(
                this,
                { _, hour, minute ->

                    selectedHour = hour
                    selectedMinute = minute

                    updateTimeText()
                },
                selectedHour,
                selectedMinute,
                true
            ).show()
        }
    }

    private fun updateTimeText() {

        val time = String.format(
            Locale.getDefault(),
            "%02d:%02d",
            selectedHour,
            selectedMinute
        )

        btnTime.text = time
    }

    // KEMBALI KE HALAMAN SEBELUMNYA
    private fun setupBackButton() {

        findViewById<TextView>(R.id.btnBackForm)
            .setOnClickListener {
                finish()
            }
    }

    // MODE EDIT
    private fun checkEditMode() {

        isEditMode = intent.getBooleanExtra(
            "isEditMode",
            false
        )

        if (isEditMode) {

            findViewById<TextView>(R.id.tvFormTitle)
                .text = "Edit Activity"

            btnSave.text = "Update Activity"

            etName.setText(
                intent.getStringExtra("activityName") ?: ""
            )

            etDuration.setText(
                intent.getIntExtra("duration", 0)
                    .takeIf { it > 0 }
                    ?.toString() ?: ""
            )

            etNotes.setText(
                intent.getStringExtra("notes") ?: ""
            )

            val type = intent.getStringExtra("activityType")
            val intensity = intent.getStringExtra("intensity")

            setSpinnerSelection(spType, type)
            setSpinnerSelection(spIntensity, intensity)

            intent.getStringExtra("date")?.let { date ->
                try {
                    val format = SimpleDateFormat(
                        "dd MMM yyyy",
                        Locale("id", "ID")
                    )

                    val parsedDate = format.parse(date)

                    if (parsedDate != null) {
                        selectedDate.time = parsedDate
                        updateDateText()
                    }
                } catch (_: Exception) {
                    // Gunakan tanggal hari ini jika format tidak sesuai.
                }
            }

            intent.getStringExtra("time")?.let { time ->
                val parts = time.split(":")

                if (parts.size == 2) {
                    selectedHour = parts[0].toIntOrNull() ?: selectedHour
                    selectedMinute = parts[1].toIntOrNull() ?: selectedMinute
                    updateTimeText()
                }
            }
        }
    }

    private fun setSpinnerSelection(
        spinner: Spinner,
        value: String?
    ) {
        if (value == null) return

        for (index in 0 until spinner.count) {
            if (spinner.getItemAtPosition(index).toString() == value) {
                spinner.setSelection(index)
                break
            }
        }
    }

    // VALIDASI DAN SIMPAN DATA
    private fun setupSaveButton() {

        btnSave.setOnClickListener {

            val name = etName.text.toString().trim()
            val durationText = etDuration.text.toString().trim()
            val notes = etNotes.text.toString().trim()

            if (name.isEmpty()) {
                etName.error = "Activity name is required"
                etName.requestFocus()
                return@setOnClickListener
            }

            if (durationText.isEmpty()) {
                etDuration.error = "Duration is required"
                etDuration.requestFocus()
                return@setOnClickListener
            }

            val duration = durationText.toIntOrNull()

            if (duration == null || duration <= 0) {
                etDuration.error = "Enter a valid duration"
                etDuration.requestFocus()
                return@setOnClickListener
            }

            val activityData = intent.apply {
                putExtra("activityName", name)
                putExtra(
                    "activityType",
                    spType.selectedItem.toString()
                )
                putExtra(
                    "date",
                    btnDate.text.toString()
                )
                putExtra(
                    "time",
                    btnTime.text.toString()
                )
                putExtra("duration", duration)
                putExtra(
                    "intensity",
                    spIntensity.selectedItem.toString()
                )
                putExtra("notes", notes)
            }

            setResult(RESULT_OK, activityData)

            val message = if (isEditMode) {
                "Activity updated successfully"
            } else {
                "Activity saved successfully"
            }

            Toast.makeText(
                this,
                message,
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}

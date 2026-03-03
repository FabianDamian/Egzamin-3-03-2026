package com.example.wizyty; // Zmienione na poprawne dla Twojej ścieżki

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String selectedAnimal = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicjalizacja widoków
        EditText ownerEdit = findViewById(R.id.ownerEdit);
        EditText purposeEdit = findViewById(R.id.purposeEdit);
        TextView ageText = findViewById(R.id.ageText);
        TextView resultText = findViewById(R.id.resultText);
        SeekBar seekBar = findViewById(R.id.seekBar);
        ListView listView = findViewById(R.id.listView);
        TimePicker timePicker = findViewById(R.id.timePicker);
        Button button = findViewById(R.id.button);

        // Ustawienie formatu 24h dla TimePickera
        timePicker.setIs24HourView(true);

        String[] animals = {"Pies", "Kot", "Świnka morska"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_single_choice, animals);
        listView.setAdapter(adapter);
        listView.setChoiceMode(AbsListView.CHOICE_MODE_SINGLE);

        // Logika wyboru zwierzęcia i zmiany zakresu SeekBar
        listView.setOnItemClickListener((parent, view, position, id) -> {
            selectedAnimal = animals[position];
            if (selectedAnimal.equals("Pies")) {
                seekBar.setMax(18);
            } else if (selectedAnimal.equals("Kot")) {
                seekBar.setMax(20);
            } else {
                seekBar.setMax(9);
            }
            seekBar.setProgress(0); // Resetuj suwak przy zmianie zwierzęcia
            ageText.setText("Wiek: 0");
        });

        // Obsługa suwaka wieku
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                ageText.setText("Wiek: " + progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Przyciski zapisu/wyświetlenia
        button.setOnClickListener(v -> {
            if (selectedAnimal.isEmpty()) {
                Toast.makeText(this, "Wybierz najpierw zwierzę!", Toast.LENGTH_SHORT).show();
                return;
            }

            String hour = String.valueOf(timePicker.getHour());
            String minute = String.format("%02d", timePicker.getMinute()); // Formatowanie minut (05 zamiast 5)

            String result = "Umówiono: " + ownerEdit.getText().toString() + "\n"
                    + "Pacjent: " + selectedAnimal + ", " + ageText.getText().toString() + "\n"
                    + "Cel: " + purposeEdit.getText().toString() + "\n"
                    + "Godzina: " + hour + ":" + minute;

            resultText.setText(result);
        });
    }
}
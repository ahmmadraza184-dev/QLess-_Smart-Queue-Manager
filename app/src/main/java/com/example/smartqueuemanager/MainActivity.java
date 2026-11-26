package com.example.smartqueuemanager;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.LinkedList;
import java.util.Queue;

public class MainActivity extends AppCompatActivity {

    private TextView tvCurrentToken, tvQueueCount, tvQueueList;
    private EditText etCustomerName;
    private Button btnGenerateToken, btnCallNext;

    private final Queue<String> tokenQueue = new LinkedList<>();
    private int tokenCounter = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCurrentToken = findViewById(R.id.tvCurrentToken);
        etCustomerName = findViewById(R.id.etCustomerName);
        btnGenerateToken = findViewById(R.id.btnGenerateToken);
        btnCallNext = findViewById(R.id.btnCallNext);
        tvQueueCount = findViewById(R.id.tvQueueCount);
        tvQueueList = findViewById(R.id.tvQueueList);

        btnGenerateToken.setOnClickListener(v -> {
            String name = etCustomerName.getText().toString().trim();
            if (name.isEmpty()) {
                name = "Guest";
            }
            String tokenEntry = "T-" + tokenCounter++ + " (" + name + ")";
            tokenQueue.add(tokenEntry);
            etCustomerName.setText("");
            updateQueueDisplay();
            Toast.makeText(this, "Added: " + tokenEntry, Toast.LENGTH_SHORT).show();
        });

        btnCallNext.setOnClickListener(v -> {
            if (tokenQueue.isEmpty()) {
                tvCurrentToken.setText("None");
                Toast.makeText(this, "No tokens waiting in queue", Toast.LENGTH_SHORT).show();
            } else {
                String nextToken = tokenQueue.poll();
                tvCurrentToken.setText(nextToken);
                updateQueueDisplay();
            }
        });

        updateQueueDisplay();
    }

    private void updateQueueDisplay() {
        tvQueueCount.setText("Waiting in Queue: " + tokenQueue.size());

        if (tokenQueue.isEmpty()) {
            tvQueueList.setText("Queue is empty");
            return;
        }

        StringBuilder builder = new StringBuilder();
        int position = 1;
        for (String item : tokenQueue) {
            builder.append(position++).append(". ").append(item).append("\n");
        }
        tvQueueList.setText(builder.toString().trim());
    }
}
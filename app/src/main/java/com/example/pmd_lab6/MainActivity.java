package com.example.pmd_lab6;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity implements CustomDialogFragment.CustomDialogListener {

    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewResult = findViewById(R.id.textViewResult);
        Button buttonShowDialog = findViewById(R.id.buttonShowDialog);

        buttonShowDialog.setOnClickListener(v -> showCustomDialog());
    }

    private void showCustomDialog() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        CustomDialogFragment dialogFragment = new CustomDialogFragment();
        dialogFragment.setCustomDialogListener(this);
        dialogFragment.show(fragmentManager, "custom_dialog");
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onTextEntered(String text) {
        if (text.isEmpty()) {
            textViewResult.setText(R.string.u_aint_enter_ur_name);
        } else {
            textViewResult.setText(getString(R.string.hello_w_comma) + text);
        }
    }

    @Override
    public void onExitApp() {
        finish();
    }
}
package com.example.pmd_lab6;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class CustomDialogFragment extends DialogFragment {

    private EditText editTextName;

    public interface CustomDialogListener {
        void onTextEntered(String text);

        void onExitApp();
    }

    private CustomDialogListener listener;

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.dialog_layout, null);

        editTextName = view.findViewById(R.id.editTextName);

        builder.setView(view)
                .setTitle(R.string.data_entry)
                .setPositiveButton(R.string.send_name, (dialog, id) -> {
                    if (listener != null) {
                        String text = editTextName.getText().toString();
                        listener.onTextEntered(text);
                    }
                })
                .setNeutralButton(R.string.close, (dialog, id) -> {
                    dialog.dismiss();
                })
                .setNegativeButton(R.string.exit, (dialog, id) -> {
                    if (listener != null) {
                        listener.onExitApp();
                    }
                });

        return builder.create();
    }

    public void setCustomDialogListener(CustomDialogListener listener) {
        this.listener = listener;
    }
}

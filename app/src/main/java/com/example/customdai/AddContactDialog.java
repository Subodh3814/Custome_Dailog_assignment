package com.example.customdai;


import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

public class AddContactDialog extends Dialog {

    EditText etName, etPhone;
    Button btnSave, btnCancel;

    OnContactAddedListener listener;

    public interface OnContactAddedListener {
        void onContactAdded(String name, String phone);
    }

    public AddContactDialog(@NonNull Context context,
                            OnContactAddedListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_add_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if(name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(getContext(),
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            listener.onContactAdded(name, phone);

            dismiss();
        });

        btnCancel.setOnClickListener(v -> dismiss());
    }
}
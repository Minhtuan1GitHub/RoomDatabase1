package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public abstract class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private AppDatabase mDb;
    private TextView txt_list;
    private Button button;
    private EditText edtName, edtDesigation;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txt_list = findViewById(R.id.txt_list);
        edtName = findViewById(R.id.edtName);
        edtDesigation = findViewById(R.id.edtDesigation);
        button = findViewById(R.id.btnSave);
        mDb = AppDatabase.getInstance(getApplicationContext());
        populateEmployList();
        button.setOnClickListener(this);
    }

    private void populateEmployList(){
        txt_list.setText("");
        List<Employee> employeeList = mDb.employDao().findAllEmploySync();
        for (Employee employee: employeeList){
            txt_list.append(employee.employName+" : " + employee.employDesigation + "\n");
            txt_list.append("\n");
        }
    }

    @Override
    public void onClick(View view){
        String name = edtName.getText().toString().trim();
        String desigation = edtDesigation.getText().toString().trim();


        if (name.isEmpty() || desigation.isEmpty()) {
            Toast.makeText(this, "Please enter all the fields", Toast.LENGTH_SHORT).show();
        } else {
            Employee employee = new Employee();
            employee.employName = name;
            employee.employDesigation = desigation;
            mDb.employDao().insertEmploy(employee);
            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
            edtName.setText("");
            edtDesigation.setText("");
            populateEmployList();
        }
    }


}

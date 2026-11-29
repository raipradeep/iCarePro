package com.vat.icare.virtualSigns;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import com.vat.icare.R;
import com.vat.icare.databinding.ActivityVitalSignsResultsBinding;
import com.vat.icare.domin.VitalSignViewModel;
import com.vat.icare.main.MainActivity;
import com.vat.icare.utils.romDB.VitalSign;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class VitalSignsResults extends AppCompatActivity {

     String Date, userName;
    DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
    Date today = Calendar.getInstance().getTime();
    int VBP1, VBP2, VRR, VHR, VO2;
    VitalSignViewModel viewModel;
    String dateToday;

    Context context;
    ActivityVitalSignsResultsBinding binding;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_vital_signs_results);
        viewModel = new ViewModelProvider(this).get(VitalSignViewModel.class);
        context = this;

        Date = df.format(today);
        TextView VSRR = this.findViewById(R.id.RRV);
        TextView VSBPS = this.findViewById(R.id.BP2V);
        TextView VSHR = this.findViewById(R.id.HRV);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MMMM-yyyy");
            LocalDateTime now = LocalDateTime.now();
            dateToday = dtf.format(now);
        }

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            VRR = bundle.getInt("breath");
            VHR = bundle.getInt("bpm");
            VBP1 = bundle.getInt("SP");
            VBP2 = bundle.getInt("DP");
            VO2 = bundle.getInt("O2R");
            userName = bundle.getString("userName");
            VSRR.setText(String.valueOf(VRR));
            VSHR.setText(String.valueOf(VHR));
            VSBPS.setText(VBP1 + " / " + VBP2);
        }
        binding.btnStartAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent= new Intent(context, VitalSignsProcess.class);
                startActivity(intent);
            }
        });
        binding.btnSaveData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String sugarText = binding.edtSugar.getText().toString().trim();
                String heartText = binding.HRV.getText().toString().trim();

                if (sugarText.isEmpty()) {
                    binding.edtSugar.setError("Please enter your sugar level");
                    binding.edtSugar.requestFocus();
                    return;
                }
                if (heartText.isEmpty()) {
                    Toast.makeText(context, "No data is available to save. Please take another measure", Toast.LENGTH_SHORT).show();
                    return;
                }

                int sugar, pulse;
                try {
                    sugar = Integer.parseInt(sugarText);
                    pulse = Integer.parseInt(heartText);
                } catch (NumberFormatException e) {
                    Toast.makeText(context, "Please enter a valid number", Toast.LENGTH_SHORT).show();
                    return;
                }
                VitalSign vitalSign = new VitalSign(userName, VBP1, VBP2, VHR,
                        sugar, pulse, dateToday);
                viewModel.insertStudent(vitalSign);
                VSRR.setText("");
                VSBPS.setText("");
                VSHR.setText("");
                binding.edtSugar.setText("");
                Intent intent=new Intent(context, MainActivity.class);
                startActivity(intent);
                finish();

            }
        });
        binding.txtHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, HistoryActivity.class);
                startActivity(intent);
            }
        });
        binding.imgBackFromVital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent=new Intent(context, MainActivity.class);
        startActivity(intent);
        finish();
    }
}

package com.vat.icare.main.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.vat.icare.databinding.FragmentDoctorBinding;
import com.vat.icare.main.adapter.DoctorAdapter;
import com.vat.icare.pojo.Doctor;

import java.util.ArrayList;

public class DoctorFragment extends Fragment {

    FragmentDoctorBinding binding;
    DoctorAdapter doctorAdapter;
    ArrayList<Doctor> dataItems = new ArrayList<>();
    FirebaseDatabase database;
    public DoctorFragment() {
        // Required empty public constructor
    }
    @SuppressLint("NotifyDataSetChanged")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDoctorBinding.inflate(inflater, container, false);
        database = FirebaseDatabase.getInstance();
        binding.getViewModel();

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        binding.recyclerViewDoctor.setLayoutManager(layoutManager);
        database.getReference().child("Users").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                dataItems.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Doctor doctors = dataSnapshot.getValue(Doctor.class);
                    if (doctors != null) {
                        String type = doctors.getType();
                        doctors.setFirebaseId(dataSnapshot.getKey());
                        if (!doctors.getFirebaseId().equals(FirebaseAuth.getInstance().getUid())) {
                            if(type!=null){
                                if (type.equals("Doctor")) {
                                    dataItems.add(doctors);
                                }
                            }
                        }
                    }
                }
                doctorAdapter = new DoctorAdapter(getContext(), dataItems);
                binding.recyclerViewDoctor.setAdapter(doctorAdapter);
                doctorAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        return binding.getRoot();
    }
}
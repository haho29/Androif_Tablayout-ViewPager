package com.example.hothimyha;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;


public class StoreFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_base_list, container, false);


        List<PetItem> petList = new ArrayList<>();
        petList.add(new PetItem("Thức Ăn Hạt Cao Cấp", "Bao gồm vitamin và khoáng chất.", R.color.pastel_yellow));
        petList.add(new PetItem("Phụ Kiện Vòng Cổ", "Các mẫu vòng cổ sành điệu.", R.color.pastel_green));
        petList.add(new PetItem("Nhà & Lồng", "Nhà ngủ êm ái.", R.color.pastel_blue));
        petList.add(new PetItem("Đồ Chơi", "Đồ chơi thú cưng.", R.color.pastel_pink));

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);


        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new PetAdapter(petList));

        return view;
    }
}
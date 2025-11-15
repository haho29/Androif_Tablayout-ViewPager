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

public class CareFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_base_list, container, false);

        List<PetItem> petList = new ArrayList<>();
        petList.add(new PetItem("Kiểm Tra Sức Khỏe", "Lịch tiêm phòng.", R.color.pastel_green));
        petList.add(new PetItem("Chế Độ Dinh Dưỡng", "Tư vấn chọn thức ăn.", R.color.pastel_blue));
        petList.add(new PetItem("Huấn Luyện Cơ Bản", "Các mẹo dạy chó ngồi.", R.color.pastel_pink));
        petList.add(new PetItem("Vệ Sinh Lông & Da", "Hướng dẫn tắm rửa.", R.color.pastel_yellow));

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new PetAdapter(petList));

        return view;
    }
}
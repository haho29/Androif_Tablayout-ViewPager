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

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_base_list, container, false);


        List<PetItem> petList = new ArrayList<>();
        petList.add(new PetItem("Mèo", "Giống mèo lông dài.", R.color.pastel_blue));
        petList.add(new PetItem("Chó", "Nổi tiếng thân thiện,t hông minh.", R.color.pastel_pink));
        petList.add(new PetItem("Thỏ", "Loài thỏ nhỏ nhắn, hiền lành.", R.color.pastel_yellow));
        petList.add(new PetItem("Cá", "Loài cá cảnh phổ biến.", R.color.pastel_green));
        petList.add(new PetItem("Chim", "Loài chim nhỏ có màu sắc rực rỡ.", R.color.pastel_blue));

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new PetAdapter(petList));

        return view;
    }
}
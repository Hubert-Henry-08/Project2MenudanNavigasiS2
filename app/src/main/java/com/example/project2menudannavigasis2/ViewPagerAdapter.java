package com.example.project2menudannavigasis2;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;


public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull MainActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        if (position == 0) {
            return new Tab1Fragment();
        } else if (position == 1) {
            return new Tab2Fragment();
        } else {
            return new Tab3Fragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3; // jumlah tab
    }
}
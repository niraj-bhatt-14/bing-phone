package com.niraj_bhatt.bing_phone.adapter;

import com.github.liaoheng.adapter.holder.BaseRecyclerViewHolder;

import androidx.annotation.Nullable;
import com.niraj_bhatt.bing_phone.databinding.ViewLicenseListItemBinding;
import com.niraj_bhatt.bing_phone.model.License;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;

/**
 * @author liaoheng
 * @date 2021-07-22 13:39
 */
public class LicenseViewHolder extends BaseRecyclerViewHolder<License> {

    private final ViewLicenseListItemBinding mViewBinding;

    public LicenseViewHolder(ViewLicenseListItemBinding binding) {
        super(binding.getRoot());
        mViewBinding = binding;
    }

    @Override
    public void onHandle(@Nullable License item, int position) {
        if (item == null) {
            return;
        }
        itemView.setOnClickListener(v -> BingWallpaperUtils.openBrowser(getContext(), item.getUrl()));
        mViewBinding.viewLicenseListItemName.setText(item.getName());
        mViewBinding.viewLicenseListItemAuthor.setText(item.getAuthor());
        mViewBinding.viewLicenseListItemText.setText(item.getText());
    }
}
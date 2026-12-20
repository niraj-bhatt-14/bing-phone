package com.niraj_bhatt.bing_phone.adapter;

import com.github.liaoheng.adapter.holder.BaseRecyclerViewHolder;
import com.github.liaoheng.adapter.model.Group;

import androidx.annotation.Nullable;
import com.niraj_bhatt.bing_phone.databinding.ViewTranslatorListItemBinding;
import com.niraj_bhatt.bing_phone.model.Translator;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;

/**
 * @author liaoheng
 * @date 2021-07-22 13:43
 */
public class TranslatorViewHolder extends BaseRecyclerViewHolder<Group<Translator>> {

    private final ViewTranslatorListItemBinding mViewBinding;

    public TranslatorViewHolder(ViewTranslatorListItemBinding binding) {
        super(binding.getRoot());
        mViewBinding = binding;
    }

    @Override
    public void onHandle(@Nullable Group<Translator> item, int position) {
        if (item == null || item.getContent() == null) {
            return;
        }
        itemView.setOnClickListener(v -> BingWallpaperUtils.openBrowser(getContext(), item.getContent().getUrl()));
        mViewBinding.translatorListName.setText(item.getContent().getName());
    }
}

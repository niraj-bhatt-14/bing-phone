package com.niraj_bhatt.bing_phone.adapter;

import com.github.liaoheng.adapter.holder.BaseRecyclerViewHolder;
import com.github.liaoheng.adapter.model.Group;

import androidx.annotation.Nullable;
import com.niraj_bhatt.bing_phone.databinding.ViewTranslatorListItemHeadBinding;
import com.niraj_bhatt.bing_phone.model.Translator;

/**
 * @author liaoheng
 * @date 2021-07-22 13:42
 */
public class TranslatorLanguageViewHolder extends BaseRecyclerViewHolder<Group<Translator>> {
    private final ViewTranslatorListItemHeadBinding mViewBinding;

    public TranslatorLanguageViewHolder(ViewTranslatorListItemHeadBinding binding) {
        super(binding.getRoot());
        mViewBinding = binding;
    }

    @Override
    public void onHandle(@Nullable Group<Translator> item, int position) {
        if (item == null) {
            return;
        }
        mViewBinding.translatorListTitle.setText(item.getText());
    }
}

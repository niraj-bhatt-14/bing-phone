package com.niraj_bhatt.bing_phone.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.github.liaoheng.adapter.holder.BaseRecyclerViewHolder;
import com.github.liaoheng.adapter.model.Group;

import java.util.List;

import com.niraj_bhatt.bing_phone.databinding.ViewTranslatorListItemBinding;
import com.niraj_bhatt.bing_phone.databinding.ViewTranslatorListItemHeadBinding;
import com.niraj_bhatt.bing_phone.model.Translator;
import com.niraj_bhatt.bing_phone.util.BaseGroupRecyclerAdapter;

/**
 * @author liaoheng
 * @date 2021-07-22 13:43
 */
public class TranslatorAdapter extends BaseGroupRecyclerAdapter<Translator> {

    public TranslatorAdapter(Context context, List<Group<Translator>> list) {
        super(context, list);
    }

    @Override
    public BaseRecyclerViewHolder<Group<Translator>> onCreateGroupHeaderViewHolder(ViewGroup parent, int viewType) {
        return new TranslatorLanguageViewHolder(
                ViewTranslatorListItemHeadBinding.inflate(LayoutInflater.from(getContext()), parent, false));
    }

    @Override
    public BaseRecyclerViewHolder<Group<Translator>> onCreateGroupFooterViewHolder(ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public BaseRecyclerViewHolder<Group<Translator>> onCreateGroupContentViewHolder(ViewGroup parent,
            int viewType) {
        return new TranslatorViewHolder(
                ViewTranslatorListItemBinding.inflate(LayoutInflater.from(getContext()), parent, false));
    }
}

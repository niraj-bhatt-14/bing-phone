package com.niraj_bhatt.bing_phone.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityOptionsCompat;

import com.bumptech.glide.request.target.DrawableThumbnailImageViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.github.liaoheng.adapter.holder.BaseRecyclerViewHolder;
import com.github.liaoheng.util.UIUtils;

import com.niraj_bhatt.bing_phone.R;
import com.niraj_bhatt.bing_phone.databinding.ViewWallpaperListItemBinding;
import com.niraj_bhatt.bing_phone.model.Wallpaper;
import com.niraj_bhatt.bing_phone.ui.WallpaperDetailActivity;
import com.niraj_bhatt.bing_phone.util.BingWallpaperUtils;
import com.niraj_bhatt.bing_phone.util.Constants;
import com.niraj_bhatt.bing_phone.util.GlideApp;

/**
 * @author liaoheng
 * @date 2021-07-22 13:53
 */
public class WallpaperViewHolder extends BaseRecyclerViewHolder<Wallpaper> {

    private final ViewWallpaperListItemBinding mViewBinding;

    public WallpaperViewHolder(ViewWallpaperListItemBinding binding) {
        super(binding.getRoot());
        mViewBinding = binding;
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onHandle(final Wallpaper item, int position) {
        if (item == null) {
            return;
        }
        if (TextUtils.isEmpty(item.getDateTime())) {
            UIUtils.viewGone(mViewBinding.bingWallpaperListItemImageDate);
        } else {
            UIUtils.viewVisible(mViewBinding.bingWallpaperListItemImageDate);
            String endDate = item.getDateTime();// YYYYMMDD
            try {
                String m = endDate.substring(4, 6);
                String d = endDate.substring(6, 8);
                mViewBinding.bingWallpaperListItemImageDate.setText(m + "/" + d);
            } catch (Exception e) {
                mViewBinding.bingWallpaperListItemImageDate.setText(endDate);
            }
        }

        itemView.setOnClickListener(v -> itemView.postDelayed(() -> {
            ActivityOptionsCompat options =
                    ActivityOptionsCompat.makeSceneTransitionAnimation((Activity) getContext(),
                            mViewBinding.bingWallpaperListItemImage, "bing_wallpaper_detail_image");
            WallpaperDetailActivity.start(getContext(), item, options.toBundle());
        }, 500));
        int width = Constants.WallpaperConfig.WALLPAPER_RESOLUTION_WIDTH;
        int height = Constants.WallpaperConfig.WALLPAPER_RESOLUTION_HEIGHT;
        String imageUrl = BingWallpaperUtils.getImageUrl(getContext(),
                Constants.WallpaperConfig.WALLPAPER_RESOLUTION,
                item.getBaseUrl());

        GlideApp.with(getContext())
                .asDrawable()
                .thumbnail(0.3f)
                .override(width, height)
                .error(R.drawable.lcn_empty_photo)
                .load(imageUrl).into(new DrawableThumbnailImageViewTarget(mViewBinding.bingWallpaperListItemImage) {
            @Override
            public void onLoadStarted(@Nullable Drawable placeholder) {
                super.onLoadStarted(placeholder);
                UIUtils.viewVisible(mViewBinding.bingWallpaperListItemLoading);
            }

            @Override
            public void onResourceReady(@NonNull Drawable resource,
                    @Nullable Transition<? super Drawable> transition) {
                super.onResourceReady(resource, transition);
                UIUtils.viewGone(mViewBinding.bingWallpaperListItemLoading);
            }

            @Override
            public void onLoadFailed(@Nullable Drawable errorDrawable) {
                super.onLoadFailed(errorDrawable);
                UIUtils.viewGone(mViewBinding.bingWallpaperListItemLoading);
            }
        });
    }
}

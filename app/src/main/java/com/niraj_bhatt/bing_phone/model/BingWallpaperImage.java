package com.niraj_bhatt.bing_phone.model;

/**
 * @author liaoheng
 * @version 2016-09-19 11:17
 */
public class BingWallpaperImage {
    private String startdate;
    private String fullstartdate;
    private String enddate;
    private String url;
    private String urlbase;
    private String copyright;
    private String copyrightlink;
    private String title;
    private boolean wp;
    private String hsh;
    private int drk;
    private int top;
    private int bot;
    private String caption;
    private String copyrightonly;
    private String desc;

    public Wallpaper to(BingWallpaper.ToolTips toolTips) {
        boolean hasShortTitle = title != null && !title.trim().isEmpty();
        boolean hasCopyright = copyright != null && !copyright.trim().isEmpty();
        boolean hasDesc = desc != null && !desc.trim().isEmpty();
        String wallpaperTitle = hasShortTitle ? title : copyright;
        String wallpaperDesc;
        if (hasShortTitle && hasCopyright) {
            wallpaperDesc = hasDesc ? copyright + "\n\n" + desc : copyright;
        } else {
            wallpaperDesc = desc;
        }
        return new Wallpaper(enddate, url, urlbase, wallpaperTitle, copyrightlink, wallpaperDesc,
                toolTips == null ? "" : wp ? toolTips.getWalls() : toolTips.getWalle());
    }
}

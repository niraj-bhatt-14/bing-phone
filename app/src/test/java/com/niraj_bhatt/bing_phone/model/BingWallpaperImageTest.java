package com.niraj_bhatt.bing_phone.model;

import com.google.gson.Gson;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BingWallpaperImageTest {

    private final Gson gson = new Gson();

    @Test
    public void toUsesShortTitleAndPrependsCopyrightToDesc() {
        String json = "{"
                + "\"enddate\":\"20261228\","
                + "\"url\":\"/th?id=OHR.Test.jpg\","
                + "\"urlbase\":\"/th?id=OHR.Test\","
                + "\"title\":\"Carved in sandstone\","
                + "\"copyright\":\"Sas Bahu Temple, Gwalior Fort (© ImagesofIndia/Shutterstock)\","
                + "\"copyrightlink\":\"/search?q=Gwalior\","
                + "\"desc\":\"Intricately carved twin temples.\","
                + "\"wp\":true"
                + "}";

        BingWallpaperImage image = gson.fromJson(json, BingWallpaperImage.class);
        Wallpaper wallpaper = image.to(null);

        assertEquals("Carved in sandstone", wallpaper.getTitle());
        assertEquals(
                "Sas Bahu Temple, Gwalior Fort (© ImagesofIndia/Shutterstock)\n\nIntricately carved twin temples.",
                wallpaper.getDesc()
        );
    }

    @Test
    public void toUsesCopyrightAsDescWhenDescMissing() {
        String json = "{"
                + "\"enddate\":\"20261228\","
                + "\"title\":\"砂岩上的雕刻\","
                + "\"copyright\":\"萨斯巴胡神庙，瓜廖尔堡，中央邦，印度 (© ImagesofIndia/Shutterstock)\","
                + "\"wp\":true"
                + "}";

        BingWallpaperImage image = gson.fromJson(json, BingWallpaperImage.class);
        Wallpaper wallpaper = image.to(null);

        assertEquals("砂岩上的雕刻", wallpaper.getTitle());
        assertEquals(
                "萨斯巴胡神庙，瓜廖尔堡，中央邦，印度 (© ImagesofIndia/Shutterstock)",
                wallpaper.getDesc()
        );
    }

    @Test
    public void toFallsBackToCopyrightWhenShortTitleMissing() {
        String json = "{"
                + "\"enddate\":\"20261228\","
                + "\"copyright\":\"Sas Bahu Temple (© ImagesofIndia/Shutterstock)\","
                + "\"desc\":\"Intricately carved twin temples.\","
                + "\"wp\":true"
                + "}";

        BingWallpaperImage image = gson.fromJson(json, BingWallpaperImage.class);
        Wallpaper wallpaper = image.to(null);

        assertEquals("Sas Bahu Temple (© ImagesofIndia/Shutterstock)", wallpaper.getTitle());
        assertEquals("Intricately carved twin temples.", wallpaper.getDesc());
    }
}

package in.swiggy.android.tejas.commons.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class VideosListing implements Serializable {

    @SerializedName(EntityTileTextContainer.TITLE)
    String title;

    @SerializedName("elements")
    public List<VideoElementRestaurantCard> videoElements = new ArrayList();
}

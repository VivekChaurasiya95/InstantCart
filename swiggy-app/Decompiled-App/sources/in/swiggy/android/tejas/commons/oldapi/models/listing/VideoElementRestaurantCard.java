package in.swiggy.android.tejas.commons.oldapi.models.listing;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class VideoElementRestaurantCard implements Serializable {

    @SerializedName("id")
    int mId;

    @SerializedName("name")
    String mName;

    @SerializedName("price")
    String mPrice;

    @SerializedName("thumbnailId")
    String mThumbnailId;

    @SerializedName(EntityTileTextContainer.TITLE)
    String mTitle;

    @SerializedName("videoId")
    String mVideoId;

    public final String toString() {
        return m.t().c(this);
    }
}

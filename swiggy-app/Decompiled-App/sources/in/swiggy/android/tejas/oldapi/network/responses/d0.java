package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;

/* JADX INFO: loaded from: classes7.dex */
public class d0 {

    @SerializedName("bannerType")
    private String mBannerType;

    @SerializedName("message")
    private String mMessage;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String mTitle;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}

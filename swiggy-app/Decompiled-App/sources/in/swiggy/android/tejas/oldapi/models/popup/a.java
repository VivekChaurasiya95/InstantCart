package in.swiggy.android.tejas.oldapi.models.popup;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static final String AFTER_Y_LAUNCH = "AFTER_Y_LAUNCH";
    public static final String EVERY_TIME = "EVERY_TIME";
    public static final String FIRST_X_LAUNCH = "FIRST_X_LAUNCH";
    public static final String ONCE_ONLY = "ONCE_ONLY";

    @SerializedName("ctaText")
    public String ctaText;

    @SerializedName("launchCount")
    public int launchCount;

    @SerializedName("endDateTime")
    public long mEndDate;

    @SerializedName("id")
    public int mId;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    public String mImagePath;

    @SerializedName("message")
    public String mMessage;

    @SerializedName("startDateTime")
    public long mStartDate;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String mTitle;

    @SerializedName("type")
    public String type;
}

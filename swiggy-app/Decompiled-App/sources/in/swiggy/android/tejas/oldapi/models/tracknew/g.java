package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\u0007R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\u0007R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\u0007R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\u0007R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/g;", "", "<init>", "()V", "", "isExpandable", "Z", "()Z", "isDeTrackable", "IsDeCxConversationAllowed", "getIsDeCxConversationAllowed", "IsDeCxConversationEnabled", "getIsDeCxConversationEnabled", "showMap", "getShowMap", "", "mapImageId", "Ljava/lang/String;", "getMapImageId", "()Ljava/lang/String;", "showDePath", "getShowDePath", "Lin/swiggy/android/tejas/oldapi/models/tracknew/p;", "polling", "Lin/swiggy/android/tejas/oldapi/models/tracknew/p;", "getPolling", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/p;", "showRatingData", "getShowRatingData", "ratingMode", "getRatingMode", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class g {

    @SerializedName("is_de_cx_conversation_allowed")
    private final boolean IsDeCxConversationAllowed;

    @SerializedName("is_de_cx_conversation_enabled")
    private final boolean IsDeCxConversationEnabled;

    @SerializedName("is_de_trackable")
    private final boolean isDeTrackable;

    @SerializedName("is_expandable")
    private final boolean isExpandable;

    @SerializedName("map_image_id")
    private final String mapImageId;

    @SerializedName("polling")
    private final p polling;

    @SerializedName("rating_mode")
    private final String ratingMode;

    @SerializedName("show_de_path")
    private final boolean showDePath;

    @SerializedName("show_map")
    private final boolean showMap;

    @SerializedName("show_rating_data")
    private final boolean showRatingData;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}

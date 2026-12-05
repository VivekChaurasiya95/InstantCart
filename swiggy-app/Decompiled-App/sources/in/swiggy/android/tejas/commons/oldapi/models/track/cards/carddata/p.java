package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/p;", "", "<init>", "()V", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "creativeId", "getCreativeId", "thumbnailId", "getThumbnailId", EntityTileTextContainer.TITLE, "getTitle", "subtitle", "getSubtitle", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "cta", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "getCta", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "pixelSeenUrl", "getPixelSeenUrl", "pixelClickUrl", "getPixelClickUrl", "pixelVideoUrl", "getPixelVideoUrl", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class p {

    @SerializedName("creativeId")
    private final String creativeId;

    @SerializedName("cta")
    private final PLCardCTA cta;

    @SerializedName("id")
    private final String id;

    @SerializedName("pixelClickUrl")
    private final String pixelClickUrl;

    @SerializedName("pixelSeenUrl")
    private final String pixelSeenUrl;

    @SerializedName("pixelVideoUrl")
    private final String pixelVideoUrl;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("thumbnail")
    private final String thumbnailId;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;
}

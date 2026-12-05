package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/MediaCard;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Card;", "creativeId", "", "subtitle", "pixelSeenUrl", "pixelClickUrl", "pixelVideoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreativeId", "()Ljava/lang/String;", "setCreativeId", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getPixelSeenUrl", "setPixelSeenUrl", "getPixelClickUrl", "setPixelClickUrl", "getPixelVideoUrl", "setPixelVideoUrl", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MediaCard extends Card {

    @SerializedName("creativeId")
    private String creativeId;

    @SerializedName("pixelClickUrl")
    private String pixelClickUrl;

    @SerializedName("pixelSeenUrl")
    private String pixelSeenUrl;

    @SerializedName("pixelVideoUrl")
    private String pixelVideoUrl;

    @SerializedName("subtitle")
    private String subtitle;

    public /* synthetic */ MediaCard(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getPixelClickUrl() {
        return this.pixelClickUrl;
    }

    public final String getPixelSeenUrl() {
        return this.pixelSeenUrl;
    }

    public final String getPixelVideoUrl() {
        return this.pixelVideoUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final void setCreativeId(String str) {
        this.creativeId = str;
    }

    public final void setPixelClickUrl(String str) {
        this.pixelClickUrl = str;
    }

    public final void setPixelSeenUrl(String str) {
        this.pixelSeenUrl = str;
    }

    public final void setPixelVideoUrl(String str) {
        this.pixelVideoUrl = str;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public MediaCard(String str, String str2, String str3, String str4, String str5) {
        super(null, null, null, 7, null);
        this.creativeId = str;
        this.subtitle = str2;
        this.pixelSeenUrl = str3;
        this.pixelClickUrl = str4;
        this.pixelVideoUrl = str5;
    }

    public MediaCard() {
        this(null, null, null, null, null, 31, null);
    }
}

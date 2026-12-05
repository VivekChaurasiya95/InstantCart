package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/MediaVideoCard;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/MediaCard;", "thumbnailId", "", "<init>", "(Ljava/lang/String;)V", "getThumbnailId", "()Ljava/lang/String;", "setThumbnailId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaVideoCard extends MediaCard {

    @SerializedName("thumbnail")
    private String thumbnailId;

    public MediaVideoCard(String str) {
        super(null, null, null, null, null, 31, null);
        this.thumbnailId = str;
    }

    public final String getThumbnailId() {
        return this.thumbnailId;
    }

    public final void setThumbnailId(String str) {
        this.thumbnailId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaVideoCard() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ MediaVideoCard(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }
}

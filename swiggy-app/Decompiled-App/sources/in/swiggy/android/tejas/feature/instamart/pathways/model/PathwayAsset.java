package in.swiggy.android.tejas.feature.instamart.pathways.model;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayAsset;", "Ljava/io/Serializable;", "", "assetId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "assetMediaType", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "b", "()Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "lottieStyle", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "c", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/LottieStyle;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PathwayAsset implements Serializable {

    @SerializedName("assetId")
    private final String assetId;

    @SerializedName("assetMediaType")
    @NotNull
    private final CreativeType assetMediaType;

    @SerializedName("lotteStyle")
    private final LottieStyle lottieStyle;

    public PathwayAsset(String str, CreativeType creativeType, LottieStyle lottieStyle) {
        creativeType.getClass();
        this.assetId = str;
        this.assetMediaType = creativeType;
        this.lottieStyle = lottieStyle;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CreativeType getAssetMediaType() {
        return this.assetMediaType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LottieStyle getLottieStyle() {
        return this.lottieStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathwayAsset)) {
            return false;
        }
        PathwayAsset pathwayAsset = (PathwayAsset) obj;
        return Intrinsics.e(this.assetId, pathwayAsset.assetId) && this.assetMediaType == pathwayAsset.assetMediaType && Intrinsics.e(this.lottieStyle, pathwayAsset.lottieStyle);
    }

    public final int hashCode() {
        String str = this.assetId;
        int iHashCode = (this.assetMediaType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        LottieStyle lottieStyle = this.lottieStyle;
        return iHashCode + (lottieStyle != null ? lottieStyle.hashCode() : 0);
    }

    public final String toString() {
        return "PathwayAsset(assetId=" + this.assetId + ", assetMediaType=" + this.assetMediaType + ", lottieStyle=" + this.lottieStyle + ")";
    }
}

package in.swiggy.android.tejas.im.stackedDiscovery.data;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String assetId;
    private final MediaCreativeType assetType;
    private final LottieStyle lottieStyle;

    public a(String str, MediaCreativeType mediaCreativeType, LottieStyle lottieStyle) {
        this.assetId = str;
        this.assetType = mediaCreativeType;
        this.lottieStyle = lottieStyle;
    }

    public final String a() {
        return this.assetId;
    }

    public final MediaCreativeType b() {
        return this.assetType;
    }

    public final LottieStyle c() {
        return this.lottieStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.assetId, aVar.assetId) && this.assetType == aVar.assetType && Intrinsics.e(this.lottieStyle, aVar.lottieStyle);
    }

    public final int hashCode() {
        String str = this.assetId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MediaCreativeType mediaCreativeType = this.assetType;
        int iHashCode2 = (iHashCode + (mediaCreativeType == null ? 0 : mediaCreativeType.hashCode())) * 31;
        LottieStyle lottieStyle = this.lottieStyle;
        return iHashCode2 + (lottieStyle != null ? lottieStyle.hashCode() : 0);
    }

    public final String toString() {
        return "CreativeAssetModel(assetId=" + this.assetId + ", assetType=" + this.assetType + ", lottieStyle=" + this.lottieStyle + ")";
    }
}

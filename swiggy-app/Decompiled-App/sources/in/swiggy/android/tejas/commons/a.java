package in.swiggy.android.tejas.commons;

import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final VideoCard cardInfo;
    private final String creativeType;

    public a(VideoCard videoCard, int i2) {
        this.cardInfo = (i2 & 1) != 0 ? null : videoCard;
        this.creativeType = null;
    }

    public final VideoCard a() {
        return this.cardInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.cardInfo, aVar.cardInfo) && Intrinsics.e(this.creativeType, aVar.creativeType);
    }

    public final int hashCode() {
        VideoCard videoCard = this.cardInfo;
        int iHashCode = (videoCard == null ? 0 : videoCard.hashCode()) * 31;
        String str = this.creativeType;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Creative(cardInfo=" + this.cardInfo + ", creativeType=" + this.creativeType + ")";
    }

    public a() {
        this(null, 3);
    }
}

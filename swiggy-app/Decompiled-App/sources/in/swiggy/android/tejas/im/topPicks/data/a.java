package in.swiggy.android.tejas.im.topPicks.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String creativeId;
    private final TopPickMediaType mediaType;
    private final String thumbnailId;

    public a(String str, String str2, TopPickMediaType topPickMediaType) {
        this.creativeId = str;
        this.thumbnailId = str2;
        this.mediaType = topPickMediaType;
    }

    public final String a() {
        return this.creativeId;
    }

    public final TopPickMediaType b() {
        return this.mediaType;
    }

    public final String c() {
        return this.thumbnailId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.creativeId, aVar.creativeId) && Intrinsics.e(this.thumbnailId, aVar.thumbnailId) && this.mediaType == aVar.mediaType;
    }

    public final int hashCode() {
        String str = this.creativeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumbnailId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TopPickMediaType topPickMediaType = this.mediaType;
        return iHashCode2 + (topPickMediaType != null ? topPickMediaType.hashCode() : 0);
    }

    public final String toString() {
        String str = this.creativeId;
        String str2 = this.thumbnailId;
        TopPickMediaType topPickMediaType = this.mediaType;
        StringBuilder sbW = w.w("TopPicksMediaConfig(creativeId=", str, ", thumbnailId=", str2, ", mediaType=");
        sbW.append(topPickMediaType);
        sbW.append(")");
        return sbW.toString();
    }
}

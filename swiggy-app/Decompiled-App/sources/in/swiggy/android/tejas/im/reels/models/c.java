package in.swiggy.android.tejas.im.reels.models;

import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final String autoplayVideoId;
    private final a borderConfig;
    private final Boolean isViewed;
    private final String reelId;
    private final String thumbnailId;

    public c(String str, String str2, String str3, Boolean bool, a aVar) {
        this.reelId = str;
        this.autoplayVideoId = str2;
        this.thumbnailId = str3;
        this.isViewed = bool;
        this.borderConfig = aVar;
    }

    public static c a(c cVar) {
        return new c(cVar.reelId, cVar.autoplayVideoId, cVar.thumbnailId, Boolean.TRUE, cVar.borderConfig);
    }

    public final String b() {
        return this.autoplayVideoId;
    }

    public final a c() {
        return this.borderConfig;
    }

    public final String d() {
        return this.reelId;
    }

    public final String e() {
        return this.thumbnailId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.reelId, cVar.reelId) && Intrinsics.e(this.autoplayVideoId, cVar.autoplayVideoId) && Intrinsics.e(this.thumbnailId, cVar.thumbnailId) && Intrinsics.e(this.isViewed, cVar.isViewed) && Intrinsics.e(this.borderConfig, cVar.borderConfig);
    }

    public final Boolean f() {
        return this.isViewed;
    }

    public final int hashCode() {
        String str = this.reelId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.autoplayVideoId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnailId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isViewed;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        a aVar = this.borderConfig;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.reelId;
        String str2 = this.autoplayVideoId;
        String str3 = this.thumbnailId;
        Boolean bool = this.isViewed;
        a aVar = this.borderConfig;
        StringBuilder sbW = w.w("ImReelsVideoItem(reelId=", str, ", autoplayVideoId=", str2, ", thumbnailId=");
        k.B(sbW, str3, ", isViewed=", bool, ", borderConfig=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }

    public c() {
        this(null, null, null, null, null);
    }
}

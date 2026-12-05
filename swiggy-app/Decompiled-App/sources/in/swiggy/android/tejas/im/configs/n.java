package in.swiggy.android.tejas.im.configs;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends d {
    private final String rawReelPageConfigJson;
    private final m reelHeaderInfo;
    private final Integer totalNumberOfReels;

    public n(Integer num, String str, m mVar) {
        super(0);
        this.totalNumberOfReels = num;
        this.rawReelPageConfigJson = str;
        this.reelHeaderInfo = mVar;
    }

    public final m b() {
        return this.reelHeaderInfo;
    }

    public final Integer c() {
        return this.totalNumberOfReels;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.totalNumberOfReels, nVar.totalNumberOfReels) && Intrinsics.e(this.rawReelPageConfigJson, nVar.rawReelPageConfigJson) && Intrinsics.e(this.reelHeaderInfo, nVar.reelHeaderInfo);
    }

    public final int hashCode() {
        Integer num = this.totalNumberOfReels;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.rawReelPageConfigJson;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        m mVar = this.reelHeaderInfo;
        return iHashCode2 + (mVar != null ? mVar.hashCode() : 0);
    }

    public final String toString() {
        return "ReelPageConfig(totalNumberOfReels=" + this.totalNumberOfReels + ", rawReelPageConfigJson=" + this.rawReelPageConfigJson + ", reelHeaderInfo=" + this.reelHeaderInfo + ")";
    }

    public n() {
        this(null, null, null);
    }
}

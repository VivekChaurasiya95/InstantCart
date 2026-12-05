package in.swiggy.android.tejas;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {
    private final Integer httpStatusCode;
    private Boolean isCached;
    private final Object response;

    public h(Object obj, Boolean bool, Integer num) {
        super(0);
        this.response = obj;
        this.isCached = bool;
        this.httpStatusCode = num;
    }

    public static h a(h hVar, in.swiggy.android.tejas.feature.listing.l lVar) {
        Boolean bool = hVar.isCached;
        Integer num = hVar.httpStatusCode;
        hVar.getClass();
        return new h(lVar, bool, num);
    }

    public final Integer b() {
        return this.httpStatusCode;
    }

    public final Object c() {
        return this.response;
    }

    public final Boolean d() {
        return this.isCached;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.response, hVar.response) && Intrinsics.e(this.isCached, hVar.isCached) && Intrinsics.e(this.httpStatusCode, hVar.httpStatusCode);
    }

    public final int hashCode() {
        Object obj = this.response;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Boolean bool = this.isCached;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.httpStatusCode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @Override // in.swiggy.android.tejas.f
    public final String toString() {
        Object obj = this.response;
        Boolean bool = this.isCached;
        Integer num = this.httpStatusCode;
        StringBuilder sb = new StringBuilder("Success(response=");
        sb.append(obj);
        sb.append(", isCached=");
        sb.append(bool);
        sb.append(", httpStatusCode=");
        return a1.l(sb, num, ")");
    }

    public /* synthetic */ h(int i2, Integer num, Object obj) {
        this(obj, (Boolean) null, (i2 & 4) != 0 ? null : num);
    }
}

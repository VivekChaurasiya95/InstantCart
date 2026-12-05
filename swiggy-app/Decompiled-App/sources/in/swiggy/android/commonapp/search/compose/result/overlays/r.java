package in.swiggy.android.commonapp.search.compose.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.presearchquery.model.b f31666a;
    public final String b;

    public r(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, String str) {
        str.getClass();
        this.f31666a = bVar;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f31666a == rVar.f31666a && Intrinsics.e(this.b, rVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f31666a.hashCode() * 31);
    }

    public final String toString() {
        return "TejasSearchNextQueryPredictionPayload(entity=" + this.f31666a + ", selectedTabId=" + this.b + ")";
    }
}

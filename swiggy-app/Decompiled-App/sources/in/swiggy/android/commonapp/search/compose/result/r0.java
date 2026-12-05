package in.swiggy.android.commonapp.search.compose.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.l f31690a;

    public r0(in.swiggy.android.tejas.feature.listing.l lVar) {
        lVar.getClass();
        this.f31690a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && Intrinsics.e(this.f31690a, ((r0) obj).f31690a);
    }

    public final int hashCode() {
        return this.f31690a.hashCode();
    }

    public final String toString() {
        return "TejasSearchResultResponsePayload(response=" + this.f31690a + ")";
    }
}

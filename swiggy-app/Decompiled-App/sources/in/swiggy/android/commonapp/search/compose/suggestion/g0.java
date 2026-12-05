package in.swiggy.android.commonapp.search.compose.suggestion;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.l f31777a;

    public g0(in.swiggy.android.tejas.feature.listing.l lVar) {
        lVar.getClass();
        this.f31777a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && Intrinsics.e(this.f31777a, ((g0) obj).f31777a);
    }

    public final int hashCode() {
        return this.f31777a.hashCode();
    }

    public final String toString() {
        return "TejasSearchSuggestionResponsePayload(response=" + this.f31777a + ")";
    }
}

package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.suggestion.f f36108a;

    public g(in.swiggy.android.compose.search.suggestion.f fVar) {
        fVar.getClass();
        this.f36108a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f36108a, ((g) obj).f36108a);
    }

    public final int hashCode() {
        return this.f36108a.hashCode();
    }

    public final String toString() {
        return "AutoSuggest(effect=" + this.f36108a + ")";
    }
}

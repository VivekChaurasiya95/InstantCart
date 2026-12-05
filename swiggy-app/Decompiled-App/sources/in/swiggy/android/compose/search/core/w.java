package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.overlays.r0 f36150a;
    public final String b;

    public w(in.swiggy.android.compose.search.result.overlays.r0 r0Var, String str) {
        str.getClass();
        this.f36150a = r0Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f36150a == wVar.f36150a && Intrinsics.e(this.b, wVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f36150a.hashCode() * 31);
    }

    public final String toString() {
        return "QueryPredictionClicked(catalogue=" + this.f36150a + ", rowId=" + this.b + ")";
    }
}

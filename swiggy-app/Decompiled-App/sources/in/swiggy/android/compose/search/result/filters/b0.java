package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36680a;

    public b0(String str) {
        str.getClass();
        this.f36680a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && Intrinsics.e(this.f36680a, ((b0) obj).f36680a);
    }

    public final int hashCode() {
        return this.f36680a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FacetClicked(chipId=", this.f36680a, ")");
    }
}

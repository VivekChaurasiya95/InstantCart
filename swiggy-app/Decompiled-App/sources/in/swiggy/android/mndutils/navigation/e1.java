package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.c f57255a;

    public e1(in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar) {
        this.f57255a = cVar;
    }

    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.c a() {
        return this.f57255a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && Intrinsics.e(this.f57255a, ((e1) obj).f57255a);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVar = this.f57255a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public final String toString() {
        return "LaunchMediaFacetSeeAll(pCHalfCardConfigs=" + this.f57255a + ")";
    }
}

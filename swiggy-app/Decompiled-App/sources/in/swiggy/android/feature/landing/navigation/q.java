package in.swiggy.android.feature.landing.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f49288a;

    public q(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        this.f49288a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.e(this.f49288a, ((q) obj).f49288a);
    }

    public final int hashCode() {
        return this.f49288a.hashCode();
    }

    public final String toString() {
        return "OnLocationChanged(location=" + this.f49288a + ")";
    }
}

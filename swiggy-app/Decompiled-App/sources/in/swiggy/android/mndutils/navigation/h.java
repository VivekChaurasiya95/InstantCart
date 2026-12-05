package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageviewmodels.t f57287a;

    public h(in.swiggy.android.discovery.pageviewmodels.t tVar) {
        this.f57287a = tVar;
    }

    public final Function1 a() {
        return this.f57287a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f57287a == ((h) obj).f57287a;
    }

    public final int hashCode() {
        return this.f57287a.hashCode();
    }

    public final String toString() {
        return "CanShowIMFullScreenAnimation(showFullScreenAnimation=" + this.f57287a + ")";
    }
}

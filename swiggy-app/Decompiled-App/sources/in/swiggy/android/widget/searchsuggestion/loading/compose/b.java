package in.swiggy.android.widget.searchsuggestion.loading.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f78240a;

    public b(Throwable th) {
        th.getClass();
        this.f78240a = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f78240a, ((b) obj).f78240a);
    }

    public final int hashCode() {
        return this.f78240a.hashCode();
    }

    public final String toString() {
        return "LottieLoadFailed(cause=" + this.f78240a + ")";
    }
}

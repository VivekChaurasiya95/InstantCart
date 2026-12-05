package in.swiggy.android.widget.staggered.grid.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78695a;

    public b(String str) {
        this.f78695a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f78695a.equals(((b) obj).f78695a);
    }

    public final int hashCode() {
        return this.f78695a.hashCode();
    }

    public final String toString() {
        return w.D("Lottie(lottieUrl=", this.f78695a, ")");
    }
}

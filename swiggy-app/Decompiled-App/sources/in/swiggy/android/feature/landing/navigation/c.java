package in.swiggy.android.feature.landing.navigation;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f49268a;

    public c(float f2) {
        this.f49268a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f49268a, ((c) obj).f49268a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f49268a);
    }

    public final String toString() {
        return a1.j("AnimateNewToolbarForMasthead(alpha=", this.f49268a, ")");
    }
}

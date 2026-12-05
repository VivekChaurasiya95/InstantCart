package in.swiggy.android.feature.collection.navigation;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48090a;

    public b(float f2) {
        this.f48090a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Float.compare(this.f48090a, ((b) obj).f48090a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f48090a);
    }

    public final String toString() {
        return a1.j("AnimateNewToolbarForMasthead(alpha=", this.f48090a, ")");
    }
}

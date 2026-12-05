package in.swiggy.android.track.v4.viewmodels;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f67621a;

    public t(float f2) {
        this.f67621a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Float.compare(this.f67621a, ((t) obj).f67621a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f67621a);
    }

    public final String toString() {
        return a1.j("Split(toolbarHeight=", this.f67621a, ")");
    }
}

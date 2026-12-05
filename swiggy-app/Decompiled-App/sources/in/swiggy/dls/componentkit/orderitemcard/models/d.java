package in.swiggy.dls.componentkit.orderitemcard.models;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f81373a;

    public d(float f2) {
        this.f81373a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Float.compare(this.f81373a, ((d) obj).f81373a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f81373a);
    }

    public final String toString() {
        return a1.j("Spacer(space=", this.f81373a, ")");
    }
}

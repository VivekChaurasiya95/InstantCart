package in.swiggy.android.feature.collection.titleBar.controller;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f48222a;

    public c(float f2) {
        this.f48222a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f48222a, ((c) obj).f48222a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f48222a);
    }

    public final String toString() {
        return a1.j("PositionScrollChanged(offsetPx=", this.f48222a, ")");
    }
}

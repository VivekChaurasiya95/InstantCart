package in.swiggy.android.feature.search;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.primaryfilters.b f50227a;
    public final boolean b;

    public d(in.swiggy.android.widget.primaryfilters.b bVar, boolean z) {
        bVar.getClass();
        this.f50227a = bVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f50227a, dVar.f50227a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f50227a.hashCode() * 31);
    }

    public final String toString() {
        return "StickyRowState(widget=" + this.f50227a + ", shouldStick=" + this.b + ")";
    }
}

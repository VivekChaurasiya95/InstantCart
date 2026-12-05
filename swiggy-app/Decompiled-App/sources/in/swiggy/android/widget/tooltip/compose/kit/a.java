package in.swiggy.android.widget.tooltip.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.geometry.c f78918a;
    public final float b;

    public a(androidx.compose.ui.geometry.c cVar, float f2) {
        cVar.getClass();
        this.f78918a = cVar;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f78918a, aVar.f78918a) && Float.compare(this.b, aVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f78918a.hashCode() * 31);
    }

    public final String toString() {
        return "SpotlightAnchor(boundsInWindow=" + this.f78918a + ", cornerRadiusPx=" + this.b + ")";
    }
}

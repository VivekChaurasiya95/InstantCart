package in.swiggy.android.widget.list.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74678a;
    public final in.swiggy.android.widget.compose.kit.h0 b;

    public g(in.swiggy.android.widget.compose.kit.h0 h0Var, String str) {
        str.getClass();
        this.f74678a = str;
        this.b = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return Intrinsics.e(this.f74678a, gVar.f74678a) && this.b == gVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (((this.f74678a.hashCode() * 31) - 304668871) * 31);
    }

    public final String toString() {
        return "TransientWidgetContent(anchorHostSlotId=" + this.f74678a + ", transientId=compose-similar-restaurants, slot=" + this.b + ")";
    }
}

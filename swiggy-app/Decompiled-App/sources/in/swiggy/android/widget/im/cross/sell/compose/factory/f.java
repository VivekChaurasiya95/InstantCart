package in.swiggy.android.widget.im.cross.sell.compose.factory;

import in.swiggy.android.widget.compose.kit.h0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73486a;
    public final h0 b;

    public f(h0 h0Var, String str) {
        str.getClass();
        this.f73486a = str;
        this.b = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return Intrinsics.e(this.f73486a, fVar.f73486a) && this.b == fVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (((this.f73486a.hashCode() * 31) + 902080503) * 31);
    }

    public final String toString() {
        return "TransientRow(anchorHostSlotId=" + this.f73486a + ", transientId=im_cross_sell_transient, slot=" + this.b + ")";
    }
}

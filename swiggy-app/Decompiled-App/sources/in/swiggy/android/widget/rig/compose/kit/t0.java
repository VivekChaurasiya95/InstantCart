package in.swiggy.android.widget.rig.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t0 implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f77807a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f77808c;

    public t0(List list, boolean z, boolean z2) {
        list.getClass();
        this.f77807a = list;
        this.b = z;
        this.f77808c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return Intrinsics.e(this.f77807a, t0Var.f77807a) && this.b == t0Var.b && this.f77808c == t0Var.f77808c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f77808c) + defpackage.w.c(this.f77807a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardOfferVisibilityImpression(visibleOfferIds=");
        sb.append(this.f77807a);
        sb.append(", expanded=");
        sb.append(this.b);
        sb.append(", isAdTagVisible=");
        return defpackage.w.q(sb, this.f77808c, ")");
    }
}

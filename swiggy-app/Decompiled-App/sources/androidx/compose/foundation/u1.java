package androidx.compose.foundation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5313a;
    public final androidx.compose.foundation.layout.c2 b;

    public u1() {
        long jC = androidx.compose.ui.graphics.i0.c(4284900966L);
        androidx.compose.foundation.layout.c2 c2VarB = androidx.compose.foundation.layout.k.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3);
        this.f5313a = jC;
        this.b = c2VarB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!u1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        u1 u1Var = (u1) obj;
        return androidx.compose.ui.graphics.a0.d(this.f5313a, u1Var.f5313a) && Intrinsics.e(this.b, u1Var.b);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return this.b.hashCode() + (Long.hashCode(this.f5313a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        androidx.appcompat.widget.a1.u(this.f5313a, ", drawPadding=", sb);
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }
}

package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/n1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/layout/o1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class n1 extends androidx.compose.ui.node.y0 {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f7677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f7678e;

    public n1(long j2, float f2, a0 a0Var, Function1 function1) {
        this.b = j2;
        this.f7676c = f2;
        this.f7677d = a0Var;
        this.f7678e = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new o1(this.b, this.f7676c, this.f7677d, this.f7678e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n1.class == obj.getClass()) {
            n1 n1Var = (n1) obj;
            return this.b == n1Var.b && this.f7676c == n1Var.f7676c && Intrinsics.e(this.f7677d, n1Var.f7677d) && this.f7678e == n1Var.f7678e;
        }
        return false;
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.f7676c, Long.hashCode(this.b) * 31, 31);
        a0 a0Var = this.f7677d;
        return this.f7678e.hashCode() + ((iC + (a0Var != null ? a0Var.hashCode() : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        o1 o1Var = (o1) pVar;
        o1Var.o = this.b;
        o1Var.p = this.f7676c;
        o1Var.q = this.f7678e;
        o1Var.r = this.f7677d;
        o1Var.e1();
        androidx.compose.ui.spatial.c cVar = o1Var.w;
        if (cVar != null) {
            o1Var.a1(o1Var.p, cVar, o1Var.x);
        }
    }
}

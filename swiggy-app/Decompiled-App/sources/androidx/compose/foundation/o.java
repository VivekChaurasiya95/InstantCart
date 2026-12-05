package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/o;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/q;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class o extends androidx.compose.ui.node.y0 {
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.graphics.w f4303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.graphics.z0 f4305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f4306f;

    public o(long j2, androidx.compose.ui.graphics.w wVar, androidx.compose.ui.graphics.z0 z0Var, Function1 function1, int i2) {
        j2 = (i2 & 1) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j2;
        wVar = (i2 & 2) != 0 ? null : wVar;
        this.b = j2;
        this.f4303c = wVar;
        this.f4304d = 1.0f;
        this.f4305e = z0Var;
        this.f4306f = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        q qVar = new q();
        qVar.o = this.b;
        qVar.p = this.f4303c;
        qVar.q = this.f4304d;
        qVar.r = this.f4305e;
        qVar.s = 9205357640488583168L;
        return qVar;
    }

    public final boolean equals(Object obj) {
        o oVar = obj instanceof o ? (o) obj : null;
        return oVar != null && androidx.compose.ui.graphics.a0.d(this.b, oVar.b) && Intrinsics.e(this.f4303c, oVar.f4303c) && this.f4304d == oVar.f4304d && Intrinsics.e(this.f4305e, oVar.f4305e);
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        int iHashCode = Long.hashCode(this.b) * 31;
        androidx.compose.ui.graphics.w wVar = this.f4303c;
        return this.f4305e.hashCode() + androidx.appcompat.widget.a1.c(this.f4304d, (iHashCode + (wVar != null ? wVar.hashCode() : 0)) * 31, 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        q qVar = (q) pVar;
        qVar.o = this.b;
        qVar.p = this.f4303c;
        qVar.q = this.f4304d;
        androidx.compose.ui.graphics.z0 z0Var = qVar.r;
        androidx.compose.ui.graphics.z0 z0Var2 = this.f4305e;
        if (!Intrinsics.e(z0Var, z0Var2)) {
            qVar.r = z0Var2;
            androidx.compose.ui.node.c0.e(qVar);
        }
        androidx.compose.ui.node.k.f(qVar);
    }
}

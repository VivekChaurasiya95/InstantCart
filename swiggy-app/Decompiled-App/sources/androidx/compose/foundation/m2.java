package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/m2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/n2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class m2 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.gestures.f1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Orientation f4293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.c0 f4295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f4296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.c f4297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f4299i;

    public m2(e eVar, androidx.compose.foundation.gestures.c cVar, androidx.compose.foundation.gestures.c0 c0Var, Orientation orientation, androidx.compose.foundation.gestures.f1 f1Var, androidx.compose.foundation.interaction.l lVar, boolean z, boolean z2) {
        this.b = f1Var;
        this.f4293c = orientation;
        this.f4294d = z;
        this.f4295e = c0Var;
        this.f4296f = lVar;
        this.f4297g = cVar;
        this.f4298h = z2;
        this.f4299i = eVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        n2 n2Var = new n2();
        n2Var.q = this.b;
        n2Var.r = this.f4293c;
        n2Var.s = this.f4294d;
        n2Var.t = this.f4295e;
        n2Var.u = this.f4296f;
        n2Var.v = this.f4297g;
        n2Var.w = this.f4298h;
        n2Var.x = this.f4299i;
        return n2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m2.class != obj.getClass()) {
            return false;
        }
        m2 m2Var = (m2) obj;
        return Intrinsics.e(this.b, m2Var.b) && this.f4293c == m2Var.f4293c && this.f4294d == m2Var.f4294d && Intrinsics.e(this.f4295e, m2Var.f4295e) && Intrinsics.e(this.f4296f, m2Var.f4296f) && Intrinsics.e(this.f4297g, m2Var.f4297g) && this.f4298h == m2Var.f4298h && Intrinsics.e(this.f4299i, m2Var.f4299i);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c((this.f4293c.hashCode() + (this.b.hashCode() * 31)) * 31, 31, this.f4294d), 31, false);
        androidx.compose.foundation.gestures.c0 c0Var = this.f4295e;
        int iHashCode = (iC + (c0Var != null ? c0Var.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.l lVar = this.f4296f;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        androidx.compose.foundation.gestures.c cVar = this.f4297g;
        int iC2 = defpackage.w.c((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 31, 31, this.f4298h);
        e eVar = this.f4299i;
        return iC2 + (eVar != null ? eVar.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        androidx.compose.foundation.interaction.l lVar = this.f4296f;
        ((n2) pVar).f1(this.f4299i, this.f4297g, this.f4295e, this.f4293c, this.b, lVar, this.f4298h, this.f4294d);
    }
}

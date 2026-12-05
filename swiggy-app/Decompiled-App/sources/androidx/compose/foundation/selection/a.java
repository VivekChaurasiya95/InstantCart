package androidx.compose.foundation.selection;

import androidx.compose.foundation.h1;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/a;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/selection/d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class a extends y0 {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f4481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f4482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.semantics.k f4485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f4486h;

    public a(boolean z, androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z2, boolean z3, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        this.b = z;
        this.f4481c = lVar;
        this.f4482d = h1Var;
        this.f4483e = z2;
        this.f4484f = z3;
        this.f4485g = kVar;
        this.f4486h = function0;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        d dVar = new d(this.f4481c, this.f4482d, this.f4483e, this.f4484f, null, this.f4485g, this.f4486h);
        dVar.N = this.b;
        return dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && Intrinsics.e(this.f4481c, aVar.f4481c) && Intrinsics.e(this.f4482d, aVar.f4482d) && this.f4483e == aVar.f4483e && this.f4484f == aVar.f4484f && Intrinsics.e(this.f4485g, aVar.f4485g) && this.f4486h == aVar.f4486h;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        androidx.compose.foundation.interaction.l lVar = this.f4481c;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        h1 h1Var = this.f4482d;
        int iC = w.c(w.c((iHashCode2 + (h1Var != null ? h1Var.hashCode() : 0)) * 31, 31, this.f4483e), 31, this.f4484f);
        androidx.compose.ui.semantics.k kVar = this.f4485g;
        return this.f4486h.hashCode() + ((iC + (kVar != null ? Integer.hashCode(kVar.f8227a) : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        d dVar = (d) pVar;
        boolean z = dVar.N;
        boolean z2 = this.b;
        if (z != z2) {
            dVar.N = z2;
            c0.e(dVar);
        }
        dVar.o1(this.f4481c, this.f4482d, this.f4483e, this.f4484f, null, this.f4485g, this.f4486h);
    }
}

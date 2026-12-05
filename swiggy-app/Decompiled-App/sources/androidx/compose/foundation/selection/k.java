package androidx.compose.foundation.selection;

import androidx.compose.foundation.h1;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import androidx.compose.ui.state.ToggleableState;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/k;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/selection/l;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class k extends y0 {
    public final ToggleableState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f4502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f4503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.semantics.k f4505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f4506g;

    public k(ToggleableState toggleableState, androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        this.b = toggleableState;
        this.f4502c = lVar;
        this.f4503d = h1Var;
        this.f4504e = z;
        this.f4505f = kVar;
        this.f4506g = function0;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        l lVar = new l(this.f4502c, this.f4503d, false, this.f4504e, null, this.f4505f, this.f4506g);
        lVar.N = this.b;
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.b == kVar.b && Intrinsics.e(this.f4502c, kVar.f4502c) && Intrinsics.e(this.f4503d, kVar.f4503d) && this.f4504e == kVar.f4504e && this.f4505f.equals(kVar.f4505f) && this.f4506g == kVar.f4506g;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        androidx.compose.foundation.interaction.l lVar = this.f4502c;
        int iHashCode2 = (iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31;
        h1 h1Var = this.f4503d;
        return this.f4506g.hashCode() + androidx.camera.camera2.internal.l.b(this.f4505f.f8227a, w.c(w.c((iHashCode2 + (h1Var != null ? h1Var.hashCode() : 0)) * 31, 31, false), 31, this.f4504e), 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        l lVar = (l) pVar;
        ToggleableState toggleableState = lVar.N;
        ToggleableState toggleableState2 = this.b;
        if (toggleableState != toggleableState2) {
            lVar.N = toggleableState2;
            c0.e(lVar);
        }
        lVar.o1(this.f4502c, this.f4503d, false, this.f4504e, null, this.f4505f, this.f4506g);
    }
}

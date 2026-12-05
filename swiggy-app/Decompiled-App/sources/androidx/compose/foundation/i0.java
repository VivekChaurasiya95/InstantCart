package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/i0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class i0 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.interaction.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f3493c;

    public i0(androidx.compose.foundation.interaction.l lVar, Function0 function0) {
        this.b = lVar;
        this.f3493c = function0;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new k0(this.b, this.f3493c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Intrinsics.e(this.b, i0Var.b) && this.f3493c == i0Var.f3493c;
    }

    public final int hashCode() {
        androidx.compose.foundation.interaction.l lVar = this.b;
        return Boolean.hashCode(true) + androidx.activity.a.e(this.f3493c, defpackage.w.c(defpackage.w.c((lVar != null ? lVar.hashCode() : 0) * 961, 31, false), 29791, true), 923521);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        k0 k0Var = (k0) pVar;
        k0Var.getClass();
        boolean z = !k0Var.v;
        k0Var.o1(this.b, null, false, true, null, null, this.f3493c);
        if (z) {
            k0Var.p1(false);
            k0Var.p1(true);
        }
    }
}

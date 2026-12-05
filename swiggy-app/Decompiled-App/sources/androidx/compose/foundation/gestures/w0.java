package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/w0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/gestures/e1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class w0 extends androidx.compose.ui.node.y0 {
    public final f1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Orientation f3474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f3477f;

    public w0(f1 f1Var, Orientation orientation, boolean z, boolean z2, androidx.compose.foundation.interaction.l lVar) {
        this.b = f1Var;
        this.f3474c = orientation;
        this.f3475d = z;
        this.f3476e = z2;
        this.f3477f = lVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new e1(null, null, null, this.f3474c, this.b, this.f3477f, this.f3475d, this.f3476e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.e(this.b, w0Var.b) && this.f3474c == w0Var.f3474c && this.f3475d == w0Var.f3475d && this.f3476e == w0Var.f3476e && Intrinsics.e(this.f3477f, w0Var.f3477f);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c((this.f3474c.hashCode() + (this.b.hashCode() * 31)) * 961, 31, this.f3475d), 961, this.f3476e);
        androidx.compose.foundation.interaction.l lVar = this.f3477f;
        return (iC + (lVar != null ? lVar.hashCode() : 0)) * 31;
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((e1) pVar).v1(null, null, null, this.f3474c, this.b, this.f3477f, this.f3475d, this.f3476e);
    }
}

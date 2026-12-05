package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/material/w0;", "T", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/material/y0;", "material"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class w0<T> extends androidx.compose.ui.node.y0 {
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.g0 f6042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Orientation f6043d;

    public w0(q qVar, androidx.compose.animation.core.g0 g0Var, Orientation orientation) {
        this.b = qVar;
        this.f6042c = g0Var;
        this.f6043d = orientation;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        y0 y0Var = new y0();
        y0Var.o = this.b;
        y0Var.p = this.f6042c;
        y0Var.q = this.f6043d;
        return y0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.e(this.b, w0Var.b) && this.f6042c == w0Var.f6042c && this.f6043d == w0Var.f6043d;
    }

    public final int hashCode() {
        return this.f6043d.hashCode() + ((this.f6042c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        y0 y0Var = (y0) pVar;
        y0Var.o = this.b;
        y0Var.p = this.f6042c;
        y0Var.q = this.f6043d;
    }
}

package androidx.compose.foundation.lazy;

import androidx.compose.runtime.y2;
import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/h0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/lazy/i0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class h0 extends y0 {
    public final y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f3893c;

    public h0(y2 y2Var, y2 y2Var2, int i2) {
        y2Var = (i2 & 2) != 0 ? null : y2Var;
        y2Var2 = (i2 & 4) != 0 ? null : y2Var2;
        this.b = y2Var;
        this.f3893c = y2Var2;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        i0 i0Var = new i0();
        i0Var.o = 1.0f;
        i0Var.p = this.b;
        i0Var.q = this.f3893c;
        return i0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f3893c, h0Var.f3893c);
    }

    public final int hashCode() {
        y2 y2Var = this.b;
        int iHashCode = (y2Var != null ? y2Var.hashCode() : 0) * 31;
        y2 y2Var2 = this.f3893c;
        return Float.hashCode(1.0f) + ((iHashCode + (y2Var2 != null ? y2Var2.hashCode() : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        i0 i0Var = (i0) pVar;
        i0Var.o = 1.0f;
        i0Var.p = this.b;
        i0Var.q = this.f3893c;
    }
}

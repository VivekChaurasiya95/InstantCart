package androidx.compose.animation;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/t1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/animation/u1;", "animation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class t1 extends androidx.compose.ui.node.y0 {
    public final s0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f2839c;

    public t1(s0 s0Var, Function0 function0) {
        this.b = s0Var;
        this.f2839c = function0;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new u1(this.b, this.f2839c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return t1Var.f2839c == this.f2839c && t1Var.b == this.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2839c.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        u1 u1Var = (u1) pVar;
        ((w2) u1Var.o).setValue(this.b);
        ((w2) u1Var.p).setValue(this.f2839c);
    }
}

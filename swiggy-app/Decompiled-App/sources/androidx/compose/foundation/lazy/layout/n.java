package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/n;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/lazy/layout/o;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class n extends androidx.compose.ui.node.y0 {
    public final androidx.compose.animation.core.b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.b0 f4032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.b0 f4033d;

    public n(androidx.compose.animation.core.b0 b0Var, androidx.compose.animation.core.b0 b0Var2, androidx.compose.animation.core.b0 b0Var3) {
        this.b = b0Var;
        this.f4032c = b0Var2;
        this.f4033d = b0Var3;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        o oVar = new o();
        oVar.o = this.b;
        oVar.p = this.f4032c;
        oVar.q = this.f4033d;
        return oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f4032c, nVar.f4032c) && Intrinsics.e(this.f4033d, nVar.f4033d);
    }

    public final int hashCode() {
        androidx.compose.animation.core.b0 b0Var = this.b;
        int iHashCode = (b0Var == null ? 0 : b0Var.hashCode()) * 31;
        androidx.compose.animation.core.b0 b0Var2 = this.f4032c;
        int iHashCode2 = (iHashCode + (b0Var2 == null ? 0 : b0Var2.hashCode())) * 31;
        androidx.compose.animation.core.b0 b0Var3 = this.f4033d;
        return iHashCode2 + (b0Var3 != null ? b0Var3.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        o oVar = (o) pVar;
        oVar.o = this.b;
        oVar.p = this.f4032c;
        oVar.q = this.f4033d;
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.b + ", placementSpec=" + this.f4032c + ", fadeOutSpec=" + this.f4033d + ')';
    }
}

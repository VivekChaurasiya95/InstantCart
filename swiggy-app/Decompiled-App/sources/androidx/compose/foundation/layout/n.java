package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/n;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/o;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class n extends androidx.compose.ui.node.y0 {
    public final androidx.compose.ui.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3605c;

    public n(androidx.compose.ui.c cVar, boolean z, Function1 function1) {
        this.b = cVar;
        this.f3605c = z;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        o oVar = new o();
        oVar.o = this.b;
        oVar.p = this.f3605c;
        return oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        n nVar = obj instanceof n ? (n) obj : null;
        return nVar != null && Intrinsics.e(this.b, nVar.b) && this.f3605c == nVar.f3605c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3605c) + (this.b.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        o oVar = (o) pVar;
        oVar.o = this.b;
        oVar.p = this.f3605c;
    }
}

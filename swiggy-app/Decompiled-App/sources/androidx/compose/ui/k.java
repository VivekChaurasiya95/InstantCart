package androidx.compose.ui;

import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/k;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/l;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class k extends y0 {
    public final androidx.compose.runtime.w b;

    public k(androidx.compose.runtime.internal.k kVar) {
        this.b = kVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        l lVar = new l();
        lVar.o = this.b;
        return lVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k) && Intrinsics.e(((k) obj).b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        l lVar = (l) pVar;
        androidx.compose.runtime.w wVar = this.b;
        lVar.o = wVar;
        androidx.compose.ui.node.k.j(lVar).a0(wVar);
    }
}

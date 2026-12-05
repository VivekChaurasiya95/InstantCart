package androidx.compose.ui.draw;

import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/i;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/draw/c;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class i extends y0 {
    public final Function1 b;

    public i(Function1 function1) {
        this.b = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new c(new d(), this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return this.b == ((i) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        c cVar = (c) pVar;
        cVar.q = this.b;
        cVar.a1();
    }
}

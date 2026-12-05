package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.selection.h0;
import androidx.compose.foundation.w;
import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/b;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/contextmenu/modifier/c;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class b extends y0 {
    public final h0 b;

    public b(h0 h0Var) {
        this.b = h0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        c cVar = new c();
        cVar.q = this.b;
        w wVar = new w(cVar, 3);
        a aVar = new a();
        aVar.o = wVar;
        cVar.a1(aVar);
        return cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.b == ((b) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((c) pVar).q = this.b;
    }
}

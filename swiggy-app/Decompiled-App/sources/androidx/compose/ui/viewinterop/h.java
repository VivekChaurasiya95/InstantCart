package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/viewinterop/h;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/viewinterop/i;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class h extends y0 {
    public final Function1 b;

    public h(Function1 function1) {
        this.b = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        return new i(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return this.b == ((h) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        i iVar = (i) pVar;
        Function1 function1 = this.b;
        iVar.o = function1;
        if (iVar.n) {
            ((AndroidViewHolder$layoutNode$1$coreModifier$4) function1).invoke(iVar.p);
        }
    }
}

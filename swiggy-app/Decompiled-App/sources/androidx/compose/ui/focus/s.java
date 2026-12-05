package androidx.compose.ui.focus;

import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/s;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/focus/v;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class s extends y0 {
    public final r b;

    public s(r rVar) {
        this.b = rVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        v vVar = new v();
        vVar.o = this.b;
        return vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Intrinsics.e(this.b, ((s) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        v vVar = (v) pVar;
        vVar.o.f6984a.j(vVar);
        r rVar = this.b;
        vVar.o = rVar;
        rVar.f6984a.b(vVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.b + ')';
    }
}

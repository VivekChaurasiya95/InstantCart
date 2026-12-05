package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.a0;
import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/n;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/contextmenu/modifier/p;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class n extends y0 {
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f4666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f4667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f4668e;

    public n(q qVar, Function1 function1, Function1 function2, a0 a0Var) {
        this.b = qVar;
        this.f4666c = function1;
        this.f4667d = function2;
        this.f4668e = a0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new p(this.b, this.f4666c, this.f4667d, this.f4668e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.b == nVar.b && this.f4666c == nVar.f4666c && this.f4667d == nVar.f4667d && this.f4668e == nVar.f4668e;
    }

    public final int hashCode() {
        return this.f4668e.hashCode() + androidx.activity.a.b(androidx.activity.a.b(this.b.hashCode() * 31, 31, this.f4666c), 31, this.f4667d);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        p pVar2 = (p) pVar;
        pVar2.q.f4669a = null;
        q qVar = this.b;
        pVar2.q = qVar;
        qVar.f4669a = pVar2;
        qVar.b = pVar2.n ? ToolbarHandlerState.Attached : ToolbarHandlerState.Detached;
        pVar2.r = this.f4666c;
        pVar2.s = this.f4667d;
        pVar2.t = this.f4668e;
    }
}

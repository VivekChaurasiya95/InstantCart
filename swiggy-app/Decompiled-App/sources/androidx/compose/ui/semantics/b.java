package androidx.compose.ui.semantics;

import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/semantics/b;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/semantics/e;", "Landroidx/compose/ui/semantics/q;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b extends y0 implements q {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f8217c;

    public b(Function1 function1, boolean z) {
        this.b = z;
        this.f8217c = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new e(this.f8217c, this.b, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.b == bVar.b && this.f8217c == bVar.f8217c;
    }

    public final int hashCode() {
        return this.f8217c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }

    @Override // androidx.compose.ui.semantics.q
    public final n p() {
        n nVar = new n();
        nVar.f8242c = this.b;
        this.f8217c.invoke(nVar);
        return nVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        e eVar = (e) pVar;
        eVar.o = this.b;
        eVar.q = this.f8217c;
    }
}

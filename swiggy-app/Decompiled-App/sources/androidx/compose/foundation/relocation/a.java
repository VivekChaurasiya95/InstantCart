package androidx.compose.foundation.relocation;

import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/a;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/relocation/e;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class a extends y0 {
    public final c b;

    public a(c cVar) {
        this.b = cVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        e eVar = new e();
        eVar.o = this.b;
        return eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return Intrinsics.e(this.b, ((a) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        e eVar = (e) pVar;
        c cVar = eVar.o;
        if (cVar instanceof c) {
            cVar.f4472a.j(eVar);
        }
        c cVar2 = this.b;
        if (cVar2 instanceof c) {
            cVar2.f4472a.b(eVar);
        }
        eVar.o = cVar2;
    }
}

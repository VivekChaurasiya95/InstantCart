package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/c;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/input/nestedscroll/e;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class c extends y0 {
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7492c;

    public c(a aVar, b bVar) {
        this.b = aVar;
        this.f7492c = bVar;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        return new e(this.b, this.f7492c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(cVar.b, this.b) && Intrinsics.e(cVar.f7492c, this.f7492c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        b bVar = this.f7492c;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        e eVar = (e) pVar;
        eVar.o = this.b;
        b bVar = eVar.p;
        if (bVar.f7489a == eVar) {
            bVar.f7489a = null;
        }
        b bVar2 = this.f7492c;
        if (bVar2 == null) {
            eVar.p = new b();
        } else if (bVar2 != bVar) {
            eVar.p = bVar2;
        }
        if (eVar.n) {
            b bVar3 = eVar.p;
            bVar3.f7489a = eVar;
            bVar3.b = null;
            eVar.q = null;
            bVar3.f7490c = new NestedScrollNode$updateDispatcherFields$1(eVar);
            bVar3.f7491d = eVar.O0();
        }
    }
}

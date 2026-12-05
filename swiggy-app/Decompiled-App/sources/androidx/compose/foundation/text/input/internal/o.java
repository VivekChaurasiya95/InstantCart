package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/o;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/input/internal/p;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class o extends y0 {
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i1 f4811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f4812d;

    public o(b bVar, i1 i1Var, p0 p0Var) {
        this.b = bVar;
        this.f4811c = i1Var;
        this.f4812d = p0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new p(this.b, this.f4811c, this.f4812d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return Intrinsics.e(this.b, oVar.b) && this.f4811c == oVar.f4811c && this.f4812d == oVar.f4812d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4812d.hashCode() + ((this.f4811c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) throws Throwable {
        p pVar2 = (p) pVar;
        if (pVar2.n) {
            pVar2.o.b();
            pVar2.o.k(pVar2);
        }
        b bVar = this.b;
        pVar2.o = bVar;
        if (pVar2.n) {
            if (bVar.f4791a != null) {
                androidx.compose.foundation.internal.a.c("Expected textInputModifierNode to be null");
            }
            bVar.f4791a = pVar2;
        }
        pVar2.p = this.f4811c;
        pVar2.q = this.f4812d;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.b + ", legacyTextFieldState=" + this.f4811c + ", textFieldSelectionManager=" + this.f4812d + ')';
    }
}

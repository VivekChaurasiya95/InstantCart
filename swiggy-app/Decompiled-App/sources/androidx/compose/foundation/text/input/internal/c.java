package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.g0;
import androidx.compose.ui.text.input.y;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/c;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/input/internal/g;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c extends y0 {
    public final g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f4794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i1 f4795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.text.input.r f4798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p0 f4799h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.input.j f4800i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.ui.focus.r f4801j;

    public c(g0 g0Var, y yVar, i1 i1Var, boolean z, boolean z2, androidx.compose.ui.text.input.r rVar, p0 p0Var, androidx.compose.ui.text.input.j jVar, androidx.compose.ui.focus.r rVar2) {
        this.b = g0Var;
        this.f4794c = yVar;
        this.f4795d = i1Var;
        this.f4796e = z;
        this.f4797f = z2;
        this.f4798g = rVar;
        this.f4799h = p0Var;
        this.f4800i = jVar;
        this.f4801j = rVar2;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        g gVar = new g();
        gVar.q = this.b;
        gVar.r = this.f4794c;
        gVar.s = this.f4795d;
        gVar.t = this.f4796e;
        gVar.u = this.f4797f;
        gVar.v = this.f4798g;
        p0 p0Var = this.f4799h;
        gVar.w = p0Var;
        gVar.x = this.f4800i;
        gVar.y = this.f4801j;
        p0Var.f5197f = new d(gVar, 3);
        return gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.b.equals(cVar.b) && Intrinsics.e(this.f4794c, cVar.f4794c) && this.f4795d == cVar.f4795d && this.f4796e == cVar.f4796e && this.f4797f == cVar.f4797f && this.f4798g.equals(cVar.f4798g) && this.f4799h == cVar.f4799h && Intrinsics.e(this.f4800i, cVar.f4800i) && Intrinsics.e(this.f4801j, cVar.f4801j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4801j.hashCode() + ((this.f4800i.hashCode() + ((this.f4799h.hashCode() + ((this.f4798g.hashCode() + w.c(w.c(w.c((this.f4795d.hashCode() + ((this.f4794c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.f4796e), 31, this.f4797f), 31, false)) * 31)) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        g gVar = (g) pVar;
        boolean z = gVar.u;
        boolean z2 = false;
        boolean z3 = z && !gVar.t;
        androidx.compose.ui.text.input.j jVar = gVar.x;
        p0 p0Var = gVar.w;
        boolean z4 = this.f4796e;
        boolean z5 = this.f4797f;
        if (z5 && !z4) {
            z2 = true;
        }
        gVar.q = this.b;
        y yVar = this.f4794c;
        gVar.r = yVar;
        gVar.s = this.f4795d;
        gVar.t = z4;
        gVar.u = z5;
        gVar.v = this.f4798g;
        p0 p0Var2 = this.f4799h;
        gVar.w = p0Var2;
        androidx.compose.ui.text.input.j jVar2 = this.f4800i;
        gVar.x = jVar2;
        gVar.y = this.f4801j;
        if (z5 != z || z2 != z3 || !Intrinsics.e(jVar2, jVar) || !a1.c(yVar.b)) {
            c0.e(gVar);
        }
        if (p0Var2 != p0Var) {
            p0Var2.f5197f = new androidx.activity.e(gVar, 14);
        }
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.b + ", value=" + this.f4794c + ", state=" + this.f4795d + ", readOnly=" + this.f4796e + ", enabled=" + this.f4797f + ", isPassword=false, offsetMapping=" + this.f4798g + ", manager=" + this.f4799h + ", imeOptions=" + this.f4800i + ", focusRequester=" + this.f4801j + ')';
    }
}

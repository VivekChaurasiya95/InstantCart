package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.i0;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.ui.node.x1;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.f0;
import androidx.compose.ui.text.input.g0;
import androidx.compose.ui.text.input.y;
import kotlin.Unit;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.compose.ui.node.j implements x1 {
    public g0 q;
    public y r;
    public i1 s;
    public boolean t;
    public boolean u;
    public androidx.compose.ui.text.input.r v;
    public p0 w;
    public androidx.compose.ui.text.input.j x;
    public androidx.compose.ui.focus.r y;

    public static void d1(i1 i1Var, String str, boolean z, boolean z2) {
        if (z || !z2) {
            return;
        }
        f0 f0Var = i1Var.f4759e;
        i0 i0Var = i1Var.v;
        if (f0Var == null) {
            int length = str.length();
            i0Var.invoke(new y(4, str, com.facebook.appevents.j.e(length, length)));
        } else {
            y yVarC = i1Var.f4758d.c(a0.j(new androidx.compose.ui.text.input.c(), new androidx.compose.ui.text.input.a(str, 1)));
            f0Var.a(null, yVarC);
            i0Var.invoke(yVarC);
        }
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(b0 b0Var) {
        androidx.compose.ui.text.h hVar = this.r.f8540a;
        kotlin.reflect.k[] kVarArr = androidx.compose.ui.semantics.y.f8268a;
        androidx.compose.ui.semantics.a0 a0Var = w.F;
        kotlin.reflect.k[] kVarArr2 = androidx.compose.ui.semantics.y.f8268a;
        kotlin.reflect.k kVar = kVarArr2[18];
        b0Var.a(a0Var, hVar);
        androidx.compose.ui.text.h hVar2 = this.q.f8511a;
        androidx.compose.ui.semantics.a0 a0Var2 = w.G;
        kotlin.reflect.k kVar2 = kVarArr2[19];
        b0Var.a(a0Var2, hVar2);
        long j2 = this.r.b;
        androidx.compose.ui.semantics.a0 a0Var3 = w.H;
        kotlin.reflect.k kVar3 = kVarArr2[20];
        b0Var.a(a0Var3, new a1(j2));
        androidx.compose.ui.semantics.a0 a0Var4 = w.s;
        kotlin.reflect.k kVar4 = kVarArr2[9];
        b0Var.a(a0Var4, androidx.compose.ui.autofill.o.f6873a);
        androidx.compose.ui.autofill.g gVarD = androidx.compose.ui.autofill.s.d(this.r.f8540a);
        if (gVarD != null) {
            androidx.compose.ui.semantics.a0 a0Var5 = w.t;
            kotlin.reflect.k kVar5 = kVarArr2[10];
            b0Var.a(a0Var5, gVarD);
        }
        int i2 = 0;
        androidx.compose.ui.semantics.y.f(b0Var, new e(this, i2));
        int i3 = this.x.f8517d;
        int i4 = 4;
        int i5 = 6;
        if (i3 == 6) {
            androidx.compose.ui.autofill.q.f6877a.getClass();
            androidx.compose.ui.autofill.f fVar = androidx.compose.ui.autofill.p.f6875c;
            androidx.compose.ui.semantics.a0 a0Var6 = w.r;
            kotlin.reflect.k kVar6 = kVarArr2[8];
            b0Var.a(a0Var6, fVar);
        } else if (i3 == 7 || i3 == 8) {
            androidx.compose.ui.autofill.q.f6877a.getClass();
            androidx.compose.ui.autofill.f fVar2 = androidx.compose.ui.autofill.p.b;
            androidx.compose.ui.semantics.a0 a0Var7 = w.r;
            kotlin.reflect.k kVar7 = kVarArr2[8];
            b0Var.a(a0Var7, fVar2);
        } else if (i3 == 4) {
            androidx.compose.ui.autofill.q.f6877a.getClass();
            androidx.compose.ui.autofill.f fVar3 = androidx.compose.ui.autofill.p.f6876d;
            androidx.compose.ui.semantics.a0 a0Var8 = w.r;
            kotlin.reflect.k kVar8 = kVarArr2[8];
            b0Var.a(a0Var8, fVar3);
        }
        if (!this.u) {
            b0Var.a(w.f8263j, Unit.f87273a);
        }
        int i6 = 1;
        boolean z = this.u && !this.t;
        androidx.compose.ui.semantics.a0 a0Var9 = w.O;
        kotlin.reflect.k kVar9 = kVarArr2[28];
        b0Var.a(a0Var9, Boolean.valueOf(z));
        androidx.compose.ui.semantics.y.c(b0Var, new e(this, i6));
        int i7 = 2;
        if (z) {
            b0Var.a(androidx.compose.ui.semantics.m.f8238k, new androidx.compose.ui.semantics.a(null, new e(this, i7)));
            b0Var.a(androidx.compose.ui.semantics.m.o, new androidx.compose.ui.semantics.a(null, new e(this, b0Var)));
        }
        b0Var.a(androidx.compose.ui.semantics.m.f8237j, new androidx.compose.ui.semantics.a(null, new f(this, i2)));
        int i8 = this.x.f8518e;
        d dVar = new d(this, 5);
        b0Var.a(w.I, new androidx.compose.ui.text.input.i(i8));
        b0Var.a(androidx.compose.ui.semantics.m.p, new androidx.compose.ui.semantics.a(null, dVar));
        androidx.compose.ui.semantics.y.e(b0Var, null, new d(this, i5));
        b0Var.a(androidx.compose.ui.semantics.m.f8230c, new androidx.compose.ui.semantics.a(null, new d(this, i2)));
        if (!a1.c(this.r.b)) {
            b0Var.a(androidx.compose.ui.semantics.m.q, new androidx.compose.ui.semantics.a(null, new d(this, i6)));
            if (this.u && !this.t) {
                b0Var.a(androidx.compose.ui.semantics.m.r, new androidx.compose.ui.semantics.a(null, new d(this, i7)));
            }
        }
        if (!this.u || this.t) {
            return;
        }
        b0Var.a(androidx.compose.ui.semantics.m.s, new androidx.compose.ui.semantics.a(null, new d(this, i4)));
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean L0() {
        return true;
    }
}

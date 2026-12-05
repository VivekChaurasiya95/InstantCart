package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import androidx.compose.ui.text.b1;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/f;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/modifiers/i;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class f extends y0 {
    public final androidx.compose.ui.text.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b1 f4955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f4956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f4957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f4962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f4963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f4964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f4965m;

    public f(androidx.compose.ui.text.h hVar, b1 b1Var, androidx.compose.ui.text.font.h hVar2, Function1 function1, int i2, boolean z, int i3, int i4, List list, Function1 function2, d0 d0Var, Function1 function3) {
        this.b = hVar;
        this.f4955c = b1Var;
        this.f4956d = hVar2;
        this.f4957e = function1;
        this.f4958f = i2;
        this.f4959g = z;
        this.f4960h = i3;
        this.f4961i = i4;
        this.f4962j = list;
        this.f4963k = function2;
        this.f4964l = d0Var;
        this.f4965m = function3;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        i iVar = new i();
        iVar.o = this.b;
        iVar.p = this.f4955c;
        iVar.q = this.f4956d;
        iVar.r = this.f4957e;
        iVar.s = this.f4958f;
        iVar.t = this.f4959g;
        iVar.u = this.f4960h;
        iVar.v = this.f4961i;
        iVar.w = this.f4962j;
        iVar.x = this.f4963k;
        iVar.y = this.f4964l;
        iVar.z = this.f4965m;
        return iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f4964l, fVar.f4964l) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f4955c, fVar.f4955c) && Intrinsics.e(this.f4962j, fVar.f4962j) && Intrinsics.e(this.f4956d, fVar.f4956d) && this.f4957e == fVar.f4957e && this.f4965m == fVar.f4965m && this.f4958f == fVar.f4958f && this.f4959g == fVar.f4959g && this.f4960h == fVar.f4960h && this.f4961i == fVar.f4961i && this.f4963k == fVar.f4963k;
    }

    public final int hashCode() {
        int iHashCode = (this.f4956d.hashCode() + a1.f(this.f4955c, this.b.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.f4957e;
        int iC = (((w.c(androidx.camera.camera2.internal.l.b(this.f4958f, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.f4959g) + this.f4960h) * 31) + this.f4961i) * 31;
        List list = this.f4962j;
        int iHashCode2 = (iC + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.f4963k;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 961;
        d0 d0Var = this.f4964l;
        int iHashCode4 = (iHashCode3 + (d0Var != null ? d0Var.hashCode() : 0)) * 31;
        Function1 function3 = this.f4965m;
        return iHashCode4 + (function3 != null ? function3.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        boolean z;
        i iVar = (i) pVar;
        d0 d0Var = iVar.y;
        d0 d0Var2 = this.f4964l;
        boolean zE = Intrinsics.e(d0Var2, d0Var);
        iVar.y = d0Var2;
        boolean z2 = false;
        boolean z3 = true;
        b1 b1Var = this.f4955c;
        if (zE) {
            b1 b1Var2 = iVar.p;
            if (b1Var == b1Var2) {
                b1Var.getClass();
            } else if (!b1Var.f8379a.c(b1Var2.f8379a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        String str = iVar.o.b;
        androidx.compose.ui.text.h hVar = this.b;
        boolean zE2 = Intrinsics.e(str, hVar.b);
        boolean z4 = (zE2 && Intrinsics.e(iVar.o.f8469a, hVar.f8469a)) ? false : true;
        if (z4) {
            iVar.o = hVar;
        }
        if (!zE2) {
            iVar.D = null;
        }
        boolean z5 = !iVar.p.d(b1Var);
        iVar.p = b1Var;
        List list = iVar.w;
        List list2 = this.f4962j;
        if (!Intrinsics.e(list, list2)) {
            iVar.w = list2;
            z5 = true;
        }
        int i2 = iVar.v;
        int i3 = this.f4961i;
        if (i2 != i3) {
            iVar.v = i3;
            z5 = true;
        }
        int i4 = iVar.u;
        int i5 = this.f4960h;
        if (i4 != i5) {
            iVar.u = i5;
            z5 = true;
        }
        boolean z6 = iVar.t;
        boolean z7 = this.f4959g;
        if (z6 != z7) {
            iVar.t = z7;
            z5 = true;
        }
        androidx.compose.ui.text.font.h hVar2 = iVar.q;
        androidx.compose.ui.text.font.h hVar3 = this.f4956d;
        if (!Intrinsics.e(hVar2, hVar3)) {
            iVar.q = hVar3;
            z5 = true;
        }
        int i6 = iVar.s;
        int i7 = this.f4958f;
        if (i6 != i7) {
            iVar.s = i7;
            z5 = true;
        }
        Function1 function1 = iVar.r;
        Function1 function2 = this.f4957e;
        if (function1 != function2) {
            iVar.r = function2;
            z2 = true;
        }
        Function1 function3 = iVar.x;
        Function1 function4 = this.f4963k;
        if (function3 != function4) {
            iVar.x = function4;
            z2 = true;
        }
        Function1 function5 = iVar.z;
        Function1 function6 = this.f4965m;
        if (function5 != function6) {
            iVar.z = function6;
        } else {
            z3 = z2;
        }
        if (z4 || z5 || z3) {
            iVar.a1().g(iVar.o, iVar.p, iVar.q, iVar.s, iVar.t, iVar.u, iVar.v, iVar.w);
        }
        if (iVar.n) {
            if (z4 || (z && iVar.C != null)) {
                c0.e(iVar);
            }
            if (z4 || z5 || z3) {
                c0.d(iVar);
                androidx.compose.ui.node.k.f(iVar);
            }
            if (z) {
                androidx.compose.ui.node.k.f(iVar);
            }
        }
    }
}

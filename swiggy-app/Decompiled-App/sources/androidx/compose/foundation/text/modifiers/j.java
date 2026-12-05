package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import androidx.compose.ui.text.b1;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/modifiers/j;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/text/modifiers/m;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class j extends y0 {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b1 f4970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.font.h f4971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f4976i;

    public j(String str, b1 b1Var, androidx.compose.ui.text.font.h hVar, int i2, boolean z, int i3, int i4, d0 d0Var) {
        this.b = str;
        this.f4970c = b1Var;
        this.f4971d = hVar;
        this.f4972e = i2;
        this.f4973f = z;
        this.f4974g = i3;
        this.f4975h = i4;
        this.f4976i = d0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        m mVar = new m();
        mVar.o = this.b;
        mVar.p = this.f4970c;
        mVar.q = this.f4971d;
        mVar.r = this.f4972e;
        mVar.s = this.f4973f;
        mVar.t = this.f4974g;
        mVar.u = this.f4975h;
        mVar.v = this.f4976i;
        return mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f4976i, jVar.f4976i) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f4970c, jVar.f4970c) && Intrinsics.e(this.f4971d, jVar.f4971d) && this.f4972e == jVar.f4972e && this.f4973f == jVar.f4973f && this.f4974g == jVar.f4974g && this.f4975h == jVar.f4975h;
    }

    public final int hashCode() {
        int iC = (((w.c(androidx.camera.camera2.internal.l.b(this.f4972e, (this.f4971d.hashCode() + a1.f(this.f4970c, this.b.hashCode() * 31, 31)) * 31, 31), 31, this.f4973f) + this.f4974g) * 31) + this.f4975h) * 31;
        d0 d0Var = this.f4976i;
        return iC + (d0Var != null ? d0Var.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        boolean z;
        m mVar = (m) pVar;
        d0 d0Var = mVar.v;
        d0 d0Var2 = this.f4976i;
        boolean zE = Intrinsics.e(d0Var2, d0Var);
        mVar.v = d0Var2;
        boolean z2 = false;
        boolean z3 = true;
        b1 b1Var = this.f4970c;
        if (zE) {
            b1 b1Var2 = mVar.p;
            if (b1Var == b1Var2) {
                b1Var.getClass();
            } else if (!b1Var.f8379a.c(b1Var2.f8379a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        String str = mVar.o;
        String str2 = this.b;
        if (!Intrinsics.e(str, str2)) {
            mVar.o = str2;
            mVar.A = null;
            z2 = true;
        }
        boolean z4 = !mVar.p.d(b1Var);
        mVar.p = b1Var;
        int i2 = mVar.u;
        int i3 = this.f4975h;
        if (i2 != i3) {
            mVar.u = i3;
            z4 = true;
        }
        int i4 = mVar.t;
        int i5 = this.f4974g;
        if (i4 != i5) {
            mVar.t = i5;
            z4 = true;
        }
        boolean z5 = mVar.s;
        boolean z6 = this.f4973f;
        if (z5 != z6) {
            mVar.s = z6;
            z4 = true;
        }
        androidx.compose.ui.text.font.h hVar = mVar.q;
        androidx.compose.ui.text.font.h hVar2 = this.f4971d;
        if (!Intrinsics.e(hVar, hVar2)) {
            mVar.q = hVar2;
            z4 = true;
        }
        int i6 = mVar.r;
        int i7 = this.f4972e;
        if (i6 == i7) {
            z3 = z4;
        } else {
            mVar.r = i7;
        }
        if (z || z2 || z3) {
            mVar.y = null;
        }
        if (z2 || z3) {
            mVar.a1().f(mVar.o, mVar.p, mVar.q, mVar.r, mVar.s, mVar.t, mVar.u);
        }
        if (mVar.n) {
            if (z2 || (z && mVar.z != null)) {
                c0.e(mVar);
            }
            if (z2 || z3) {
                c0.d(mVar);
                androidx.compose.ui.node.k.f(mVar);
            }
            if (z) {
                androidx.compose.ui.node.k.f(mVar);
            }
        }
    }
}

package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.m2;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f5173a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.text.x0 f5174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.input.r f5175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b1 f5176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.text.h f5178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.text.input.y f5179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m2 f5180i;

    public l0(androidx.compose.ui.text.input.y yVar, androidx.compose.ui.text.input.r rVar, m2 m2Var, b1 b1Var) {
        androidx.compose.ui.text.h hVar = yVar.f8540a;
        long j2 = yVar.b;
        androidx.compose.ui.text.x0 x0Var = m2Var != null ? m2Var.f4920a : null;
        this.f5173a = hVar;
        this.b = j2;
        this.f5174c = x0Var;
        this.f5175d = rVar;
        this.f5176e = b1Var;
        this.f5177f = j2;
        this.f5178g = hVar;
        this.f5179h = yVar;
        this.f5180i = m2Var;
    }

    public final void A() {
        Integer numD;
        this.f5176e.f5128a = null;
        if (this.f5178g.b.length() <= 0 || (numD = d()) == null) {
            return;
        }
        int iIntValue = numD.intValue();
        E(iIntValue, iIntValue);
    }

    public final void B() {
        androidx.compose.ui.text.x0 x0Var;
        if (this.f5178g.b.length() <= 0 || (x0Var = this.f5174c) == null) {
            return;
        }
        int iK = k(x0Var, -1);
        E(iK, iK);
    }

    public final void C() {
        m2 m2Var;
        if (this.f5178g.b.length() <= 0 || (m2Var = this.f5180i) == null) {
            return;
        }
        int iL = l(m2Var, -1);
        E(iL, iL);
    }

    public final void D() {
        if (this.f5178g.b.length() > 0) {
            int i2 = androidx.compose.ui.text.a1.f8308c;
            this.f5177f = com.facebook.appevents.j.e((int) (this.b >> 32), (int) (this.f5177f & 4294967295L));
        }
    }

    public final void E(int i2, int i3) {
        this.f5177f = com.facebook.appevents.j.e(i2, i3);
    }

    public final int F() {
        long j2 = this.f5177f;
        int i2 = androidx.compose.ui.text.a1.f8308c;
        return this.f5175d.b((int) (j2 & 4294967295L));
    }

    public final List a(Function1 function1) {
        if (!androidx.compose.ui.text.a1.c(this.f5177f)) {
            return kotlin.collections.a0.j(new androidx.compose.ui.text.input.a("", 0), new androidx.compose.ui.text.input.x(androidx.compose.ui.text.a1.f(this.f5177f), androidx.compose.ui.text.a1.f(this.f5177f)));
        }
        androidx.compose.ui.text.input.f fVar = (androidx.compose.ui.text.input.f) function1.invoke(this);
        if (fVar != null) {
            return kotlin.collections.z.c(fVar);
        }
        return null;
    }

    public final androidx.compose.ui.text.h b() {
        return this.f5178g;
    }

    public final Integer c() {
        androidx.compose.ui.text.x0 x0Var = this.f5174c;
        if (x0Var == null) {
            return null;
        }
        androidx.compose.ui.text.x xVar = x0Var.b;
        int iE = androidx.compose.ui.text.a1.e(this.f5177f);
        androidx.compose.ui.text.input.r rVar = this.f5175d;
        return Integer.valueOf(rVar.a(xVar.c(xVar.d(rVar.b(iE)), true)));
    }

    public final Integer d() {
        androidx.compose.ui.text.x0 x0Var = this.f5174c;
        if (x0Var == null) {
            return null;
        }
        int iF = androidx.compose.ui.text.a1.f(this.f5177f);
        androidx.compose.ui.text.input.r rVar = this.f5175d;
        return Integer.valueOf(rVar.a(x0Var.g(x0Var.b.d(rVar.b(iF)))));
    }

    public final int e() {
        String str = this.f5178g.b;
        long j2 = this.f5177f;
        int i2 = androidx.compose.ui.text.a1.f8308c;
        return androidx.compose.foundation.text.d1.d((int) (j2 & 4294967295L), str);
    }

    public final Integer f() {
        int length;
        androidx.compose.ui.text.x0 x0Var = this.f5174c;
        if (x0Var == null) {
            return null;
        }
        int iF = F();
        while (true) {
            androidx.compose.ui.text.h hVar = this.f5173a;
            if (iF < hVar.b.length()) {
                int length2 = this.f5178g.b.length() - 1;
                if (iF <= length2) {
                    length2 = iF;
                }
                long j2 = x0Var.j(length2);
                int i2 = androidx.compose.ui.text.a1.f8308c;
                int i3 = (int) (j2 & 4294967295L);
                if (i3 > iF) {
                    length = this.f5175d.a(i3);
                    break;
                }
                iF++;
            } else {
                length = hVar.b.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer g() {
        int iA;
        androidx.compose.ui.text.x0 x0Var = this.f5174c;
        if (x0Var == null) {
            return null;
        }
        for (int iF = F(); iF > 0; iF--) {
            int length = this.f5178g.b.length() - 1;
            if (iF <= length) {
                length = iF;
            }
            long j2 = x0Var.j(length);
            int i2 = androidx.compose.ui.text.a1.f8308c;
            int i3 = (int) (j2 >> 32);
            if (i3 < iF) {
                iA = this.f5175d.a(i3);
                return Integer.valueOf(iA);
            }
        }
        iA = 0;
        return Integer.valueOf(iA);
    }

    public final long h() {
        return this.f5177f;
    }

    public final androidx.compose.ui.text.input.y i() {
        return androidx.compose.ui.text.input.y.a(this.f5179h, this.f5178g, this.f5177f, 4);
    }

    public final boolean j() {
        androidx.compose.ui.text.x0 x0Var = this.f5174c;
        return (x0Var != null ? x0Var.h(F()) : null) != ResolvedTextDirection.Rtl;
    }

    public final int k(androidx.compose.ui.text.x0 x0Var, int i2) {
        int iF = F();
        b1 b1Var = this.f5176e;
        if (b1Var.f5128a == null) {
            b1Var.f5128a = Float.valueOf(x0Var.c(iF).f6993a);
        }
        androidx.compose.ui.text.x xVar = x0Var.b;
        int iD = xVar.d(iF) + i2;
        if (iD < 0) {
            return 0;
        }
        if (iD >= xVar.f8697f) {
            return this.f5178g.b.length();
        }
        float fB = xVar.b(iD) - 1.0f;
        Float f2 = b1Var.f5128a;
        f2.getClass();
        float fFloatValue = f2.floatValue();
        if ((j() && fFloatValue >= x0Var.f(iD)) || (!j() && fFloatValue <= x0Var.e(iD))) {
            return xVar.c(iD, true);
        }
        return this.f5175d.a(xVar.g((((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (Float.floatToRawIntBits(f2.floatValue()) << 32)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final int l(m2 m2Var, int i2) {
        androidx.compose.ui.geometry.c cVarG;
        androidx.compose.ui.layout.c0 c0Var = m2Var.b;
        androidx.compose.ui.text.x0 x0Var = m2Var.f4920a;
        if (c0Var == null) {
            cVarG = androidx.compose.ui.geometry.c.f6992e;
        } else {
            androidx.compose.ui.layout.c0 c0Var2 = m2Var.f4921c;
            cVarG = c0Var2 != null ? c0Var2.G(c0Var, true) : null;
            if (cVarG == null) {
                cVarG = androidx.compose.ui.geometry.c.f6992e;
            }
        }
        long j2 = this.f5179h.b;
        int i3 = androidx.compose.ui.text.a1.f8308c;
        androidx.compose.ui.text.input.r rVar = this.f5175d;
        androidx.compose.ui.geometry.c cVarC = x0Var.c(rVar.b((int) (j2 & 4294967295L)));
        float f2 = cVarC.f6993a;
        return rVar.a(x0Var.b.g((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (cVarG.c() & 4294967295L)) * i2) + cVarC.b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32)));
    }

    public final void m() {
        androidx.compose.ui.text.x0 x0Var;
        if (this.f5178g.b.length() <= 0 || (x0Var = this.f5174c) == null) {
            return;
        }
        int iK = k(x0Var, 1);
        E(iK, iK);
    }

    public final void n() {
        m2 m2Var;
        if (this.f5178g.b.length() <= 0 || (m2Var = this.f5180i) == null) {
            return;
        }
        int iL = l(m2Var, 1);
        E(iL, iL);
    }

    public final void o() {
        int iE;
        b1 b1Var = this.f5176e;
        b1Var.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        if (hVar.b.length() > 0) {
            if (j()) {
                r();
                return;
            }
            b1Var.f5128a = null;
            if (hVar.b.length() <= 0 || (iE = e()) == -1) {
                return;
            }
            E(iE, iE);
        }
    }

    public final void p() {
        Integer numF;
        Integer numG;
        b1 b1Var = this.f5176e;
        b1Var.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        if (hVar.b.length() > 0) {
            if (j()) {
                b1Var.f5128a = null;
                if (hVar.b.length() <= 0 || (numG = g()) == null) {
                    return;
                }
                int iIntValue = numG.intValue();
                E(iIntValue, iIntValue);
                return;
            }
            b1Var.f5128a = null;
            if (hVar.b.length() <= 0 || (numF = f()) == null) {
                return;
            }
            int iIntValue2 = numF.intValue();
            E(iIntValue2, iIntValue2);
        }
    }

    public final void q() {
        this.f5176e.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        String str = hVar.b;
        String str2 = hVar.b;
        if (str.length() > 0) {
            int iQ = in.swiggy.android.widget.griddishfirst.view.di.a.q(androidx.compose.ui.text.a1.e(this.f5177f), str2);
            if (iQ == androidx.compose.ui.text.a1.e(this.f5177f) && iQ != str2.length()) {
                iQ = in.swiggy.android.widget.griddishfirst.view.di.a.q(iQ + 1, str2);
            }
            E(iQ, iQ);
        }
    }

    public final void r() {
        this.f5176e.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        if (hVar.b.length() > 0) {
            String str = hVar.b;
            long j2 = this.f5177f;
            int i2 = androidx.compose.ui.text.a1.f8308c;
            int iE = androidx.compose.foundation.text.d1.e((int) (j2 & 4294967295L), str);
            if (iE != -1) {
                E(iE, iE);
            }
        }
    }

    public final void s() {
        this.f5176e.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        String str = hVar.b;
        String str2 = hVar.b;
        if (str.length() > 0) {
            int iR = in.swiggy.android.widget.griddishfirst.view.di.a.r(androidx.compose.ui.text.a1.f(this.f5177f), str2);
            if (iR == androidx.compose.ui.text.a1.f(this.f5177f) && iR != 0) {
                iR = in.swiggy.android.widget.griddishfirst.view.di.a.r(iR - 1, str2);
            }
            E(iR, iR);
        }
    }

    public final void t() {
        int iE;
        b1 b1Var = this.f5176e;
        b1Var.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        if (hVar.b.length() > 0) {
            if (!j()) {
                r();
                return;
            }
            b1Var.f5128a = null;
            if (hVar.b.length() <= 0 || (iE = e()) == -1) {
                return;
            }
            E(iE, iE);
        }
    }

    public final void u() {
        Integer numG;
        Integer numF;
        b1 b1Var = this.f5176e;
        b1Var.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        if (hVar.b.length() > 0) {
            if (j()) {
                b1Var.f5128a = null;
                if (hVar.b.length() <= 0 || (numF = f()) == null) {
                    return;
                }
                int iIntValue = numF.intValue();
                E(iIntValue, iIntValue);
                return;
            }
            b1Var.f5128a = null;
            if (hVar.b.length() <= 0 || (numG = g()) == null) {
                return;
            }
            int iIntValue2 = numG.intValue();
            E(iIntValue2, iIntValue2);
        }
    }

    public final void v() {
        this.f5176e.f5128a = null;
        androidx.compose.ui.text.h hVar = this.f5178g;
        if (hVar.b.length() > 0) {
            int length = hVar.b.length();
            E(length, length);
        }
    }

    public final void w() {
        this.f5176e.f5128a = null;
        if (this.f5178g.b.length() > 0) {
            E(0, 0);
        }
    }

    public final void x() {
        Integer numC;
        this.f5176e.f5128a = null;
        if (this.f5178g.b.length() <= 0 || (numC = c()) == null) {
            return;
        }
        int iIntValue = numC.intValue();
        E(iIntValue, iIntValue);
    }

    public final void y() {
        this.f5176e.f5128a = null;
        if (this.f5178g.b.length() > 0) {
            if (j()) {
                A();
            } else {
                x();
            }
        }
    }

    public final void z() {
        this.f5176e.f5128a = null;
        if (this.f5178g.b.length() > 0) {
            if (j()) {
                x();
            } else {
                A();
            }
        }
    }
}

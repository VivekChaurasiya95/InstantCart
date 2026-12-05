package androidx.compose.foundation.lazy.layout;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 {
    public androidx.compose.ui.unit.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4002d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k0 f4006h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0[] f4000a = l0.f4022a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4003e = 1;

    public i0(k0 k0Var) {
        this.f4006h = k0Var;
    }

    public static void b(i0 i0Var, u0 u0Var, kotlinx.coroutines.d0 d0Var, androidx.compose.ui.graphics.g0 g0Var, int i2, int i3) {
        i0Var.f4006h.getClass();
        long jI = u0Var.i(0);
        i0Var.a(u0Var, d0Var, g0Var, i2, i3, (int) (!u0Var.d() ? jI & 4294967295L : jI >> 32));
    }

    public final void a(u0 u0Var, kotlinx.coroutines.d0 d0Var, androidx.compose.ui.graphics.g0 g0Var, int i2, int i3, int i4) {
        d0[] d0VarArr;
        d0[] d0VarArr2 = this.f4000a;
        int length = d0VarArr2.length;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                this.f4004f = i2;
                this.f4005g = i3;
                break;
            } else {
                d0 d0Var2 = d0VarArr2[i6];
                if (d0Var2 != null && d0Var2.f3960g) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        int iA = u0Var.a();
        int length2 = this.f4000a.length;
        while (true) {
            d0VarArr = this.f4000a;
            if (iA >= length2) {
                break;
            }
            d0 d0Var3 = d0VarArr[iA];
            if (d0Var3 != null) {
                d0Var3.d();
            }
            iA++;
        }
        if (d0VarArr.length != u0Var.a()) {
            this.f4000a = (d0[]) Arrays.copyOf(this.f4000a, u0Var.a());
        }
        this.b = new androidx.compose.ui.unit.b(u0Var.c());
        this.f4001c = i4;
        this.f4002d = u0Var.j();
        this.f4003e = u0Var.b();
        int iA2 = u0Var.a();
        for (int i7 = 0; i7 < iA2; i7++) {
            Object objG = u0Var.g(i7);
            o oVar = objG instanceof o ? (o) objG : null;
            d0[] d0VarArr3 = this.f4000a;
            if (oVar == null) {
                d0 d0Var4 = d0VarArr3[i7];
                if (d0Var4 != null) {
                    d0Var4.d();
                }
                this.f4000a[i7] = null;
            } else {
                d0 d0Var5 = d0VarArr3[i7];
                if (d0Var5 == null) {
                    d0Var5 = new d0(d0Var, g0Var, new h0(this.f4006h, i5));
                    this.f4000a[i7] = d0Var5;
                }
                d0Var5.f3957d = oVar.o;
                d0Var5.f3958e = oVar.p;
                d0Var5.f3959f = oVar.q;
            }
        }
    }
}

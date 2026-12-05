package androidx.compose.runtime.composer.gapbuffer.changelist;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends com.facebook.appevents.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6356e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6358g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6360i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k0[] f6355d = new k0[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f6357f = new int[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f6359h = new Object[16];

    public final void Q() {
        this.f6356e = 0;
        this.f6358g = 0;
        Arrays.fill(this.f6359h, 0, this.f6360i, (Object) null);
        this.f6360i = 0;
    }

    public final void R(androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        if (this.f6356e != 0) {
            m0 m0Var = new m0();
            m0Var.f6353d = this;
            n0 n0Var = (n0) m0Var.f6353d;
            while (true) {
                k0 k0Var = n0Var.f6355d[m0Var.f6351a];
                androidx.compose.runtime.composer.gapbuffer.b bVarB = k0Var.b(m0Var);
                androidx.compose.runtime.b bVar2 = bVar;
                androidx.compose.runtime.composer.gapbuffer.k kVar2 = kVar;
                androidx.compose.runtime.internal.l lVar2 = lVar;
                l0 l0Var2 = l0Var;
                try {
                    k0Var.a(m0Var, bVar2, kVar2, lVar2, l0Var2);
                    int i2 = m0Var.f6351a;
                    int i3 = n0Var.f6356e;
                    if (i2 < i3) {
                        k0 k0Var2 = n0Var.f6355d[i2];
                        m0Var.b += k0Var2.f6348a;
                        m0Var.f6352c += k0Var2.b;
                        int i4 = i2 + 1;
                        m0Var.f6351a = i4;
                        if (i4 >= i3) {
                            break;
                        }
                        bVar = bVar2;
                        kVar = kVar2;
                        lVar = lVar2;
                        l0Var = l0Var2;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    in.swiggy.android.dish.dishviewmodels.s.h(th, l0Var2, kVar2, bVarB);
                    throw th;
                }
            }
        }
        Q();
    }

    public final boolean S() {
        return this.f6356e == 0;
    }

    public final void T(k0 k0Var) {
        int i2 = this.f6356e;
        k0[] k0VarArr = this.f6355d;
        if (i2 == k0VarArr.length) {
            k0[] k0VarArr2 = new k0[(i2 > 1024 ? 1024 : i2) + i2];
            System.arraycopy(k0VarArr, 0, k0VarArr2, 0, i2);
            this.f6355d = k0VarArr2;
        }
        int i3 = this.f6358g;
        int i4 = k0Var.f6348a;
        int i5 = k0Var.b;
        int i6 = i3 + i4;
        int[] iArr = this.f6357f;
        int length = iArr.length;
        if (i6 > length) {
            int i7 = (length > 1024 ? 1024 : length) + length;
            if (i7 >= i6) {
                i6 = i7;
            }
            int[] iArr2 = new int[i6];
            kotlin.collections.u.e(0, iArr, 0, iArr2, length);
            this.f6357f = iArr2;
        }
        int i8 = this.f6360i + i5;
        Object[] objArr = this.f6359h;
        int length2 = objArr.length;
        if (i8 > length2) {
            int i9 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i9 >= i8) {
                i8 = i9;
            }
            Object[] objArr2 = new Object[i8];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f6359h = objArr2;
        }
        k0[] k0VarArr3 = this.f6355d;
        int i10 = this.f6356e;
        this.f6356e = i10 + 1;
        k0VarArr3[i10] = k0Var;
        this.f6358g += k0Var.f6348a;
        this.f6360i += i5;
    }
}

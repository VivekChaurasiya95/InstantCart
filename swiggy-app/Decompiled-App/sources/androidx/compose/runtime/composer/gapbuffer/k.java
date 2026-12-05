package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.a0;
import androidx.collection.b0;
import androidx.collection.c0;
import androidx.collection.l0;
import androidx.collection.r;
import androidx.compose.runtime.n0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.w0;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f6409a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f6410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f6411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f6412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f6413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6420m;
    public int n;
    public int o;
    public final p0 p;
    public final p0 q;
    public final p0 r;
    public b0 s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public a0 x;

    public k(h hVar) {
        this.f6409a = hVar;
        int[] iArr = hVar.f6397a;
        this.b = iArr;
        Object[] objArr = hVar.f6398c;
        this.f6410c = objArr;
        this.f6411d = hVar.f6404i;
        this.f6412e = hVar.f6405j;
        this.f6413f = hVar.f6406k;
        int i2 = hVar.b;
        this.f6414g = i2;
        this.f6415h = (iArr.length / 5) - i2;
        int i3 = hVar.f6399d;
        this.f6418k = i3;
        this.f6419l = objArr.length - i3;
        this.f6420m = i2;
        this.p = new p0();
        this.q = new p0();
        this.r = new p0();
        this.u = i2;
        this.v = -1;
    }

    public static int i(int i2, int i3, int i4, int i5) {
        return i2 > i3 ? -(((i5 - i4) - i2) + 1) : i2;
    }

    public static void z(k kVar) {
        int i2 = kVar.v;
        int iR = kVar.r(i2);
        int[] iArr = kVar.b;
        int i3 = (iR * 5) + 1;
        int i4 = iArr[i3];
        if ((i4 & 134217728) != 0) {
            return;
        }
        int i5 = (i4 & (-134217729)) | 134217728;
        iArr[i3] = i5;
        if ((67108864 & i5) != 0) {
            return;
        }
        kVar.W(kVar.G(i2, iArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(h hVar, int i2) {
        if (this.n <= 0) {
            o.a("Check failed");
        }
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i2 == 0 && this.t == 0 && this.f6409a.b == 0) {
            int[] iArr = hVar.f6397a;
            int i3 = iArr[(i2 * 5) + 3];
            int i4 = hVar.b;
            if (i3 == i4) {
                int[] iArr2 = this.b;
                Object[] objArr3 = this.f6410c;
                ArrayList arrayList = this.f6411d;
                HashMap map = this.f6412e;
                b0 b0Var = this.f6413f;
                Object[] objArr4 = hVar.f6398c;
                int i5 = hVar.f6399d;
                HashMap map2 = hVar.f6405j;
                b0 b0Var2 = hVar.f6406k;
                this.b = iArr;
                this.f6410c = objArr4;
                this.f6411d = hVar.f6404i;
                this.f6414g = i4;
                this.f6415h = (iArr.length / 5) - i4;
                this.f6418k = i5;
                this.f6419l = objArr4.length - i5;
                this.f6420m = i4;
                this.f6412e = map2;
                this.f6413f = b0Var2;
                hVar.f6397a = iArr2;
                hVar.b = objArr2 == true ? 1 : 0;
                hVar.f6398c = objArr3;
                hVar.f6399d = objArr == true ? 1 : 0;
                hVar.f6404i = arrayList;
                hVar.f6405j = map;
                hVar.f6406k = b0Var;
                return;
            }
        }
        k kVarH = hVar.h();
        try {
            com.facebook.appevents.cloudbridge.c.M(kVarH, i2, this, true, true, false);
            boolean z2 = true;
        } finally {
            kVarH.e(z);
        }
    }

    public final void B(int i2) {
        b bVar;
        int i3;
        b bVar2;
        int i4;
        int i5;
        int i6 = this.f6415h;
        int i7 = this.f6414g;
        if (i7 != i2) {
            if (!this.f6411d.isEmpty()) {
                int iO = o() - this.f6415h;
                ArrayList arrayList = this.f6411d;
                if (i7 < i2) {
                    for (int iA = j.a(arrayList, i7, iO); iA < this.f6411d.size() && (i4 = (bVar2 = (b) this.f6411d.get(iA)).f6316a) < 0 && (i5 = i4 + iO) < i2; iA++) {
                        bVar2.f6316a = i5;
                    }
                } else {
                    for (int iA2 = j.a(arrayList, i2, iO); iA2 < this.f6411d.size() && (i3 = (bVar = (b) this.f6411d.get(iA2)).f6316a) >= 0; iA2++) {
                        bVar.f6316a = -(iO - i3);
                    }
                }
            }
            if (i6 > 0) {
                int[] iArr = this.b;
                int i8 = i2 * 5;
                int i9 = i6 * 5;
                int i10 = i7 * 5;
                if (i2 < i7) {
                    u.e(i9 + i8, iArr, i8, iArr, i10);
                } else {
                    u.e(i10, iArr, i10 + i9, iArr, i8 + i9);
                }
            }
            if (i2 < i7) {
                i7 = i2 + i6;
            }
            int iO2 = o();
            if (i7 >= iO2) {
                o.a("Check failed");
            }
            while (i7 < iO2) {
                int i11 = (i7 * 5) + 2;
                int i12 = this.b[i11];
                int iP = i12 > -2 ? i12 : (p() + i12) - (-2);
                if (iP >= i2) {
                    iP = -((p() - iP) - (-2));
                }
                if (iP != i12) {
                    this.b[i11] = iP;
                }
                i7++;
                if (i7 == i2) {
                    i7 += i6;
                }
            }
        }
        this.f6414g = i2;
    }

    public final void C(int i2, int i3) {
        int i4 = this.f6419l;
        int i5 = this.f6418k;
        int i6 = this.f6420m;
        if (i5 != i2) {
            Object[] objArr = this.f6410c;
            if (i2 < i5) {
                System.arraycopy(objArr, i2, objArr, i2 + i4, i5 - i2);
            } else {
                int i7 = i5 + i4;
                System.arraycopy(objArr, i7, objArr, i5, (i2 + i4) - i7);
            }
        }
        int iMin = Math.min(i3 + 1, p());
        if (i6 != iMin) {
            int length = this.f6410c.length - i4;
            if (iMin < i6) {
                int iR = r(iMin);
                int iR2 = r(i6);
                int i8 = this.f6414g;
                while (iR < iR2) {
                    int i9 = (iR * 5) + 4;
                    int i10 = this.b[i9];
                    if (i10 < 0) {
                        o.a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.b[i9] = -((length - i10) + 1);
                    iR++;
                    if (iR == i8) {
                        iR += this.f6415h;
                    }
                }
            } else {
                int iR3 = r(i6);
                int iR4 = r(iMin);
                while (iR3 < iR4) {
                    int i11 = (iR3 * 5) + 4;
                    int i12 = this.b[i11];
                    if (i12 >= 0) {
                        o.a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.b[i11] = i12 + length + 1;
                    iR3++;
                    if (iR3 == this.f6414g) {
                        iR3 += this.f6415h;
                    }
                }
            }
            this.f6420m = iMin;
        }
        this.f6418k = i2;
    }

    public final List D(b bVar, k kVar) {
        if (kVar.n <= 0) {
            o.a("Check failed");
        }
        if (this.n != 0) {
            o.a("Check failed");
        }
        if (!bVar.a()) {
            o.a("Check failed");
        }
        int iC = c(bVar) + 1;
        int i2 = this.t;
        if (i2 > iC || iC >= this.u) {
            o.a("Check failed");
        }
        int iG = G(iC, this.b);
        int iU = u(iC);
        int iF = y(iC) ? 1 : F(iC);
        List listM = com.facebook.appevents.cloudbridge.c.M(this, iC, kVar, false, false, true);
        W(iG);
        boolean z = iF > 0;
        while (iG >= i2) {
            int iR = r(iG);
            int[] iArr = this.b;
            int i3 = iR * 5;
            int i4 = i3 + 3;
            iArr[i4] = iArr[i4] - iU;
            if (z) {
                int i5 = iArr[i3 + 1];
                if ((1073741824 & i5) != 0) {
                    z = false;
                } else {
                    j.c(iR, (i5 & 67108863) - iF, iArr);
                }
            }
            iG = G(iG, this.b);
        }
        if (z) {
            if (this.o < iF) {
                o.a("Check failed");
            }
            this.o -= iF;
        }
        return listM;
    }

    public final Object E(int i2) {
        int iR = r(i2);
        int[] iArr = this.b;
        if ((iArr[(iR * 5) + 1] & 1073741824) != 0) {
            return this.f6410c[h(g(iR, iArr))];
        }
        return null;
    }

    public final int F(int i2) {
        return this.b[(r(i2) * 5) + 1] & 67108863;
    }

    public final int G(int i2, int[] iArr) {
        int i3 = iArr[(r(i2) * 5) + 2];
        return i3 > -2 ? i3 : (p() + i3) - (-2);
    }

    public final Object H(Object obj) {
        if (this.n > 0) {
            x(1, this.v);
        }
        Object[] objArr = this.f6410c;
        int i2 = this.f6416i;
        this.f6416i = i2 + 1;
        Object obj2 = objArr[h(i2)];
        if (this.f6416i > this.f6417j) {
            o.a("Writing to an invalid slot");
        }
        this.f6410c[h(this.f6416i - 1)] = obj;
        return obj2;
    }

    public final void I() {
        int i2;
        a0 a0Var = this.x;
        if (a0Var != null) {
            while (in.swiggy.android.discovery.services.b0.O(a0Var)) {
                int iE0 = in.swiggy.android.discovery.services.b0.e0(a0Var);
                int iR = r(iE0);
                int iU = iE0 + 1;
                int iU2 = u(iE0) + iE0;
                while (true) {
                    if (iU >= iU2) {
                        i2 = 0;
                        break;
                    } else {
                        if ((this.b[(r(iU) * 5) + 1] & 201326592) != 0) {
                            i2 = 1;
                            break;
                        }
                        iU += u(iU);
                    }
                }
                int[] iArr = this.b;
                int i3 = (iR * 5) + 1;
                int i4 = iArr[i3];
                if (((67108864 & i4) != 0 ? 1 : 0) != i2) {
                    iArr[i3] = (i2 << 26) | ((-67108865) & i4);
                    int iG = G(iE0, iArr);
                    if (iG >= 0) {
                        in.swiggy.android.discovery.services.b0.o(a0Var, iG);
                    }
                }
            }
        }
    }

    public final boolean J() {
        if (this.n != 0) {
            o.a("Cannot remove group while inserting");
        }
        int i2 = this.t;
        int i3 = this.f6416i;
        int iG = g(r(i2), this.b);
        int iN = N();
        Q(this.v);
        a0 a0Var = this.x;
        if (a0Var != null) {
            while (in.swiggy.android.discovery.services.b0.O(a0Var) && in.swiggy.android.discovery.services.b0.S(a0Var) >= i2) {
                in.swiggy.android.discovery.services.b0.e0(a0Var);
            }
        }
        boolean zK = K(i2, this.t - i2);
        L(iG, this.f6416i - iG, i2 - 1);
        this.t = i2;
        this.f6416i = i3;
        this.o -= iN;
        return zK;
    }

    public final boolean K(int i2, int i3) {
        boolean z = false;
        if (i3 > 0) {
            ArrayList arrayList = this.f6411d;
            B(i2);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f6412e;
                int i4 = i2 + i3;
                int iA = j.a(this.f6411d, i4, o() - this.f6415h);
                if (iA >= this.f6411d.size()) {
                    iA--;
                }
                int i5 = iA + 1;
                int i6 = 0;
                while (iA >= 0) {
                    b bVar = (b) this.f6411d.get(iA);
                    int iC = c(bVar);
                    if (iC < i2) {
                        break;
                    }
                    if (iC < i4) {
                        bVar.f6316a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i6 == 0) {
                            i6 = iA + 1;
                        }
                        i5 = iA;
                    }
                    iA--;
                }
                z = i5 < i6;
                if (z) {
                    this.f6411d.subList(i5, i6).clear();
                }
            }
            this.f6414g = i2;
            this.f6415h += i3;
            int i7 = this.f6420m;
            if (i7 > i2) {
                this.f6420m = Math.max(i2, i7 - i3);
            }
            int i8 = this.u;
            if (i8 >= this.f6414g) {
                this.u = i8 - i3;
            }
            int i9 = this.v;
            if (i9 >= 0 && (this.b[(r(i9) * 5) + 1] & 67108864) != 0) {
                W(i9);
            }
        }
        return z;
    }

    public final void L(int i2, int i3, int i4) {
        if (i3 > 0) {
            int i5 = this.f6419l;
            int i6 = i2 + i3;
            C(i6, i4);
            this.f6418k = i2;
            this.f6419l = i5 + i3;
            Arrays.fill(this.f6410c, i2, i6, (Object) null);
            int i7 = this.f6417j;
            if (i7 >= i2) {
                this.f6417j = i7 - i3;
            }
        }
    }

    public final Object M(int i2, int i3, Object obj) {
        int iP = P(r(i2), this.b);
        int iG = g(r(i2 + 1), this.b);
        int i4 = iP + i3;
        if (i4 < iP || i4 >= iG) {
            o.a("Write to an invalid slot index " + i3 + " for group " + i2);
        }
        int iH = h(i4);
        Object[] objArr = this.f6410c;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    public final int N() {
        int iR = r(this.t);
        int i2 = this.t;
        int[] iArr = this.b;
        int i3 = iR * 5;
        int i4 = iArr[i3 + 3] + i2;
        this.t = i4;
        this.f6416i = g(r(i4), iArr);
        int i5 = this.b[i3 + 1];
        if ((1073741824 & i5) != 0) {
            return 1;
        }
        return i5 & 67108863;
    }

    public final void O() {
        int i2 = this.u;
        this.t = i2;
        this.f6416i = g(r(i2), this.b);
    }

    public final int P(int i2, int[] iArr) {
        if (i2 >= o()) {
            return this.f6410c.length - this.f6419l;
        }
        int iB = j.b(i2, iArr);
        return iB < 0 ? (this.f6410c.length - this.f6419l) + iB + 1 : iB;
    }

    public final c Q(int i2) {
        b bVarT;
        HashMap map = this.f6412e;
        if (map == null || (bVarT = T(i2)) == null) {
            return null;
        }
        return (c) map.get(bVarT);
    }

    public final void R() {
        if (this.n != 0) {
            o.a("Key must be supplied when inserting");
        }
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        S(w0Var, w0Var, false, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(Object obj, Object obj2, boolean z, int i2) {
        int i3;
        int i4 = this.v;
        Object[] objArr = this.n > 0;
        this.r.c(this.o);
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objArr == true) {
            int i5 = this.t;
            int iG = g(r(i5), this.b);
            w(1);
            this.f6416i = iG;
            this.f6417j = iG;
            int iR = r(i5);
            int i6 = obj != w0Var ? 1 : 0;
            int i7 = (z || obj2 == w0Var) ? 0 : 1;
            int i8 = i(iG, this.f6418k, this.f6419l, this.f6410c.length);
            if (i8 >= 0 && this.f6420m < i5) {
                i8 = -(((this.f6410c.length - this.f6419l) - i8) + 1);
            }
            int[] iArr = this.b;
            int i9 = this.v;
            int i10 = iR * 5;
            iArr[i10] = i2;
            iArr[i10 + 1] = ((z ? 1 : 0) << 30) | (i6 << 29) | (i7 << 28);
            iArr[i10 + 2] = i9;
            iArr[i10 + 3] = 0;
            iArr[i10 + 4] = i8;
            int i11 = (z ? 1 : 0) + i6 + i7;
            if (i11 > 0) {
                x(i11, i5);
                Object[] objArr2 = this.f6410c;
                int i12 = this.f6416i;
                if (z) {
                    objArr2[i12] = obj2;
                    i12++;
                }
                if (i6 != 0) {
                    objArr2[i12] = obj;
                    i12++;
                }
                if (i7 != 0) {
                    objArr2[i12] = obj2;
                    i12++;
                }
                this.f6416i = i12;
            }
            this.o = 0;
            i3 = i5 + 1;
            this.v = i5;
            this.t = i3;
            if (i4 >= 0) {
                Q(i4);
            }
        } else {
            this.p.c(i4);
            this.q.c((o() - this.f6415h) - this.u);
            int i13 = this.t;
            int iR2 = r(i13);
            if (!Intrinsics.e(obj2, w0Var)) {
                if (z) {
                    X(this.t, obj2);
                } else {
                    V(obj2);
                }
            }
            this.f6416i = P(iR2, this.b);
            this.f6417j = g(r(this.t + 1), this.b);
            int[] iArr2 = this.b;
            int i14 = iR2 * 5;
            this.o = iArr2[i14 + 1] & 67108863;
            this.v = i13;
            this.t = i13 + 1;
            i3 = i13 + iArr2[i14 + 3];
        }
        this.u = i3;
    }

    public final b T(int i2) {
        ArrayList arrayList;
        int iE;
        if (i2 < 0 || i2 >= p() || (iE = j.e((arrayList = this.f6411d), i2, p())) < 0) {
            return null;
        }
        return (b) arrayList.get(iE);
    }

    public final void U(Object obj) {
        if (this.n <= 0 || this.f6416i == this.f6418k) {
            H(obj);
            return;
        }
        b0 b0Var = this.s;
        if (b0Var == null) {
            b0Var = new b0();
        }
        this.s = b0Var;
        int i2 = this.v;
        Object objB = b0Var.b(i2);
        if (objB == null) {
            objB = new l0();
            b0Var.i(i2, objB);
        }
        ((l0) objB).a(obj);
    }

    public final void V(Object obj) {
        int iR = r(this.t);
        int i2 = (iR * 5) + 1;
        if ((this.b[i2] & 268435456) == 0) {
            o.a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f6410c;
        int[] iArr = this.b;
        objArr[h(Integer.bitCount(iArr[i2] >> 29) + g(iR, iArr))] = obj;
    }

    public final void W(int i2) {
        if (i2 >= 0) {
            a0 a0VarY = this.x;
            if (a0VarY == null) {
                a0VarY = in.swiggy.android.discovery.services.b0.y();
                this.x = a0VarY;
            }
            in.swiggy.android.discovery.services.b0.o(a0VarY, i2);
        }
    }

    public final void X(int i2, Object obj) {
        int iR = r(i2);
        int[] iArr = this.b;
        if (iR >= iArr.length || (iArr[(iR * 5) + 1] & 1073741824) == 0) {
            o.a("Updating the node of a group at " + i2 + " that was not created with as a node group");
        }
        this.f6410c[h(g(iR, this.b))] = obj;
    }

    public final void a(int i2) {
        if (i2 < 0) {
            o.a("Cannot seek backwards");
        }
        if (this.n > 0) {
            s1.b("Cannot call seek() while inserting");
        }
        if (i2 == 0) {
            return;
        }
        int i3 = this.t + i2;
        if (i3 < this.v || i3 > this.u) {
            o.a("Cannot seek outside the current group (" + this.v + '-' + this.u + ')');
        }
        this.t = i3;
        int iG = g(r(i3), this.b);
        this.f6416i = iG;
        this.f6417j = iG;
    }

    public final b b(int i2) {
        ArrayList arrayList = this.f6411d;
        int iE = j.e(arrayList, i2, p());
        if (iE >= 0) {
            return (b) arrayList.get(iE);
        }
        if (i2 > this.f6414g) {
            i2 = -(p() - i2);
        }
        b bVar = new b(i2);
        arrayList.add(-(iE + 1), bVar);
        return bVar;
    }

    public final int c(b bVar) {
        int i2 = bVar.f6316a;
        return i2 < 0 ? p() + i2 : i2;
    }

    public final void d() {
        int i2 = this.n;
        this.n = i2 + 1;
        if (i2 == 0) {
            this.q.c((o() - this.f6415h) - this.u);
        }
    }

    public final void e(boolean z) {
        this.w = true;
        if (z && this.p.b == 0) {
            B(p());
            C(this.f6410c.length - this.f6419l, this.f6414g);
            int i2 = this.f6418k;
            Arrays.fill(this.f6410c, i2, this.f6419l + i2, (Object) null);
            I();
        }
        int[] iArr = this.b;
        int i3 = this.f6414g;
        Object[] objArr = this.f6410c;
        int i4 = this.f6418k;
        ArrayList arrayList = this.f6411d;
        HashMap map = this.f6412e;
        b0 b0Var = this.f6413f;
        h hVar = this.f6409a;
        if (!hVar.f6402g) {
            s1.a("Unexpected writer close()");
        }
        hVar.f6402g = false;
        hVar.f6397a = iArr;
        hVar.b = i3;
        hVar.f6398c = objArr;
        hVar.f6399d = i4;
        hVar.f6404i = arrayList;
        hVar.f6405j = map;
        hVar.f6406k = b0Var;
    }

    public final int f(int i2) {
        return g(r(i2), this.b);
    }

    public final int g(int i2, int[] iArr) {
        if (i2 >= o()) {
            return this.f6410c.length - this.f6419l;
        }
        int i3 = iArr[(i2 * 5) + 4];
        return i3 < 0 ? (this.f6410c.length - this.f6419l) + i3 + 1 : i3;
    }

    public final int h(int i2) {
        return (this.f6419l * (i2 < this.f6418k ? 0 : 1)) + i2;
    }

    public final void j() {
        l0 l0Var;
        boolean z = this.n > 0;
        int i2 = this.t;
        int i3 = this.u;
        int i4 = this.v;
        int iR = r(i4);
        int i5 = this.o;
        int i6 = i2 - i4;
        int i7 = iR * 5;
        int i8 = i7 + 1;
        boolean z2 = (this.b[i8] & 1073741824) != 0;
        p0 p0Var = this.r;
        if (z) {
            b0 b0Var = this.s;
            if (b0Var != null && (l0Var = (l0) b0Var.b(i4)) != null) {
                Object[] objArr = l0Var.f2162a;
                int i9 = l0Var.b;
                for (int i10 = 0; i10 < i9; i10++) {
                    H(objArr[i10]);
                }
            }
            int[] iArr = this.b;
            iArr[i7 + 3] = i6;
            j.c(iR, i5, iArr);
            int iB = p0Var.b();
            if (z2) {
                i5 = 1;
            }
            this.o = iB + i5;
            int iG = G(i4, this.b);
            this.v = iG;
            int iP = iG < 0 ? p() : r(iG + 1);
            int iG2 = iP >= 0 ? g(iP, this.b) : 0;
            this.f6416i = iG2;
            this.f6417j = iG2;
            return;
        }
        if (i2 != i3) {
            o.a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.b;
        int i11 = i7 + 3;
        int i12 = iArr2[i11];
        int i13 = iArr2[i8] & 67108863;
        iArr2[i11] = i6;
        j.c(iR, i5, iArr2);
        int iB2 = this.p.b();
        this.u = (o() - this.f6415h) - this.q.b();
        this.v = iB2;
        int iG3 = G(i4, this.b);
        int iB3 = p0Var.b();
        this.o = iB3;
        if (iG3 == iB2) {
            this.o = iB3 + (z2 ? 0 : i5 - i13);
            return;
        }
        int i14 = i6 - i12;
        int i15 = z2 ? 0 : i5 - i13;
        if (i14 != 0 || i15 != 0) {
            while (iG3 != 0 && iG3 != iB2 && (i15 != 0 || i14 != 0)) {
                int iR2 = r(iG3);
                if (i14 != 0) {
                    int[] iArr3 = this.b;
                    int i16 = (iR2 * 5) + 3;
                    iArr3[i16] = iArr3[i16] + i14;
                }
                if (i15 != 0) {
                    int[] iArr4 = this.b;
                    j.c(iR2, (iArr4[(iR2 * 5) + 1] & 67108863) + i15, iArr4);
                }
                int[] iArr5 = this.b;
                if ((iArr5[(iR2 * 5) + 1] & 1073741824) != 0) {
                    i15 = 0;
                }
                iG3 = G(iG3, iArr5);
            }
        }
        this.o += i15;
    }

    public final void k() {
        if (this.n <= 0) {
            s1.b("Unbalanced begin/end insert");
        }
        int i2 = this.n - 1;
        this.n = i2;
        if (i2 == 0) {
            if (this.r.b != this.p.b) {
                o.a("startGroup/endGroup mismatch while inserting");
            }
            this.u = (o() - this.f6415h) - this.q.b();
        }
    }

    public final void l(int i2) {
        boolean z = false;
        if (!(this.n <= 0)) {
            o.a("Cannot call ensureStarted() while inserting");
        }
        int i3 = this.v;
        if (i3 != i2) {
            if (i2 >= i3 && i2 < this.u) {
                z = true;
            }
            if (!z) {
                o.a("Started group at " + i2 + " must be a subgroup of the group at " + i3);
            }
            int i4 = this.t;
            int i5 = this.f6416i;
            int i6 = this.f6417j;
            this.t = i2;
            R();
            this.t = i4;
            this.f6416i = i5;
            this.f6417j = i6;
        }
    }

    public final void m(int i2, int i3, int i4) {
        if (i2 >= this.f6414g) {
            i2 = -((p() - i2) + 2);
        }
        while (i4 < i3) {
            this.b[(r(i4) * 5) + 2] = i2;
            int i5 = this.b[(r(i4) * 5) + 3] + i4;
            m(i4, i5, i4 + 1);
            i4 = i5;
        }
    }

    public final void n(int i2, Function2 function2) {
        int i3;
        int i4;
        int i5;
        int iG = G(i2, this.b);
        int iP = p();
        int iU = u(i2) + i2;
        int i6 = i2;
        c0 c0Var = null;
        a0 a0Var = null;
        while (i6 < iU) {
            int iF = f(i6);
            int i7 = i6 + 1;
            int iF2 = f(i7);
            while (iF < iF2) {
                Object obj = this.f6410c[h(iF)];
                if (obj instanceof n0) {
                    n0 n0Var = (n0) obj;
                    if (!(n0Var instanceof n0)) {
                        n0Var = null;
                    }
                    if (n0Var == null) {
                        o.b("Inconsistent composition");
                        p.e();
                        return;
                    }
                    int i8 = n0Var.b;
                    if (i8 >= 0) {
                        int iU2 = u(i6) + i6;
                        int i9 = i7;
                        int i10 = 0;
                        while (i9 < iU2 && i10 < i8) {
                            int iR = r(i9);
                            int i11 = iG;
                            int[] iArr = this.b;
                            int i12 = iR * 5;
                            i9 = iArr[i12 + 3] + i9;
                            if (i9 < iU2 && (iArr[i12 + 1] & 536870912) == 0) {
                                i10++;
                            }
                            iG = i11;
                        }
                        i5 = iG;
                        if (c0Var == null) {
                            int[] iArr2 = r.f2192a;
                            c0Var = new c0();
                        }
                        if (a0Var == null) {
                            a0Var = new a0();
                        }
                        c0Var.a(i9);
                        a0Var.a(i9);
                        a0Var.a(iF);
                    }
                    iF++;
                    iG = i5;
                }
                i5 = iG;
                function2.invoke(Integer.valueOf(iF), obj);
                iF++;
                iG = i5;
            }
            int i13 = iG;
            iG = i7 < iP ? G(i7, this.b) : -1;
            if (iG != i6) {
                int iG2 = i13;
                while (true) {
                    if (a0Var == null || c0Var == null || !c0Var.g(i6)) {
                        i3 = iP;
                    } else {
                        int i14 = a0Var.b;
                        int i15 = i14 / 2;
                        int i16 = 0;
                        int i17 = 0;
                        while (i16 < i15) {
                            int i18 = i16 * 2;
                            int i19 = iP;
                            int iC = a0Var.c(i18);
                            if (iC == i6) {
                                int iC2 = a0Var.c(i18 + 1);
                                function2.invoke(Integer.valueOf(iC2), this.f6410c[h(iC2)]);
                            } else if (i18 != i17) {
                                int i20 = i17 + 1;
                                a0Var.g(i17, iC);
                                i17 += 2;
                                a0Var.g(i20, a0Var.c(i18 + 1));
                            } else {
                                i17 += 2;
                            }
                            i16++;
                            function2 = function2;
                            iP = i19;
                        }
                        i3 = iP;
                        if (i17 != i14) {
                            if (i17 < 0 || i17 > (i4 = a0Var.b) || i14 < 0 || i14 > i4) {
                                in.swiggy.android.swiggylynx.utils.f.S("Index must be between 0 and size");
                                throw null;
                            }
                            if (i14 < i17) {
                                in.swiggy.android.swiggylynx.utils.f.Q("The end index must be < start index");
                                throw null;
                            }
                            if (i14 != i17) {
                                if (i14 < i4) {
                                    int[] iArr3 = a0Var.f2098a;
                                    u.e(i17, iArr3, i14, iArr3, i4);
                                }
                                a0Var.b -= i14 - i17;
                            }
                        }
                    }
                    if (i6 == i2 || iG2 == iG) {
                        break;
                    }
                    i6 = iG2;
                    iP = i3;
                    iG2 = G(iG2, this.b);
                    function2 = function2;
                }
            } else {
                i3 = iP;
            }
            i6 = i7;
            iP = i3;
        }
    }

    public final int o() {
        return this.b.length / 5;
    }

    public final int p() {
        return o() - this.f6415h;
    }

    public final Object q(int i2) {
        int iR = r(i2);
        int[] iArr = this.b;
        int i3 = (iR * 5) + 1;
        if ((iArr[i3] & 268435456) == 0) {
            return androidx.compose.runtime.l.f6605a;
        }
        return this.f6410c[Integer.bitCount(iArr[i3] >> 29) + g(iR, iArr)];
    }

    public final int r(int i2) {
        return (this.f6415h * (i2 < this.f6414g ? 0 : 1)) + i2;
    }

    public final int s(int i2) {
        return this.b[r(i2) * 5];
    }

    public final Object t(int i2) {
        int iR = r(i2);
        int[] iArr = this.b;
        int i3 = iR * 5;
        int i4 = iArr[i3 + 1];
        if ((536870912 & i4) == 0) {
            return null;
        }
        return this.f6410c[Integer.bitCount(i4 >> 30) + iArr[i3 + 4]];
    }

    public final String toString() {
        return "SlotWriter(current = " + this.t + " end=" + this.u + " size = " + p() + " gap=" + this.f6414g + '-' + (this.f6414g + this.f6415h) + ')';
    }

    public final int u(int i2) {
        return this.b[(r(i2) * 5) + 3];
    }

    public final boolean v(int i2, int i3) {
        int iO;
        int iU;
        if (i3 == this.v) {
            iO = this.u;
        } else {
            p0 p0Var = this.p;
            if (i3 > p0Var.a(0)) {
                iU = u(i3);
            } else {
                int[] iArr = p0Var.f6625a;
                int iMin = Math.min(iArr.length, p0Var.b);
                int i4 = 0;
                while (true) {
                    if (i4 >= iMin) {
                        i4 = -1;
                        break;
                    }
                    if (iArr[i4] == i3) {
                        break;
                    }
                    i4++;
                }
                if (i4 < 0) {
                    iU = u(i3);
                } else {
                    iO = (o() - this.f6415h) - this.q.f6625a[i4];
                }
            }
            iO = iU + i3;
        }
        return i2 > i3 && i2 < iO;
    }

    public final void w(int i2) {
        if (i2 > 0) {
            int i3 = this.t;
            B(i3);
            int i4 = this.f6414g;
            int i5 = this.f6415h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i6 = length - i5;
            if (i5 < i2) {
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                int[] iArr2 = new int[iMax * 5];
                int i7 = iMax - i6;
                u.e(0, iArr, 0, iArr2, i4 * 5);
                u.e((i4 + i7) * 5, iArr, (i5 + i4) * 5, iArr2, length * 5);
                this.b = iArr2;
                i5 = i7;
            }
            int i8 = this.u;
            if (i8 >= i4) {
                this.u = i8 + i2;
            }
            int i9 = i4 + i2;
            this.f6414g = i9;
            this.f6415h = i5 - i2;
            int i10 = i(i6 > 0 ? f(i3 + i2) : 0, this.f6420m >= i4 ? this.f6418k : 0, this.f6419l, this.f6410c.length);
            for (int i11 = i4; i11 < i9; i11++) {
                this.b[(i11 * 5) + 4] = i10;
            }
            int i12 = this.f6420m;
            if (i12 >= i4) {
                this.f6420m = i12 + i2;
            }
        }
    }

    public final void x(int i2, int i3) {
        if (i2 > 0) {
            C(this.f6416i, i3);
            int i4 = this.f6418k;
            int i5 = this.f6419l;
            if (i5 < i2) {
                Object[] objArr = this.f6410c;
                int length = objArr.length;
                int i6 = length - i5;
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i7 = 0; i7 < iMax; i7++) {
                    objArr2[i7] = null;
                }
                int i8 = iMax - i6;
                int i9 = i5 + i4;
                System.arraycopy(objArr, 0, objArr2, 0, i4);
                System.arraycopy(objArr, i9, objArr2, i4 + i8, length - i9);
                this.f6410c = objArr2;
                i5 = i8;
            }
            int i10 = this.f6417j;
            if (i10 >= i4) {
                this.f6417j = i10 + i2;
            }
            this.f6418k = i4 + i2;
            this.f6419l = i5 - i2;
        }
    }

    public final boolean y(int i2) {
        return (this.b[(r(i2) * 5) + 1] & 1073741824) != 0;
    }
}

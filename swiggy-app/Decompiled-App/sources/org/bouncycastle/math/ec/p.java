package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f89749g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(h hVar, m mVar, m mVar2, int i2) {
        super(hVar, mVar, mVar2);
        this.f89749g = i2;
    }

    private final q A(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        if (this == qVar) {
            return w();
        }
        org.bouncycastle.math.ec.custom.sec.s sVar = (org.bouncycastle.math.ec.custom.sec.s) this.b;
        org.bouncycastle.math.ec.custom.sec.s sVar2 = (org.bouncycastle.math.ec.custom.sec.s) this.f89752c;
        org.bouncycastle.math.ec.custom.sec.s sVar3 = (org.bouncycastle.math.ec.custom.sec.s) qVar.b;
        org.bouncycastle.math.ec.custom.sec.s sVar4 = (org.bouncycastle.math.ec.custom.sec.s) qVar.g();
        org.bouncycastle.math.ec.custom.sec.s sVar5 = (org.bouncycastle.math.ec.custom.sec.s) this.f89753d[0];
        org.bouncycastle.math.ec.custom.sec.s sVar6 = (org.bouncycastle.math.ec.custom.sec.s) qVar.h();
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[8];
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = sVar5.f89685g;
        boolean zJ = in.swiggy.android.nux.loginlimit.h.J(iArr9);
        if (zJ) {
            iArr = sVar3.f89685g;
            iArr2 = sVar4.f89685g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.g0(iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.f.E(iArr7, sVar3.f89685g, iArr6);
            org.bouncycastle.math.ec.custom.sec.f.E(iArr7, iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.f.E(iArr7, sVar4.f89685g, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = sVar6.f89685g;
        boolean zJ2 = in.swiggy.android.nux.loginlimit.h.J(iArr10);
        if (zJ2) {
            iArr3 = sVar.f89685g;
            iArr4 = sVar2.f89685g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.g0(iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.f.E(iArr8, sVar.f89685g, iArr5);
            org.bouncycastle.math.ec.custom.sec.f.E(iArr8, iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.f.E(iArr8, sVar2.f89685g, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[8];
        org.bouncycastle.math.ec.custom.sec.f.v0(iArr3, iArr, iArr11);
        org.bouncycastle.math.ec.custom.sec.f.v0(iArr4, iArr2, iArr6);
        boolean zL = in.swiggy.android.nux.loginlimit.h.L(iArr11);
        h hVar = this.f89751a;
        if (zL) {
            return in.swiggy.android.nux.loginlimit.h.L(iArr6) ? w() : hVar.l();
        }
        org.bouncycastle.math.ec.custom.sec.f.g0(iArr11, iArr7);
        int[] iArr12 = new int[8];
        org.bouncycastle.math.ec.custom.sec.f.E(iArr7, iArr11, iArr12);
        org.bouncycastle.math.ec.custom.sec.f.E(iArr7, iArr3, iArr7);
        int[] iArr13 = org.bouncycastle.math.ec.custom.sec.f.f89628j;
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            i2 |= iArr12[i3];
        }
        if (((((i2 >>> 1) | (i2 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.nux.loginlimit.h.U(iArr13, iArr13, iArr12);
        } else {
            in.swiggy.android.nux.loginlimit.h.U(iArr13, iArr12, iArr12);
        }
        in.swiggy.android.nux.loginlimit.h.O(iArr4, iArr12, iArr5);
        org.bouncycastle.math.ec.custom.sec.f.Y(in.swiggy.android.nux.loginlimit.h.j(iArr7, iArr7, iArr12), iArr12);
        org.bouncycastle.math.ec.custom.sec.s sVar7 = new org.bouncycastle.math.ec.custom.sec.s(iArr8);
        org.bouncycastle.math.ec.custom.sec.f.g0(iArr6, iArr8);
        org.bouncycastle.math.ec.custom.sec.f.v0(iArr8, iArr12, iArr8);
        org.bouncycastle.math.ec.custom.sec.s sVar8 = new org.bouncycastle.math.ec.custom.sec.s(iArr12);
        org.bouncycastle.math.ec.custom.sec.f.v0(iArr7, iArr8, iArr12);
        if ((in.swiggy.android.nux.loginlimit.h.P(iArr12, iArr6, iArr5) != 0 || (iArr5[15] == -1 && in.swiggy.android.orderdetails.utils.b.A(16, iArr5, org.bouncycastle.math.ec.custom.sec.f.f89629k))) && in.swiggy.android.orderdetails.utils.b.j(10, org.bouncycastle.math.ec.custom.sec.f.f89630l, iArr5) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(16, 10, iArr5);
        }
        org.bouncycastle.math.ec.custom.sec.f.R(iArr5, iArr12);
        org.bouncycastle.math.ec.custom.sec.s sVar9 = new org.bouncycastle.math.ec.custom.sec.s(iArr11);
        if (!zJ) {
            org.bouncycastle.math.ec.custom.sec.f.E(iArr11, iArr9, iArr11);
        }
        if (!zJ2) {
            org.bouncycastle.math.ec.custom.sec.f.E(iArr11, iArr10, iArr11);
        }
        return new p(hVar, sVar7, sVar8, new m[]{sVar9}, 11);
    }

    private final q B(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        if (this == qVar) {
            return w();
        }
        org.bouncycastle.math.ec.custom.sec.u uVar = (org.bouncycastle.math.ec.custom.sec.u) this.b;
        org.bouncycastle.math.ec.custom.sec.u uVar2 = (org.bouncycastle.math.ec.custom.sec.u) this.f89752c;
        org.bouncycastle.math.ec.custom.sec.u uVar3 = (org.bouncycastle.math.ec.custom.sec.u) qVar.b;
        org.bouncycastle.math.ec.custom.sec.u uVar4 = (org.bouncycastle.math.ec.custom.sec.u) qVar.g();
        org.bouncycastle.math.ec.custom.sec.u uVar5 = (org.bouncycastle.math.ec.custom.sec.u) this.f89753d[0];
        org.bouncycastle.math.ec.custom.sec.u uVar6 = (org.bouncycastle.math.ec.custom.sec.u) qVar.h();
        int[] iArr5 = new int[16];
        int[] iArr6 = new int[8];
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = uVar5.f89694g;
        boolean zJ = in.swiggy.android.nux.loginlimit.h.J(iArr9);
        if (zJ) {
            iArr = uVar3.f89694g;
            iArr2 = uVar4.f89694g;
        } else {
            org.bouncycastle.math.ec.custom.sec.b.f0(iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.b.H(iArr7, uVar3.f89694g, iArr6);
            org.bouncycastle.math.ec.custom.sec.b.H(iArr7, iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.b.H(iArr7, uVar4.f89694g, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = uVar6.f89694g;
        boolean zJ2 = in.swiggy.android.nux.loginlimit.h.J(iArr10);
        if (zJ2) {
            iArr3 = uVar.f89694g;
            iArr4 = uVar2.f89694g;
        } else {
            org.bouncycastle.math.ec.custom.sec.b.f0(iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.b.H(iArr8, uVar.f89694g, iArr5);
            org.bouncycastle.math.ec.custom.sec.b.H(iArr8, iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.b.H(iArr8, uVar2.f89694g, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[8];
        org.bouncycastle.math.ec.custom.sec.b.t0(iArr3, iArr, iArr11);
        org.bouncycastle.math.ec.custom.sec.b.t0(iArr4, iArr2, iArr6);
        boolean zL = in.swiggy.android.nux.loginlimit.h.L(iArr11);
        h hVar = this.f89751a;
        if (zL) {
            return in.swiggy.android.nux.loginlimit.h.L(iArr6) ? w() : hVar.l();
        }
        org.bouncycastle.math.ec.custom.sec.b.f0(iArr11, iArr7);
        int[] iArr12 = new int[8];
        org.bouncycastle.math.ec.custom.sec.b.H(iArr7, iArr11, iArr12);
        org.bouncycastle.math.ec.custom.sec.b.H(iArr7, iArr3, iArr7);
        int[] iArr13 = org.bouncycastle.math.ec.custom.sec.b.f89604m;
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            i2 |= iArr12[i3];
        }
        if (((((i2 >>> 1) | (i2 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.nux.loginlimit.h.U(iArr13, iArr13, iArr12);
        } else {
            in.swiggy.android.nux.loginlimit.h.U(iArr13, iArr12, iArr12);
        }
        in.swiggy.android.nux.loginlimit.h.O(iArr4, iArr12, iArr5);
        org.bouncycastle.math.ec.custom.sec.b.Z(in.swiggy.android.nux.loginlimit.h.j(iArr7, iArr7, iArr12), iArr12);
        org.bouncycastle.math.ec.custom.sec.u uVar7 = new org.bouncycastle.math.ec.custom.sec.u(iArr8);
        org.bouncycastle.math.ec.custom.sec.b.f0(iArr6, iArr8);
        org.bouncycastle.math.ec.custom.sec.b.t0(iArr8, iArr12, iArr8);
        org.bouncycastle.math.ec.custom.sec.u uVar8 = new org.bouncycastle.math.ec.custom.sec.u(iArr12);
        org.bouncycastle.math.ec.custom.sec.b.t0(iArr7, iArr8, iArr12);
        int[] iArr14 = org.bouncycastle.math.ec.custom.sec.b.n;
        if (in.swiggy.android.nux.loginlimit.h.P(iArr12, iArr6, iArr5) != 0 || ((iArr5[15] >>> 1) >= Integer.MAX_VALUE && in.swiggy.android.orderdetails.utils.b.A(16, iArr5, iArr14))) {
            in.swiggy.android.orderdetails.utils.b.g0(16, iArr14, iArr5);
        }
        org.bouncycastle.math.ec.custom.sec.b.S(iArr5, iArr12);
        org.bouncycastle.math.ec.custom.sec.u uVar9 = new org.bouncycastle.math.ec.custom.sec.u(iArr11);
        if (!zJ) {
            org.bouncycastle.math.ec.custom.sec.b.H(iArr11, iArr9, iArr11);
        }
        if (!zJ2) {
            org.bouncycastle.math.ec.custom.sec.b.H(iArr11, iArr10, iArr11);
        }
        return new p(hVar, uVar7, uVar8, new m[]{uVar9}, 12);
    }

    private final q C(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i2;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        if (this == qVar) {
            return w();
        }
        org.bouncycastle.math.ec.custom.sec.w wVar = (org.bouncycastle.math.ec.custom.sec.w) this.b;
        org.bouncycastle.math.ec.custom.sec.w wVar2 = (org.bouncycastle.math.ec.custom.sec.w) this.f89752c;
        org.bouncycastle.math.ec.custom.sec.w wVar3 = (org.bouncycastle.math.ec.custom.sec.w) qVar.b;
        org.bouncycastle.math.ec.custom.sec.w wVar4 = (org.bouncycastle.math.ec.custom.sec.w) qVar.g();
        org.bouncycastle.math.ec.custom.sec.w wVar5 = (org.bouncycastle.math.ec.custom.sec.w) this.f89753d[0];
        org.bouncycastle.math.ec.custom.sec.w wVar6 = (org.bouncycastle.math.ec.custom.sec.w) qVar.h();
        int[] iArr5 = new int[24];
        int[] iArr6 = new int[24];
        int[] iArr7 = new int[12];
        int[] iArr8 = new int[12];
        boolean zH = wVar5.h();
        int[] iArr9 = wVar5.f89702g;
        if (zH) {
            iArr = wVar3.f89702g;
            iArr2 = wVar4.f89702g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.h0(iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.f.G(iArr7, wVar3.f89702g, iArr6);
            org.bouncycastle.math.ec.custom.sec.f.G(iArr7, iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.f.G(iArr7, wVar4.f89702g, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        boolean zH2 = wVar6.h();
        int[] iArr10 = wVar6.f89702g;
        if (zH2) {
            iArr3 = wVar.f89702g;
            iArr4 = wVar2.f89702g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.h0(iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.f.G(iArr8, wVar.f89702g, iArr5);
            org.bouncycastle.math.ec.custom.sec.f.G(iArr8, iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.f.G(iArr8, wVar2.f89702g, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[12];
        org.bouncycastle.math.ec.custom.sec.f.w0(iArr3, iArr, iArr11);
        int[] iArr12 = new int[12];
        org.bouncycastle.math.ec.custom.sec.f.w0(iArr4, iArr2, iArr12);
        boolean zK = in.swiggy.android.orderdetails.utils.b.K(12, iArr11);
        h hVar = this.f89751a;
        if (zK) {
            return in.swiggy.android.orderdetails.utils.b.K(12, iArr12) ? w() : hVar.l();
        }
        org.bouncycastle.math.ec.custom.sec.f.h0(iArr11, iArr7);
        int[] iArr13 = new int[12];
        org.bouncycastle.math.ec.custom.sec.f.G(iArr7, iArr11, iArr13);
        org.bouncycastle.math.ec.custom.sec.f.G(iArr7, iArr3, iArr7);
        int[] iArr14 = org.bouncycastle.math.ec.custom.sec.f.f89631m;
        int i3 = 0;
        for (int i4 = 0; i4 < 12; i4++) {
            i3 |= iArr13[i4];
        }
        if (((((i3 >>> 1) | (i3 & 1)) - 1) >> 31) != 0) {
            i2 = 12;
            in.swiggy.android.orderdetails.utils.b.d0(iArr14, iArr14, 12, iArr13);
        } else {
            i2 = 12;
            in.swiggy.android.orderdetails.utils.b.d0(iArr14, iArr13, 12, iArr13);
        }
        in.swiggy.android.swiggylynx.utils.f.A(iArr4, iArr13, iArr5);
        org.bouncycastle.math.ec.custom.sec.f.Z(in.swiggy.android.orderdetails.utils.b.h(iArr7, iArr7, i2, iArr13), iArr13);
        org.bouncycastle.math.ec.custom.sec.w wVar7 = new org.bouncycastle.math.ec.custom.sec.w(iArr8);
        org.bouncycastle.math.ec.custom.sec.f.h0(iArr12, iArr8);
        org.bouncycastle.math.ec.custom.sec.f.w0(iArr8, iArr13, iArr8);
        org.bouncycastle.math.ec.custom.sec.w wVar8 = new org.bouncycastle.math.ec.custom.sec.w(iArr13);
        org.bouncycastle.math.ec.custom.sec.f.w0(iArr7, iArr8, iArr13);
        in.swiggy.android.swiggylynx.utils.f.A(iArr13, iArr12, iArr6);
        if ((in.swiggy.android.orderdetails.utils.b.f(iArr5, iArr6, 24, iArr5) != 0 || (iArr5[23] == -1 && in.swiggy.android.orderdetails.utils.b.A(24, iArr5, org.bouncycastle.math.ec.custom.sec.f.n))) && in.swiggy.android.orderdetails.utils.b.j(17, org.bouncycastle.math.ec.custom.sec.f.o, iArr5) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(24, 17, iArr5);
        }
        org.bouncycastle.math.ec.custom.sec.f.T(iArr5, iArr13);
        org.bouncycastle.math.ec.custom.sec.w wVar9 = new org.bouncycastle.math.ec.custom.sec.w(iArr11);
        if (!zH) {
            org.bouncycastle.math.ec.custom.sec.f.G(iArr11, iArr9, iArr11);
        }
        if (!zH2) {
            org.bouncycastle.math.ec.custom.sec.f.G(iArr11, iArr10, iArr11);
        }
        return new p(hVar, wVar7, wVar8, new m[]{wVar9}, 13);
    }

    private final q y(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        if (this == qVar) {
            return w();
        }
        org.bouncycastle.math.ec.custom.sec.o oVar = (org.bouncycastle.math.ec.custom.sec.o) this.b;
        org.bouncycastle.math.ec.custom.sec.o oVar2 = (org.bouncycastle.math.ec.custom.sec.o) this.f89752c;
        org.bouncycastle.math.ec.custom.sec.o oVar3 = (org.bouncycastle.math.ec.custom.sec.o) qVar.b;
        org.bouncycastle.math.ec.custom.sec.o oVar4 = (org.bouncycastle.math.ec.custom.sec.o) qVar.g();
        org.bouncycastle.math.ec.custom.sec.o oVar5 = (org.bouncycastle.math.ec.custom.sec.o) this.f89753d[0];
        org.bouncycastle.math.ec.custom.sec.o oVar6 = (org.bouncycastle.math.ec.custom.sec.o) qVar.h();
        int[] iArr5 = new int[14];
        int[] iArr6 = new int[7];
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = oVar5.f89669g;
        boolean zC = in.swiggy.android.feature.home.bookinghud.f.C(iArr9);
        if (zC) {
            iArr = oVar3.f89669g;
            iArr2 = oVar4.f89669g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.e0(iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.f.C(iArr7, oVar3.f89669g, iArr6);
            org.bouncycastle.math.ec.custom.sec.f.C(iArr7, iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.f.C(iArr7, oVar4.f89669g, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = oVar6.f89669g;
        boolean zC2 = in.swiggy.android.feature.home.bookinghud.f.C(iArr10);
        if (zC2) {
            iArr3 = oVar.f89669g;
            iArr4 = oVar2.f89669g;
        } else {
            org.bouncycastle.math.ec.custom.sec.f.e0(iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.f.C(iArr8, oVar.f89669g, iArr5);
            org.bouncycastle.math.ec.custom.sec.f.C(iArr8, iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.f.C(iArr8, oVar2.f89669g, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[7];
        org.bouncycastle.math.ec.custom.sec.f.u0(iArr3, iArr, iArr11);
        org.bouncycastle.math.ec.custom.sec.f.u0(iArr4, iArr2, iArr6);
        boolean zD = in.swiggy.android.feature.home.bookinghud.f.D(iArr11);
        h hVar = this.f89751a;
        if (zD) {
            return in.swiggy.android.feature.home.bookinghud.f.D(iArr6) ? w() : hVar.l();
        }
        org.bouncycastle.math.ec.custom.sec.f.e0(iArr11, iArr7);
        int[] iArr12 = new int[7];
        org.bouncycastle.math.ec.custom.sec.f.C(iArr7, iArr11, iArr12);
        org.bouncycastle.math.ec.custom.sec.f.C(iArr7, iArr3, iArr7);
        int[] iArr13 = org.bouncycastle.math.ec.custom.sec.f.f89625g;
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            i2 |= iArr12[i3];
        }
        if (((((i2 >>> 1) | (i2 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr13, iArr13, iArr12);
        } else {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr13, iArr12, iArr12);
        }
        in.swiggy.android.feature.home.bookinghud.f.H(iArr4, iArr12, iArr5);
        org.bouncycastle.math.ec.custom.sec.f.X(in.swiggy.android.feature.home.bookinghud.f.i(iArr7, iArr7, iArr12), iArr12);
        org.bouncycastle.math.ec.custom.sec.o oVar7 = new org.bouncycastle.math.ec.custom.sec.o(iArr8);
        org.bouncycastle.math.ec.custom.sec.f.e0(iArr6, iArr8);
        org.bouncycastle.math.ec.custom.sec.f.u0(iArr8, iArr12, iArr8);
        org.bouncycastle.math.ec.custom.sec.o oVar8 = new org.bouncycastle.math.ec.custom.sec.o(iArr12);
        org.bouncycastle.math.ec.custom.sec.f.u0(iArr7, iArr8, iArr12);
        if ((in.swiggy.android.feature.home.bookinghud.f.I(iArr12, iArr6, iArr5) != 0 || (iArr5[13] == -1 && in.swiggy.android.orderdetails.utils.b.A(14, iArr5, org.bouncycastle.math.ec.custom.sec.f.f89626h))) && in.swiggy.android.orderdetails.utils.b.j(9, org.bouncycastle.math.ec.custom.sec.f.f89627i, iArr5) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(14, 9, iArr5);
        }
        org.bouncycastle.math.ec.custom.sec.f.P(iArr5, iArr12);
        org.bouncycastle.math.ec.custom.sec.o oVar9 = new org.bouncycastle.math.ec.custom.sec.o(iArr11);
        if (!zC) {
            org.bouncycastle.math.ec.custom.sec.f.C(iArr11, iArr9, iArr11);
        }
        if (!zC2) {
            org.bouncycastle.math.ec.custom.sec.f.C(iArr11, iArr10, iArr11);
        }
        return new p(hVar, oVar7, oVar8, new m[]{oVar9}, 9);
    }

    private final q z(q qVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (j()) {
            return qVar;
        }
        if (qVar.j()) {
            return this;
        }
        if (this == qVar) {
            return w();
        }
        org.bouncycastle.math.ec.custom.sec.q qVar2 = (org.bouncycastle.math.ec.custom.sec.q) this.b;
        org.bouncycastle.math.ec.custom.sec.q qVar3 = (org.bouncycastle.math.ec.custom.sec.q) this.f89752c;
        org.bouncycastle.math.ec.custom.sec.q qVar4 = (org.bouncycastle.math.ec.custom.sec.q) qVar.b;
        org.bouncycastle.math.ec.custom.sec.q qVar5 = (org.bouncycastle.math.ec.custom.sec.q) qVar.g();
        org.bouncycastle.math.ec.custom.sec.q qVar6 = (org.bouncycastle.math.ec.custom.sec.q) this.f89753d[0];
        org.bouncycastle.math.ec.custom.sec.q qVar7 = (org.bouncycastle.math.ec.custom.sec.q) qVar.h();
        int[] iArr5 = new int[14];
        int[] iArr6 = new int[7];
        int[] iArr7 = new int[7];
        int[] iArr8 = new int[7];
        int[] iArr9 = qVar6.f89677g;
        boolean zC = in.swiggy.android.feature.home.bookinghud.f.C(iArr9);
        if (zC) {
            iArr = qVar4.f89677g;
            iArr2 = qVar5.f89677g;
        } else {
            org.bouncycastle.math.ec.custom.sec.b.e0(iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.b.F(iArr7, qVar4.f89677g, iArr6);
            org.bouncycastle.math.ec.custom.sec.b.F(iArr7, iArr9, iArr7);
            org.bouncycastle.math.ec.custom.sec.b.F(iArr7, qVar5.f89677g, iArr7);
            iArr = iArr6;
            iArr2 = iArr7;
        }
        int[] iArr10 = qVar7.f89677g;
        boolean zC2 = in.swiggy.android.feature.home.bookinghud.f.C(iArr10);
        if (zC2) {
            iArr3 = qVar2.f89677g;
            iArr4 = qVar3.f89677g;
        } else {
            org.bouncycastle.math.ec.custom.sec.b.e0(iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.b.F(iArr8, qVar2.f89677g, iArr5);
            org.bouncycastle.math.ec.custom.sec.b.F(iArr8, iArr10, iArr8);
            org.bouncycastle.math.ec.custom.sec.b.F(iArr8, qVar3.f89677g, iArr8);
            iArr3 = iArr5;
            iArr4 = iArr8;
        }
        int[] iArr11 = new int[7];
        org.bouncycastle.math.ec.custom.sec.b.s0(iArr3, iArr, iArr11);
        org.bouncycastle.math.ec.custom.sec.b.s0(iArr4, iArr2, iArr6);
        boolean zD = in.swiggy.android.feature.home.bookinghud.f.D(iArr11);
        h hVar = this.f89751a;
        if (zD) {
            return in.swiggy.android.feature.home.bookinghud.f.D(iArr6) ? w() : hVar.l();
        }
        org.bouncycastle.math.ec.custom.sec.b.e0(iArr11, iArr7);
        int[] iArr12 = new int[7];
        org.bouncycastle.math.ec.custom.sec.b.F(iArr7, iArr11, iArr12);
        org.bouncycastle.math.ec.custom.sec.b.F(iArr7, iArr3, iArr7);
        int[] iArr13 = org.bouncycastle.math.ec.custom.sec.b.f89601j;
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            i2 |= iArr12[i3];
        }
        if (((((i2 >>> 1) | (i2 & 1)) - 1) >> 31) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr13, iArr13, iArr12);
        } else {
            in.swiggy.android.feature.home.bookinghud.f.f0(iArr13, iArr12, iArr12);
        }
        in.swiggy.android.feature.home.bookinghud.f.H(iArr4, iArr12, iArr5);
        org.bouncycastle.math.ec.custom.sec.b.Y(in.swiggy.android.feature.home.bookinghud.f.i(iArr7, iArr7, iArr12), iArr12);
        org.bouncycastle.math.ec.custom.sec.q qVar8 = new org.bouncycastle.math.ec.custom.sec.q(iArr8);
        org.bouncycastle.math.ec.custom.sec.b.e0(iArr6, iArr8);
        org.bouncycastle.math.ec.custom.sec.b.s0(iArr8, iArr12, iArr8);
        org.bouncycastle.math.ec.custom.sec.q qVar9 = new org.bouncycastle.math.ec.custom.sec.q(iArr12);
        org.bouncycastle.math.ec.custom.sec.b.s0(iArr7, iArr8, iArr12);
        if ((in.swiggy.android.feature.home.bookinghud.f.I(iArr12, iArr6, iArr5) != 0 || (iArr5[13] == -1 && in.swiggy.android.orderdetails.utils.b.A(14, iArr5, org.bouncycastle.math.ec.custom.sec.b.f89602k))) && in.swiggy.android.orderdetails.utils.b.j(11, org.bouncycastle.math.ec.custom.sec.b.f89603l, iArr5) != 0) {
            in.swiggy.android.orderdetails.utils.b.D(14, 11, iArr5);
        }
        org.bouncycastle.math.ec.custom.sec.b.Q(iArr5, iArr12);
        org.bouncycastle.math.ec.custom.sec.q qVar10 = new org.bouncycastle.math.ec.custom.sec.q(iArr11);
        if (!zC) {
            org.bouncycastle.math.ec.custom.sec.b.F(iArr11, iArr9, iArr11);
        }
        if (!zC2) {
            org.bouncycastle.math.ec.custom.sec.b.F(iArr11, iArr10, iArr11);
        }
        return new p(hVar, qVar8, qVar9, new m[]{qVar10}, 10);
    }

    public m D(m mVar, m mVar2) {
        m mVar3 = this.f89751a.b;
        if (mVar3.i() || mVar.h()) {
            return mVar3;
        }
        if (mVar2 == null) {
            mVar2 = mVar.o();
        }
        m mVarO = mVar2.o();
        m mVarM = mVar3.m();
        return mVarM.c() < mVar3.c() ? mVarO.j(mVarM).m() : mVarO.j(mVar3);
    }

    public org.bouncycastle.math.ec.custom.djb.d E(org.bouncycastle.math.ec.custom.djb.d dVar, int[] iArr) {
        org.bouncycastle.math.ec.custom.djb.d dVar2 = (org.bouncycastle.math.ec.custom.djb.d) this.f89751a.b;
        if (in.swiggy.android.nux.loginlimit.h.J(dVar.f89577g)) {
            return dVar2;
        }
        org.bouncycastle.math.ec.custom.djb.d dVar3 = new org.bouncycastle.math.ec.custom.djb.d();
        int[] iArr2 = new int[8];
        dVar3.f89577g = iArr2;
        if (iArr == null) {
            org.bouncycastle.math.ec.custom.djb.c.d(dVar.f89577g, iArr2);
            iArr = iArr2;
        }
        org.bouncycastle.math.ec.custom.djb.c.d(iArr, iArr2);
        org.bouncycastle.math.ec.custom.djb.c.a(iArr2, dVar2.f89577g, iArr2);
        return dVar3;
    }

    public m F() {
        m[] mVarArr = this.f89753d;
        m mVar = mVarArr[1];
        if (mVar != null) {
            return mVar;
        }
        m mVarD = D(mVarArr[0], null);
        mVarArr[1] = mVarD;
        return mVarD;
    }

    public p G(boolean z) {
        m mVarA;
        m mVar = this.f89753d[0];
        m mVarF = F();
        m mVar2 = this.b;
        m mVarO = mVar2.o();
        m mVarA2 = mVarO.a(mVarO).a(mVarO).a(mVarF);
        m mVar3 = this.f89752c;
        m mVarA3 = mVar3.a(mVar3);
        m mVarJ = mVarA3.j(mVar3);
        m mVarJ2 = mVar2.j(mVarJ);
        m mVarA4 = mVarJ2.a(mVarJ2);
        m mVarR = mVarA2.o().r(mVarA4.a(mVarA4));
        m mVarO2 = mVarJ.o();
        m mVarA5 = mVarO2.a(mVarO2);
        m mVarR2 = mVarA2.j(mVarA4.r(mVarR)).r(mVarA5);
        if (z) {
            m mVarJ3 = mVarA5.j(mVarF);
            mVarA = mVarJ3.a(mVarJ3);
        } else {
            mVarA = null;
        }
        if (!mVar.h()) {
            mVarA3 = mVarA3.j(mVar);
        }
        return new p(this.f89751a, mVarR, mVarR2, new m[]{mVarA3, mVarA}, 0);
    }

    public p H(boolean z) {
        org.bouncycastle.math.ec.custom.djb.d dVar;
        org.bouncycastle.math.ec.custom.djb.d dVar2 = (org.bouncycastle.math.ec.custom.djb.d) this.b;
        org.bouncycastle.math.ec.custom.djb.d dVar3 = (org.bouncycastle.math.ec.custom.djb.d) this.f89752c;
        m[] mVarArr = this.f89753d;
        m mVar = mVarArr[0];
        org.bouncycastle.math.ec.custom.djb.d dVar4 = (org.bouncycastle.math.ec.custom.djb.d) mVar;
        org.bouncycastle.math.ec.custom.djb.d dVarE = (org.bouncycastle.math.ec.custom.djb.d) mVarArr[1];
        if (dVarE == null) {
            dVarE = E((org.bouncycastle.math.ec.custom.djb.d) mVar, null);
            mVarArr[1] = dVarE;
        }
        int[] iArr = {(int) j, (int) j, (int) j, (int) j, (int) j, (int) j, (int) j, (int) j};
        org.bouncycastle.math.ec.custom.djb.c.d(dVar2.f89577g, iArr);
        int iJ = in.swiggy.android.nux.loginlimit.h.j(iArr, iArr, iArr);
        int[] iArr2 = dVarE.f89577g;
        long j2 = (((long) iArr2[0]) & 4294967295L) + (((long) iArr[0]) & 4294967295L);
        long j3 = (((long) iArr2[1]) & 4294967295L) + (((long) iArr[1]) & 4294967295L) + (j2 >>> 32);
        long j4 = (((long) iArr2[2]) & 4294967295L) + (((long) iArr[2]) & 4294967295L) + (j3 >>> 32);
        long j5 = (((long) iArr2[3]) & 4294967295L) + (((long) iArr[3]) & 4294967295L) + (j4 >>> 32);
        long j6 = (((long) iArr2[4]) & 4294967295L) + (((long) iArr[4]) & 4294967295L) + (j5 >>> 32);
        long j7 = (((long) iArr2[5]) & 4294967295L) + (((long) iArr[5]) & 4294967295L) + (j6 >>> 32);
        long j8 = (((long) iArr2[6]) & 4294967295L) + (((long) iArr[6]) & 4294967295L) + (j7 >>> 32);
        long j9 = (((long) iArr2[7]) & 4294967295L) + (((long) iArr[7]) & 4294967295L) + (j8 >>> 32);
        org.bouncycastle.math.ec.custom.djb.c.c(iJ + ((int) (j9 >>> 32)), iArr);
        int[] iArr3 = new int[8];
        org.bouncycastle.math.ec.custom.djb.c.h(dVar3.f89577g, iArr3);
        int[] iArr4 = new int[8];
        org.bouncycastle.math.ec.custom.djb.c.a(iArr3, dVar3.f89577g, iArr4);
        int[] iArr5 = new int[8];
        org.bouncycastle.math.ec.custom.djb.c.a(iArr4, dVar2.f89577g, iArr5);
        org.bouncycastle.math.ec.custom.djb.c.h(iArr5, iArr5);
        int[] iArr6 = new int[8];
        org.bouncycastle.math.ec.custom.djb.c.d(iArr4, iArr6);
        org.bouncycastle.math.ec.custom.djb.c.h(iArr6, iArr6);
        org.bouncycastle.math.ec.custom.djb.d dVar5 = new org.bouncycastle.math.ec.custom.djb.d(iArr4);
        org.bouncycastle.math.ec.custom.djb.c.d(iArr, iArr4);
        org.bouncycastle.math.ec.custom.djb.c.g(iArr4, iArr5, iArr4);
        org.bouncycastle.math.ec.custom.djb.c.g(iArr4, iArr5, iArr4);
        org.bouncycastle.math.ec.custom.djb.d dVar6 = new org.bouncycastle.math.ec.custom.djb.d(iArr5);
        org.bouncycastle.math.ec.custom.djb.c.g(iArr5, iArr4, iArr5);
        org.bouncycastle.math.ec.custom.djb.c.a(iArr5, iArr, iArr5);
        org.bouncycastle.math.ec.custom.djb.c.g(iArr5, iArr6, iArr5);
        org.bouncycastle.math.ec.custom.djb.d dVar7 = new org.bouncycastle.math.ec.custom.djb.d(iArr3);
        if (!in.swiggy.android.nux.loginlimit.h.J(dVar4.f89577g)) {
            org.bouncycastle.math.ec.custom.djb.c.a(iArr3, dVar4.f89577g, iArr3);
        }
        if (z) {
            dVar = new org.bouncycastle.math.ec.custom.djb.d(iArr6);
            org.bouncycastle.math.ec.custom.djb.c.a(iArr6, dVarE.f89577g, iArr6);
            org.bouncycastle.math.ec.custom.djb.c.h(iArr6, iArr6);
        } else {
            dVar = null;
        }
        return new p(this.f89751a, dVar5, dVar6, new m[]{dVar7, dVar}, 1);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34841. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // org.bouncycastle.math.ec.q
    public final org.bouncycastle.math.ec.q a(org.bouncycastle.math.ec.q r40) {
        /*
            Method dump skipped, instruction units count: 3484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.math.ec.p.a(org.bouncycastle.math.ec.q):org.bouncycastle.math.ec.q");
    }

    @Override // org.bouncycastle.math.ec.q
    public final q m() {
        int i2 = this.f89749g;
        m mVar = this.f89752c;
        switch (i2) {
            case 0:
                if (j()) {
                    return this;
                }
                h hVar = this.f89751a;
                int i3 = hVar.f89738f;
                m mVar2 = this.b;
                return i3 != 0 ? new p(hVar, mVar2, mVar.m(), this.f89753d, 0) : new p(hVar, mVar2, mVar.m(), 0);
            case 1:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 1);
            case 2:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 2);
            case 3:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 3);
            case 4:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 4);
            case 5:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 5);
            case 6:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 6);
            case 7:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 7);
            case 8:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 8);
            case 9:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 9);
            case 10:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 10);
            case 11:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 11);
            case 12:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 12);
            case 13:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 13);
            default:
                if (j()) {
                    return this;
                }
                return new p(this.f89751a, this.b, mVar.m(), this.f89753d, 14);
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final boolean p() {
        h hVar = this.f89751a;
        m mVarJ = hVar.b;
        m mVarJ2 = hVar.f89735c;
        m mVarO = this.f89752c.o();
        int iE = e();
        if (iE != 0) {
            m[] mVarArr = this.f89753d;
            if (iE == 1) {
                m mVar = mVarArr[0];
                if (!mVar.h()) {
                    m mVarO2 = mVar.o();
                    m mVarJ3 = mVar.j(mVarO2);
                    mVarO = mVarO.j(mVar);
                    mVarJ = mVarJ.j(mVarO2);
                    mVarJ2 = mVarJ2.j(mVarJ3);
                }
            } else {
                if (iE != 2 && iE != 3 && iE != 4) {
                    defpackage.e.f("unsupported coordinate system");
                    return false;
                }
                m mVar2 = mVarArr[0];
                if (!mVar2.h()) {
                    m mVarO3 = mVar2.o();
                    m mVarO4 = mVarO3.o();
                    m mVarJ4 = mVarO3.j(mVarO4);
                    mVarJ = mVarJ.j(mVarO4);
                    mVarJ2 = mVarJ2.j(mVarJ4);
                }
            }
        }
        m mVar3 = this.b;
        return mVarO.equals(mVar3.o().a(mVarJ).j(mVar3).a(mVarJ2));
    }

    @Override // org.bouncycastle.math.ec.q
    public final q t(q qVar) {
        return qVar.j() ? this : a(qVar.m());
    }

    @Override // org.bouncycastle.math.ec.q
    public final q u() {
        int i2 = this.f89749g;
        int i3 = 0;
        m mVar = this.f89752c;
        switch (i2) {
            case 0:
                if (j() || mVar.i()) {
                    return this;
                }
                h hVar = this.f89751a;
                int i4 = hVar.f89738f;
                if (i4 != 0) {
                    return i4 != 4 ? w().a(this) : G(false).a(this);
                }
                m mVarA = mVar.a(mVar);
                m mVarO = mVarA.o();
                m mVar2 = this.b;
                m mVarO2 = mVar2.o();
                m mVarA2 = mVarO2.a(mVarO2).a(mVarO2).a(hVar.b);
                m mVarR = mVar2.a(mVar2).a(mVar2).j(mVarO).r(mVarA2.o());
                if (mVarR.i()) {
                    return hVar.l();
                }
                m mVarG = mVarR.j(mVarA).g();
                m mVarJ = mVarR.j(mVarG).j(mVarA2);
                m mVarR2 = mVarO.o().j(mVarG).r(mVarJ);
                m mVarA3 = mVarR2.r(mVarJ).j(mVarJ.a(mVarR2)).a(mVar2);
                return new p(hVar, mVarA3, mVar2.r(mVarA3).j(mVarR2).r(mVar), i3);
            case 1:
                return (j() || mVar.i()) ? this : H(false).a(this);
            case 2:
                return (j() || mVar.i()) ? this : w().a(this);
            case 3:
                return (j() || mVar.i()) ? this : w().a(this);
            case 4:
                return (j() || mVar.i()) ? this : w().a(this);
            case 5:
                return (j() || mVar.i()) ? this : w().a(this);
            case 6:
                return (j() || mVar.i()) ? this : w().a(this);
            case 7:
                return (j() || mVar.i()) ? this : w().a(this);
            case 8:
                return (j() || mVar.i()) ? this : w().a(this);
            case 9:
                return (j() || mVar.i()) ? this : w().a(this);
            case 10:
                return (j() || mVar.i()) ? this : w().a(this);
            case 11:
                return (j() || mVar.i()) ? this : w().a(this);
            case 12:
                return (j() || mVar.i()) ? this : w().a(this);
            case 13:
                return (j() || mVar.i()) ? this : w().a(this);
            default:
                return (j() || mVar.i()) ? this : w().a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x002e A[SYNTHETIC] */
    @Override // org.bouncycastle.math.ec.q
    public q v(int i2) {
        m mVarR;
        int i3;
        p pVar;
        m mVarA;
        m mVarA2;
        m mVarA3;
        switch (this.f89749g) {
            case 0:
                p pVar2 = null;
                if (i2 >= 0) {
                    if (i2 == 0 || j()) {
                        return this;
                    }
                    if (i2 == 1) {
                        return w();
                    }
                    m mVarJ = this.f89752c;
                    boolean zI = mVarJ.i();
                    h hVar = this.f89751a;
                    if (!zI) {
                        int i4 = hVar.f89738f;
                        m mVarA4 = hVar.b;
                        m[] mVarArr = this.f89753d;
                        m mVarJ2 = mVarArr.length < 1 ? hVar.j(a.b) : mVarArr[0];
                        boolean zH = mVarJ2.h();
                        m mVarJ3 = this.b;
                        if (zH || i4 == 0) {
                            mVarR = mVarJ;
                            i3 = 0;
                            while (i3 < i2) {
                                if (mVarR.i()) {
                                    m mVarO = mVarJ3.o();
                                    mVarA = mVarO.a(mVarO).a(mVarO);
                                    mVarA2 = mVarR.a(mVarR);
                                    m mVarJ4 = mVarA2.j(mVarR);
                                    m mVarJ5 = mVarJ3.j(mVarJ4);
                                    m mVarA5 = mVarJ5.a(mVarJ5);
                                    m mVarO2 = mVarJ4.o();
                                    mVarA3 = mVarO2.a(mVarO2);
                                    if (!mVarA4.i()) {
                                        mVarA = mVarA.a(mVarA4);
                                        m mVarJ6 = mVarA3.j(mVarA4);
                                        mVarA4 = mVarJ6.a(mVarJ6);
                                    }
                                    m mVarR2 = mVarA.o().r(mVarA5.a(mVarA5));
                                    mVarR = mVarA.j(mVarA5.r(mVarR2)).r(mVarA3);
                                    if (mVarJ2.h()) {
                                        mVarJ2 = mVarA2;
                                    } else {
                                        mVarJ2 = mVarA2.j(mVarJ2);
                                    }
                                    i3++;
                                    mVarJ3 = mVarR2;
                                }
                            }
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    m mVar = mVarJ2;
                                    pVar = new p(hVar, mVarJ3.j(mVar), mVarR, new m[]{mVar.j(mVar.o())}, 0);
                                } else if (i4 != 2) {
                                    pVar = new p(hVar, mVarJ3, mVarR, new m[]{mVarJ2}, 0);
                                } else {
                                    if (i4 == 4) {
                                        return new p(hVar, mVarJ3, mVarR, new m[]{mVarJ2, mVarA4}, 0);
                                    }
                                    defpackage.e.f("unsupported coordinate system");
                                }
                                return pVar;
                            }
                            m mVarG = mVarJ2.g();
                            m mVarO3 = mVarG.o();
                            pVar2 = new p(hVar, mVarJ3.j(mVarO3), mVarR.j(mVarO3.j(mVarG)), 0);
                        } else {
                            if (i4 == 1) {
                                m mVarO4 = mVarJ2.o();
                                mVarJ3 = mVarJ3.j(mVarJ2);
                                mVarJ = mVarJ.j(mVarO4);
                                mVarA4 = D(mVarJ2, mVarO4);
                            } else if (i4 == 2) {
                                mVarA4 = D(mVarJ2, null);
                            } else if (i4 == 4) {
                                mVarA4 = F();
                            } else {
                                defpackage.e.f("unsupported coordinate system");
                            }
                            mVarR = mVarJ;
                            i3 = 0;
                            while (i3 < i2) {
                                if (mVarR.i()) {
                                    m mVarO5 = mVarJ3.o();
                                    mVarA = mVarO5.a(mVarO5).a(mVarO5);
                                    mVarA2 = mVarR.a(mVarR);
                                    m mVarJ7 = mVarA2.j(mVarR);
                                    m mVarJ8 = mVarJ3.j(mVarJ7);
                                    m mVarA6 = mVarJ8.a(mVarJ8);
                                    m mVarO6 = mVarJ7.o();
                                    mVarA3 = mVarO6.a(mVarO6);
                                    if (!mVarA4.i()) {
                                        mVarA = mVarA.a(mVarA4);
                                        m mVarJ9 = mVarA3.j(mVarA4);
                                        mVarA4 = mVarJ9.a(mVarJ9);
                                    }
                                    m mVarR3 = mVarA.o().r(mVarA6.a(mVarA6));
                                    mVarR = mVarA.j(mVarA6.r(mVarR3)).r(mVarA3);
                                    if (mVarJ2.h()) {
                                        mVarJ2 = mVarA2;
                                    } else {
                                        mVarJ2 = mVarA2.j(mVarJ2);
                                    }
                                    i3++;
                                    mVarJ3 = mVarR3;
                                }
                            }
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    m mVar2 = mVarJ2;
                                    pVar = new p(hVar, mVarJ3.j(mVar2), mVarR, new m[]{mVar2.j(mVar2.o())}, 0);
                                } else if (i4 != 2) {
                                    pVar = new p(hVar, mVarJ3, mVarR, new m[]{mVarJ2}, 0);
                                } else {
                                    if (i4 == 4) {
                                        return new p(hVar, mVarJ3, mVarR, new m[]{mVarJ2, mVarA4}, 0);
                                    }
                                    defpackage.e.f("unsupported coordinate system");
                                }
                                return pVar;
                            }
                            m mVarG2 = mVarJ2.g();
                            m mVarO7 = mVarG2.o();
                            pVar2 = new p(hVar, mVarJ3.j(mVarO7), mVarR.j(mVarO7.j(mVarG2)), 0);
                        }
                        return pVar2;
                    }
                    return hVar.l();
                }
                com.google.gson.internal.c.t("'e' cannot be negative");
                return null;
            default:
                return super.v(i2);
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final q w() {
        p pVar;
        m mVarR;
        m mVarJ;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        int[] iArr8;
        int[] iArr9;
        int i2 = this.f89749g;
        m[] mVarArr = this.f89753d;
        m mVar = this.b;
        m mVar2 = this.f89752c;
        int i3 = 0;
        switch (i2) {
            case 0:
                if (j()) {
                    return this;
                }
                boolean zI = mVar2.i();
                h hVar = this.f89751a;
                if (zI) {
                    return hVar.l();
                }
                int i4 = hVar.f89738f;
                if (i4 == 0) {
                    m mVarO = mVar.o();
                    m mVarD = mVarO.a(mVarO).a(mVarO).a(hVar.b).d(mVar2.a(mVar2));
                    m mVarR2 = mVarD.o().r(mVar.a(mVar));
                    pVar = new p(hVar, mVarR2, mVarD.j(mVar.r(mVarR2)).r(mVar2), i3);
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 4) {
                                return G(true);
                            }
                            defpackage.e.f("unsupported coordinate system");
                            return null;
                        }
                        m mVar3 = mVarArr[0];
                        boolean zH = mVar3.h();
                        m mVarO2 = mVar2.o();
                        m mVarO3 = mVarO2.o();
                        m mVarJ2 = hVar.b;
                        m mVarM = mVarJ2.m();
                        if (mVarM.t().equals(BigInteger.valueOf(3L))) {
                            m mVarO4 = zH ? mVar3 : mVar3.o();
                            m mVarJ3 = mVar.a(mVarO4).j(mVar.r(mVarO4));
                            mVarR = mVarJ3.a(mVarJ3).a(mVarJ3);
                            mVarJ = mVarO2.j(mVar);
                        } else {
                            m mVarO5 = mVar.o();
                            m mVarA = mVarO5.a(mVarO5).a(mVarO5);
                            if (zH) {
                                mVarR = mVarA.a(mVarJ2);
                            } else if (mVarJ2.i()) {
                                mVarR = mVarA;
                            } else {
                                m mVarO6 = mVar3.o().o();
                                if (mVarM.c() < mVarJ2.c()) {
                                    mVarR = mVarA.r(mVarO6.j(mVarM));
                                } else {
                                    mVarJ2 = mVarO6.j(mVarJ2);
                                    mVarR = mVarA.a(mVarJ2);
                                }
                            }
                            mVarJ = mVar.j(mVarO2);
                        }
                        m mVarA2 = mVarJ.a(mVarJ);
                        m mVarA3 = mVarA2.a(mVarA2);
                        m mVarR3 = mVarR.o().r(mVarA3.a(mVarA3));
                        m mVarJ4 = mVarA3.r(mVarR3).j(mVarR);
                        m mVarA4 = mVarO3.a(mVarO3);
                        m mVarA5 = mVarA4.a(mVarA4);
                        m mVarR4 = mVarJ4.r(mVarA5.a(mVarA5));
                        m mVarA6 = mVar2.a(mVar2);
                        if (!zH) {
                            mVarA6 = mVarA6.j(mVar3);
                        }
                        return new p(hVar, mVarR3, mVarR4, new m[]{mVarA6}, 0);
                    }
                    m mVar4 = mVarArr[0];
                    boolean zH2 = mVar4.h();
                    m mVarJ5 = hVar.b;
                    if (!mVarJ5.i() && !zH2) {
                        mVarJ5 = mVarJ5.j(mVar4.o());
                    }
                    m mVarO7 = mVar.o();
                    m mVarA7 = mVarJ5.a(mVarO7.a(mVarO7).a(mVarO7));
                    m mVarJ6 = zH2 ? mVar2 : mVar2.j(mVar4);
                    m mVarO8 = zH2 ? mVar2.o() : mVarJ6.j(mVar2);
                    m mVarJ7 = mVar.j(mVarO8);
                    m mVarA8 = mVarJ7.a(mVarJ7);
                    m mVarA9 = mVarA8.a(mVarA8);
                    m mVarR5 = mVarA7.o().r(mVarA9.a(mVarA9));
                    m mVarA10 = mVarJ6.a(mVarJ6);
                    m mVarJ8 = mVarR5.j(mVarA10);
                    m mVarA11 = mVarO8.a(mVarO8);
                    m mVarJ9 = mVarA9.r(mVarR5).j(mVarA7);
                    m mVarO9 = mVarA11.o();
                    m mVarR6 = mVarJ9.r(mVarO9.a(mVarO9));
                    m mVarA12 = zH2 ? mVarA11.a(mVarA11) : mVarA10.o();
                    pVar = new p(hVar, mVarJ8, mVarR6, new m[]{mVarA12.a(mVarA12).j(mVarJ6)}, 0);
                }
                return pVar;
            case 1:
                if (j()) {
                    return this;
                }
                return mVar2.i() ? this.f89751a.l() : H(true);
            case 2:
                if (j()) {
                    return this;
                }
                int[] iArr10 = ((org.bouncycastle.math.ec.custom.gm.c) mVar2).f89583g;
                boolean zL = in.swiggy.android.nux.loginlimit.h.L(iArr10);
                h hVar2 = this.f89751a;
                if (zL) {
                    return hVar2.l();
                }
                org.bouncycastle.math.ec.custom.gm.c cVar = (org.bouncycastle.math.ec.custom.gm.c) mVar;
                org.bouncycastle.math.ec.custom.gm.c cVar2 = (org.bouncycastle.math.ec.custom.gm.c) mVarArr[0];
                int[] iArr11 = new int[8];
                int[] iArr12 = new int[8];
                int[] iArr13 = new int[8];
                org.bouncycastle.math.ec.custom.gm.b.f(iArr10, iArr13);
                int[] iArr14 = new int[8];
                org.bouncycastle.math.ec.custom.gm.b.f(iArr13, iArr14);
                int[] iArr15 = cVar2.f89583g;
                boolean zJ = in.swiggy.android.nux.loginlimit.h.J(iArr15);
                if (zJ) {
                    iArr = iArr15;
                } else {
                    org.bouncycastle.math.ec.custom.gm.b.f(iArr15, iArr12);
                    iArr = iArr12;
                }
                int[] iArr16 = cVar.f89583g;
                org.bouncycastle.math.ec.custom.gm.b.h(iArr16, iArr, iArr11);
                org.bouncycastle.math.ec.custom.gm.b.a(iArr16, iArr, iArr12);
                org.bouncycastle.math.ec.custom.gm.b.c(iArr12, iArr11, iArr12);
                org.bouncycastle.math.ec.custom.gm.b.e(in.swiggy.android.nux.loginlimit.h.j(iArr12, iArr12, iArr12), iArr12);
                org.bouncycastle.math.ec.custom.gm.b.c(iArr13, iArr16, iArr13);
                org.bouncycastle.math.ec.custom.gm.b.e(in.swiggy.android.orderdetails.utils.b.X(8, iArr13), iArr13);
                org.bouncycastle.math.ec.custom.gm.b.e(in.swiggy.android.orderdetails.utils.b.Y(8, iArr14, iArr11), iArr11);
                org.bouncycastle.math.ec.custom.gm.c cVar3 = new org.bouncycastle.math.ec.custom.gm.c(iArr14);
                org.bouncycastle.math.ec.custom.gm.b.f(iArr12, iArr14);
                org.bouncycastle.math.ec.custom.gm.b.h(iArr14, iArr13, iArr14);
                org.bouncycastle.math.ec.custom.gm.b.h(iArr14, iArr13, iArr14);
                org.bouncycastle.math.ec.custom.gm.c cVar4 = new org.bouncycastle.math.ec.custom.gm.c(iArr13);
                org.bouncycastle.math.ec.custom.gm.b.h(iArr13, iArr14, iArr13);
                org.bouncycastle.math.ec.custom.gm.b.c(iArr13, iArr12, iArr13);
                org.bouncycastle.math.ec.custom.gm.b.h(iArr13, iArr11, iArr13);
                org.bouncycastle.math.ec.custom.gm.c cVar5 = new org.bouncycastle.math.ec.custom.gm.c(iArr12);
                if (in.swiggy.android.orderdetails.utils.b.W(8, 0, iArr10, iArr12) != 0 || ((iArr12[7] >>> 1) >= Integer.MAX_VALUE && in.swiggy.android.nux.loginlimit.h.G(iArr12, org.bouncycastle.math.ec.custom.gm.b.f89581a))) {
                    org.bouncycastle.math.ec.custom.gm.b.b(iArr12);
                }
                if (!zJ) {
                    org.bouncycastle.math.ec.custom.gm.b.c(iArr12, iArr15, iArr12);
                }
                return new p(hVar2, cVar3, cVar4, new m[]{cVar5}, 2);
            case 3:
                if (j()) {
                    return this;
                }
                int[] iArr17 = ((org.bouncycastle.math.ec.custom.sec.c) mVar2).f89608g;
                boolean zU = in.swiggy.android.notificationkit.processors.b.u(iArr17);
                h hVar3 = this.f89751a;
                if (zU) {
                    return hVar3.l();
                }
                org.bouncycastle.math.ec.custom.sec.c cVar6 = (org.bouncycastle.math.ec.custom.sec.c) mVar;
                org.bouncycastle.math.ec.custom.sec.c cVar7 = (org.bouncycastle.math.ec.custom.sec.c) mVarArr[0];
                int[] iArr18 = new int[4];
                int[] iArr19 = new int[4];
                int[] iArr20 = new int[4];
                org.bouncycastle.math.ec.custom.sec.b.a0(iArr17, iArr20);
                int[] iArr21 = new int[4];
                org.bouncycastle.math.ec.custom.sec.b.a0(iArr20, iArr21);
                int[] iArr22 = cVar7.f89608g;
                boolean zT = in.swiggy.android.notificationkit.processors.b.t(iArr22);
                if (zT) {
                    iArr2 = iArr22;
                } else {
                    org.bouncycastle.math.ec.custom.sec.b.a0(iArr22, iArr19);
                    iArr2 = iArr19;
                }
                int[] iArr23 = cVar6.f89608g;
                org.bouncycastle.math.ec.custom.sec.b.p0(iArr23, iArr2, iArr18);
                org.bouncycastle.math.ec.custom.sec.b.a(iArr23, iArr2, iArr19);
                org.bouncycastle.math.ec.custom.sec.b.z(iArr19, iArr18, iArr19);
                org.bouncycastle.math.ec.custom.sec.b.V(in.swiggy.android.notificationkit.processors.b.g(iArr19, iArr19, iArr19), iArr19);
                org.bouncycastle.math.ec.custom.sec.b.z(iArr20, iArr23, iArr20);
                org.bouncycastle.math.ec.custom.sec.b.V(in.swiggy.android.orderdetails.utils.b.X(4, iArr20), iArr20);
                org.bouncycastle.math.ec.custom.sec.b.V(in.swiggy.android.orderdetails.utils.b.Y(4, iArr21, iArr18), iArr18);
                org.bouncycastle.math.ec.custom.sec.c cVar8 = new org.bouncycastle.math.ec.custom.sec.c(iArr21);
                org.bouncycastle.math.ec.custom.sec.b.a0(iArr19, iArr21);
                org.bouncycastle.math.ec.custom.sec.b.p0(iArr21, iArr20, iArr21);
                org.bouncycastle.math.ec.custom.sec.b.p0(iArr21, iArr20, iArr21);
                org.bouncycastle.math.ec.custom.sec.c cVar9 = new org.bouncycastle.math.ec.custom.sec.c(iArr20);
                org.bouncycastle.math.ec.custom.sec.b.p0(iArr20, iArr21, iArr20);
                org.bouncycastle.math.ec.custom.sec.b.z(iArr20, iArr19, iArr20);
                org.bouncycastle.math.ec.custom.sec.b.p0(iArr20, iArr18, iArr20);
                org.bouncycastle.math.ec.custom.sec.c cVar10 = new org.bouncycastle.math.ec.custom.sec.c(iArr19);
                if (in.swiggy.android.orderdetails.utils.b.W(4, 0, iArr17, iArr19) != 0 || ((iArr19[3] >>> 1) >= 2147483646 && in.swiggy.android.notificationkit.processors.b.r(iArr19, org.bouncycastle.math.ec.custom.sec.b.f89593a))) {
                    org.bouncycastle.math.ec.custom.sec.b.g(iArr19);
                }
                if (!zT) {
                    org.bouncycastle.math.ec.custom.sec.b.z(iArr19, iArr22, iArr19);
                }
                return new p(hVar3, cVar8, cVar9, new m[]{cVar10}, 3);
            case 4:
                if (j()) {
                    return this;
                }
                int[] iArr24 = ((org.bouncycastle.math.ec.custom.sec.i) mVar2).f89643g;
                boolean zA0 = in.swiggy.android.feature.fingerprint.e.a0(iArr24);
                h hVar4 = this.f89751a;
                if (zA0) {
                    return hVar4.l();
                }
                org.bouncycastle.math.ec.custom.sec.i iVar = (org.bouncycastle.math.ec.custom.sec.i) mVar;
                org.bouncycastle.math.ec.custom.sec.i iVar2 = (org.bouncycastle.math.ec.custom.sec.i) mVarArr[0];
                int[] iArr25 = new int[5];
                org.bouncycastle.math.ec.custom.sec.b.c0(iArr24, iArr25);
                int[] iArr26 = new int[5];
                org.bouncycastle.math.ec.custom.sec.b.c0(iArr25, iArr26);
                int[] iArr27 = new int[5];
                org.bouncycastle.math.ec.custom.sec.b.c0(iVar.f89643g, iArr27);
                org.bouncycastle.math.ec.custom.sec.b.W(in.swiggy.android.feature.fingerprint.e.w(iArr27, iArr27, iArr27), iArr27);
                org.bouncycastle.math.ec.custom.sec.b.B(iArr25, iVar.f89643g, iArr25);
                org.bouncycastle.math.ec.custom.sec.b.W(in.swiggy.android.orderdetails.utils.b.X(5, iArr25), iArr25);
                int[] iArr28 = new int[5];
                org.bouncycastle.math.ec.custom.sec.b.W(in.swiggy.android.orderdetails.utils.b.Y(5, iArr26, iArr28), iArr28);
                org.bouncycastle.math.ec.custom.sec.i iVar3 = new org.bouncycastle.math.ec.custom.sec.i(iArr26);
                org.bouncycastle.math.ec.custom.sec.b.c0(iArr27, iArr26);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr26, iArr25, iArr26);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr26, iArr25, iArr26);
                org.bouncycastle.math.ec.custom.sec.i iVar4 = new org.bouncycastle.math.ec.custom.sec.i(iArr25);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr25, iArr26, iArr25);
                org.bouncycastle.math.ec.custom.sec.b.B(iArr25, iArr27, iArr25);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr25, iArr28, iArr25);
                org.bouncycastle.math.ec.custom.sec.i iVar5 = new org.bouncycastle.math.ec.custom.sec.i(iArr27);
                org.bouncycastle.math.ec.custom.sec.b.v0(iArr24, iArr27);
                if (!in.swiggy.android.feature.fingerprint.e.Y(iVar2.f89643g)) {
                    org.bouncycastle.math.ec.custom.sec.b.B(iArr27, iVar2.f89643g, iArr27);
                }
                return new p(hVar4, iVar3, iVar4, new m[]{iVar5}, 4);
            case 5:
                int[] iArr29 = org.bouncycastle.math.ec.custom.sec.f.f89620a;
                if (j()) {
                    return this;
                }
                int[] iArr30 = ((org.bouncycastle.math.ec.custom.sec.g) mVar2).f89634g;
                boolean zA1 = in.swiggy.android.feature.fingerprint.e.a0(iArr30);
                h hVar5 = this.f89751a;
                if (zA1) {
                    return hVar5.l();
                }
                org.bouncycastle.math.ec.custom.sec.g gVar = (org.bouncycastle.math.ec.custom.sec.g) mVar;
                org.bouncycastle.math.ec.custom.sec.g gVar2 = (org.bouncycastle.math.ec.custom.sec.g) mVarArr[0];
                int[] iArr31 = new int[5];
                int[] iArr32 = new int[5];
                int[] iArr33 = new int[5];
                org.bouncycastle.math.ec.custom.sec.f.a0(iArr30, iArr33);
                int[] iArr34 = new int[5];
                org.bouncycastle.math.ec.custom.sec.f.a0(iArr33, iArr34);
                int[] iArr35 = gVar2.f89634g;
                boolean zY = in.swiggy.android.feature.fingerprint.e.Y(iArr35);
                if (zY) {
                    iArr3 = iArr35;
                } else {
                    org.bouncycastle.math.ec.custom.sec.f.a0(iArr35, iArr32);
                    iArr3 = iArr32;
                }
                int[] iArr36 = gVar.f89634g;
                org.bouncycastle.math.ec.custom.sec.f.s0(iArr36, iArr3, iArr31);
                if (in.swiggy.android.feature.fingerprint.e.v(iArr36, iArr3, iArr32) != 0 || (iArr32[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr32, iArr29))) {
                    in.swiggy.android.orderdetails.utils.b.l(5, -2147483647, iArr32);
                }
                org.bouncycastle.math.ec.custom.sec.f.y(iArr32, iArr31, iArr32);
                org.bouncycastle.math.ec.custom.sec.f.V(in.swiggy.android.feature.fingerprint.e.w(iArr32, iArr32, iArr32), iArr32);
                org.bouncycastle.math.ec.custom.sec.f.y(iArr33, iArr36, iArr33);
                org.bouncycastle.math.ec.custom.sec.f.V(in.swiggy.android.orderdetails.utils.b.X(5, iArr33), iArr33);
                org.bouncycastle.math.ec.custom.sec.f.V(in.swiggy.android.orderdetails.utils.b.Y(5, iArr34, iArr31), iArr31);
                org.bouncycastle.math.ec.custom.sec.g gVar3 = new org.bouncycastle.math.ec.custom.sec.g(iArr34);
                org.bouncycastle.math.ec.custom.sec.f.a0(iArr32, iArr34);
                org.bouncycastle.math.ec.custom.sec.f.s0(iArr34, iArr33, iArr34);
                org.bouncycastle.math.ec.custom.sec.f.s0(iArr34, iArr33, iArr34);
                org.bouncycastle.math.ec.custom.sec.g gVar4 = new org.bouncycastle.math.ec.custom.sec.g(iArr33);
                org.bouncycastle.math.ec.custom.sec.f.s0(iArr33, iArr34, iArr33);
                org.bouncycastle.math.ec.custom.sec.f.y(iArr33, iArr32, iArr33);
                org.bouncycastle.math.ec.custom.sec.f.s0(iArr33, iArr31, iArr33);
                org.bouncycastle.math.ec.custom.sec.g gVar5 = new org.bouncycastle.math.ec.custom.sec.g(iArr32);
                if (in.swiggy.android.orderdetails.utils.b.W(5, 0, iArr30, iArr32) != 0 || (iArr32[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr32, iArr29))) {
                    in.swiggy.android.orderdetails.utils.b.l(5, -2147483647, iArr32);
                }
                if (!zY) {
                    org.bouncycastle.math.ec.custom.sec.f.y(iArr32, iArr35, iArr32);
                }
                return new p(hVar5, gVar3, gVar4, new m[]{gVar5}, 5);
            case 6:
                if (j()) {
                    return this;
                }
                int[] iArr37 = ((org.bouncycastle.math.ec.custom.sec.i) mVar2).f89643g;
                boolean zA2 = in.swiggy.android.feature.fingerprint.e.a0(iArr37);
                h hVar6 = this.f89751a;
                if (zA2) {
                    return hVar6.l();
                }
                org.bouncycastle.math.ec.custom.sec.i iVar6 = (org.bouncycastle.math.ec.custom.sec.i) mVar;
                org.bouncycastle.math.ec.custom.sec.i iVar7 = (org.bouncycastle.math.ec.custom.sec.i) mVarArr[0];
                int[] iArr38 = new int[5];
                int[] iArr39 = new int[5];
                int[] iArr40 = new int[5];
                org.bouncycastle.math.ec.custom.sec.b.c0(iArr37, iArr40);
                int[] iArr41 = new int[5];
                org.bouncycastle.math.ec.custom.sec.b.c0(iArr40, iArr41);
                int[] iArr42 = iVar7.f89643g;
                boolean zY2 = in.swiggy.android.feature.fingerprint.e.Y(iArr42);
                if (zY2) {
                    iArr4 = iArr42;
                } else {
                    org.bouncycastle.math.ec.custom.sec.b.c0(iArr42, iArr39);
                    iArr4 = iArr39;
                }
                int[] iArr43 = iVar6.f89643g;
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr43, iArr4, iArr38);
                if (in.swiggy.android.feature.fingerprint.e.v(iArr43, iArr4, iArr39) != 0 || (iArr39[4] == -1 && in.swiggy.android.feature.fingerprint.e.S(iArr39, org.bouncycastle.math.ec.custom.sec.b.f89595d))) {
                    in.swiggy.android.orderdetails.utils.b.g(5, 21389, iArr39);
                }
                org.bouncycastle.math.ec.custom.sec.b.B(iArr39, iArr38, iArr39);
                org.bouncycastle.math.ec.custom.sec.b.W(in.swiggy.android.feature.fingerprint.e.w(iArr39, iArr39, iArr39), iArr39);
                org.bouncycastle.math.ec.custom.sec.b.B(iArr40, iArr43, iArr40);
                org.bouncycastle.math.ec.custom.sec.b.W(in.swiggy.android.orderdetails.utils.b.X(5, iArr40), iArr40);
                org.bouncycastle.math.ec.custom.sec.b.W(in.swiggy.android.orderdetails.utils.b.Y(5, iArr41, iArr38), iArr38);
                org.bouncycastle.math.ec.custom.sec.i iVar8 = new org.bouncycastle.math.ec.custom.sec.i(iArr41);
                org.bouncycastle.math.ec.custom.sec.b.c0(iArr39, iArr41);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr41, iArr40, iArr41);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr41, iArr40, iArr41);
                org.bouncycastle.math.ec.custom.sec.i iVar9 = new org.bouncycastle.math.ec.custom.sec.i(iArr40);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr40, iArr41, iArr40);
                org.bouncycastle.math.ec.custom.sec.b.B(iArr40, iArr39, iArr40);
                org.bouncycastle.math.ec.custom.sec.b.q0(iArr40, iArr38, iArr40);
                org.bouncycastle.math.ec.custom.sec.i iVar10 = new org.bouncycastle.math.ec.custom.sec.i(iArr39);
                org.bouncycastle.math.ec.custom.sec.b.v0(iArr37, iArr39);
                if (!zY2) {
                    org.bouncycastle.math.ec.custom.sec.b.B(iArr39, iArr42, iArr39);
                }
                return new p(hVar6, iVar8, iVar9, new m[]{iVar10}, 6);
            case 7:
                if (j()) {
                    return this;
                }
                int[] iArr44 = ((org.bouncycastle.math.ec.custom.sec.k) mVar2).f89651g;
                boolean zT2 = in.swiggy.android.nux.fragments.b.T(iArr44);
                h hVar7 = this.f89751a;
                if (zT2) {
                    return hVar7.l();
                }
                org.bouncycastle.math.ec.custom.sec.k kVar = (org.bouncycastle.math.ec.custom.sec.k) mVar;
                org.bouncycastle.math.ec.custom.sec.k kVar2 = (org.bouncycastle.math.ec.custom.sec.k) mVarArr[0];
                int[] iArr45 = new int[6];
                org.bouncycastle.math.ec.custom.sec.f.c0(iArr44, iArr45);
                int[] iArr46 = new int[6];
                org.bouncycastle.math.ec.custom.sec.f.c0(iArr45, iArr46);
                int[] iArr47 = new int[6];
                org.bouncycastle.math.ec.custom.sec.f.c0(kVar.f89651g, iArr47);
                org.bouncycastle.math.ec.custom.sec.f.W(in.swiggy.android.nux.fragments.b.m(iArr47, iArr47, iArr47), iArr47);
                org.bouncycastle.math.ec.custom.sec.f.A(iArr45, kVar.f89651g, iArr45);
                org.bouncycastle.math.ec.custom.sec.f.W(in.swiggy.android.orderdetails.utils.b.X(6, iArr45), iArr45);
                int[] iArr48 = new int[6];
                org.bouncycastle.math.ec.custom.sec.f.W(in.swiggy.android.orderdetails.utils.b.Y(6, iArr46, iArr48), iArr48);
                org.bouncycastle.math.ec.custom.sec.k kVar3 = new org.bouncycastle.math.ec.custom.sec.k(iArr46);
                org.bouncycastle.math.ec.custom.sec.f.c0(iArr47, iArr46);
                org.bouncycastle.math.ec.custom.sec.f.t0(iArr46, iArr45, iArr46);
                org.bouncycastle.math.ec.custom.sec.f.t0(iArr46, iArr45, iArr46);
                org.bouncycastle.math.ec.custom.sec.k kVar4 = new org.bouncycastle.math.ec.custom.sec.k(iArr45);
                org.bouncycastle.math.ec.custom.sec.f.t0(iArr45, iArr46, iArr45);
                org.bouncycastle.math.ec.custom.sec.f.A(iArr45, iArr47, iArr45);
                org.bouncycastle.math.ec.custom.sec.f.t0(iArr45, iArr48, iArr45);
                org.bouncycastle.math.ec.custom.sec.k kVar5 = new org.bouncycastle.math.ec.custom.sec.k(iArr47);
                if (in.swiggy.android.orderdetails.utils.b.W(6, 0, iArr44, iArr47) != 0 || (iArr47[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr47, org.bouncycastle.math.ec.custom.sec.f.f89622d))) {
                    in.swiggy.android.orderdetails.utils.b.g(6, 4553, iArr47);
                }
                if (!in.swiggy.android.nux.fragments.b.S(kVar2.f89651g)) {
                    org.bouncycastle.math.ec.custom.sec.f.A(iArr47, kVar2.f89651g, iArr47);
                }
                return new p(hVar7, kVar3, kVar4, new m[]{kVar5}, 7);
            case 8:
                int[] iArr49 = org.bouncycastle.math.ec.custom.sec.b.f89598g;
                if (j()) {
                    return this;
                }
                int[] iArr50 = ((org.bouncycastle.math.ec.custom.sec.m) mVar2).f89660g;
                boolean zT3 = in.swiggy.android.nux.fragments.b.T(iArr50);
                h hVar8 = this.f89751a;
                if (zT3) {
                    return hVar8.l();
                }
                org.bouncycastle.math.ec.custom.sec.m mVar5 = (org.bouncycastle.math.ec.custom.sec.m) mVar;
                org.bouncycastle.math.ec.custom.sec.m mVar6 = (org.bouncycastle.math.ec.custom.sec.m) mVarArr[0];
                int[] iArr51 = new int[6];
                int[] iArr52 = new int[6];
                int[] iArr53 = new int[6];
                org.bouncycastle.math.ec.custom.sec.b.d0(iArr50, iArr53);
                int[] iArr54 = new int[6];
                org.bouncycastle.math.ec.custom.sec.b.d0(iArr53, iArr54);
                int[] iArr55 = mVar6.f89660g;
                boolean zS = in.swiggy.android.nux.fragments.b.S(iArr55);
                if (zS) {
                    iArr5 = iArr55;
                } else {
                    org.bouncycastle.math.ec.custom.sec.b.d0(iArr55, iArr52);
                    iArr5 = iArr52;
                }
                int[] iArr56 = mVar5.f89660g;
                org.bouncycastle.math.ec.custom.sec.b.r0(iArr56, iArr5, iArr51);
                if (in.swiggy.android.nux.fragments.b.l(iArr56, iArr5, iArr52) != 0 || (iArr52[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr52, iArr49))) {
                    org.bouncycastle.math.ec.custom.sec.b.h(iArr52);
                }
                org.bouncycastle.math.ec.custom.sec.b.D(iArr52, iArr51, iArr52);
                org.bouncycastle.math.ec.custom.sec.b.X(in.swiggy.android.nux.fragments.b.m(iArr52, iArr52, iArr52), iArr52);
                org.bouncycastle.math.ec.custom.sec.b.D(iArr53, iArr56, iArr53);
                org.bouncycastle.math.ec.custom.sec.b.X(in.swiggy.android.orderdetails.utils.b.X(6, iArr53), iArr53);
                org.bouncycastle.math.ec.custom.sec.b.X(in.swiggy.android.orderdetails.utils.b.Y(6, iArr54, iArr51), iArr51);
                org.bouncycastle.math.ec.custom.sec.m mVar7 = new org.bouncycastle.math.ec.custom.sec.m(iArr54);
                org.bouncycastle.math.ec.custom.sec.b.d0(iArr52, iArr54);
                org.bouncycastle.math.ec.custom.sec.b.r0(iArr54, iArr53, iArr54);
                org.bouncycastle.math.ec.custom.sec.b.r0(iArr54, iArr53, iArr54);
                org.bouncycastle.math.ec.custom.sec.m mVar8 = new org.bouncycastle.math.ec.custom.sec.m(iArr53);
                org.bouncycastle.math.ec.custom.sec.b.r0(iArr53, iArr54, iArr53);
                org.bouncycastle.math.ec.custom.sec.b.D(iArr53, iArr52, iArr53);
                org.bouncycastle.math.ec.custom.sec.b.r0(iArr53, iArr51, iArr53);
                org.bouncycastle.math.ec.custom.sec.m mVar9 = new org.bouncycastle.math.ec.custom.sec.m(iArr52);
                if (in.swiggy.android.orderdetails.utils.b.W(6, 0, iArr50, iArr52) != 0 || (iArr52[5] == -1 && in.swiggy.android.nux.fragments.b.Q(iArr52, iArr49))) {
                    org.bouncycastle.math.ec.custom.sec.b.h(iArr52);
                }
                if (!zS) {
                    org.bouncycastle.math.ec.custom.sec.b.D(iArr52, iArr55, iArr52);
                }
                return new p(hVar8, mVar7, mVar8, new m[]{mVar9}, 8);
            case 9:
                if (j()) {
                    return this;
                }
                int[] iArr57 = ((org.bouncycastle.math.ec.custom.sec.o) mVar2).f89669g;
                boolean zD = in.swiggy.android.feature.home.bookinghud.f.D(iArr57);
                h hVar9 = this.f89751a;
                if (zD) {
                    return hVar9.l();
                }
                org.bouncycastle.math.ec.custom.sec.o oVar = (org.bouncycastle.math.ec.custom.sec.o) mVar;
                org.bouncycastle.math.ec.custom.sec.o oVar2 = (org.bouncycastle.math.ec.custom.sec.o) mVarArr[0];
                int[] iArr58 = new int[7];
                org.bouncycastle.math.ec.custom.sec.f.e0(iArr57, iArr58);
                int[] iArr59 = new int[7];
                org.bouncycastle.math.ec.custom.sec.f.e0(iArr58, iArr59);
                int[] iArr60 = new int[7];
                org.bouncycastle.math.ec.custom.sec.f.e0(oVar.f89669g, iArr60);
                org.bouncycastle.math.ec.custom.sec.f.X(in.swiggy.android.feature.home.bookinghud.f.i(iArr60, iArr60, iArr60), iArr60);
                org.bouncycastle.math.ec.custom.sec.f.C(iArr58, oVar.f89669g, iArr58);
                org.bouncycastle.math.ec.custom.sec.f.X(in.swiggy.android.orderdetails.utils.b.X(7, iArr58), iArr58);
                int[] iArr61 = new int[7];
                org.bouncycastle.math.ec.custom.sec.f.X(in.swiggy.android.orderdetails.utils.b.Y(7, iArr59, iArr61), iArr61);
                org.bouncycastle.math.ec.custom.sec.o oVar3 = new org.bouncycastle.math.ec.custom.sec.o(iArr59);
                org.bouncycastle.math.ec.custom.sec.f.e0(iArr60, iArr59);
                org.bouncycastle.math.ec.custom.sec.f.u0(iArr59, iArr58, iArr59);
                org.bouncycastle.math.ec.custom.sec.f.u0(iArr59, iArr58, iArr59);
                org.bouncycastle.math.ec.custom.sec.o oVar4 = new org.bouncycastle.math.ec.custom.sec.o(iArr58);
                org.bouncycastle.math.ec.custom.sec.f.u0(iArr58, iArr59, iArr58);
                org.bouncycastle.math.ec.custom.sec.f.C(iArr58, iArr60, iArr58);
                org.bouncycastle.math.ec.custom.sec.f.u0(iArr58, iArr61, iArr58);
                org.bouncycastle.math.ec.custom.sec.o oVar5 = new org.bouncycastle.math.ec.custom.sec.o(iArr60);
                if (in.swiggy.android.orderdetails.utils.b.W(7, 0, iArr57, iArr60) != 0 || (iArr60[6] == -1 && in.swiggy.android.feature.home.bookinghud.f.A(iArr60, org.bouncycastle.math.ec.custom.sec.f.f89625g))) {
                    in.swiggy.android.orderdetails.utils.b.g(7, 6803, iArr60);
                }
                if (!in.swiggy.android.feature.home.bookinghud.f.C(oVar2.f89669g)) {
                    org.bouncycastle.math.ec.custom.sec.f.C(iArr60, oVar2.f89669g, iArr60);
                }
                return new p(hVar9, oVar3, oVar4, new m[]{oVar5}, 9);
            case 10:
                if (j()) {
                    return this;
                }
                int[] iArr62 = ((org.bouncycastle.math.ec.custom.sec.q) mVar2).f89677g;
                boolean zD2 = in.swiggy.android.feature.home.bookinghud.f.D(iArr62);
                h hVar10 = this.f89751a;
                if (zD2) {
                    return hVar10.l();
                }
                org.bouncycastle.math.ec.custom.sec.q qVar = (org.bouncycastle.math.ec.custom.sec.q) mVar;
                org.bouncycastle.math.ec.custom.sec.q qVar2 = (org.bouncycastle.math.ec.custom.sec.q) mVarArr[0];
                int[] iArr63 = new int[7];
                int[] iArr64 = new int[7];
                int[] iArr65 = new int[7];
                org.bouncycastle.math.ec.custom.sec.b.e0(iArr62, iArr65);
                int[] iArr66 = new int[7];
                org.bouncycastle.math.ec.custom.sec.b.e0(iArr65, iArr66);
                int[] iArr67 = qVar2.f89677g;
                boolean zC = in.swiggy.android.feature.home.bookinghud.f.C(iArr67);
                if (zC) {
                    iArr6 = iArr67;
                } else {
                    org.bouncycastle.math.ec.custom.sec.b.e0(iArr67, iArr64);
                    iArr6 = iArr64;
                }
                int[] iArr68 = qVar.f89677g;
                org.bouncycastle.math.ec.custom.sec.b.s0(iArr68, iArr6, iArr63);
                org.bouncycastle.math.ec.custom.sec.b.b(iArr68, iArr6, iArr64);
                org.bouncycastle.math.ec.custom.sec.b.F(iArr64, iArr63, iArr64);
                org.bouncycastle.math.ec.custom.sec.b.Y(in.swiggy.android.feature.home.bookinghud.f.i(iArr64, iArr64, iArr64), iArr64);
                org.bouncycastle.math.ec.custom.sec.b.F(iArr65, iArr68, iArr65);
                org.bouncycastle.math.ec.custom.sec.b.Y(in.swiggy.android.orderdetails.utils.b.X(7, iArr65), iArr65);
                org.bouncycastle.math.ec.custom.sec.b.Y(in.swiggy.android.orderdetails.utils.b.Y(7, iArr66, iArr63), iArr63);
                org.bouncycastle.math.ec.custom.sec.q qVar3 = new org.bouncycastle.math.ec.custom.sec.q(iArr66);
                org.bouncycastle.math.ec.custom.sec.b.e0(iArr64, iArr66);
                org.bouncycastle.math.ec.custom.sec.b.s0(iArr66, iArr65, iArr66);
                org.bouncycastle.math.ec.custom.sec.b.s0(iArr66, iArr65, iArr66);
                org.bouncycastle.math.ec.custom.sec.q qVar4 = new org.bouncycastle.math.ec.custom.sec.q(iArr65);
                org.bouncycastle.math.ec.custom.sec.b.s0(iArr65, iArr66, iArr65);
                org.bouncycastle.math.ec.custom.sec.b.F(iArr65, iArr64, iArr65);
                org.bouncycastle.math.ec.custom.sec.b.s0(iArr65, iArr63, iArr65);
                org.bouncycastle.math.ec.custom.sec.q qVar5 = new org.bouncycastle.math.ec.custom.sec.q(iArr64);
                org.bouncycastle.math.ec.custom.sec.b.w0(iArr62, iArr64);
                if (!zC) {
                    org.bouncycastle.math.ec.custom.sec.b.F(iArr64, iArr67, iArr64);
                }
                return new p(hVar10, qVar3, qVar4, new m[]{qVar5}, 10);
            case 11:
                if (j()) {
                    return this;
                }
                int[] iArr69 = ((org.bouncycastle.math.ec.custom.sec.s) mVar2).f89685g;
                boolean zL2 = in.swiggy.android.nux.loginlimit.h.L(iArr69);
                h hVar11 = this.f89751a;
                if (zL2) {
                    return hVar11.l();
                }
                org.bouncycastle.math.ec.custom.sec.s sVar = (org.bouncycastle.math.ec.custom.sec.s) mVar;
                org.bouncycastle.math.ec.custom.sec.s sVar2 = (org.bouncycastle.math.ec.custom.sec.s) mVarArr[0];
                int[] iArr70 = new int[8];
                org.bouncycastle.math.ec.custom.sec.f.g0(iArr69, iArr70);
                int[] iArr71 = new int[8];
                org.bouncycastle.math.ec.custom.sec.f.g0(iArr70, iArr71);
                int[] iArr72 = new int[8];
                org.bouncycastle.math.ec.custom.sec.f.g0(sVar.f89685g, iArr72);
                org.bouncycastle.math.ec.custom.sec.f.Y(in.swiggy.android.nux.loginlimit.h.j(iArr72, iArr72, iArr72), iArr72);
                org.bouncycastle.math.ec.custom.sec.f.E(iArr70, sVar.f89685g, iArr70);
                org.bouncycastle.math.ec.custom.sec.f.Y(in.swiggy.android.orderdetails.utils.b.X(8, iArr70), iArr70);
                int[] iArr73 = new int[8];
                org.bouncycastle.math.ec.custom.sec.f.Y(in.swiggy.android.orderdetails.utils.b.Y(8, iArr71, iArr73), iArr73);
                org.bouncycastle.math.ec.custom.sec.s sVar3 = new org.bouncycastle.math.ec.custom.sec.s(iArr71);
                org.bouncycastle.math.ec.custom.sec.f.g0(iArr72, iArr71);
                org.bouncycastle.math.ec.custom.sec.f.v0(iArr71, iArr70, iArr71);
                org.bouncycastle.math.ec.custom.sec.f.v0(iArr71, iArr70, iArr71);
                org.bouncycastle.math.ec.custom.sec.s sVar4 = new org.bouncycastle.math.ec.custom.sec.s(iArr70);
                org.bouncycastle.math.ec.custom.sec.f.v0(iArr70, iArr71, iArr70);
                org.bouncycastle.math.ec.custom.sec.f.E(iArr70, iArr72, iArr70);
                org.bouncycastle.math.ec.custom.sec.f.v0(iArr70, iArr73, iArr70);
                org.bouncycastle.math.ec.custom.sec.s sVar5 = new org.bouncycastle.math.ec.custom.sec.s(iArr72);
                if (in.swiggy.android.orderdetails.utils.b.W(8, 0, iArr69, iArr72) != 0 || (iArr72[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr72, org.bouncycastle.math.ec.custom.sec.f.f89628j))) {
                    in.swiggy.android.orderdetails.utils.b.g(8, 977, iArr72);
                }
                if (!in.swiggy.android.nux.loginlimit.h.J(sVar2.f89685g)) {
                    org.bouncycastle.math.ec.custom.sec.f.E(iArr72, sVar2.f89685g, iArr72);
                }
                return new p(hVar11, sVar3, sVar4, new m[]{sVar5}, 11);
            case 12:
                int[] iArr74 = org.bouncycastle.math.ec.custom.sec.b.f89604m;
                if (j()) {
                    return this;
                }
                int[] iArr75 = ((org.bouncycastle.math.ec.custom.sec.u) mVar2).f89694g;
                boolean zL3 = in.swiggy.android.nux.loginlimit.h.L(iArr75);
                h hVar12 = this.f89751a;
                if (zL3) {
                    return hVar12.l();
                }
                org.bouncycastle.math.ec.custom.sec.u uVar = (org.bouncycastle.math.ec.custom.sec.u) mVar;
                org.bouncycastle.math.ec.custom.sec.u uVar2 = (org.bouncycastle.math.ec.custom.sec.u) mVarArr[0];
                int[] iArr76 = new int[8];
                int[] iArr77 = new int[8];
                int[] iArr78 = new int[8];
                org.bouncycastle.math.ec.custom.sec.b.f0(iArr75, iArr78);
                int[] iArr79 = new int[8];
                org.bouncycastle.math.ec.custom.sec.b.f0(iArr78, iArr79);
                int[] iArr80 = uVar2.f89694g;
                boolean zJ2 = in.swiggy.android.nux.loginlimit.h.J(iArr80);
                if (zJ2) {
                    iArr7 = iArr80;
                } else {
                    org.bouncycastle.math.ec.custom.sec.b.f0(iArr80, iArr77);
                    iArr7 = iArr77;
                }
                int[] iArr81 = uVar.f89694g;
                org.bouncycastle.math.ec.custom.sec.b.t0(iArr81, iArr7, iArr76);
                if (in.swiggy.android.nux.loginlimit.h.i(iArr81, iArr7, iArr77) != 0 || (iArr77[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr77, iArr74))) {
                    org.bouncycastle.math.ec.custom.sec.b.j(iArr77);
                }
                org.bouncycastle.math.ec.custom.sec.b.H(iArr77, iArr76, iArr77);
                org.bouncycastle.math.ec.custom.sec.b.Z(in.swiggy.android.nux.loginlimit.h.j(iArr77, iArr77, iArr77), iArr77);
                org.bouncycastle.math.ec.custom.sec.b.H(iArr78, iArr81, iArr78);
                org.bouncycastle.math.ec.custom.sec.b.Z(in.swiggy.android.orderdetails.utils.b.X(8, iArr78), iArr78);
                org.bouncycastle.math.ec.custom.sec.b.Z(in.swiggy.android.orderdetails.utils.b.Y(8, iArr79, iArr76), iArr76);
                org.bouncycastle.math.ec.custom.sec.u uVar3 = new org.bouncycastle.math.ec.custom.sec.u(iArr79);
                org.bouncycastle.math.ec.custom.sec.b.f0(iArr77, iArr79);
                org.bouncycastle.math.ec.custom.sec.b.t0(iArr79, iArr78, iArr79);
                org.bouncycastle.math.ec.custom.sec.b.t0(iArr79, iArr78, iArr79);
                org.bouncycastle.math.ec.custom.sec.u uVar4 = new org.bouncycastle.math.ec.custom.sec.u(iArr78);
                org.bouncycastle.math.ec.custom.sec.b.t0(iArr78, iArr79, iArr78);
                org.bouncycastle.math.ec.custom.sec.b.H(iArr78, iArr77, iArr78);
                org.bouncycastle.math.ec.custom.sec.b.t0(iArr78, iArr76, iArr78);
                org.bouncycastle.math.ec.custom.sec.u uVar5 = new org.bouncycastle.math.ec.custom.sec.u(iArr77);
                if (in.swiggy.android.orderdetails.utils.b.W(8, 0, iArr75, iArr77) != 0 || (iArr77[7] == -1 && in.swiggy.android.nux.loginlimit.h.G(iArr77, iArr74))) {
                    org.bouncycastle.math.ec.custom.sec.b.j(iArr77);
                }
                if (!zJ2) {
                    org.bouncycastle.math.ec.custom.sec.b.H(iArr77, iArr80, iArr77);
                }
                return new p(hVar12, uVar3, uVar4, new m[]{uVar5}, 12);
            case 13:
                int[] iArr82 = org.bouncycastle.math.ec.custom.sec.f.f89631m;
                if (j()) {
                    return this;
                }
                org.bouncycastle.math.ec.custom.sec.w wVar = (org.bouncycastle.math.ec.custom.sec.w) mVar2;
                boolean zI2 = wVar.i();
                int[] iArr83 = wVar.f89702g;
                h hVar13 = this.f89751a;
                if (zI2) {
                    return hVar13.l();
                }
                org.bouncycastle.math.ec.custom.sec.w wVar2 = (org.bouncycastle.math.ec.custom.sec.w) mVar;
                org.bouncycastle.math.ec.custom.sec.w wVar3 = (org.bouncycastle.math.ec.custom.sec.w) mVarArr[0];
                int[] iArr84 = new int[12];
                int[] iArr85 = new int[12];
                int[] iArr86 = new int[12];
                org.bouncycastle.math.ec.custom.sec.f.h0(iArr83, iArr86);
                int[] iArr87 = new int[12];
                org.bouncycastle.math.ec.custom.sec.f.h0(iArr86, iArr87);
                boolean zH3 = wVar3.h();
                int[] iArr88 = wVar3.f89702g;
                if (zH3) {
                    iArr8 = iArr88;
                } else {
                    org.bouncycastle.math.ec.custom.sec.f.h0(iArr88, iArr85);
                    iArr8 = iArr85;
                }
                int[] iArr89 = wVar2.f89702g;
                org.bouncycastle.math.ec.custom.sec.f.w0(iArr89, iArr8, iArr84);
                if (in.swiggy.android.orderdetails.utils.b.f(iArr89, iArr8, 12, iArr85) != 0 || (iArr85[11] == -1 && in.swiggy.android.orderdetails.utils.b.A(12, iArr85, iArr82))) {
                    org.bouncycastle.math.ec.custom.sec.f.i(iArr85);
                }
                org.bouncycastle.math.ec.custom.sec.f.G(iArr85, iArr84, iArr85);
                org.bouncycastle.math.ec.custom.sec.f.Z(in.swiggy.android.orderdetails.utils.b.h(iArr85, iArr85, 12, iArr85), iArr85);
                org.bouncycastle.math.ec.custom.sec.f.G(iArr86, iArr89, iArr86);
                org.bouncycastle.math.ec.custom.sec.f.Z(in.swiggy.android.orderdetails.utils.b.X(12, iArr86), iArr86);
                org.bouncycastle.math.ec.custom.sec.f.Z(in.swiggy.android.orderdetails.utils.b.Y(12, iArr87, iArr84), iArr84);
                org.bouncycastle.math.ec.custom.sec.w wVar4 = new org.bouncycastle.math.ec.custom.sec.w(iArr87);
                org.bouncycastle.math.ec.custom.sec.f.h0(iArr85, iArr87);
                org.bouncycastle.math.ec.custom.sec.f.w0(iArr87, iArr86, iArr87);
                org.bouncycastle.math.ec.custom.sec.f.w0(iArr87, iArr86, iArr87);
                org.bouncycastle.math.ec.custom.sec.w wVar5 = new org.bouncycastle.math.ec.custom.sec.w(iArr86);
                org.bouncycastle.math.ec.custom.sec.f.w0(iArr86, iArr87, iArr86);
                org.bouncycastle.math.ec.custom.sec.f.G(iArr86, iArr85, iArr86);
                org.bouncycastle.math.ec.custom.sec.f.w0(iArr86, iArr84, iArr86);
                org.bouncycastle.math.ec.custom.sec.w wVar6 = new org.bouncycastle.math.ec.custom.sec.w(iArr85);
                if (in.swiggy.android.orderdetails.utils.b.W(12, 0, iArr83, iArr85) != 0 || (iArr85[11] == -1 && in.swiggy.android.orderdetails.utils.b.A(12, iArr85, iArr82))) {
                    org.bouncycastle.math.ec.custom.sec.f.i(iArr85);
                }
                if (!zH3) {
                    org.bouncycastle.math.ec.custom.sec.f.G(iArr85, iArr88, iArr85);
                }
                return new p(hVar13, wVar4, wVar5, new m[]{wVar6}, 13);
            default:
                if (j()) {
                    return this;
                }
                org.bouncycastle.math.ec.custom.sec.y yVar = (org.bouncycastle.math.ec.custom.sec.y) mVar2;
                boolean zI3 = yVar.i();
                int[] iArr90 = yVar.f89710g;
                h hVar14 = this.f89751a;
                if (zI3) {
                    return hVar14.l();
                }
                org.bouncycastle.math.ec.custom.sec.y yVar2 = (org.bouncycastle.math.ec.custom.sec.y) mVar;
                org.bouncycastle.math.ec.custom.sec.y yVar3 = (org.bouncycastle.math.ec.custom.sec.y) mVarArr[0];
                int[] iArr91 = new int[17];
                int[] iArr92 = new int[17];
                int[] iArr93 = new int[17];
                org.bouncycastle.math.ec.custom.sec.b.g0(iArr90, iArr93);
                int[] iArr94 = new int[17];
                org.bouncycastle.math.ec.custom.sec.b.g0(iArr93, iArr94);
                boolean zH4 = yVar3.h();
                int[] iArr95 = yVar3.f89710g;
                if (zH4) {
                    iArr9 = iArr95;
                } else {
                    org.bouncycastle.math.ec.custom.sec.b.g0(iArr95, iArr92);
                    iArr9 = iArr92;
                }
                int[] iArr96 = yVar2.f89710g;
                org.bouncycastle.math.ec.custom.sec.b.u0(iArr96, iArr9, iArr91);
                org.bouncycastle.math.ec.custom.sec.b.c(iArr96, iArr9, iArr92);
                org.bouncycastle.math.ec.custom.sec.b.I(iArr92, iArr91, iArr92);
                in.swiggy.android.orderdetails.utils.b.h(iArr92, iArr92, 17, iArr92);
                org.bouncycastle.math.ec.custom.sec.b.U(iArr92);
                org.bouncycastle.math.ec.custom.sec.b.I(iArr93, iArr96, iArr93);
                in.swiggy.android.orderdetails.utils.b.X(17, iArr93);
                org.bouncycastle.math.ec.custom.sec.b.U(iArr93);
                in.swiggy.android.orderdetails.utils.b.Y(17, iArr94, iArr91);
                org.bouncycastle.math.ec.custom.sec.b.U(iArr91);
                org.bouncycastle.math.ec.custom.sec.y yVar4 = new org.bouncycastle.math.ec.custom.sec.y(iArr94);
                org.bouncycastle.math.ec.custom.sec.b.g0(iArr92, iArr94);
                org.bouncycastle.math.ec.custom.sec.b.u0(iArr94, iArr93, iArr94);
                org.bouncycastle.math.ec.custom.sec.b.u0(iArr94, iArr93, iArr94);
                org.bouncycastle.math.ec.custom.sec.y yVar5 = new org.bouncycastle.math.ec.custom.sec.y(iArr93);
                org.bouncycastle.math.ec.custom.sec.b.u0(iArr93, iArr94, iArr93);
                org.bouncycastle.math.ec.custom.sec.b.I(iArr93, iArr92, iArr93);
                org.bouncycastle.math.ec.custom.sec.b.u0(iArr93, iArr91, iArr93);
                org.bouncycastle.math.ec.custom.sec.y yVar6 = new org.bouncycastle.math.ec.custom.sec.y(iArr92);
                int i5 = iArr90[16];
                iArr92[16] = (in.swiggy.android.orderdetails.utils.b.W(16, i5 << 23, iArr90, iArr92) | (i5 << 1)) & 511;
                if (!zH4) {
                    org.bouncycastle.math.ec.custom.sec.b.I(iArr92, iArr95, iArr92);
                }
                return new p(hVar14, yVar4, yVar5, new m[]{yVar6}, 14);
        }
    }

    @Override // org.bouncycastle.math.ec.q
    public final q x(q qVar) {
        int i2 = this.f89749g;
        int i3 = 0;
        m mVar = this.f89752c;
        switch (i2) {
            case 0:
                if (this == qVar) {
                    return u();
                }
                if (!j()) {
                    if (qVar.j()) {
                        return w();
                    }
                    if (!mVar.i()) {
                        h hVar = this.f89751a;
                        int i4 = hVar.f89738f;
                        if (i4 != 0) {
                            return i4 != 4 ? w().a(qVar) : G(false).a(qVar);
                        }
                        m mVar2 = qVar.b;
                        m mVar3 = qVar.f89752c;
                        m mVar4 = this.b;
                        m mVarR = mVar2.r(mVar4);
                        m mVarR2 = mVar3.r(mVar);
                        if (mVarR.i()) {
                            return mVarR2.i() ? u() : this;
                        }
                        m mVarO = mVarR.o();
                        m mVarR3 = mVarO.j(mVar4.a(mVar4).a(mVar2)).r(mVarR2.o());
                        if (mVarR3.i()) {
                            return hVar.l();
                        }
                        m mVarG = mVarR3.j(mVarR).g();
                        m mVarJ = mVarR3.j(mVarG).j(mVarR2);
                        m mVarR4 = mVar.a(mVar).j(mVarO).j(mVarR).j(mVarG).r(mVarJ);
                        m mVarA = mVarR4.r(mVarJ).j(mVarJ.a(mVarR4)).a(mVar2);
                        return new p(hVar, mVarA, mVar4.r(mVarA).j(mVarR4).r(mVar), i3);
                    }
                }
                return qVar;
            case 1:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : H(false).a(qVar);
            case 2:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 3:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 4:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 5:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 6:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 7:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 8:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 9:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 10:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 11:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 12:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            case 13:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
            default:
                if (this == qVar) {
                    return u();
                }
                if (j()) {
                    return qVar;
                }
                if (qVar.j()) {
                    return w();
                }
                return mVar.i() ? qVar : w().a(qVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(h hVar, m mVar, m mVar2, m[] mVarArr, int i2) {
        super(hVar, mVar, mVar2, mVarArr);
        this.f89749g = i2;
    }
}

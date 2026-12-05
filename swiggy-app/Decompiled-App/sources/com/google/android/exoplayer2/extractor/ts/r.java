package com.google.android.exoplayer2.extractor.ts;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.n f17697a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q f17699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17700e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17707l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f17701f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f17702g = new u(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f17703h = new u(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f17704i = new u(34);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f17705j = new u(39);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u f17706k = new u(40);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17708m = -9223372036854775807L;
    public final com.bumptech.glide.util.a n = new com.bumptech.glide.util.a();

    public r(in.swiggy.android.mndutils.n nVar) {
        this.f17697a = nVar;
    }

    public final void a(int i2, byte[] bArr, int i3) {
        q qVar = this.f17699d;
        if (qVar.f17689f) {
            int i4 = qVar.f17687d;
            int i5 = (i2 + 2) - i4;
            if (i5 < i3) {
                qVar.f17690g = (bArr[i5] & 128) != 0;
                qVar.f17689f = false;
            } else {
                qVar.f17687d = (i3 - i2) + i4;
            }
        }
        if (!this.f17700e) {
            this.f17702g.a(i2, bArr, i3);
            this.f17703h.a(i2, bArr, i3);
            this.f17704i.a(i2, bArr, i3);
        }
        this.f17705j.a(i2, bArr, i3);
        this.f17706k.a(i2, bArr, i3);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        this.f17707l = 0L;
        this.f17708m = -9223372036854775807L;
        com.google.android.exoplayer2.util.b.c(this.f17701f);
        this.f17702g.c();
        this.f17703h.c();
        this.f17704i.c();
        this.f17705j.c();
        this.f17706k.c();
        q qVar = this.f17699d;
        if (qVar != null) {
            qVar.f17689f = false;
            qVar.f17690g = false;
            qVar.f17691h = false;
            qVar.f17692i = false;
            qVar.f17693j = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:163:0x033c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0345  */
    /* JADX WARN: Code duplicated, block: B:168:0x0350  */
    /* JADX WARN: Code duplicated, block: B:171:0x035b  */
    /* JADX WARN: Code duplicated, block: B:174:0x036a  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:200:0x0436  */
    /* JADX WARN: Code duplicated, block: B:216:0x0461  */
    /* JADX WARN: Code duplicated, block: B:221:0x046a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0471  */
    /* JADX WARN: Code duplicated, block: B:232:0x047a A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void d(com.bumptech.glide.util.a aVar) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        float f2;
        com.google.android.exoplayer2.util.c.j(this.f17698c);
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        while (aVar.a() > 0) {
            int i4 = aVar.b;
            int i5 = aVar.f15603c;
            byte[] bArr = aVar.f15602a;
            this.f17707l += (long) aVar.a();
            this.f17698c.c(aVar.a(), aVar);
            while (i4 < i5) {
                int iE = com.google.android.exoplayer2.util.b.e(bArr, i4, i5, this.f17701f);
                if (iE == i5) {
                    a(i4, bArr, i5);
                    return;
                }
                int i6 = iE + 3;
                int i7 = (bArr[i6] & 126) >> 1;
                int i8 = iE - i4;
                if (i8 > 0) {
                    a(i4, bArr, iE);
                }
                int i9 = i5 - iE;
                long j2 = this.f17707l - ((long) i9);
                int i10 = i8 < 0 ? -i8 : 0;
                long j3 = this.f17708m;
                com.google.android.exoplayer2.extractor.v[] vVarArr = (com.google.android.exoplayer2.extractor.v[]) this.f17697a.f57224c;
                q qVar = this.f17699d;
                boolean z4 = this.f17700e;
                if (qVar.f17693j && qVar.f17690g) {
                    qVar.f17696m = qVar.f17686c;
                    qVar.f17693j = false;
                } else if (qVar.f17691h || qVar.f17690g) {
                    if (z4 && qVar.f17692i) {
                        long j4 = qVar.b;
                        int i11 = i9 + ((int) (j2 - j4));
                        long j5 = qVar.f17695l;
                        if (j5 != -9223372036854775807L) {
                            qVar.f17685a.e(j5, qVar.f17696m ? 1 : 0, (int) (j4 - qVar.f17694k), i11, null);
                        }
                    }
                    qVar.f17694k = qVar.b;
                    qVar.f17695l = qVar.f17688e;
                    qVar.f17696m = qVar.f17686c;
                    qVar.f17692i = true;
                }
                boolean z5 = this.f17700e;
                u uVar = this.f17702g;
                u uVar2 = this.f17703h;
                u uVar3 = this.f17704i;
                if (z5) {
                    uVar = uVar;
                } else {
                    uVar.b(i10);
                    uVar2.b(i10);
                    uVar3.b(i10);
                    if (uVar.f17733c && uVar2.f17733c && uVar3.f17733c) {
                        com.google.android.exoplayer2.extractor.v vVar = this.f17698c;
                        String str = this.b;
                        int i12 = uVar.f17735e;
                        byte[] bArr2 = new byte[uVar2.f17735e + i12 + uVar3.f17735e];
                        System.arraycopy(uVar.f17734d, 0, bArr2, 0, i12);
                        System.arraycopy(uVar2.f17734d, 0, bArr2, uVar.f17735e, uVar2.f17735e);
                        System.arraycopy(uVar3.f17734d, 0, bArr2, uVar.f17735e + uVar2.f17735e, uVar3.f17735e);
                        com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x(uVar2.f17734d, 0, uVar2.f17735e);
                        xVar.r(44);
                        int i13 = xVar.i(3);
                        xVar.q();
                        int i14 = xVar.i(2);
                        boolean zH = xVar.h();
                        int i15 = xVar.i(5);
                        int i16 = 0;
                        for (int i17 = 0; i17 < 32; i17++) {
                            if (xVar.h()) {
                                i16 |= 1 << i17;
                            }
                        }
                        int[] iArr = new int[6];
                        for (int i18 = 0; i18 < 6; i18++) {
                            iArr[i18] = xVar.i(8);
                        }
                        int i19 = xVar.i(8);
                        int i20 = 0;
                        for (int i21 = 0; i21 < i13; i21++) {
                            if (xVar.h()) {
                                i20 += 89;
                            }
                            if (xVar.h()) {
                                i20 += 8;
                            }
                        }
                        xVar.r(i20);
                        if (i13 > 0) {
                            xVar.r((8 - i13) * 2);
                        }
                        xVar.l();
                        int iL = xVar.l();
                        if (iL == 3) {
                            xVar.q();
                        }
                        int iL2 = xVar.l();
                        int iL3 = xVar.l();
                        if (xVar.h()) {
                            int iL4 = xVar.l();
                            int iL5 = xVar.l();
                            int iL6 = xVar.l();
                            int iL7 = xVar.l();
                            iL2 -= (iL4 + iL5) * ((iL == 1 || iL == 2) ? 2 : 1);
                            iL3 -= (iL6 + iL7) * (iL == 1 ? 2 : 1);
                        }
                        xVar.l();
                        xVar.l();
                        int iL8 = xVar.l();
                        for (int i22 = xVar.h() ? 0 : i13; i22 <= i13; i22++) {
                            xVar.l();
                            xVar.l();
                            xVar.l();
                        }
                        xVar.l();
                        xVar.l();
                        xVar.l();
                        xVar.l();
                        xVar.l();
                        xVar.l();
                        int i23 = 4;
                        if (xVar.h() && xVar.h()) {
                            int i24 = 0;
                            while (i24 < i23) {
                                int i25 = iL8;
                                int i26 = i23;
                                for (int i27 = 0; i27 < 6; i27 += i24 == 3 ? 3 : 1) {
                                    if (xVar.h()) {
                                        int iMin = Math.min(64, 1 << ((i24 << 1) + 4));
                                        if (i24 > 1) {
                                            xVar.m();
                                        }
                                        for (int i28 = 0; i28 < iMin; i28++) {
                                            xVar.m();
                                        }
                                    } else {
                                        xVar.l();
                                    }
                                }
                                i24++;
                                iL8 = i25;
                                i23 = i26;
                            }
                        }
                        int i29 = iL8;
                        int i30 = i23;
                        xVar.r(2);
                        if (xVar.h()) {
                            xVar.r(8);
                            xVar.l();
                            xVar.l();
                            xVar.q();
                        }
                        int i31 = 0;
                        int i32 = 0;
                        boolean zH2 = false;
                        for (int iL9 = xVar.l(); i31 < iL9; iL9 = iL9) {
                            if (i31 != 0) {
                                zH2 = xVar.h();
                            }
                            if (zH2) {
                                xVar.q();
                                xVar.l();
                                for (int i33 = 0; i33 <= i32; i33++) {
                                    if (xVar.h()) {
                                        xVar.q();
                                    }
                                }
                            } else {
                                int iL10 = xVar.l();
                                int iL11 = xVar.l();
                                int i34 = iL10 + iL11;
                                for (int i35 = 0; i35 < iL10; i35++) {
                                    xVar.l();
                                    xVar.q();
                                }
                                for (int i36 = 0; i36 < iL11; i36++) {
                                    xVar.l();
                                    xVar.q();
                                }
                                i32 = i34;
                            }
                            i31++;
                        }
                        if (xVar.h()) {
                            for (int i37 = 0; i37 < xVar.l(); i37++) {
                                xVar.r(i29 + 5);
                            }
                        }
                        xVar.r(2);
                        if (xVar.h()) {
                            if (xVar.h()) {
                                int i38 = xVar.i(8);
                                if (i38 == 255) {
                                    int i39 = xVar.i(16);
                                    int i40 = xVar.i(16);
                                    f2 = (i39 == 0 || i40 == 0) ? 1.0f : i39 / i40;
                                } else {
                                    float[] fArr = com.google.android.exoplayer2.util.b.b;
                                    if (i38 < 17) {
                                        f2 = fArr[i38];
                                    } else {
                                        a1.s(46, i38, "Unexpected aspect_ratio_idc value: ", "H265Reader");
                                    }
                                }
                                uVar = uVar;
                                if (xVar.h()) {
                                    xVar.q();
                                }
                                if (xVar.h()) {
                                    xVar.r(i30);
                                    if (xVar.h()) {
                                        xVar.r(24);
                                    }
                                }
                                if (xVar.h()) {
                                    xVar.l();
                                    xVar.l();
                                }
                                xVar.q();
                                if (xVar.h()) {
                                    iL3 *= 2;
                                }
                                i2 = iL3;
                            }
                            f2 = 1.0f;
                            if (xVar.h()) {
                                xVar.q();
                            }
                            if (xVar.h()) {
                                xVar.r(i30);
                                if (xVar.h()) {
                                    xVar.r(24);
                                }
                            }
                            if (xVar.h()) {
                                xVar.l();
                                xVar.l();
                            }
                            xVar.q();
                            if (xVar.h()) {
                                iL3 *= 2;
                            }
                            i2 = iL3;
                        } else {
                            uVar = uVar;
                            i2 = iL3;
                            f2 = 1.0f;
                        }
                        String strD = com.google.android.exoplayer2.util.c.d(i14, zH, i15, i16, iArr, i19);
                        n0 n0Var = new n0();
                        n0Var.f18058a = str;
                        n0Var.f18067k = "video/hevc";
                        n0Var.f18064h = strD;
                        n0Var.p = iL2;
                        n0Var.q = i2;
                        n0Var.t = f2;
                        n0Var.f18069m = Collections.singletonList(bArr2);
                        vVar.b(new o0(n0Var));
                        this.f17700e = true;
                    } else {
                        uVar = uVar;
                    }
                }
                u uVar4 = this.f17705j;
                boolean zB = uVar4.b(i10);
                com.bumptech.glide.util.a aVar2 = this.n;
                if (zB) {
                    aVar2.y(com.google.android.exoplayer2.util.b.q(uVar4.f17735e, uVar4.f17734d), uVar4.f17734d);
                    aVar2.B(5);
                    in.swiggy.android.foodcartcommons.services.c.k(j3, aVar2, vVarArr);
                }
                u uVar5 = this.f17706k;
                if (uVar5.b(i10)) {
                    aVar2.y(com.google.android.exoplayer2.util.b.q(uVar5.f17735e, uVar5.f17734d), uVar5.f17734d);
                    aVar2.B(5);
                    in.swiggy.android.foodcartcommons.services.c.k(j3, aVar2, vVarArr);
                }
                long j6 = this.f17708m;
                q qVar2 = this.f17699d;
                boolean z6 = this.f17700e;
                qVar2.f17690g = false;
                qVar2.f17691h = false;
                qVar2.f17688e = j6;
                qVar2.f17687d = 0;
                qVar2.b = j2;
                if (i7 < 32 || i7 == 40) {
                    uVar = uVar;
                    z = false;
                } else {
                    if (!qVar2.f17692i || qVar2.f17693j) {
                        uVar = uVar;
                        z = false;
                    } else {
                        if (z6) {
                            long j7 = qVar2.f17695l;
                            if (j7 != -9223372036854775807L) {
                                qVar2.f17685a.e(j7, qVar2.f17696m ? 1 : 0, (int) (j2 - qVar2.f17694k), i9, null);
                            }
                        }
                        z = false;
                        qVar2.f17692i = false;
                    }
                    if ((32 <= i7 && i7 <= 35) || i7 == 39) {
                        z2 = true;
                        qVar2.f17691h = !qVar2.f17693j;
                        qVar2.f17693j = true;
                    }
                    if (i7 >= 16 || i7 > 21) {
                        z3 = z;
                    } else {
                        z3 = z2;
                    }
                    qVar2.f17686c = z3;
                    if (z3 || i7 <= 9) {
                        z = z2;
                    }
                    qVar2.f17689f = z;
                    if (!this.f17700e) {
                        uVar.d(i7);
                        uVar2.d(i7);
                        uVar3.d(i7);
                    }
                    uVar4.d(i7);
                    uVar5.d(i7);
                    i5 = i5;
                    bArr = bArr;
                    i4 = i6;
                }
                z2 = true;
                if (i7 >= 16) {
                    z3 = z;
                } else {
                    z3 = z;
                }
                qVar2.f17686c = z3;
                if (z3) {
                    z = z2;
                } else {
                    z = z2;
                }
                qVar2.f17689f = z;
                if (!this.f17700e) {
                    uVar.d(i7);
                    uVar2.d(i7);
                    uVar3.d(i7);
                }
                uVar4.d(i7);
                uVar5.d(i7);
                i5 = i5;
                bArr = bArr;
                i4 = i6;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.b = (String) d0Var.f17581e;
        d0Var.b();
        com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 2);
        this.f17698c = vVarY;
        this.f17699d = new q(vVarY);
        this.f17697a.f(lVar, d0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.f17708m = j2;
        }
    }
}

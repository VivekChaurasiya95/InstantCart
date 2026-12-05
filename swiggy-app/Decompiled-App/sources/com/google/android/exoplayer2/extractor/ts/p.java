package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.n f17673a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17674c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17678g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.v f17681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o f17682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17683l;
    public boolean n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f17679h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f17675d = new u(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f17676e = new u(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f17677f = new u(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17684m = -9223372036854775807L;
    public final com.bumptech.glide.util.a o = new com.bumptech.glide.util.a();

    public p(in.swiggy.android.mndutils.n nVar, boolean z, boolean z2) {
        this.f17673a = nVar;
        this.b = z;
        this.f17674c = z2;
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    public final void a(int i2, byte[] bArr, int i3) {
        boolean zH;
        boolean zH2;
        boolean z;
        boolean z2;
        int iL;
        int i4;
        int i5;
        int i6;
        int iM;
        int iM2;
        if (!this.f17683l || this.f17682k.f17662c) {
            this.f17675d.a(i2, bArr, i3);
            this.f17676e.a(i2, bArr, i3);
        }
        this.f17677f.a(i2, bArr, i3);
        o oVar = this.f17682k;
        SparseArray sparseArray = oVar.f17664e;
        com.google.android.exoplayer2.extractor.x xVar = oVar.f17665f;
        if (oVar.f17670k) {
            int i7 = i3 - i2;
            byte[] bArr2 = oVar.f17666g;
            int length = bArr2.length;
            int i8 = oVar.f17667h + i7;
            if (length < i8) {
                oVar.f17666g = Arrays.copyOf(bArr2, i8 * 2);
            }
            System.arraycopy(bArr, i2, oVar.f17666g, oVar.f17667h, i7);
            int i9 = oVar.f17667h + i7;
            oVar.f17667h = i9;
            xVar.f17811d = oVar.f17666g;
            xVar.f17810c = 0;
            xVar.b = i9;
            xVar.f17812e = 0;
            xVar.a();
            if (xVar.d(8)) {
                xVar.q();
                int i10 = xVar.i(2);
                xVar.r(5);
                if (xVar.e()) {
                    xVar.l();
                    if (xVar.e()) {
                        int iL2 = xVar.l();
                        if (!oVar.f17662c) {
                            oVar.f17670k = false;
                            n nVar = oVar.n;
                            nVar.f17652e = iL2;
                            nVar.b = true;
                            return;
                        }
                        if (xVar.e()) {
                            int iL3 = xVar.l();
                            if (sparseArray.indexOfKey(iL3) < 0) {
                                oVar.f17670k = false;
                                return;
                            }
                            com.google.android.exoplayer2.util.o oVar2 = (com.google.android.exoplayer2.util.o) sparseArray.get(iL3);
                            SparseArray sparseArray2 = oVar.f17663d;
                            int i11 = oVar2.f19729a;
                            boolean z3 = oVar2.b;
                            com.google.android.exoplayer2.util.p pVar = (com.google.android.exoplayer2.util.p) sparseArray2.get(i11);
                            boolean z4 = pVar.f19736h;
                            int i12 = pVar.f19740l;
                            int i13 = pVar.f19738j;
                            if (z4) {
                                if (!xVar.d(2)) {
                                    return;
                                } else {
                                    xVar.r(2);
                                }
                            }
                            if (xVar.d(i13)) {
                                int i14 = xVar.i(i13);
                                if (!pVar.f19737i) {
                                    if (xVar.d(1)) {
                                        zH = xVar.h();
                                        if (!zH) {
                                            zH2 = false;
                                        } else {
                                            if (!xVar.d(1)) {
                                                return;
                                            }
                                            zH2 = xVar.h();
                                            z = true;
                                        }
                                        if (oVar.f17668i == 5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            iL = 0;
                                        } else if (!xVar.e()) {
                                            return;
                                        } else {
                                            iL = xVar.l();
                                        }
                                        i4 = pVar.f19739k;
                                        if (i4 != 0) {
                                            if (xVar.d(i12)) {
                                                i5 = xVar.i(i12);
                                                if (!z3 && !zH) {
                                                    if (!xVar.e()) {
                                                        return;
                                                    }
                                                    iM2 = xVar.m();
                                                    i6 = 0;
                                                }
                                                iM = 0;
                                                n nVar2 = oVar.n;
                                                nVar2.f17650c = pVar;
                                                nVar2.f17651d = i10;
                                                nVar2.f17652e = iL2;
                                                nVar2.f17653f = i14;
                                                nVar2.f17654g = iL3;
                                                nVar2.f17655h = zH;
                                                nVar2.f17656i = z;
                                                nVar2.f17657j = zH2;
                                                nVar2.f17658k = z2;
                                                nVar2.f17659l = iL;
                                                nVar2.f17660m = i5;
                                                nVar2.n = iM2;
                                                nVar2.o = i6;
                                                nVar2.p = iM;
                                                nVar2.f17649a = true;
                                                nVar2.b = true;
                                                oVar.f17670k = false;
                                            }
                                            return;
                                        }
                                        if (i4 == 1 || pVar.f19741m) {
                                            i5 = 0;
                                        } else {
                                            if (!xVar.e()) {
                                                return;
                                            }
                                            int iM3 = xVar.m();
                                            if (!z3 || zH) {
                                                i6 = iM3;
                                                i5 = 0;
                                                iM2 = 0;
                                                iM = 0;
                                            } else {
                                                if (!xVar.e()) {
                                                    return;
                                                }
                                                iM = xVar.m();
                                                iM2 = 0;
                                                i6 = iM3;
                                                i5 = 0;
                                            }
                                        }
                                        n nVar3 = oVar.n;
                                        nVar3.f17650c = pVar;
                                        nVar3.f17651d = i10;
                                        nVar3.f17652e = iL2;
                                        nVar3.f17653f = i14;
                                        nVar3.f17654g = iL3;
                                        nVar3.f17655h = zH;
                                        nVar3.f17656i = z;
                                        nVar3.f17657j = zH2;
                                        nVar3.f17658k = z2;
                                        nVar3.f17659l = iL;
                                        nVar3.f17660m = i5;
                                        nVar3.n = iM2;
                                        nVar3.o = i6;
                                        nVar3.p = iM;
                                        nVar3.f17649a = true;
                                        nVar3.b = true;
                                        oVar.f17670k = false;
                                        i6 = 0;
                                        iM2 = 0;
                                        iM = 0;
                                        n nVar4 = oVar.n;
                                        nVar4.f17650c = pVar;
                                        nVar4.f17651d = i10;
                                        nVar4.f17652e = iL2;
                                        nVar4.f17653f = i14;
                                        nVar4.f17654g = iL3;
                                        nVar4.f17655h = zH;
                                        nVar4.f17656i = z;
                                        nVar4.f17657j = zH2;
                                        nVar4.f17658k = z2;
                                        nVar4.f17659l = iL;
                                        nVar4.f17660m = i5;
                                        nVar4.n = iM2;
                                        nVar4.o = i6;
                                        nVar4.p = iM;
                                        nVar4.f17649a = true;
                                        nVar4.b = true;
                                        oVar.f17670k = false;
                                    }
                                    return;
                                }
                                zH = false;
                                zH2 = false;
                                z = zH2;
                                if (oVar.f17668i == 5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    iL = 0;
                                } else if (!xVar.e()) {
                                    return;
                                } else {
                                    iL = xVar.l();
                                }
                                i4 = pVar.f19739k;
                                if (i4 != 0) {
                                    if (i4 == 1) {
                                    }
                                    i5 = 0;
                                } else {
                                    if (xVar.d(i12)) {
                                        return;
                                    }
                                    i5 = xVar.i(i12);
                                    if (!z3) {
                                    }
                                }
                                i6 = 0;
                                iM2 = 0;
                                iM = 0;
                                n nVar5 = oVar.n;
                                nVar5.f17650c = pVar;
                                nVar5.f17651d = i10;
                                nVar5.f17652e = iL2;
                                nVar5.f17653f = i14;
                                nVar5.f17654g = iL3;
                                nVar5.f17655h = zH;
                                nVar5.f17656i = z;
                                nVar5.f17657j = zH2;
                                nVar5.f17658k = z2;
                                nVar5.f17659l = iL;
                                nVar5.f17660m = i5;
                                nVar5.n = iM2;
                                nVar5.o = i6;
                                nVar5.p = iM;
                                nVar5.f17649a = true;
                                nVar5.b = true;
                                oVar.f17670k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void b() {
        this.f17678g = 0L;
        this.n = false;
        this.f17684m = -9223372036854775807L;
        com.google.android.exoplayer2.util.b.c(this.f17679h);
        this.f17675d.c();
        this.f17676e.c();
        this.f17677f.c();
        o oVar = this.f17682k;
        if (oVar != null) {
            oVar.f17670k = false;
            oVar.o = false;
            n nVar = oVar.n;
            nVar.b = false;
            nVar.f17649a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:80:0x0206  */
    /* JADX WARN: Code duplicated, block: B:81:0x0208  */
    /* JADX WARN: Code duplicated, block: B:86:0x021f  */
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
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        long j2;
        long j3;
        int i5;
        long j4;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        com.google.android.exoplayer2.util.c.j(this.f17681j);
        int i10 = com.google.android.exoplayer2.util.x.f19759a;
        int i11 = aVar.b;
        int i12 = aVar.f15603c;
        byte[] bArr2 = aVar.f15602a;
        this.f17678g += (long) aVar.a();
        this.f17681j.c(aVar.a(), aVar);
        while (true) {
            int iE = com.google.android.exoplayer2.util.b.e(bArr2, i11, i12, this.f17679h);
            if (iE == i12) {
                a(i11, bArr2, i12);
                return;
            }
            int i13 = iE + 3;
            int i14 = bArr2[i13] & 31;
            int i15 = iE - i11;
            if (i15 > 0) {
                a(i11, bArr2, iE);
            }
            int i16 = i12 - iE;
            long j5 = this.f17678g - ((long) i16);
            int i17 = i15 < 0 ? -i15 : 0;
            long j6 = this.f17684m;
            boolean z2 = this.f17683l;
            u uVar = this.f17676e;
            u uVar2 = this.f17675d;
            if (!z2 || this.f17682k.f17662c) {
                uVar2.b(i17);
                uVar.b(i17);
                boolean z3 = this.f17683l;
                boolean z4 = uVar2.f17733c;
                if (z3) {
                    i2 = i16;
                    i3 = i12;
                    bArr = bArr2;
                    i4 = i13;
                    j2 = j5;
                    if (z4) {
                        com.google.android.exoplayer2.util.p pVarK = com.google.android.exoplayer2.util.b.k(3, uVar2.f17734d, uVar2.f17735e);
                        this.f17682k.f17663d.append(pVarK.f19732d, pVarK);
                        uVar2.c();
                    } else if (uVar.f17733c) {
                        com.google.android.exoplayer2.extractor.x xVar = new com.google.android.exoplayer2.extractor.x(uVar.f17734d, 4, uVar.f17735e);
                        int iL = xVar.l();
                        int iL2 = xVar.l();
                        xVar.q();
                        this.f17682k.f17664e.append(iL, new com.google.android.exoplayer2.util.o(iL, iL2, xVar.h()));
                        uVar.c();
                    }
                } else if (z4 && uVar.f17733c) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(uVar2.f17734d, uVar2.f17735e));
                    arrayList.add(Arrays.copyOf(uVar.f17734d, uVar.f17735e));
                    i2 = i16;
                    com.google.android.exoplayer2.util.p pVarK2 = com.google.android.exoplayer2.util.b.k(3, uVar2.f17734d, uVar2.f17735e);
                    i3 = i12;
                    bArr = bArr2;
                    com.google.android.exoplayer2.extractor.x xVar2 = new com.google.android.exoplayer2.extractor.x(uVar.f17734d, 4, uVar.f17735e);
                    int iL3 = xVar2.l();
                    int iL4 = xVar2.l();
                    xVar2.q();
                    com.google.android.exoplayer2.util.o oVar = new com.google.android.exoplayer2.util.o(iL3, iL4, xVar2.h());
                    i4 = i13;
                    String strC = com.google.android.exoplayer2.util.c.c(pVarK2.f19730a, pVarK2.b, pVarK2.f19731c);
                    com.google.android.exoplayer2.extractor.v vVar = this.f17681j;
                    n0 n0Var = new n0();
                    j2 = j5;
                    n0Var.f18058a = this.f17680i;
                    n0Var.f18067k = "video/avc";
                    n0Var.f18064h = strC;
                    n0Var.p = pVarK2.f19733e;
                    n0Var.q = pVarK2.f19734f;
                    n0Var.t = pVarK2.f19735g;
                    n0Var.f18069m = arrayList;
                    vVar.b(new o0(n0Var));
                    this.f17683l = true;
                    this.f17682k.f17663d.append(pVarK2.f19732d, pVarK2);
                    this.f17682k.f17664e.append(iL3, oVar);
                    uVar2.c();
                    uVar.c();
                } else {
                    i2 = i16;
                    i3 = i12;
                    bArr = bArr2;
                    i4 = i13;
                    j2 = j5;
                }
            } else {
                i2 = i16;
                i3 = i12;
                bArr = bArr2;
                i4 = i13;
                j2 = j5;
            }
            u uVar3 = this.f17677f;
            if (uVar3.b(i17)) {
                int iQ = com.google.android.exoplayer2.util.b.q(uVar3.f17735e, uVar3.f17734d);
                byte[] bArr3 = uVar3.f17734d;
                com.bumptech.glide.util.a aVar2 = this.o;
                aVar2.y(iQ, bArr3);
                aVar2.A(4);
                in.swiggy.android.foodcartcommons.services.c.k(j6, aVar2, (com.google.android.exoplayer2.extractor.v[]) this.f17673a.f57224c);
            }
            o oVar2 = this.f17682k;
            boolean z5 = this.f17683l;
            boolean z6 = this.n;
            if (oVar2.f17668i == 9) {
                if (z5 && oVar2.o) {
                    j3 = oVar2.f17669j;
                    i5 = i2 + ((int) (j2 - j3));
                    j4 = oVar2.q;
                    if (j4 != -9223372036854775807L) {
                        oVar2.f17661a.e(j4, oVar2.r ? 1 : 0, (int) (j3 - oVar2.p), i5, null);
                    }
                }
                oVar2.p = oVar2.f17669j;
                oVar2.q = oVar2.f17671l;
                oVar2.r = false;
                oVar2.o = true;
            } else if (oVar2.f17662c) {
                n nVar = oVar2.n;
                n nVar2 = oVar2.f17672m;
                if (nVar.f17649a) {
                    if (nVar2.f17649a) {
                        com.google.android.exoplayer2.util.p pVar = nVar.f17650c;
                        com.google.android.exoplayer2.util.c.j(pVar);
                        com.google.android.exoplayer2.util.p pVar2 = nVar2.f17650c;
                        com.google.android.exoplayer2.util.c.j(pVar2);
                        int i18 = pVar2.f19739k;
                        if (nVar.f17653f != nVar2.f17653f || nVar.f17654g != nVar2.f17654g || nVar.f17655h != nVar2.f17655h || ((nVar.f17656i && nVar2.f17656i && nVar.f17657j != nVar2.f17657j) || (((i7 = nVar.f17651d) != (i8 = nVar2.f17651d) && (i7 == 0 || i8 == 0)) || (((i9 = pVar.f19739k) == 0 && i18 == 0 && (nVar.f17660m != nVar2.f17660m || nVar.n != nVar2.n)) || ((i9 == 1 && i18 == 1 && (nVar.o != nVar2.o || nVar.p != nVar2.p)) || (z = nVar.f17658k) != nVar2.f17658k || (z && nVar.f17659l != nVar2.f17659l)))))) {
                            if (z5) {
                                j3 = oVar2.f17669j;
                                i5 = i2 + ((int) (j2 - j3));
                                j4 = oVar2.q;
                                if (j4 != -9223372036854775807L) {
                                    oVar2.f17661a.e(j4, oVar2.r ? 1 : 0, (int) (j3 - oVar2.p), i5, null);
                                }
                            }
                            oVar2.p = oVar2.f17669j;
                            oVar2.q = oVar2.f17671l;
                            oVar2.r = false;
                            oVar2.o = true;
                        }
                    } else {
                        if (z5) {
                            j3 = oVar2.f17669j;
                            i5 = i2 + ((int) (j2 - j3));
                            j4 = oVar2.q;
                            if (j4 != -9223372036854775807L) {
                                oVar2.f17661a.e(j4, oVar2.r ? 1 : 0, (int) (j3 - oVar2.p), i5, null);
                            }
                        }
                        oVar2.p = oVar2.f17669j;
                        oVar2.q = oVar2.f17671l;
                        oVar2.r = false;
                        oVar2.o = true;
                    }
                }
            }
            if (oVar2.b) {
                n nVar3 = oVar2.n;
                z6 = nVar3.b && ((i6 = nVar3.f17652e) == 7 || i6 == 2);
            }
            boolean z7 = oVar2.r;
            int i19 = oVar2.f17668i;
            boolean z8 = z7 | (i19 == 5 || (z6 && i19 == 1));
            oVar2.r = z8;
            if (z8) {
                this.n = false;
            }
            long j7 = this.f17684m;
            if (!this.f17683l || this.f17682k.f17662c) {
                uVar2.d(i14);
                uVar.d(i14);
            }
            uVar3.d(i14);
            o oVar3 = this.f17682k;
            oVar3.f17668i = i14;
            oVar3.f17671l = j7;
            oVar3.f17669j = j2;
            if ((oVar3.b && i14 == 1) || (oVar3.f17662c && (i14 == 5 || i14 == 1 || i14 == 2))) {
                n nVar4 = oVar3.f17672m;
                oVar3.f17672m = oVar3.n;
                oVar3.n = nVar4;
                nVar4.b = false;
                nVar4.f17649a = false;
                oVar3.f17667h = 0;
                oVar3.f17670k = true;
            }
            i12 = i3;
            bArr2 = bArr;
            i11 = i4;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void e(com.google.android.exoplayer2.extractor.l lVar, d0 d0Var) {
        d0Var.a();
        d0Var.b();
        this.f17680i = (String) d0Var.f17581e;
        d0Var.b();
        com.google.android.exoplayer2.extractor.v vVarY = lVar.y(d0Var.f17579c, 2);
        this.f17681j = vVarY;
        this.f17682k = new o(vVarY, this.b, this.f17674c);
        this.f17673a.f(lVar, d0Var);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void f() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.h
    public final void g(int i2, long j2) {
        if (j2 != -9223372036854775807L) {
            this.f17684m = j2;
        }
        this.n = ((i2 & 2) != 0) | this.n;
    }
}

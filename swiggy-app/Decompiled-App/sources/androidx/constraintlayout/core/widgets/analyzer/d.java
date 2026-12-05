package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f9109k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9110l;

    public d(androidx.constraintlayout.core.widgets.e eVar, int i2) {
        androidx.constraintlayout.core.widgets.e eVar2;
        super(eVar);
        ArrayList<s> arrayList = new ArrayList();
        this.f9109k = arrayList;
        this.f9147f = i2;
        androidx.constraintlayout.core.widgets.e eVar3 = this.b;
        androidx.constraintlayout.core.widgets.e eVarO = eVar3.o(i2);
        while (true) {
            eVar2 = eVar3;
            eVar3 = eVarO;
            if (eVar3 == null) {
                break;
            } else {
                eVarO = eVar3.o(this.f9147f);
            }
        }
        this.b = eVar2;
        int i3 = this.f9147f;
        arrayList.add(i3 == 0 ? eVar2.f9175d : i3 == 1 ? eVar2.f9176e : null);
        androidx.constraintlayout.core.widgets.e eVarN = eVar2.n(this.f9147f);
        while (eVarN != null) {
            int i4 = this.f9147f;
            arrayList.add(i4 == 0 ? eVarN.f9175d : i4 == 1 ? eVarN.f9176e : null);
            eVarN = eVarN.n(this.f9147f);
        }
        for (s sVar : arrayList) {
            int i5 = this.f9147f;
            if (i5 == 0) {
                sVar.b.b = this;
            } else if (i5 == 1) {
                sVar.b.f9174c = this;
            }
        }
        if (this.f9147f == 0 && ((androidx.constraintlayout.core.widgets.f) this.b.V).z0 && arrayList.size() > 1) {
            this.b = ((s) androidx.camera.camera2.internal.l.g(1, arrayList)).b;
        }
        int i6 = this.f9147f;
        androidx.constraintlayout.core.widgets.e eVar4 = this.b;
        this.f9110l = i6 == 0 ? eVar4.l0 : eVar4.m0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    @Override // androidx.constraintlayout.core.widgets.analyzer.e
    public final void a(e eVar) {
        int i2;
        int i3;
        boolean z;
        float f2;
        float f3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f5;
        g gVar = this.f9149h;
        if (gVar.f9126j) {
            g gVar2 = this.f9150i;
            if (gVar2.f9126j) {
                androidx.constraintlayout.core.widgets.e eVar2 = this.b.V;
                boolean z2 = eVar2 instanceof androidx.constraintlayout.core.widgets.f ? ((androidx.constraintlayout.core.widgets.f) eVar2).z0 : false;
                int i13 = gVar2.f9123g - gVar.f9123g;
                ArrayList arrayList = this.f9109k;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i2 = -1;
                    i3 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((s) arrayList.get(i14)).b.i0 != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((s) arrayList.get(i16)).b.i0 != 8) {
                        i2 = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    if (i17 >= 2) {
                        z = z2;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f3 = 0.0f;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        break;
                    }
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i5 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    while (i18 < size) {
                        s sVar = (s) arrayList.get(i18);
                        androidx.constraintlayout.core.widgets.e eVar3 = sVar.b;
                        boolean z3 = z2;
                        if (eVar3.i0 != i3) {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += sVar.f9149h.f9122f;
                            }
                            h hVar = sVar.f9146e;
                            int i21 = hVar.f9123g;
                            int i22 = i5;
                            boolean z4 = sVar.f9145d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z4) {
                                int i23 = this.f9147f;
                                if (i23 == 0 && !eVar3.f9175d.f9146e.f9126j) {
                                    return;
                                }
                                if (i23 == 1 && !eVar3.f9176e.f9146e.f9126j) {
                                    return;
                                }
                            } else {
                                if (sVar.f9143a == 1 && i17 == 0) {
                                    i12 = hVar.f9129m;
                                    i19++;
                                } else {
                                    if (hVar.f9126j) {
                                        i12 = i21;
                                    }
                                    if (z4) {
                                        i5 = i22 + i12;
                                    } else {
                                        i19++;
                                        f5 = eVar3.n0[this.f9147f];
                                        if (f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                            f3 += f5;
                                        }
                                        i5 = i22;
                                    }
                                    if (i18 >= i15 && i18 < i2) {
                                        i5 += -sVar.f9150i.f9122f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f5 = eVar3.n0[this.f9147f];
                                    if (f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                        f3 += f5;
                                    }
                                    i5 = i22;
                                } else {
                                    i5 = i22 + i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i21;
                            if (z4) {
                                i19++;
                                f5 = eVar3.n0[this.f9147f];
                                if (f5 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f3 += f5;
                                }
                                i5 = i22;
                            } else {
                                i5 = i22 + i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i3 = 8;
                    }
                    z = z2;
                    if (i5 < i13 || i19 == 0) {
                        i4 = i19;
                        i6 = i20;
                        break;
                    } else {
                        i17++;
                        z2 = z;
                        i3 = 8;
                    }
                }
                int i24 = gVar.f9123g;
                if (z) {
                    i24 = gVar2.f9123g;
                }
                float f6 = 0.5f;
                if (i5 > i13) {
                    i24 = z ? i24 + ((int) (((i5 - i13) / 2.0f) + 0.5f)) : i24 - ((int) (((i5 - i13) / 2.0f) + 0.5f));
                }
                if (i4 > 0) {
                    float f7 = i13 - i5;
                    int i25 = (int) ((f7 / i4) + 0.5f);
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < size) {
                        float f8 = f6;
                        s sVar2 = (s) arrayList.get(i26);
                        int i28 = i24;
                        androidx.constraintlayout.core.widgets.e eVar4 = sVar2.b;
                        int i29 = i4;
                        h hVar2 = sVar2.f9146e;
                        int i30 = i5;
                        float f9 = f7;
                        if (eVar4.i0 != 8 && sVar2.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && !hVar2.f9126j) {
                            int i31 = f3 > f2 ? (int) (((eVar4.n0[this.f9147f] * f9) / f3) + f8) : i25;
                            if (this.f9147f == 0) {
                                i10 = eVar4.w;
                                i11 = eVar4.v;
                            } else {
                                i10 = eVar4.z;
                                i11 = eVar4.y;
                            }
                            int iMax = Math.max(i11, sVar2.f9143a == 1 ? Math.min(i31, hVar2.f9129m) : i31);
                            if (i10 > 0) {
                                iMax = Math.min(i10, iMax);
                            }
                            if (iMax != i31) {
                                i27++;
                                i31 = iMax;
                            }
                            hVar2.d(i31);
                        }
                        i26++;
                        i24 = i28;
                        f6 = f8;
                        i4 = i29;
                        i5 = i30;
                        f7 = f9;
                        i25 = i25;
                    }
                    i7 = i24;
                    f4 = f6;
                    int i32 = i4;
                    int i33 = i5;
                    if (i27 > 0) {
                        i4 = i32 - i27;
                        i5 = 0;
                        for (int i34 = 0; i34 < size; i34++) {
                            s sVar3 = (s) arrayList.get(i34);
                            if (sVar3.b.i0 != 8) {
                                if (i34 > 0 && i34 >= i14) {
                                    i5 += sVar3.f9149h.f9122f;
                                }
                                i5 += sVar3.f9146e.f9123g;
                                if (i34 < i15 && i34 < i2) {
                                    i5 += -sVar3.f9150i.f9122f;
                                }
                            }
                        }
                    } else {
                        i4 = i32;
                        i5 = i33;
                    }
                    i9 = 2;
                    if (this.f9110l == 2 && i27 == 0) {
                        i8 = 0;
                        this.f9110l = 0;
                    } else {
                        i8 = 0;
                    }
                } else {
                    i7 = i24;
                    f4 = 0.5f;
                    i8 = 0;
                    i9 = 2;
                }
                if (i5 > i13) {
                    this.f9110l = i9;
                }
                if (i6 > 0 && i4 == 0 && i14 == i2) {
                    this.f9110l = i9;
                }
                int i35 = this.f9110l;
                if (i35 == 1) {
                    int i36 = i6 > 1 ? (i13 - i5) / (i6 - 1) : i6 == 1 ? (i13 - i5) / 2 : i8;
                    if (i4 > 0) {
                        i36 = i8;
                    }
                    int i37 = i7;
                    for (int i38 = i8; i38 < size; i38++) {
                        s sVar4 = (s) arrayList.get(z ? size - (i38 + 1) : i38);
                        androidx.constraintlayout.core.widgets.e eVar5 = sVar4.b;
                        g gVar3 = sVar4.f9150i;
                        g gVar4 = sVar4.f9149h;
                        if (eVar5.i0 == 8) {
                            gVar4.d(i37);
                            gVar3.d(i37);
                        } else {
                            if (i38 > 0) {
                                i37 = z ? i37 - i36 : i37 + i36;
                            }
                            if (i38 > 0 && i38 >= i14) {
                                i37 = z ? i37 - gVar4.f9122f : i37 + gVar4.f9122f;
                            }
                            if (z) {
                                gVar3.d(i37);
                            } else {
                                gVar4.d(i37);
                            }
                            h hVar3 = sVar4.f9146e;
                            int i39 = hVar3.f9123g;
                            if (sVar4.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && sVar4.f9143a == 1) {
                                i39 = hVar3.f9129m;
                            }
                            i37 = z ? i37 - i39 : i37 + i39;
                            if (z) {
                                gVar4.d(i37);
                            } else {
                                gVar3.d(i37);
                            }
                            sVar4.f9148g = true;
                            if (i38 < i15 && i38 < i2) {
                                i37 = z ? i37 - (-gVar3.f9122f) : i37 + (-gVar3.f9122f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 0) {
                    int i40 = (i13 - i5) / (i6 + 1);
                    if (i4 > 0) {
                        i40 = i8;
                    }
                    int i41 = i7;
                    for (int i42 = i8; i42 < size; i42++) {
                        s sVar5 = (s) arrayList.get(z ? size - (i42 + 1) : i42);
                        androidx.constraintlayout.core.widgets.e eVar6 = sVar5.b;
                        g gVar5 = sVar5.f9150i;
                        g gVar6 = sVar5.f9149h;
                        if (eVar6.i0 == 8) {
                            gVar6.d(i41);
                            gVar5.d(i41);
                        } else {
                            int i43 = z ? i41 - i40 : i41 + i40;
                            if (i42 > 0 && i42 >= i14) {
                                i43 = z ? i43 - gVar6.f9122f : i43 + gVar6.f9122f;
                            }
                            if (z) {
                                gVar5.d(i43);
                            } else {
                                gVar6.d(i43);
                            }
                            h hVar4 = sVar5.f9146e;
                            int iMin = hVar4.f9123g;
                            if (sVar5.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && sVar5.f9143a == 1) {
                                iMin = Math.min(iMin, hVar4.f9129m);
                            }
                            i41 = z ? i43 - iMin : i43 + iMin;
                            if (z) {
                                gVar6.d(i41);
                            } else {
                                gVar5.d(i41);
                            }
                            if (i42 < i15 && i42 < i2) {
                                i41 = z ? i41 - (-gVar5.f9122f) : i41 + (-gVar5.f9122f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 2) {
                    int i44 = this.f9147f;
                    androidx.constraintlayout.core.widgets.e eVar7 = this.b;
                    float f10 = i44 == 0 ? eVar7.f0 : eVar7.g0;
                    if (z) {
                        f10 = 1.0f - f10;
                    }
                    int i45 = (int) (((i13 - i5) * f10) + f4);
                    if (i45 < 0 || i4 > 0) {
                        i45 = i8;
                    }
                    int i46 = z ? i7 - i45 : i7 + i45;
                    for (int i47 = i8; i47 < size; i47++) {
                        s sVar6 = (s) arrayList.get(z ? size - (i47 + 1) : i47);
                        androidx.constraintlayout.core.widgets.e eVar8 = sVar6.b;
                        g gVar7 = sVar6.f9150i;
                        g gVar8 = sVar6.f9149h;
                        if (eVar8.i0 == 8) {
                            gVar8.d(i46);
                            gVar7.d(i46);
                        } else {
                            if (i47 > 0 && i47 >= i14) {
                                i46 = z ? i46 - gVar8.f9122f : i46 + gVar8.f9122f;
                            }
                            if (z) {
                                gVar7.d(i46);
                            } else {
                                gVar8.d(i46);
                            }
                            h hVar5 = sVar6.f9146e;
                            int i48 = hVar5.f9123g;
                            if (sVar6.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && sVar6.f9143a == 1) {
                                i48 = hVar5.f9129m;
                            }
                            i46 = z ? i46 - i48 : i46 + i48;
                            if (z) {
                                gVar8.d(i46);
                            } else {
                                gVar7.d(i46);
                            }
                            if (i47 < i15 && i47 < i2) {
                                i46 = z ? i46 - (-gVar7.f9122f) : i46 + (-gVar7.f9122f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void d() {
        ArrayList arrayList = this.f9109k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((s) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        androidx.constraintlayout.core.widgets.e eVar = ((s) arrayList.get(0)).b;
        androidx.constraintlayout.core.widgets.e eVar2 = ((s) arrayList.get(size - 1)).b;
        int i2 = this.f9147f;
        g gVar = this.f9150i;
        g gVar2 = this.f9149h;
        if (i2 == 0) {
            androidx.constraintlayout.core.widgets.c cVar = eVar.J;
            androidx.constraintlayout.core.widgets.c cVar2 = eVar2.L;
            g gVarI = s.i(cVar, 0);
            int iE = cVar.e();
            androidx.constraintlayout.core.widgets.e eVarM = m();
            if (eVarM != null) {
                iE = eVarM.J.e();
            }
            if (gVarI != null) {
                s.b(gVar2, gVarI, iE);
            }
            g gVarI2 = s.i(cVar2, 0);
            int iE2 = cVar2.e();
            androidx.constraintlayout.core.widgets.e eVarN = n();
            if (eVarN != null) {
                iE2 = eVarN.L.e();
            }
            if (gVarI2 != null) {
                s.b(gVar, gVarI2, -iE2);
            }
        } else {
            androidx.constraintlayout.core.widgets.c cVar3 = eVar.K;
            androidx.constraintlayout.core.widgets.c cVar4 = eVar2.M;
            g gVarI3 = s.i(cVar3, 1);
            int iE3 = cVar3.e();
            androidx.constraintlayout.core.widgets.e eVarM2 = m();
            if (eVarM2 != null) {
                iE3 = eVarM2.K.e();
            }
            if (gVarI3 != null) {
                s.b(gVar2, gVarI3, iE3);
            }
            g gVarI4 = s.i(cVar4, 1);
            int iE4 = cVar4.e();
            androidx.constraintlayout.core.widgets.e eVarN2 = n();
            if (eVarN2 != null) {
                iE4 = eVarN2.M.e();
            }
            if (gVarI4 != null) {
                s.b(gVar, gVarI4, -iE4);
            }
        }
        gVar2.f9118a = this;
        gVar.f9118a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void e() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f9109k;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((s) arrayList.get(i2)).e();
            i2++;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void f() {
        this.f9144c = null;
        Iterator it = this.f9109k.iterator();
        while (it.hasNext()) {
            ((s) it.next()).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final long j() {
        ArrayList arrayList = this.f9109k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = (s) arrayList.get(i2);
            j2 = ((long) sVar.f9150i.f9122f) + sVar.j() + j2 + ((long) sVar.f9149h.f9122f);
        }
        return j2;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final boolean k() {
        ArrayList arrayList = this.f9109k;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((s) arrayList.get(i2)).k()) {
                return false;
            }
        }
        return true;
    }

    public final androidx.constraintlayout.core.widgets.e m() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f9109k;
            if (i2 >= arrayList.size()) {
                return null;
            }
            androidx.constraintlayout.core.widgets.e eVar = ((s) arrayList.get(i2)).b;
            if (eVar.i0 != 8) {
                return eVar;
            }
            i2++;
        }
    }

    public final androidx.constraintlayout.core.widgets.e n() {
        ArrayList arrayList = this.f9109k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            androidx.constraintlayout.core.widgets.e eVar = ((s) arrayList.get(size)).b;
            if (eVar.i0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f9147f == 0 ? "horizontal : " : "vertical : ");
        for (s sVar : this.f9109k) {
            sb.append("<");
            sb.append(sVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}

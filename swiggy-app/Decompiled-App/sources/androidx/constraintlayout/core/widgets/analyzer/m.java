package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f9132k = new int[2];

    public m(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
        this.f9149h.f9121e = DependencyNode$Type.LEFT;
        this.f9150i.f9121e = DependencyNode$Type.RIGHT;
        this.f9147f = 0;
    }

    public static void m(int[] iArr, int i2, int i3, int i4, int i5, float f2, int i6) {
        int i7 = i3 - i2;
        int i8 = i5 - i4;
        if (i6 != -1) {
            if (i6 == 0) {
                iArr[0] = (int) ((i8 * f2) + 0.5f);
                iArr[1] = i8;
                return;
            } else {
                if (i6 != 1) {
                    return;
                }
                iArr[0] = i7;
                iArr[1] = (int) ((i7 * f2) + 0.5f);
                return;
            }
        }
        int i9 = (int) ((i8 * f2) + 0.5f);
        int i10 = (int) ((i7 / f2) + 0.5f);
        if (i9 <= i7) {
            iArr[0] = i9;
            iArr[1] = i8;
        } else if (i10 <= i8) {
            iArr[0] = i7;
            iArr[1] = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.e
    public final void a(e eVar) {
        int iG;
        int i2;
        int iG2;
        float f2;
        float f3;
        float f4;
        int i3;
        if (l.f9131a[this.f9151j.ordinal()] == 3) {
            androidx.constraintlayout.core.widgets.e eVar2 = this.b;
            l(eVar2.J, eVar2.L, 0);
            return;
        }
        h hVar = this.f9146e;
        boolean z = hVar.f9126j;
        g gVar = this.f9149h;
        g gVar2 = this.f9150i;
        if (!z && this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            androidx.constraintlayout.core.widgets.e eVar3 = this.b;
            int i4 = eVar3.s;
            if (i4 == 2) {
                androidx.constraintlayout.core.widgets.e eVar4 = eVar3.V;
                if (eVar4 != null) {
                    h hVar2 = eVar4.f9175d.f9146e;
                    if (hVar2.f9126j) {
                        hVar.d((int) ((hVar2.f9123g * eVar3.x) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = eVar3.t;
                if (i5 == 0 || i5 == 3) {
                    p pVar = eVar3.f9176e;
                    g gVar3 = pVar.f9149h;
                    g gVar4 = pVar.f9150i;
                    boolean z2 = eVar3.J.f9168f != null;
                    boolean z3 = eVar3.K.f9168f != null;
                    boolean z4 = eVar3.L.f9168f != null;
                    boolean z5 = eVar3.M.f9168f != null;
                    int i6 = eVar3.Z;
                    if (z2 && z3 && z4 && z5) {
                        float f5 = eVar3.Y;
                        boolean z6 = gVar3.f9126j;
                        ArrayList arrayList = gVar3.f9128l;
                        int[] iArr = f9132k;
                        if (z6 && gVar4.f9126j) {
                            if (gVar.f9119c && gVar2.f9119c) {
                                m(iArr, ((g) gVar.f9128l.get(0)).f9123g + gVar.f9122f, ((g) gVar2.f9128l.get(0)).f9123g - gVar2.f9122f, gVar3.f9123g + gVar3.f9122f, gVar4.f9123g - gVar4.f9122f, f5, i6);
                                hVar.d(iArr[0]);
                                this.b.f9176e.f9146e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (gVar.f9126j && gVar2.f9126j) {
                            if (!gVar3.f9119c || !gVar4.f9119c) {
                                return;
                            }
                            m(iArr, gVar.f9123g + gVar.f9122f, gVar2.f9123g - gVar2.f9122f, ((g) arrayList.get(0)).f9123g + gVar3.f9122f, ((g) gVar4.f9128l.get(0)).f9123g - gVar4.f9122f, f5, i6);
                            hVar.d(iArr[0]);
                            this.b.f9176e.f9146e.d(iArr[1]);
                        }
                        if (!gVar.f9119c || !gVar2.f9119c || !gVar3.f9119c || !gVar4.f9119c) {
                            return;
                        }
                        m(iArr, ((g) gVar.f9128l.get(0)).f9123g + gVar.f9122f, ((g) gVar2.f9128l.get(0)).f9123g - gVar2.f9122f, ((g) arrayList.get(0)).f9123g + gVar3.f9122f, ((g) gVar4.f9128l.get(0)).f9123g - gVar4.f9122f, f5, i6);
                        hVar.d(iArr[0]);
                        this.b.f9176e.f9146e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!gVar.f9119c || !gVar2.f9119c) {
                            return;
                        }
                        float f6 = eVar3.Y;
                        int i7 = ((g) gVar.f9128l.get(0)).f9123g + gVar.f9122f;
                        int i8 = ((g) gVar2.f9128l.get(0)).f9123g - gVar2.f9122f;
                        if (i6 == -1 || i6 == 0) {
                            int iG3 = g(i8 - i7, 0);
                            int i9 = (int) ((iG3 * f6) + 0.5f);
                            int iG4 = g(i9, 1);
                            if (i9 != iG4) {
                                iG3 = (int) ((iG4 / f6) + 0.5f);
                            }
                            hVar.d(iG3);
                            this.b.f9176e.f9146e.d(iG4);
                        } else if (i6 == 1) {
                            int iG5 = g(i8 - i7, 0);
                            int i10 = (int) ((iG5 / f6) + 0.5f);
                            int iG6 = g(i10, 1);
                            if (i10 != iG6) {
                                iG5 = (int) ((iG6 * f6) + 0.5f);
                            }
                            hVar.d(iG5);
                            this.b.f9176e.f9146e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!gVar3.f9119c || !gVar4.f9119c) {
                            return;
                        }
                        float f7 = eVar3.Y;
                        int i11 = ((g) gVar3.f9128l.get(0)).f9123g + gVar3.f9122f;
                        int i12 = ((g) gVar4.f9128l.get(0)).f9123g - gVar4.f9122f;
                        if (i6 == -1) {
                            iG = g(i12 - i11, 1);
                            i2 = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i2, 0);
                            if (i2 != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            hVar.d(iG2);
                            this.b.f9176e.f9146e.d(iG);
                        } else if (i6 == 0) {
                            int iG7 = g(i12 - i11, 1);
                            int i13 = (int) ((iG7 * f7) + 0.5f);
                            int iG8 = g(i13, 0);
                            if (i13 != iG8) {
                                iG7 = (int) ((iG8 / f7) + 0.5f);
                            }
                            hVar.d(iG8);
                            this.b.f9176e.f9146e.d(iG7);
                        } else if (i6 == 1) {
                            iG = g(i12 - i11, 1);
                            i2 = (int) ((iG / f7) + 0.5f);
                            iG2 = g(i2, 0);
                            if (i2 != iG2) {
                                iG = (int) ((iG2 * f7) + 0.5f);
                            }
                            hVar.d(iG2);
                            this.b.f9176e.f9146e.d(iG);
                        }
                    }
                } else {
                    int i14 = eVar3.Z;
                    if (i14 != -1) {
                        if (i14 == 0) {
                            f4 = eVar3.f9176e.f9146e.f9123g / eVar3.Y;
                            i3 = (int) (f4 + 0.5f);
                        } else if (i14 != 1) {
                            i3 = 0;
                        } else {
                            f2 = eVar3.f9176e.f9146e.f9123g;
                            f3 = eVar3.Y;
                        }
                        hVar.d(i3);
                    } else {
                        f2 = eVar3.f9176e.f9146e.f9123g;
                        f3 = eVar3.Y;
                    }
                    f4 = f2 * f3;
                    i3 = (int) (f4 + 0.5f);
                    hVar.d(i3);
                }
            }
        }
        boolean z7 = gVar.f9119c;
        ArrayList arrayList2 = gVar.f9128l;
        if (z7) {
            boolean z8 = gVar2.f9119c;
            ArrayList arrayList3 = gVar2.f9128l;
            if (z8) {
                if (gVar.f9126j && gVar2.f9126j && hVar.f9126j) {
                    return;
                }
                if (!hVar.f9126j && this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    androidx.constraintlayout.core.widgets.e eVar5 = this.b;
                    if (eVar5.s == 0 && !eVar5.z()) {
                        g gVar5 = (g) arrayList2.get(0);
                        g gVar6 = (g) arrayList3.get(0);
                        int i15 = gVar5.f9123g + gVar.f9122f;
                        int i16 = gVar6.f9123g + gVar2.f9122f;
                        gVar.d(i15);
                        gVar2.d(i16);
                        hVar.d(i16 - i15);
                        return;
                    }
                }
                if (!hVar.f9126j && this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f9143a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((g) arrayList3.get(0)).f9123g + gVar2.f9122f) - (((g) arrayList2.get(0)).f9123g + gVar.f9122f), hVar.f9129m);
                    androidx.constraintlayout.core.widgets.e eVar6 = this.b;
                    int i17 = eVar6.w;
                    int iMax = Math.max(eVar6.v, iMin);
                    if (i17 > 0) {
                        iMax = Math.min(i17, iMax);
                    }
                    hVar.d(iMax);
                }
                if (hVar.f9126j) {
                    g gVar7 = (g) arrayList2.get(0);
                    g gVar8 = (g) arrayList3.get(0);
                    int i18 = gVar7.f9123g;
                    int i19 = gVar.f9122f + i18;
                    int i20 = gVar8.f9123g;
                    int i21 = gVar2.f9122f + i20;
                    float f8 = this.b.f0;
                    if (gVar7 == gVar8) {
                        f8 = 0.5f;
                    } else {
                        i18 = i19;
                        i20 = i21;
                    }
                    gVar.d((int) ((((i20 - i18) - hVar.f9123g) * f8) + i18 + 0.5f));
                    gVar2.d(gVar.f9123g + hVar.f9123g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void d() {
        androidx.constraintlayout.core.widgets.e eVar;
        androidx.constraintlayout.core.widgets.e eVar2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        androidx.constraintlayout.core.widgets.e eVar3;
        androidx.constraintlayout.core.widgets.e eVar4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        androidx.constraintlayout.core.widgets.e eVar5 = this.b;
        boolean z = eVar5.f9173a;
        h hVar = this.f9146e;
        if (z) {
            hVar.d(eVar5.s());
        }
        boolean z2 = hVar.f9126j;
        ArrayList arrayList = hVar.f9127k;
        ArrayList arrayList2 = hVar.f9128l;
        g gVar = this.f9150i;
        g gVar2 = this.f9149h;
        if (z2) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = this.f9145d;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && (eVar2 = (eVar = this.b).V) != null && ((constraintWidget$DimensionBehaviour = eVar2.U[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4)) {
                s.b(gVar2, eVar2.f9175d.f9149h, eVar.J.e());
                s.b(gVar, eVar2.f9175d.f9150i, -this.b.L.e());
                return;
            }
        } else {
            androidx.constraintlayout.core.widgets.e eVar6 = this.b;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = eVar6.U[0];
            this.f9145d = constraintWidget$DimensionBehaviour5;
            if (constraintWidget$DimensionBehaviour5 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 && (eVar4 = eVar6.V) != null && ((constraintWidget$DimensionBehaviour2 = eVar4.U[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour6)) {
                    int iS = (eVar4.s() - this.b.J.e()) - this.b.L.e();
                    s.b(gVar2, eVar4.f9175d.f9149h, this.b.J.e());
                    s.b(gVar, eVar4.f9175d.f9150i, -this.b.L.e());
                    hVar.d(iS);
                    return;
                }
                if (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED) {
                    hVar.d(eVar6.s());
                }
            }
        }
        if (hVar.f9126j) {
            androidx.constraintlayout.core.widgets.e eVar7 = this.b;
            if (eVar7.f9173a) {
                androidx.constraintlayout.core.widgets.c[] cVarArr = eVar7.R;
                androidx.constraintlayout.core.widgets.c cVar = cVarArr[0];
                androidx.constraintlayout.core.widgets.c cVar2 = cVar.f9168f;
                if (cVar2 != null && cVarArr[1].f9168f != null) {
                    boolean z3 = eVar7.z();
                    androidx.constraintlayout.core.widgets.e eVar8 = this.b;
                    if (z3) {
                        gVar2.f9122f = eVar8.R[0].e();
                        gVar.f9122f = -this.b.R[1].e();
                        return;
                    }
                    g gVarH = s.h(eVar8.R[0]);
                    if (gVarH != null) {
                        s.b(gVar2, gVarH, this.b.R[0].e());
                    }
                    g gVarH2 = s.h(this.b.R[1]);
                    if (gVarH2 != null) {
                        s.b(gVar, gVarH2, -this.b.R[1].e());
                    }
                    gVar2.b = true;
                    gVar.b = true;
                    return;
                }
                if (cVar2 != null) {
                    g gVarH3 = s.h(cVar);
                    if (gVarH3 != null) {
                        s.b(gVar2, gVarH3, this.b.R[0].e());
                        s.b(gVar, gVar2, hVar.f9123g);
                        return;
                    }
                    return;
                }
                androidx.constraintlayout.core.widgets.c cVar3 = cVarArr[1];
                if (cVar3.f9168f != null) {
                    g gVarH4 = s.h(cVar3);
                    if (gVarH4 != null) {
                        s.b(gVar, gVarH4, -this.b.R[1].e());
                        s.b(gVar2, gVar, -hVar.f9123g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof androidx.constraintlayout.core.widgets.k) || eVar7.V == null || eVar7.k(ConstraintAnchor$Type.CENTER).f9168f != null) {
                    return;
                }
                androidx.constraintlayout.core.widgets.e eVar9 = this.b;
                s.b(gVar2, eVar9.V.f9175d.f9149h, eVar9.t());
                s.b(gVar, gVar2, hVar.f9123g);
                return;
            }
        }
        if (this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            androidx.constraintlayout.core.widgets.e eVar10 = this.b;
            int i2 = eVar10.s;
            if (i2 == 2) {
                androidx.constraintlayout.core.widgets.e eVar11 = eVar10.V;
                if (eVar11 != null) {
                    h hVar2 = eVar11.f9176e.f9146e;
                    arrayList2.add(hVar2);
                    hVar2.f9127k.add(hVar);
                    hVar.b = true;
                    arrayList.add(gVar2);
                    arrayList.add(gVar);
                }
            } else if (i2 == 3) {
                if (eVar10.t == 3) {
                    gVar2.f9118a = this;
                    gVar.f9118a = this;
                    p pVar = eVar10.f9176e;
                    pVar.f9149h.f9118a = this;
                    pVar.f9150i.f9118a = this;
                    hVar.f9118a = this;
                    if (eVar10.A()) {
                        arrayList2.add(this.b.f9176e.f9146e);
                        this.b.f9176e.f9146e.f9127k.add(hVar);
                        p pVar2 = this.b.f9176e;
                        pVar2.f9146e.f9118a = this;
                        arrayList2.add(pVar2.f9149h);
                        arrayList2.add(this.b.f9176e.f9150i);
                        this.b.f9176e.f9149h.f9127k.add(hVar);
                        this.b.f9176e.f9150i.f9127k.add(hVar);
                    } else {
                        boolean z4 = this.b.z();
                        androidx.constraintlayout.core.widgets.e eVar12 = this.b;
                        if (z4) {
                            eVar12.f9176e.f9146e.f9128l.add(hVar);
                            arrayList.add(this.b.f9176e.f9146e);
                        } else {
                            eVar12.f9176e.f9146e.f9128l.add(hVar);
                        }
                    }
                } else {
                    h hVar3 = eVar10.f9176e.f9146e;
                    arrayList2.add(hVar3);
                    hVar3.f9127k.add(hVar);
                    this.b.f9176e.f9149h.f9127k.add(hVar);
                    this.b.f9176e.f9150i.f9127k.add(hVar);
                    hVar.b = true;
                    arrayList.add(gVar2);
                    arrayList.add(gVar);
                    gVar2.f9128l.add(hVar);
                    gVar.f9128l.add(hVar);
                }
            }
        }
        androidx.constraintlayout.core.widgets.e eVar13 = this.b;
        androidx.constraintlayout.core.widgets.c[] cVarArr2 = eVar13.R;
        androidx.constraintlayout.core.widgets.c cVar4 = cVarArr2[0];
        androidx.constraintlayout.core.widgets.c cVar5 = cVar4.f9168f;
        if (cVar5 != null && cVarArr2[1].f9168f != null) {
            boolean z5 = eVar13.z();
            androidx.constraintlayout.core.widgets.e eVar14 = this.b;
            if (z5) {
                gVar2.f9122f = eVar14.R[0].e();
                gVar.f9122f = -this.b.R[1].e();
                return;
            }
            g gVarH5 = s.h(eVar14.R[0]);
            g gVarH6 = s.h(this.b.R[1]);
            if (gVarH5 != null) {
                gVarH5.b(this);
            }
            if (gVarH6 != null) {
                gVarH6.b(this);
            }
            this.f9151j = WidgetRun$RunType.CENTER;
            return;
        }
        if (cVar5 != null) {
            g gVarH7 = s.h(cVar4);
            if (gVarH7 != null) {
                s.b(gVar2, gVarH7, this.b.R[0].e());
                c(gVar, gVar2, 1, hVar);
                return;
            }
            return;
        }
        androidx.constraintlayout.core.widgets.c cVar6 = cVarArr2[1];
        if (cVar6.f9168f != null) {
            g gVarH8 = s.h(cVar6);
            if (gVarH8 != null) {
                s.b(gVar, gVarH8, -this.b.R[1].e());
                c(gVar2, gVar, -1, hVar);
                return;
            }
            return;
        }
        if ((eVar13 instanceof androidx.constraintlayout.core.widgets.k) || (eVar3 = eVar13.V) == null) {
            return;
        }
        s.b(gVar2, eVar3.f9175d.f9149h, eVar13.t());
        c(gVar, gVar2, 1, hVar);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void e() {
        g gVar = this.f9149h;
        if (gVar.f9126j) {
            this.b.a0 = gVar.f9123g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void f() {
        this.f9144c = null;
        this.f9149h.c();
        this.f9150i.c();
        this.f9146e.c();
        this.f9148g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final boolean k() {
        return this.f9145d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.b.s == 0;
    }

    public final void n() {
        this.f9148g = false;
        g gVar = this.f9149h;
        gVar.c();
        gVar.f9126j = false;
        g gVar2 = this.f9150i;
        gVar2.c();
        gVar2.f9126j = false;
        this.f9146e.f9126j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.k0;
    }
}

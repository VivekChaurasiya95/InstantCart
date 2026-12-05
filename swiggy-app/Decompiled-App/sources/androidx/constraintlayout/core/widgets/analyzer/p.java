package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f9135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f9136l;

    public p(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
        g gVar = new g(this);
        this.f9135k = gVar;
        this.f9136l = null;
        this.f9149h.f9121e = DependencyNode$Type.TOP;
        this.f9150i.f9121e = DependencyNode$Type.BOTTOM;
        gVar.f9121e = DependencyNode$Type.BASELINE;
        this.f9147f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.e
    public final void a(e eVar) {
        float f2;
        float f3;
        float f4;
        int i2;
        if (o.f9134a[this.f9151j.ordinal()] == 3) {
            androidx.constraintlayout.core.widgets.e eVar2 = this.b;
            l(eVar2.K, eVar2.M, 1);
            return;
        }
        h hVar = this.f9146e;
        if (hVar.f9119c && !hVar.f9126j && this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            androidx.constraintlayout.core.widgets.e eVar3 = this.b;
            int i3 = eVar3.t;
            if (i3 == 2) {
                androidx.constraintlayout.core.widgets.e eVar4 = eVar3.V;
                if (eVar4 != null) {
                    h hVar2 = eVar4.f9176e.f9146e;
                    if (hVar2.f9126j) {
                        hVar.d((int) ((hVar2.f9123g * eVar3.A) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                h hVar3 = eVar3.f9175d.f9146e;
                if (hVar3.f9126j) {
                    int i4 = eVar3.Z;
                    if (i4 != -1) {
                        if (i4 == 0) {
                            f4 = hVar3.f9123g * eVar3.Y;
                            i2 = (int) (f4 + 0.5f);
                        } else if (i4 != 1) {
                            i2 = 0;
                        } else {
                            f2 = hVar3.f9123g;
                            f3 = eVar3.Y;
                        }
                        hVar.d(i2);
                    } else {
                        f2 = hVar3.f9123g;
                        f3 = eVar3.Y;
                    }
                    f4 = f2 / f3;
                    i2 = (int) (f4 + 0.5f);
                    hVar.d(i2);
                }
            }
        }
        g gVar = this.f9149h;
        boolean z = gVar.f9119c;
        ArrayList arrayList = gVar.f9128l;
        if (z) {
            g gVar2 = this.f9150i;
            boolean z2 = gVar2.f9119c;
            ArrayList arrayList2 = gVar2.f9128l;
            if (z2) {
                if (gVar.f9126j && gVar2.f9126j && hVar.f9126j) {
                    return;
                }
                if (!hVar.f9126j && this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    androidx.constraintlayout.core.widgets.e eVar5 = this.b;
                    if (eVar5.s == 0 && !eVar5.A()) {
                        g gVar3 = (g) arrayList.get(0);
                        g gVar4 = (g) arrayList2.get(0);
                        int i5 = gVar3.f9123g + gVar.f9122f;
                        int i6 = gVar4.f9123g + gVar2.f9122f;
                        gVar.d(i5);
                        gVar2.d(i6);
                        hVar.d(i6 - i5);
                        return;
                    }
                }
                if (!hVar.f9126j && this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f9143a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    g gVar5 = (g) arrayList.get(0);
                    int i7 = (((g) arrayList2.get(0)).f9123g + gVar2.f9122f) - (gVar5.f9123g + gVar.f9122f);
                    int i8 = hVar.f9129m;
                    if (i7 < i8) {
                        hVar.d(i7);
                    } else {
                        hVar.d(i8);
                    }
                }
                if (hVar.f9126j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    g gVar6 = (g) arrayList.get(0);
                    g gVar7 = (g) arrayList2.get(0);
                    int i9 = gVar6.f9123g;
                    int i10 = gVar.f9122f + i9;
                    int i11 = gVar7.f9123g;
                    int i12 = gVar2.f9122f + i11;
                    float f5 = this.b.g0;
                    if (gVar6 == gVar7) {
                        f5 = 0.5f;
                    } else {
                        i9 = i10;
                        i11 = i12;
                    }
                    gVar.d((int) ((((i11 - i9) - hVar.f9123g) * f5) + i9 + 0.5f));
                    gVar2.d(gVar.f9123g + hVar.f9123g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void d() {
        androidx.constraintlayout.core.widgets.e eVar;
        androidx.constraintlayout.core.widgets.e eVar2;
        androidx.constraintlayout.core.widgets.e eVar3;
        androidx.constraintlayout.core.widgets.e eVar4;
        androidx.constraintlayout.core.widgets.e eVar5 = this.b;
        boolean z = eVar5.f9173a;
        h hVar = this.f9146e;
        if (z) {
            hVar.d(eVar5.m());
        }
        boolean z2 = hVar.f9126j;
        ArrayList arrayList = hVar.f9127k;
        ArrayList arrayList2 = hVar.f9128l;
        g gVar = this.f9150i;
        g gVar2 = this.f9149h;
        if (!z2) {
            androidx.constraintlayout.core.widgets.e eVar6 = this.b;
            this.f9145d = eVar6.U[1];
            if (eVar6.F) {
                this.f9136l = new a(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.f9145d;
            if (constraintWidget$DimensionBehaviour != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (eVar4 = this.b.V) != null && eVar4.U[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
                    int iM = (eVar4.m() - this.b.K.e()) - this.b.M.e();
                    s.b(gVar2, eVar4.f9176e.f9149h, this.b.K.e());
                    s.b(gVar, eVar4.f9176e.f9150i, -this.b.M.e());
                    hVar.d(iM);
                    return;
                }
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED) {
                    hVar.d(this.b.m());
                }
            }
        } else if (this.f9145d == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (eVar2 = (eVar = this.b).V) != null && eVar2.U[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
            s.b(gVar2, eVar2.f9176e.f9149h, eVar.K.e());
            s.b(gVar, eVar2.f9176e.f9150i, -this.b.M.e());
            return;
        }
        boolean z3 = hVar.f9126j;
        g gVar3 = this.f9135k;
        if (z3) {
            androidx.constraintlayout.core.widgets.e eVar7 = this.b;
            if (eVar7.f9173a) {
                androidx.constraintlayout.core.widgets.c[] cVarArr = eVar7.R;
                androidx.constraintlayout.core.widgets.c cVar = cVarArr[2];
                androidx.constraintlayout.core.widgets.c cVar2 = cVar.f9168f;
                if (cVar2 != null && cVarArr[3].f9168f != null) {
                    boolean zA = eVar7.A();
                    androidx.constraintlayout.core.widgets.e eVar8 = this.b;
                    if (zA) {
                        gVar2.f9122f = eVar8.R[2].e();
                        gVar.f9122f = -this.b.R[3].e();
                    } else {
                        g gVarH = s.h(eVar8.R[2]);
                        if (gVarH != null) {
                            s.b(gVar2, gVarH, this.b.R[2].e());
                        }
                        g gVarH2 = s.h(this.b.R[3]);
                        if (gVarH2 != null) {
                            s.b(gVar, gVarH2, -this.b.R[3].e());
                        }
                        gVar2.b = true;
                        gVar.b = true;
                    }
                    androidx.constraintlayout.core.widgets.e eVar9 = this.b;
                    if (eVar9.F) {
                        s.b(gVar3, gVar2, eVar9.c0);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    g gVarH3 = s.h(cVar);
                    if (gVarH3 != null) {
                        s.b(gVar2, gVarH3, this.b.R[2].e());
                        s.b(gVar, gVar2, hVar.f9123g);
                        androidx.constraintlayout.core.widgets.e eVar10 = this.b;
                        if (eVar10.F) {
                            s.b(gVar3, gVar2, eVar10.c0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                androidx.constraintlayout.core.widgets.c cVar3 = cVarArr[3];
                if (cVar3.f9168f != null) {
                    g gVarH4 = s.h(cVar3);
                    if (gVarH4 != null) {
                        s.b(gVar, gVarH4, -this.b.R[3].e());
                        s.b(gVar2, gVar, -hVar.f9123g);
                    }
                    androidx.constraintlayout.core.widgets.e eVar11 = this.b;
                    if (eVar11.F) {
                        s.b(gVar3, gVar2, eVar11.c0);
                        return;
                    }
                    return;
                }
                androidx.constraintlayout.core.widgets.c cVar4 = cVarArr[4];
                if (cVar4.f9168f != null) {
                    g gVarH5 = s.h(cVar4);
                    if (gVarH5 != null) {
                        s.b(gVar3, gVarH5, 0);
                        s.b(gVar2, gVar3, -this.b.c0);
                        s.b(gVar, gVar2, hVar.f9123g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof androidx.constraintlayout.core.widgets.k) || eVar7.V == null || eVar7.k(ConstraintAnchor$Type.CENTER).f9168f != null) {
                    return;
                }
                androidx.constraintlayout.core.widgets.e eVar12 = this.b;
                s.b(gVar2, eVar12.V.f9176e.f9149h, eVar12.u());
                s.b(gVar, gVar2, hVar.f9123g);
                androidx.constraintlayout.core.widgets.e eVar13 = this.b;
                if (eVar13.F) {
                    s.b(gVar3, gVar2, eVar13.c0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.f9145d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            hVar.b(this);
        } else {
            androidx.constraintlayout.core.widgets.e eVar14 = this.b;
            int i2 = eVar14.t;
            if (i2 == 2) {
                androidx.constraintlayout.core.widgets.e eVar15 = eVar14.V;
                if (eVar15 != null) {
                    h hVar2 = eVar15.f9176e.f9146e;
                    arrayList2.add(hVar2);
                    hVar2.f9127k.add(hVar);
                    hVar.b = true;
                    arrayList.add(gVar2);
                    arrayList.add(gVar);
                }
            } else if (i2 == 3 && !eVar14.A()) {
                androidx.constraintlayout.core.widgets.e eVar16 = this.b;
                if (eVar16.s != 3) {
                    h hVar3 = eVar16.f9175d.f9146e;
                    arrayList2.add(hVar3);
                    hVar3.f9127k.add(hVar);
                    hVar.b = true;
                    arrayList.add(gVar2);
                    arrayList.add(gVar);
                }
            }
        }
        androidx.constraintlayout.core.widgets.e eVar17 = this.b;
        androidx.constraintlayout.core.widgets.c[] cVarArr2 = eVar17.R;
        androidx.constraintlayout.core.widgets.c cVar5 = cVarArr2[2];
        androidx.constraintlayout.core.widgets.c cVar6 = cVar5.f9168f;
        if (cVar6 != null && cVarArr2[3].f9168f != null) {
            boolean zA2 = eVar17.A();
            androidx.constraintlayout.core.widgets.e eVar18 = this.b;
            if (zA2) {
                gVar2.f9122f = eVar18.R[2].e();
                gVar.f9122f = -this.b.R[3].e();
            } else {
                g gVarH6 = s.h(eVar18.R[2]);
                g gVarH7 = s.h(this.b.R[3]);
                if (gVarH6 != null) {
                    gVarH6.b(this);
                }
                if (gVarH7 != null) {
                    gVarH7.b(this);
                }
                this.f9151j = WidgetRun$RunType.CENTER;
            }
            if (this.b.F) {
                c(gVar3, gVar2, 1, this.f9136l);
            }
        } else if (cVar6 != null) {
            g gVarH8 = s.h(cVar5);
            if (gVarH8 != null) {
                s.b(gVar2, gVarH8, this.b.R[2].e());
                c(gVar, gVar2, 1, hVar);
                if (this.b.F) {
                    c(gVar3, gVar2, 1, this.f9136l);
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = this.f9145d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    androidx.constraintlayout.core.widgets.e eVar19 = this.b;
                    if (eVar19.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        m mVar = eVar19.f9175d;
                        if (mVar.f9145d == constraintWidget$DimensionBehaviour3) {
                            mVar.f9146e.f9127k.add(hVar);
                            arrayList2.add(this.b.f9175d.f9146e);
                            hVar.f9118a = this;
                        }
                    }
                }
            }
        } else {
            androidx.constraintlayout.core.widgets.c cVar7 = cVarArr2[3];
            if (cVar7.f9168f != null) {
                g gVarH9 = s.h(cVar7);
                if (gVarH9 != null) {
                    s.b(gVar, gVarH9, -this.b.R[3].e());
                    c(gVar2, gVar, -1, hVar);
                    if (this.b.F) {
                        c(gVar3, gVar2, 1, this.f9136l);
                    }
                }
            } else {
                androidx.constraintlayout.core.widgets.c cVar8 = cVarArr2[4];
                if (cVar8.f9168f != null) {
                    g gVarH10 = s.h(cVar8);
                    if (gVarH10 != null) {
                        s.b(gVar3, gVarH10, 0);
                        c(gVar2, gVar3, -1, this.f9136l);
                        c(gVar, gVar2, 1, hVar);
                    }
                } else if (!(eVar17 instanceof androidx.constraintlayout.core.widgets.k) && (eVar3 = eVar17.V) != null) {
                    s.b(gVar2, eVar3.f9176e.f9149h, eVar17.u());
                    c(gVar, gVar2, 1, hVar);
                    if (this.b.F) {
                        c(gVar3, gVar2, 1, this.f9136l);
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.f9145d;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        androidx.constraintlayout.core.widgets.e eVar20 = this.b;
                        if (eVar20.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            m mVar2 = eVar20.f9175d;
                            if (mVar2.f9145d == constraintWidget$DimensionBehaviour5) {
                                mVar2.f9146e.f9127k.add(hVar);
                                arrayList2.add(this.b.f9175d.f9146e);
                                hVar.f9118a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            hVar.f9119c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void e() {
        g gVar = this.f9149h;
        if (gVar.f9126j) {
            this.b.b0 = gVar.f9123g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final void f() {
        this.f9144c = null;
        this.f9149h.c();
        this.f9150i.c();
        this.f9135k.c();
        this.f9146e.c();
        this.f9148g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.s
    public final boolean k() {
        return this.f9145d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.b.t == 0;
    }

    public final void m() {
        this.f9148g = false;
        g gVar = this.f9149h;
        gVar.c();
        gVar.f9126j = false;
        g gVar2 = this.f9150i;
        gVar2.c();
        gVar2.f9126j = false;
        g gVar3 = this.f9135k;
        gVar3.c();
        gVar3.f9126j = false;
        this.f9146e.f9126j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.k0;
    }
}

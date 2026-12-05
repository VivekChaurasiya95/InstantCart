package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9130a = new b();

    public static boolean a(androidx.constraintlayout.core.widgets.e eVar) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr[1];
        androidx.constraintlayout.core.widgets.e eVar2 = eVar.V;
        androidx.constraintlayout.core.widgets.f fVar = eVar2 != null ? (androidx.constraintlayout.core.widgets.f) eVar2 : null;
        if (fVar != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = fVar.U[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (fVar != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = fVar.U[1];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour9 || eVar.C() || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && eVar.s == 0 && eVar.Y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && eVar.v(0)) || (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 && eVar.s == 1 && eVar.w(0, eVar.s()));
        boolean z2 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour9 || eVar.D() || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && eVar.t == 0 && eVar.Y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && eVar.v(1)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && eVar.t == 1 && eVar.w(1, eVar.m()));
        return (eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && (z || z2)) || (z && z2);
    }

    public static void b(int i2, androidx.constraintlayout.core.widgets.e eVar, c cVar, boolean z) {
        androidx.constraintlayout.core.widgets.c cVar2;
        androidx.constraintlayout.core.widgets.c cVar3;
        char c2;
        androidx.constraintlayout.core.widgets.c cVar4;
        androidx.constraintlayout.core.widgets.c cVar5;
        if (eVar.n) {
            return;
        }
        if (!(eVar instanceof androidx.constraintlayout.core.widgets.f) && eVar.B() && a(eVar)) {
            androidx.constraintlayout.core.widgets.f.b0(eVar, cVar, new b());
        }
        androidx.constraintlayout.core.widgets.c cVarK = eVar.k(ConstraintAnchor$Type.LEFT);
        androidx.constraintlayout.core.widgets.c cVarK2 = eVar.k(ConstraintAnchor$Type.RIGHT);
        int iD = cVarK.d();
        int iD2 = cVarK2.d();
        HashSet<androidx.constraintlayout.core.widgets.c> hashSet = cVarK.f9164a;
        if (hashSet != null && cVarK.f9165c) {
            for (androidx.constraintlayout.core.widgets.c cVar6 : hashSet) {
                androidx.constraintlayout.core.widgets.e eVar2 = cVar6.f9166d;
                int i3 = i2 + 1;
                boolean zA = a(eVar2);
                androidx.constraintlayout.core.widgets.c cVar7 = eVar2.J;
                androidx.constraintlayout.core.widgets.c cVar8 = eVar2.L;
                if (eVar2.B() && zA) {
                    c2 = 0;
                    androidx.constraintlayout.core.widgets.f.b0(eVar2, cVar, new b());
                } else {
                    c2 = 0;
                }
                char c3 = ((cVar6 == cVar7 && (cVar5 = cVar8.f9168f) != null && cVar5.f9165c) || (cVar6 == cVar8 && (cVar4 = cVar7.f9168f) != null && cVar4.f9165c)) ? (char) 1 : c2;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = eVar2.U[c2];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zA) {
                    if (!eVar2.B()) {
                        if (cVar6 == cVar7 && cVar8.f9168f == null) {
                            int iE = cVar7.e() + iD;
                            eVar2.L(iE, eVar2.s() + iE);
                            b(i3, eVar2, cVar, z);
                        } else if (cVar6 == cVar8 && cVar7.f9168f == null) {
                            int iE2 = iD - cVar8.e();
                            eVar2.L(iE2 - eVar2.s(), iE2);
                            b(i3, eVar2, cVar, z);
                        } else if (c3 != 0 && !eVar2.z()) {
                            c(i3, eVar2, cVar, z);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && eVar2.w >= 0 && eVar2.v >= 0 && (eVar2.i0 == 8 || (eVar2.s == 0 && eVar2.Y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
                    if (!eVar2.z() && !eVar2.G && c3 != 0 && !eVar2.z()) {
                        d(i3, eVar, cVar, eVar2, z);
                    }
                }
            }
        }
        if (eVar instanceof androidx.constraintlayout.core.widgets.j) {
            return;
        }
        HashSet<androidx.constraintlayout.core.widgets.c> hashSet2 = cVarK2.f9164a;
        if (hashSet2 != null && cVarK2.f9165c) {
            for (androidx.constraintlayout.core.widgets.c cVar9 : hashSet2) {
                androidx.constraintlayout.core.widgets.e eVar3 = cVar9.f9166d;
                int i4 = i2 + 1;
                boolean zA2 = a(eVar3);
                androidx.constraintlayout.core.widgets.c cVar10 = eVar3.J;
                androidx.constraintlayout.core.widgets.c cVar11 = eVar3.L;
                if (eVar3.B() && zA2) {
                    androidx.constraintlayout.core.widgets.f.b0(eVar3, cVar, new b());
                }
                boolean z2 = (cVar9 == cVar10 && (cVar3 = cVar11.f9168f) != null && cVar3.f9165c) || (cVar9 == cVar11 && (cVar2 = cVar10.f9168f) != null && cVar2.f9165c);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = eVar3.U[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zA2) {
                    if (!eVar3.B()) {
                        if (cVar9 == cVar10 && cVar11.f9168f == null) {
                            int iE3 = cVar10.e() + iD2;
                            eVar3.L(iE3, eVar3.s() + iE3);
                            b(i4, eVar3, cVar, z);
                        } else if (cVar9 == cVar11 && cVar10.f9168f == null) {
                            int iE4 = iD2 - cVar11.e();
                            eVar3.L(iE4 - eVar3.s(), iE4);
                            b(i4, eVar3, cVar, z);
                        } else if (z2 && !eVar3.z()) {
                            c(i4, eVar3, cVar, z);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar3.w >= 0 && eVar3.v >= 0) {
                    if (eVar3.i0 == 8 || (eVar3.s == 0 && eVar3.Y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                        if (!eVar3.z() && !eVar3.G && z2 && !eVar3.z()) {
                            d(i4, eVar, cVar, eVar3, z);
                        }
                    }
                }
            }
        }
        eVar.n = true;
    }

    public static void c(int i2, androidx.constraintlayout.core.widgets.e eVar, c cVar, boolean z) {
        float f2 = eVar.f0;
        androidx.constraintlayout.core.widgets.c cVar2 = eVar.J;
        int iD = cVar2.f9168f.d();
        androidx.constraintlayout.core.widgets.c cVar3 = eVar.L;
        int iD2 = cVar3.f9168f.d();
        int iE = cVar2.e() + iD;
        int iE2 = iD2 - cVar3.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iS = eVar.s();
        int i3 = (iD2 - iD) - iS;
        if (iD > iD2) {
            i3 = (iD - iD2) - iS;
        }
        int i4 = ((int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3)) + iD;
        int i5 = i4 + iS;
        if (iD > iD2) {
            i5 = i4 - iS;
        }
        eVar.L(i4, i5);
        b(i2 + 1, eVar, cVar, z);
    }

    public static void d(int i2, androidx.constraintlayout.core.widgets.e eVar, c cVar, androidx.constraintlayout.core.widgets.e eVar2, boolean z) {
        float f2 = eVar2.f0;
        androidx.constraintlayout.core.widgets.c cVar2 = eVar2.J;
        int iE = cVar2.e() + cVar2.f9168f.d();
        androidx.constraintlayout.core.widgets.c cVar3 = eVar2.L;
        int iD = cVar3.f9168f.d() - cVar3.e();
        if (iD >= iE) {
            int iS = eVar2.s();
            if (eVar2.i0 != 8) {
                int i3 = eVar2.s;
                if (i3 == 2) {
                    iS = (int) (eVar2.f0 * 0.5f * (eVar instanceof androidx.constraintlayout.core.widgets.f ? eVar.s() : eVar.V.s()));
                } else if (i3 == 0) {
                    iS = iD - iE;
                }
                iS = Math.max(eVar2.v, iS);
                int i4 = eVar2.w;
                if (i4 > 0) {
                    iS = Math.min(i4, iS);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iS)) + 0.5f));
            eVar2.L(i5, iS + i5);
            b(i2 + 1, eVar2, cVar, z);
        }
    }

    public static void e(int i2, androidx.constraintlayout.core.widgets.e eVar, c cVar) {
        float f2 = eVar.g0;
        androidx.constraintlayout.core.widgets.c cVar2 = eVar.K;
        int iD = cVar2.f9168f.d();
        androidx.constraintlayout.core.widgets.c cVar3 = eVar.M;
        int iD2 = cVar3.f9168f.d();
        int iE = cVar2.e() + iD;
        int iE2 = iD2 - cVar3.e();
        if (iD == iD2) {
            f2 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iM = eVar.m();
        int i3 = (iD2 - iD) - iM;
        if (iD > iD2) {
            i3 = (iD - iD2) - iM;
        }
        int i4 = (int) (i3 > 0 ? (f2 * i3) + 0.5f : f2 * i3);
        int i5 = iD + i4;
        int i6 = i5 + iM;
        if (iD > iD2) {
            i5 = iD - i4;
            i6 = i5 - iM;
        }
        eVar.M(i5, i6);
        g(i2 + 1, eVar, cVar);
    }

    public static void f(int i2, androidx.constraintlayout.core.widgets.e eVar, c cVar, androidx.constraintlayout.core.widgets.e eVar2) {
        float f2 = eVar2.g0;
        androidx.constraintlayout.core.widgets.c cVar2 = eVar2.K;
        int iE = cVar2.e() + cVar2.f9168f.d();
        androidx.constraintlayout.core.widgets.c cVar3 = eVar2.M;
        int iD = cVar3.f9168f.d() - cVar3.e();
        if (iD >= iE) {
            int iM = eVar2.m();
            if (eVar2.i0 != 8) {
                int i3 = eVar2.t;
                if (i3 == 2) {
                    iM = (int) (f2 * 0.5f * (eVar instanceof androidx.constraintlayout.core.widgets.f ? eVar.m() : eVar.V.m()));
                } else if (i3 == 0) {
                    iM = iD - iE;
                }
                iM = Math.max(eVar2.y, iM);
                int i4 = eVar2.z;
                if (i4 > 0) {
                    iM = Math.min(i4, iM);
                }
            }
            int i5 = iE + ((int) ((f2 * ((iD - iE) - iM)) + 0.5f));
            eVar2.M(i5, iM + i5);
            g(i2 + 1, eVar2, cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    public static void g(int i2, androidx.constraintlayout.core.widgets.e eVar, c cVar) {
        boolean z;
        androidx.constraintlayout.core.widgets.c cVar2;
        androidx.constraintlayout.core.widgets.c cVar3;
        float f2;
        androidx.constraintlayout.core.widgets.c cVar4;
        androidx.constraintlayout.core.widgets.c cVar5;
        if (eVar.o) {
            return;
        }
        if (!(eVar instanceof androidx.constraintlayout.core.widgets.f) && eVar.B() && a(eVar)) {
            androidx.constraintlayout.core.widgets.f.b0(eVar, cVar, new b());
        }
        androidx.constraintlayout.core.widgets.c cVarK = eVar.k(ConstraintAnchor$Type.TOP);
        androidx.constraintlayout.core.widgets.c cVarK2 = eVar.k(ConstraintAnchor$Type.BOTTOM);
        int iD = cVarK.d();
        int iD2 = cVarK2.d();
        HashSet<androidx.constraintlayout.core.widgets.c> hashSet = cVarK.f9164a;
        char c2 = 1;
        if (hashSet != null && cVarK.f9165c) {
            for (androidx.constraintlayout.core.widgets.c cVar6 : hashSet) {
                androidx.constraintlayout.core.widgets.e eVar2 = cVar6.f9166d;
                int i3 = i2 + 1;
                boolean zA = a(eVar2);
                androidx.constraintlayout.core.widgets.c cVar7 = eVar2.K;
                androidx.constraintlayout.core.widgets.c cVar8 = eVar2.M;
                if (eVar2.B() && zA) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    androidx.constraintlayout.core.widgets.f.b0(eVar2, cVar, new b());
                } else {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                char c3 = ((cVar6 == cVar7 && (cVar5 = cVar8.f9168f) != null && cVar5.f9165c) || (cVar6 == cVar8 && (cVar4 = cVar7.f9168f) != null && cVar4.f9165c)) ? c2 : (char) 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = eVar2.U[c2];
                char c4 = c2;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zA) {
                    if (!eVar2.B()) {
                        if (cVar6 == cVar7 && cVar8.f9168f == null) {
                            int iE = cVar7.e() + iD;
                            eVar2.M(iE, eVar2.m() + iE);
                            g(i3, eVar2, cVar);
                        } else if (cVar6 == cVar8 && cVar7.f9168f == null) {
                            int iE2 = iD - cVar8.e();
                            eVar2.M(iE2 - eVar2.m(), iE2);
                            g(i3, eVar2, cVar);
                        } else if (c3 != 0 && !eVar2.A()) {
                            e(i3, eVar2, cVar);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && eVar2.z >= 0 && eVar2.y >= 0 && ((eVar2.i0 == 8 || (eVar2.t == 0 && eVar2.Y == f2)) && !eVar2.A() && !eVar2.G && c3 != 0 && !eVar2.A())) {
                    f(i3, eVar, cVar, eVar2);
                }
                c2 = c4;
            }
        }
        ?? r17 = c2;
        if (eVar instanceof androidx.constraintlayout.core.widgets.j) {
            return;
        }
        HashSet<androidx.constraintlayout.core.widgets.c> hashSet2 = cVarK2.f9164a;
        if (hashSet2 != null && cVarK2.f9165c) {
            for (androidx.constraintlayout.core.widgets.c cVar9 : hashSet2) {
                androidx.constraintlayout.core.widgets.e eVar3 = cVar9.f9166d;
                int i4 = i2 + 1;
                boolean zA2 = a(eVar3);
                androidx.constraintlayout.core.widgets.c cVar10 = eVar3.K;
                androidx.constraintlayout.core.widgets.c cVar11 = eVar3.M;
                if (eVar3.B() && zA2) {
                    androidx.constraintlayout.core.widgets.f.b0(eVar3, cVar, new b());
                }
                ?? r11 = ((cVar9 == cVar10 && (cVar3 = cVar11.f9168f) != null && cVar3.f9165c) || (cVar9 == cVar11 && (cVar2 = cVar10.f9168f) != null && cVar2.f9165c)) ? r17 == true ? 1 : 0 : 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = eVar3.U[r17 == true ? 1 : 0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zA2) {
                    if (!eVar3.B()) {
                        if (cVar9 == cVar10 && cVar11.f9168f == null) {
                            int iE3 = cVar10.e() + iD2;
                            eVar3.M(iE3, eVar3.m() + iE3);
                            g(i4, eVar3, cVar);
                        } else if (cVar9 == cVar11 && cVar10.f9168f == null) {
                            int iE4 = iD2 - cVar11.e();
                            eVar3.M(iE4 - eVar3.m(), iE4);
                            g(i4, eVar3, cVar);
                        } else if (r11 != 0 && !eVar3.A()) {
                            e(i4, eVar3, cVar);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && eVar3.z >= 0 && eVar3.y >= 0 && (eVar3.i0 == 8 || (eVar3.t == 0 && eVar3.Y == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
                    if (!eVar3.A() && !eVar3.G && r11 != 0 && !eVar3.A()) {
                        f(i4, eVar, cVar, eVar3);
                    }
                }
            }
        }
        androidx.constraintlayout.core.widgets.c cVarK3 = eVar.k(ConstraintAnchor$Type.BASELINE);
        if (cVarK3.f9164a != null && cVarK3.f9165c) {
            int iD3 = cVarK3.d();
            for (androidx.constraintlayout.core.widgets.c cVar12 : cVarK3.f9164a) {
                androidx.constraintlayout.core.widgets.e eVar4 = cVar12.f9166d;
                int i5 = i2 + 1;
                boolean zA3 = a(eVar4);
                androidx.constraintlayout.core.widgets.c cVar13 = eVar4.N;
                if (eVar4.B() && zA3) {
                    androidx.constraintlayout.core.widgets.f.b0(eVar4, cVar, new b());
                }
                if (eVar4.U[r17 == true ? 1 : 0] != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.B()) {
                        if (cVar12 == cVar13) {
                            int iE5 = cVar12.e() + iD3;
                            if (eVar4.F) {
                                int i6 = iE5 - eVar4.c0;
                                int i7 = eVar4.X + i6;
                                eVar4.b0 = i6;
                                eVar4.K.l(i6);
                                eVar4.M.l(i7);
                                cVar13.l(iE5);
                                z = r17 == true ? 1 : 0;
                                eVar4.f9184m = z;
                            } else {
                                z = r17 == true ? 1 : 0;
                            }
                            g(i5, eVar4, cVar);
                        }
                        r17 = z;
                    }
                }
                z = r17 == true ? 1 : 0;
                r17 = z;
            }
        }
        eVar.o = r17;
    }
}

package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.core.widgets.f f9111a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.core.widgets.f f9113d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f9115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f9116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f9117h;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9112c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f9114e = new ArrayList();

    public f(androidx.constraintlayout.core.widgets.f fVar) {
        new ArrayList();
        this.f9115f = null;
        this.f9116g = new b();
        this.f9117h = new ArrayList();
        this.f9111a = fVar;
        this.f9113d = fVar;
    }

    public final void a(g gVar, int i2, ArrayList arrayList, n nVar) {
        s sVar = gVar.f9120d;
        n nVar2 = sVar.f9144c;
        g gVar2 = sVar.f9150i;
        g gVar3 = sVar.f9149h;
        if (nVar2 == null) {
            androidx.constraintlayout.core.widgets.f fVar = this.f9111a;
            if (sVar == fVar.f9175d || sVar == fVar.f9176e) {
                return;
            }
            if (nVar == null) {
                nVar = new n(sVar);
                arrayList.add(nVar);
            }
            sVar.f9144c = nVar;
            nVar.a(sVar);
            for (e eVar : gVar3.f9127k) {
                if (eVar instanceof g) {
                    a((g) eVar, i2, arrayList, nVar);
                }
            }
            for (e eVar2 : gVar2.f9127k) {
                if (eVar2 instanceof g) {
                    a((g) eVar2, i2, arrayList, nVar);
                }
            }
            if (i2 == 1 && (sVar instanceof p)) {
                for (e eVar3 : ((p) sVar).f9135k.f9127k) {
                    if (eVar3 instanceof g) {
                        a((g) eVar3, i2, arrayList, nVar);
                    }
                }
            }
            Iterator it = gVar3.f9128l.iterator();
            while (it.hasNext()) {
                a((g) it.next(), i2, arrayList, nVar);
            }
            Iterator it2 = gVar2.f9128l.iterator();
            while (it2.hasNext()) {
                a((g) it2.next(), i2, arrayList, nVar);
            }
            if (i2 == 1 && (sVar instanceof p)) {
                Iterator it3 = ((p) sVar).f9135k.f9128l.iterator();
                while (it3.hasNext()) {
                    a((g) it3.next(), i2, arrayList, nVar);
                }
            }
        }
    }

    public final void b(androidx.constraintlayout.core.widgets.f fVar) {
        char c2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        Iterator it = fVar.u0.iterator();
        while (it.hasNext()) {
            androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) it.next();
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
            androidx.constraintlayout.core.widgets.c[] cVarArr = eVar.R;
            androidx.constraintlayout.core.widgets.c cVar = eVar.M;
            androidx.constraintlayout.core.widgets.c cVar2 = eVar.K;
            androidx.constraintlayout.core.widgets.c cVar3 = eVar.L;
            androidx.constraintlayout.core.widgets.c cVar4 = eVar.J;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr[1];
            if (eVar.i0 == 8) {
                eVar.f9173a = true;
            } else {
                float f2 = eVar.x;
                if (f2 < 1.0f && constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    eVar.s = 2;
                }
                float f3 = eVar.A;
                if (f3 < 1.0f) {
                    c2 = 0;
                    if (constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        eVar.t = 2;
                    }
                } else {
                    c2 = 0;
                }
                if (eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7 && (constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        eVar.s = 3;
                    } else if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7 && (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        eVar.t = 3;
                    } else if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7 && constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) {
                        if (eVar.s == 0) {
                            eVar.s = 3;
                        }
                        if (eVar.t == 0) {
                            eVar.t = 3;
                        }
                    }
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour8 && eVar.s == 1 && (cVar4.f9168f == null || cVar3.f9168f == null)) {
                    constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour8 && eVar.t == 1 && (cVar2.f9168f == null || cVar.f9168f == null)) {
                    constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                m mVar = eVar.f9175d;
                mVar.f9145d = constraintWidget$DimensionBehaviour5;
                int i2 = eVar.s;
                mVar.f9143a = i2;
                p pVar = eVar.f9176e;
                pVar.f9145d = constraintWidget$DimensionBehaviour6;
                int i3 = eVar.t;
                pVar.f9143a = i3;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                Iterator it2 = it;
                if ((constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour9 || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour9 || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT)) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviour6;
                    int iS = eVar.s();
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour9) {
                        iS = (fVar.s() - cVar4.f9169g) - cVar3.f9169g;
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    int iM = eVar.m();
                    if (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour9) {
                        iM = (fVar.m() - cVar2.f9169g) - cVar.f9169g;
                        constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    f(eVar, constraintWidget$DimensionBehaviour5, iS, constraintWidget$DimensionBehaviour10, iM);
                    eVar.f9175d.f9146e.d(eVar.s());
                    eVar.f9176e.f9146e.d(eVar.m());
                    eVar.f9173a = true;
                } else {
                    if (constraintWidget$DimensionBehaviour5 != constraintWidget$DimensionBehaviour8 || (constraintWidget$DimensionBehaviour6 != (constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour6 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour6;
                    } else if (i2 == 3) {
                        if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour4) {
                            f(eVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour4, 0);
                        }
                        int iM2 = eVar.m();
                        int i4 = (int) ((iM2 * eVar.Y) + 0.5f);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(eVar, constraintWidget$DimensionBehaviour11, i4, constraintWidget$DimensionBehaviour11, iM2);
                        eVar.f9175d.f9146e.d(eVar.s());
                        eVar.f9176e.f9146e.d(eVar.m());
                        eVar.f9173a = true;
                    } else if (i2 == 1) {
                        f(eVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour6, 0);
                        eVar.f9175d.f9146e.f9129m = eVar.s();
                    } else {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour6;
                        if (i2 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = fVar.U[c2];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour13 || constraintWidget$DimensionBehaviour12 == constraintWidget$DimensionBehaviour9) {
                                f(eVar, constraintWidget$DimensionBehaviour13, (int) ((f2 * fVar.s()) + 0.5f), constraintWidget$DimensionBehaviour, eVar.m());
                                eVar.f9175d.f9146e.d(eVar.s());
                                eVar.f9176e.f9146e.d(eVar.m());
                                eVar.f9173a = true;
                            }
                        } else if (cVarArr[c2].f9168f == null || cVarArr[1].f9168f == null) {
                            f(eVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour, 0);
                            eVar.f9175d.f9146e.d(eVar.s());
                            eVar.f9176e.f9146e.d(eVar.m());
                            eVar.f9173a = true;
                        }
                    }
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour8 || (constraintWidget$DimensionBehaviour5 != (constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour5 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour;
                    } else if (i3 == 3) {
                        if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) {
                            f(eVar, constraintWidget$DimensionBehaviour3, 0, constraintWidget$DimensionBehaviour3, 0);
                        }
                        int iS2 = eVar.s();
                        float f4 = eVar.Y;
                        if (eVar.Z == -1) {
                            f4 = 1.0f / f4;
                        }
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(eVar, constraintWidget$DimensionBehaviour14, iS2, constraintWidget$DimensionBehaviour14, (int) ((iS2 * f4) + 0.5f));
                        eVar.f9175d.f9146e.d(eVar.s());
                        eVar.f9176e.f9146e.d(eVar.m());
                        eVar.f9173a = true;
                    } else if (i3 == 1) {
                        f(eVar, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour3, 0);
                        eVar.f9176e.f9146e.f9129m = eVar.m();
                    } else {
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = constraintWidget$DimensionBehaviour5;
                        if (i3 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = fVar.U[1];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = constraintWidget$DimensionBehaviour;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour16 == constraintWidget$DimensionBehaviour18 || constraintWidget$DimensionBehaviour16 == constraintWidget$DimensionBehaviour9) {
                                f(eVar, constraintWidget$DimensionBehaviour15, eVar.s(), constraintWidget$DimensionBehaviour18, (int) ((f3 * fVar.m()) + 0.5f));
                                eVar.f9175d.f9146e.d(eVar.s());
                                eVar.f9176e.f9146e.d(eVar.m());
                                eVar.f9173a = true;
                            } else {
                                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour17;
                                constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour15;
                            }
                        } else {
                            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour15;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = constraintWidget$DimensionBehaviour;
                            if (cVarArr[2].f9168f == null || cVarArr[3].f9168f == null) {
                                f(eVar, constraintWidget$DimensionBehaviour3, 0, constraintWidget$DimensionBehaviour19, 0);
                                eVar.f9175d.f9146e.d(eVar.s());
                                eVar.f9176e.f9146e.d(eVar.m());
                                eVar.f9173a = true;
                            } else {
                                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour19;
                            }
                        }
                    }
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour8) {
                        if (i2 == 1 || i3 == 1) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour20 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            f(eVar, constraintWidget$DimensionBehaviour20, 0, constraintWidget$DimensionBehaviour20, 0);
                            eVar.f9175d.f9146e.f9129m = eVar.s();
                            eVar.f9176e.f9146e.f9129m = eVar.m();
                        } else if (i3 == 2 && i2 == 2) {
                            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = fVar.U;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour21 = constraintWidget$DimensionBehaviourArr2[c2];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour22 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour21 == constraintWidget$DimensionBehaviour22 && constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour22) {
                                f(eVar, constraintWidget$DimensionBehaviour22, (int) ((f2 * fVar.s()) + 0.5f), constraintWidget$DimensionBehaviour22, (int) ((f3 * fVar.m()) + 0.5f));
                                eVar.f9175d.f9146e.d(eVar.s());
                                eVar.f9176e.f9146e.d(eVar.m());
                                eVar.f9173a = true;
                            }
                        }
                    }
                }
                it = it2;
            }
        }
    }

    public final void c() {
        ArrayList<s> arrayList = this.f9114e;
        arrayList.clear();
        androidx.constraintlayout.core.widgets.f fVar = this.f9113d;
        fVar.f9175d.f();
        fVar.f9176e.f();
        arrayList.add(fVar.f9175d);
        arrayList.add(fVar.f9176e);
        HashSet hashSet = null;
        for (androidx.constraintlayout.core.widgets.e eVar : fVar.u0) {
            if (eVar instanceof androidx.constraintlayout.core.widgets.j) {
                arrayList.add(new j((androidx.constraintlayout.core.widgets.j) eVar));
            } else {
                if (eVar.z()) {
                    if (eVar.b == null) {
                        eVar.b = new d(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.b);
                } else {
                    arrayList.add(eVar.f9175d);
                }
                if (eVar.A()) {
                    if (eVar.f9174c == null) {
                        eVar.f9174c = new d(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f9174c);
                } else {
                    arrayList.add(eVar.f9176e);
                }
                if (eVar instanceof androidx.constraintlayout.core.widgets.k) {
                    arrayList.add(new k(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((s) it.next()).f();
        }
        for (s sVar : arrayList) {
            if (sVar.b != fVar) {
                sVar.d();
            }
        }
        ArrayList arrayList2 = this.f9117h;
        arrayList2.clear();
        androidx.constraintlayout.core.widgets.f fVar2 = this.f9111a;
        e(fVar2.f9175d, 0, arrayList2);
        e(fVar2.f9176e, 1, arrayList2);
        this.b = false;
    }

    public final int d(androidx.constraintlayout.core.widgets.f fVar, int i2) {
        ArrayList arrayList = this.f9117h;
        int size = arrayList.size();
        long jMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            jMax = Math.max(jMax, ((n) arrayList.get(i3)).b(fVar, i2));
        }
        return (int) jMax;
    }

    public final void e(s sVar, int i2, ArrayList arrayList) {
        g gVar = sVar.f9149h;
        g gVar2 = sVar.f9150i;
        for (e eVar : gVar.f9127k) {
            if (eVar instanceof g) {
                a((g) eVar, i2, arrayList, null);
            } else if (eVar instanceof s) {
                a(((s) eVar).f9149h, i2, arrayList, null);
            }
        }
        for (e eVar2 : gVar2.f9127k) {
            if (eVar2 instanceof g) {
                a((g) eVar2, i2, arrayList, null);
            } else if (eVar2 instanceof s) {
                a(((s) eVar2).f9150i, i2, arrayList, null);
            }
        }
        if (i2 == 1) {
            for (e eVar3 : ((p) sVar).f9135k.f9127k) {
                if (eVar3 instanceof g) {
                    a((g) eVar3, i2, arrayList, null);
                }
            }
        }
    }

    public final void f(androidx.constraintlayout.core.widgets.e eVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i3) {
        b bVar = this.f9116g;
        bVar.f9100a = constraintWidget$DimensionBehaviour;
        bVar.b = constraintWidget$DimensionBehaviour2;
        bVar.f9101c = i2;
        bVar.f9102d = i3;
        this.f9115f.b(eVar, bVar);
        eVar.S(bVar.f9103e);
        eVar.N(bVar.f9104f);
        eVar.F = bVar.f9106h;
        eVar.K(bVar.f9105g);
    }

    public final void g() {
        f fVar;
        a aVar;
        for (androidx.constraintlayout.core.widgets.e eVar : this.f9111a.u0) {
            if (!eVar.f9173a) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
                boolean z = false;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i2 = eVar.s;
                int i3 = eVar.t;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                boolean z2 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1);
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i3 == 1)) {
                    z = true;
                }
                h hVar = eVar.f9175d.f9146e;
                boolean z3 = hVar.f9126j;
                h hVar2 = eVar.f9176e.f9146e;
                boolean z4 = hVar2.f9126j;
                if (z3 && z4) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                    fVar = this;
                    fVar.f(eVar, constraintWidget$DimensionBehaviour4, hVar.f9123g, constraintWidget$DimensionBehaviour4, hVar2.f9123g);
                    eVar.f9173a = true;
                } else if (z3 && z) {
                    fVar = this;
                    fVar.f(eVar, ConstraintWidget$DimensionBehaviour.FIXED, hVar.f9123g, constraintWidget$DimensionBehaviour3, hVar2.f9123g);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    p pVar = eVar.f9176e;
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour5) {
                        pVar.f9146e.f9129m = eVar.m();
                    } else {
                        pVar.f9146e.d(eVar.m());
                        eVar.f9173a = true;
                    }
                } else {
                    fVar = this;
                    if (z4 && z2) {
                        fVar.f(eVar, constraintWidget$DimensionBehaviour3, hVar.f9123g, ConstraintWidget$DimensionBehaviour.FIXED, hVar2.f9123g);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        m mVar = eVar.f9175d;
                        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour6) {
                            mVar.f9146e.f9129m = eVar.s();
                        } else {
                            mVar.f9146e.d(eVar.s());
                            eVar.f9173a = true;
                        }
                    }
                }
                if (eVar.f9173a && (aVar = eVar.f9176e.f9136l) != null) {
                    aVar.d(eVar.c0);
                }
                this = fVar;
            }
        }
    }
}

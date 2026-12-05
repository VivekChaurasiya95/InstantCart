package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.p;
import androidx.constraintlayout.core.widgets.analyzer.s;
import androidx.work.impl.model.z;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {
    public int B0;
    public int C0;
    public int x0;
    public ArrayList u0 = new ArrayList();
    public com.facebook.applinks.c v0 = new com.facebook.applinks.c(this);
    public androidx.constraintlayout.core.widgets.analyzer.f w0 = new androidx.constraintlayout.core.widgets.analyzer.f(this);
    public androidx.constraintlayout.core.widgets.analyzer.c y0 = null;
    public boolean z0 = false;
    public androidx.constraintlayout.core.c A0 = new androidx.constraintlayout.core.c();
    public int D0 = 0;
    public int E0 = 0;
    public b[] F0 = new b[4];
    public b[] G0 = new b[4];
    public int H0 = 257;
    public boolean I0 = false;
    public boolean J0 = false;
    public WeakReference K0 = null;
    public WeakReference L0 = null;
    public WeakReference M0 = null;
    public WeakReference N0 = null;
    public HashSet O0 = new HashSet();
    public androidx.constraintlayout.core.widgets.analyzer.b P0 = new androidx.constraintlayout.core.widgets.analyzer.b();

    public static void b0(e eVar, androidx.constraintlayout.core.widgets.analyzer.c cVar, androidx.constraintlayout.core.widgets.analyzer.b bVar) {
        int i2;
        int i3;
        if (cVar == null) {
            return;
        }
        int i4 = eVar.i0;
        int[] iArr = eVar.u;
        if (i4 == 8 || (eVar instanceof j) || (eVar instanceof a)) {
            bVar.f9103e = 0;
            bVar.f9104f = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
        bVar.f9100a = constraintWidget$DimensionBehaviourArr[0];
        bVar.b = constraintWidget$DimensionBehaviourArr[1];
        bVar.f9101c = eVar.s();
        bVar.f9102d = eVar.m();
        bVar.f9107i = false;
        bVar.f9108j = 0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = bVar.f9100a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z2 = bVar.b == constraintWidget$DimensionBehaviour2;
        boolean z3 = z && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z4 = z2 && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z && eVar.v(0) && eVar.s == 0 && !z3) {
            bVar.f9100a = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (z2 && eVar.t == 0) {
                bVar.f9100a = ConstraintWidget$DimensionBehaviour.FIXED;
            }
            z = false;
        }
        if (z2 && eVar.v(1) && eVar.t == 0 && !z4) {
            bVar.b = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (z && eVar.s == 0) {
                bVar.b = ConstraintWidget$DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (eVar.C()) {
            bVar.f9100a = ConstraintWidget$DimensionBehaviour.FIXED;
            z = false;
        }
        if (eVar.D()) {
            bVar.b = ConstraintWidget$DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                bVar.f9100a = ConstraintWidget$DimensionBehaviour.FIXED;
            } else if (!z2) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = bVar.b;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                    i3 = bVar.f9102d;
                } else {
                    bVar.f9100a = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    cVar.b(eVar, bVar);
                    i3 = bVar.f9104f;
                }
                bVar.f9100a = constraintWidget$DimensionBehaviour4;
                bVar.f9101c = (int) (eVar.Y * i3);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                bVar.b = ConstraintWidget$DimensionBehaviour.FIXED;
            } else if (!z) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = bVar.f9100a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                    i2 = bVar.f9101c;
                } else {
                    bVar.b = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    cVar.b(eVar, bVar);
                    i2 = bVar.f9103e;
                }
                bVar.b = constraintWidget$DimensionBehaviour6;
                int i5 = eVar.Z;
                float f2 = eVar.Y;
                if (i5 == -1) {
                    bVar.f9102d = (int) (i2 / f2);
                } else {
                    bVar.f9102d = (int) (f2 * i2);
                }
            }
        }
        cVar.b(eVar, bVar);
        eVar.S(bVar.f9103e);
        eVar.N(bVar.f9104f);
        eVar.F = bVar.f9106h;
        eVar.K(bVar.f9105g);
        bVar.f9108j = 0;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void E() {
        this.A0.t();
        this.B0 = 0;
        this.C0 = 0;
        this.u0.clear();
        super.E();
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void H(z zVar) {
        super.H(zVar);
        int size = this.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((e) this.u0.get(i2)).H(zVar);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void T(boolean z, boolean z2) {
        super.T(z, z2);
        int size = this.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((e) this.u0.get(i2)).T(z, z2);
        }
    }

    public final void V(e eVar) {
        this.u0.add(eVar);
        e eVar2 = eVar.V;
        if (eVar2 != null) {
            ((f) eVar2).u0.remove(eVar);
            eVar.E();
        }
        eVar.V = this;
    }

    public final void W(e eVar, int i2) {
        if (i2 == 0) {
            int i3 = this.D0 + 1;
            b[] bVarArr = this.G0;
            if (i3 >= bVarArr.length) {
                this.G0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.G0;
            int i4 = this.D0;
            bVarArr2[i4] = new b(eVar, 0, this.z0);
            this.D0 = i4 + 1;
            return;
        }
        if (i2 == 1) {
            int i5 = this.E0 + 1;
            b[] bVarArr3 = this.F0;
            if (i5 >= bVarArr3.length) {
                this.F0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.F0;
            int i6 = this.E0;
            bVarArr4[i6] = new b(eVar, 1, this.z0);
            this.E0 = i6 + 1;
        }
    }

    public final void X(androidx.constraintlayout.core.c cVar) {
        f fVar;
        androidx.constraintlayout.core.c cVar2;
        HashSet hashSet = this.O0;
        boolean zC0 = c0(64);
        c(cVar, zC0);
        int size = this.u0.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = (e) this.u0.get(i2);
            boolean[] zArr = eVar.T;
            zArr[0] = false;
            zArr[1] = false;
            if (eVar instanceof a) {
                z = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                e eVar2 = (e) this.u0.get(i3);
                if (eVar2 instanceof a) {
                    a aVar = (a) eVar2;
                    for (int i4 = 0; i4 < aVar.v0; i4++) {
                        e eVar3 = aVar.u0[i4];
                        if (aVar.x0 || eVar3.d()) {
                            int i5 = aVar.w0;
                            if (i5 == 0 || i5 == 1) {
                                eVar3.T[0] = true;
                            } else if (i5 == 2 || i5 == 3) {
                                eVar3.T[1] = true;
                            }
                        }
                    }
                }
            }
        }
        hashSet.clear();
        for (int i6 = 0; i6 < size; i6++) {
            e eVar4 = (e) this.u0.get(i6);
            eVar4.getClass();
            boolean z2 = eVar4 instanceof n;
            if (z2 || (eVar4 instanceof j)) {
                if (z2) {
                    hashSet.add(eVar4);
                } else {
                    eVar4.c(cVar, zC0);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                n nVar = (n) ((e) it.next());
                for (int i7 = 0; i7 < nVar.v0; i7++) {
                    if (hashSet.contains(nVar.u0[i7])) {
                        nVar.c(cVar, zC0);
                        hashSet.remove(nVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).c(cVar, zC0);
                }
                hashSet.clear();
            }
        }
        if (androidx.constraintlayout.core.c.q) {
            HashSet<e> hashSet2 = new HashSet();
            for (int i8 = 0; i8 < size; i8++) {
                e eVar5 = (e) this.u0.get(i8);
                eVar5.getClass();
                if (!(eVar5 instanceof n) && !(eVar5 instanceof j)) {
                    hashSet2.add(eVar5);
                }
            }
            fVar = this;
            cVar2 = cVar;
            fVar.b(this, cVar2, hashSet2, this.U[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar6 : hashSet2) {
                l.a(fVar, cVar2, eVar6);
                eVar6.c(cVar2, zC0);
            }
        } else {
            fVar = this;
            cVar2 = cVar;
            for (int i9 = 0; i9 < size; i9++) {
                e eVar7 = (e) fVar.u0.get(i9);
                if (eVar7 instanceof f) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar7.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        eVar7.O(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        eVar7.Q(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    eVar7.c(cVar2, zC0);
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        eVar7.O(constraintWidget$DimensionBehaviour);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        eVar7.Q(constraintWidget$DimensionBehaviour2);
                    }
                } else {
                    l.a(fVar, cVar2, eVar7);
                    if (!(eVar7 instanceof n) && !(eVar7 instanceof j)) {
                        eVar7.c(cVar2, zC0);
                    }
                }
            }
        }
        if (fVar.D0 > 0) {
            o.m(fVar, cVar2, null, 0);
        }
        if (fVar.E0 > 0) {
            o.m(fVar, cVar2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    public final boolean Y(int i2, boolean z) {
        boolean z2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        androidx.constraintlayout.core.widgets.analyzer.f fVar = this.w0;
        ArrayList<s> arrayList = fVar.f9114e;
        f fVar2 = fVar.f9111a;
        boolean z3 = false;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL = fVar2.l(0);
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL2 = fVar2.l(1);
        int iT = fVar2.t();
        int iU = fVar2.u();
        if (z && (constraintWidget$DimensionBehaviourL == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviourL2 == constraintWidget$DimensionBehaviour)) {
            for (s sVar : arrayList) {
                if (sVar.f9147f == i2 && !sVar.k()) {
                    z = false;
                    break;
                }
            }
            if (i2 == 0) {
                if (z && constraintWidget$DimensionBehaviourL == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                    fVar2.O(ConstraintWidget$DimensionBehaviour.FIXED);
                    fVar2.S(fVar.d(fVar2, 0));
                    fVar2.f9175d.f9146e.d(fVar2.s());
                }
            } else if (z && constraintWidget$DimensionBehaviourL2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                fVar2.Q(ConstraintWidget$DimensionBehaviour.FIXED);
                fVar2.N(fVar.d(fVar2, 1));
                fVar2.f9176e.f9146e.d(fVar2.m());
            }
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = fVar2.U;
        if (i2 == 0) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
            if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iS = fVar2.s() + iT;
                fVar2.f9175d.f9150i.d(iS);
                fVar2.f9175d.f9146e.d(iS - iT);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[1];
            if (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iM = fVar2.m() + iU;
                fVar2.f9176e.f9150i.d(iM);
                fVar2.f9176e.f9146e.d(iM - iU);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        fVar.g();
        for (s sVar2 : arrayList) {
            if (sVar2.f9147f == i2 && (sVar2.b != fVar2 || sVar2.f9148g)) {
                sVar2.e();
            }
        }
        for (s sVar3 : arrayList) {
            if (sVar3.f9147f == i2 && (z2 || sVar3.b != fVar2)) {
                if (!sVar3.f9149h.f9126j || !sVar3.f9150i.f9126j || (!(sVar3 instanceof androidx.constraintlayout.core.widgets.analyzer.d) && !sVar3.f9146e.f9126j)) {
                    fVar2.O(constraintWidget$DimensionBehaviourL);
                    fVar2.Q(constraintWidget$DimensionBehaviourL2);
                    return z3;
                }
            }
        }
        z3 = true;
        fVar2.O(constraintWidget$DimensionBehaviourL);
        fVar2.Q(constraintWidget$DimensionBehaviourL2);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:244:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:246:0x040e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0428  */
    /* JADX WARN: Code duplicated, block: B:253:0x0434  */
    /* JADX WARN: Code duplicated, block: B:255:0x043d A[LOOP:14: B:254:0x043b->B:255:0x043d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:264:0x045b A[LOOP:13: B:263:0x0459->B:264:0x045b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x0491  */
    /* JADX WARN: Code duplicated, block: B:269:0x0497  */
    /* JADX WARN: Code duplicated, block: B:276:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:279:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:280:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:282:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:287:0x0504  */
    /* JADX WARN: Code duplicated, block: B:294:0x052f A[PHI: r13 r14
  0x052f: PHI (r13v6 ??) = (r13v5 ??), (r13v8 ??), (r13v8 ??), (r13v8 ??) binds: [B:281:0x04f0, B:289:0x0515, B:290:0x0517, B:292:0x051d] A[DONT_GENERATE, DONT_INLINE]
  0x052f: PHI (r14v9 boolean) = (r14v8 boolean), (r14v13 boolean), (r14v13 boolean), (r14v13 boolean) binds: [B:281:0x04f0, B:289:0x0515, B:290:0x0517, B:292:0x051d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:296:0x0533  */
    /* JADX WARN: Code duplicated, block: B:357:0x0534 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r26v0, types: [androidx.constraintlayout.core.widgets.e, androidx.constraintlayout.core.widgets.f] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    public final void Z() {
        c cVar;
        int i2;
        int i3;
        boolean z;
        char c2;
        boolean z2;
        boolean z3;
        boolean[] zArr;
        boolean[] zArr2;
        int i4;
        boolean z4;
        int iMax;
        boolean z5;
        ?? r13;
        int iMax2;
        ?? r9;
        boolean z6;
        ?? r14;
        int i5;
        boolean z7;
        ?? r15;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        int i6;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        boolean zC0;
        int size;
        int i7;
        boolean z8;
        e eVar;
        boolean z9;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        int i8;
        c cVar2;
        androidx.constraintlayout.core.c cVar3 = this.A0;
        this.a0 = 0;
        this.b0 = 0;
        this.I0 = false;
        this.J0 = false;
        int size2 = this.u0.size();
        int iMax7 = Math.max(0, s());
        int iMax8 = Math.max(0, m());
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr[1];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr[0];
        int i9 = this.x0;
        c cVar4 = this.K;
        c cVar5 = this.J;
        if (i9 == 0 && l.b(this.H0, 1)) {
            androidx.constraintlayout.core.widgets.analyzer.c cVar6 = this.y0;
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviourArr2[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviourArr2[1];
            G();
            ArrayList arrayList = this.u0;
            int size3 = arrayList.size();
            for (int i10 = 0; i10 < size3; i10++) {
                ((e) arrayList.get(i10)).G();
            }
            boolean z10 = this.z0;
            if (constraintWidget$DimensionBehaviour7 == ConstraintWidget$DimensionBehaviour.FIXED) {
                L(0, s());
            } else {
                cVar5.l(0);
                this.a0 = 0;
            }
            boolean z11 = false;
            int i11 = 0;
            boolean z12 = false;
            while (i11 < size3) {
                boolean z13 = z11;
                e eVar2 = (e) arrayList.get(i11);
                int i12 = i11;
                if (eVar2 instanceof j) {
                    j jVar = (j) eVar2;
                    cVar2 = cVar5;
                    if (jVar.y0 == 1) {
                        int i13 = jVar.v0;
                        if (i13 != -1) {
                            jVar.V(i13);
                        } else if (jVar.w0 != -1 && C()) {
                            jVar.V(s() - jVar.w0);
                        } else if (C()) {
                            jVar.V((int) ((jVar.u0 * s()) + 0.5f));
                        }
                        z13 = true;
                    }
                } else {
                    cVar2 = cVar5;
                    if ((eVar2 instanceof a) && ((a) eVar2).Z() == 0) {
                        z11 = z13;
                        z12 = true;
                    }
                    i11 = i12 + 1;
                    cVar5 = cVar2;
                }
                z11 = z13;
                i11 = i12 + 1;
                cVar5 = cVar2;
            }
            cVar = cVar5;
            if (z11) {
                for (int i14 = 0; i14 < size3; i14 = i8 + 1) {
                    e eVar3 = (e) arrayList.get(i14);
                    if (eVar3 instanceof j) {
                        j jVar2 = (j) eVar3;
                        i8 = i14;
                        if (jVar2.y0 == 1) {
                            androidx.constraintlayout.core.widgets.analyzer.i.b(0, jVar2, cVar6, z10);
                        }
                    } else {
                        i8 = i14;
                    }
                }
            }
            androidx.constraintlayout.core.widgets.analyzer.i.b(0, this, cVar6, z10);
            if (z12) {
                for (int i15 = 0; i15 < size3; i15++) {
                    e eVar4 = (e) arrayList.get(i15);
                    if (eVar4 instanceof a) {
                        a aVar = (a) eVar4;
                        if (aVar.Z() == 0 && aVar.Y()) {
                            androidx.constraintlayout.core.widgets.analyzer.i.b(1, aVar, cVar6, z10);
                        }
                    }
                }
            }
            if (constraintWidget$DimensionBehaviour8 == ConstraintWidget$DimensionBehaviour.FIXED) {
                M(0, m());
            } else {
                cVar4.l(0);
                this.b0 = 0;
            }
            int i16 = 0;
            boolean z14 = false;
            boolean z15 = false;
            while (i16 < size3) {
                e eVar5 = (e) arrayList.get(i16);
                int i17 = i16;
                if (eVar5 instanceof j) {
                    j jVar3 = (j) eVar5;
                    if (jVar3.y0 == 0) {
                        int i18 = jVar3.v0;
                        if (i18 != -1) {
                            jVar3.V(i18);
                        } else if (jVar3.w0 != -1 && D()) {
                            jVar3.V(m() - jVar3.w0);
                        } else if (D()) {
                            jVar3.V((int) ((jVar3.u0 * m()) + 0.5f));
                        }
                        z14 = true;
                    }
                } else if ((eVar5 instanceof a) && ((a) eVar5).Z() == 1) {
                    z15 = true;
                }
                i16 = i17 + 1;
            }
            if (z14) {
                for (int i19 = 0; i19 < size3; i19++) {
                    e eVar6 = (e) arrayList.get(i19);
                    if (eVar6 instanceof j) {
                        j jVar4 = (j) eVar6;
                        if (jVar4.y0 == 0) {
                            androidx.constraintlayout.core.widgets.analyzer.i.g(1, jVar4, cVar6);
                        }
                    }
                }
            }
            androidx.constraintlayout.core.widgets.analyzer.i.g(0, this, cVar6);
            if (z15) {
                for (int i20 = 0; i20 < size3; i20++) {
                    e eVar7 = (e) arrayList.get(i20);
                    if (eVar7 instanceof a) {
                        a aVar2 = (a) eVar7;
                        if (aVar2.Z() == 1 && aVar2.Y()) {
                            androidx.constraintlayout.core.widgets.analyzer.i.g(1, aVar2, cVar6);
                        }
                    }
                }
            }
            for (int i21 = 0; i21 < size3; i21++) {
                e eVar8 = (e) arrayList.get(i21);
                if (eVar8.B() && androidx.constraintlayout.core.widgets.analyzer.i.a(eVar8)) {
                    b0(eVar8, cVar6, androidx.constraintlayout.core.widgets.analyzer.i.f9130a);
                    if (!(eVar8 instanceof j)) {
                        androidx.constraintlayout.core.widgets.analyzer.i.b(0, eVar8, cVar6, z10);
                        androidx.constraintlayout.core.widgets.analyzer.i.g(0, eVar8, cVar6);
                    } else if (((j) eVar8).y0 == 0) {
                        androidx.constraintlayout.core.widgets.analyzer.i.g(0, eVar8, cVar6);
                    } else {
                        androidx.constraintlayout.core.widgets.analyzer.i.b(0, eVar8, cVar6, z10);
                    }
                }
            }
            for (int i22 = 0; i22 < size2; i22++) {
                e eVar9 = (e) this.u0.get(i22);
                if (eVar9.B() && !(eVar9 instanceof j) && !(eVar9 instanceof a) && !(eVar9 instanceof n) && !eVar9.G) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL = eVar9.l(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL2 = eVar9.l(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviourL != constraintWidget$DimensionBehaviour9 || eVar9.s == 1 || constraintWidget$DimensionBehaviourL2 != constraintWidget$DimensionBehaviour9 || eVar9.t == 1) {
                        b0(eVar9, this.y0, new androidx.constraintlayout.core.widgets.analyzer.b());
                    }
                }
            }
        } else {
            cVar = cVar5;
        }
        if (size2 <= 2 || !((constraintWidget$DimensionBehaviour6 == (constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4) && l.b(this.H0, 1024) && in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.O(this, this.y0))) {
            i2 = iMax8;
            i3 = iMax7;
            z = false;
        } else {
            if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour4) {
                if (iMax7 >= s() || iMax7 <= 0) {
                    iMax7 = s();
                } else {
                    S(iMax7);
                    this.I0 = true;
                }
            }
            if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4) {
                if (iMax8 >= m() || iMax8 <= 0) {
                    iMax8 = m();
                } else {
                    N(iMax8);
                    this.J0 = true;
                }
            }
            i2 = iMax8;
            i3 = iMax7;
            z = true;
        }
        boolean z16 = c0(64) || c0(128);
        cVar3.getClass();
        cVar3.f8982h = false;
        if (this.H0 == 0 || !z16) {
            c2 = 1;
        } else {
            c2 = 1;
            cVar3.f8982h = true;
        }
        ArrayList arrayList2 = this.u0;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviourArr3[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        boolean z17 = constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour11 || constraintWidget$DimensionBehaviourArr3[c2] == constraintWidget$DimensionBehaviour11;
        this.D0 = 0;
        this.E0 = 0;
        for (int i23 = 0; i23 < size2; i23++) {
            e eVar10 = (e) this.u0.get(i23);
            if (eVar10 instanceof f) {
                ((f) eVar10).Z();
            }
        }
        boolean zC1 = c0(64);
        ?? r16 = z;
        int i24 = 0;
        boolean z18 = true;
        while (z18) {
            int i25 = i24 + 1;
            try {
                cVar3.t();
                this.D0 = 0;
                this.E0 = 0;
                i(cVar3);
                for (int i26 = 0; i26 < size2; i26++) {
                    ((e) this.u0.get(i26)).i(cVar3);
                }
                X(cVar3);
                try {
                    WeakReference weakReference = this.K0;
                    if (weakReference == null || weakReference.get() == null) {
                        z2 = z17;
                    } else {
                        z2 = z17;
                        try {
                            cVar3.f(cVar3.k((c) this.K0.get()), cVar3.k(cVar4), 0, 5);
                            this.K0 = null;
                        } catch (Exception e2) {
                            e = e2;
                            z9 = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            z3 = z9;
                            zArr = l.f9198a;
                            if (z3) {
                                zArr[2] = false;
                                zC0 = c0(64);
                                U(cVar3, zC0);
                                size = this.u0.size();
                                i7 = 0;
                                z8 = false;
                                while (i7 < size) {
                                    boolean[] zArr3 = zArr;
                                    eVar = (e) this.u0.get(i7);
                                    eVar.U(cVar3, zC0);
                                    int i27 = i7;
                                    boolean z19 = zC0;
                                    if (eVar.f9179h == -1) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    i7 = i27 + 1;
                                    zArr = zArr3;
                                    zC0 = z19;
                                    z8 = z8;
                                }
                                zArr2 = zArr;
                                z4 = z8;
                            } else {
                                zArr2 = zArr;
                                U(cVar3, zC1);
                                for (i4 = 0; i4 < size2; i4++) {
                                    ((e) this.u0.get(i4)).U(cVar3, zC1);
                                }
                                z4 = false;
                            }
                            if (z2) {
                                iMax3 = 0;
                                iMax4 = 0;
                                for (i6 = 0; i6 < size2; i6++) {
                                    e eVar11 = (e) this.u0.get(i6);
                                    iMax4 = Math.max(iMax4, eVar11.s() + eVar11.a0);
                                    iMax3 = Math.max(iMax3, eVar11.m() + eVar11.b0);
                                }
                                iMax5 = Math.max(this.d0, iMax4);
                                iMax6 = Math.max(this.e0, iMax3);
                                constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                r16 = r16;
                                z4 = z4;
                                if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour3) {
                                    r16 = r16;
                                    z4 = z4;
                                    if (s() < iMax5) {
                                        S(iMax5);
                                        this.U[0] = constraintWidget$DimensionBehaviour3;
                                        r16 = 1;
                                        z4 = true;
                                    }
                                }
                                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) {
                                    N(iMax6);
                                    this.U[1] = constraintWidget$DimensionBehaviour3;
                                    r16 = 1;
                                    z4 = true;
                                }
                            }
                            iMax = Math.max(this.d0, s());
                            r13 = r16;
                            z5 = z4;
                            if (iMax > s()) {
                                S(iMax);
                                this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                r13 = 1;
                                z5 = true;
                            }
                            iMax2 = Math.max(this.e0, m());
                            if (iMax2 > m()) {
                                N(iMax2);
                                r9 = 1;
                                this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                r14 = 1;
                                z6 = true;
                            } else {
                                r9 = 1;
                                r14 = r13;
                                z6 = z5;
                            }
                            if (r14 == 0) {
                                constraintWidget$DimensionBehaviour = this.U[0];
                                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                r14 = r14;
                                r14 = r14;
                                z6 = z6;
                                z6 = z6;
                                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                                    r14 = r14;
                                    z6 = z6;
                                    if (s() > i3) {
                                        this.I0 = r9;
                                        this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                        S(i3);
                                        ?? r17 = r9;
                                        z6 = r17 == true ? 1 : 0;
                                        r14 = r17;
                                    }
                                }
                                if (this.U[r9] == constraintWidget$DimensionBehaviour2) {
                                    i5 = 8;
                                    r15 = r14;
                                    z7 = z6;
                                } else {
                                    i5 = 8;
                                    r15 = r14;
                                    z7 = z6;
                                }
                            } else {
                                i5 = 8;
                                r15 = r14;
                                z7 = z6;
                            }
                            if (i25 > i5) {
                                z7 = false;
                            }
                            i24 = i25;
                            cVar4 = cVar4;
                            z17 = z2;
                            r16 = r15;
                            z18 = z7;
                        }
                    }
                    WeakReference weakReference2 = this.M0;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        cVar3.f(cVar3.k(this.M), cVar3.k((c) this.M0.get()), 0, 5);
                        this.M0 = null;
                    }
                    WeakReference weakReference3 = this.L0;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        c cVar7 = cVar;
                        try {
                            cVar = cVar7;
                            cVar3.f(cVar3.k((c) this.L0.get()), cVar3.k(cVar7), 0, 5);
                            this.L0 = null;
                        } catch (Exception e3) {
                            e = e3;
                            cVar = cVar7;
                            z9 = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            z3 = z9;
                        }
                    }
                    WeakReference weakReference4 = this.N0;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        cVar3.f(cVar3.k(this.L), cVar3.k((c) this.N0.get()), 0, 5);
                        this.N0 = null;
                    }
                    cVar3.p();
                    z3 = true;
                } catch (Exception e4) {
                    e = e4;
                    z2 = z17;
                }
            } catch (Exception e5) {
                e = e5;
                z2 = z17;
                z9 = z18;
            }
            zArr = l.f9198a;
            if (z3) {
                zArr[2] = false;
                zC0 = c0(64);
                U(cVar3, zC0);
                size = this.u0.size();
                i7 = 0;
                z8 = false;
                while (i7 < size) {
                    boolean[] zArr4 = zArr;
                    eVar = (e) this.u0.get(i7);
                    eVar.U(cVar3, zC0);
                    int i28 = i7;
                    boolean z110 = zC0;
                    if (eVar.f9179h == -1 || eVar.f9180i != -1) {
                        z8 = true;
                    }
                    i7 = i28 + 1;
                    zArr = zArr4;
                    zC0 = z110;
                    z8 = z8;
                }
                zArr2 = zArr;
                z4 = z8;
            } else {
                zArr2 = zArr;
                U(cVar3, zC1);
                while (i4 < size2) {
                    ((e) this.u0.get(i4)).U(cVar3, zC1);
                }
                z4 = false;
            }
            if (z2 && i25 < 8 && zArr2[2]) {
                iMax3 = 0;
                iMax4 = 0;
                while (i6 < size2) {
                    e eVar12 = (e) this.u0.get(i6);
                    iMax4 = Math.max(iMax4, eVar12.s() + eVar12.a0);
                    iMax3 = Math.max(iMax3, eVar12.m() + eVar12.b0);
                }
                iMax5 = Math.max(this.d0, iMax4);
                iMax6 = Math.max(this.e0, iMax3);
                constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                r16 = r16;
                z4 = z4;
                if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour3) {
                    r16 = r16;
                    z4 = z4;
                    if (s() < iMax5) {
                        S(iMax5);
                        this.U[0] = constraintWidget$DimensionBehaviour3;
                        r16 = 1;
                        z4 = true;
                    }
                }
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3 && m() < iMax6) {
                    N(iMax6);
                    this.U[1] = constraintWidget$DimensionBehaviour3;
                    r16 = 1;
                    z4 = true;
                }
            }
            iMax = Math.max(this.d0, s());
            r13 = r16;
            z5 = z4;
            if (iMax > s()) {
                S(iMax);
                this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                r13 = 1;
                z5 = true;
            }
            iMax2 = Math.max(this.e0, m());
            if (iMax2 > m()) {
                N(iMax2);
                r9 = 1;
                this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                r14 = 1;
                z6 = true;
            } else {
                r9 = 1;
                r14 = r13;
                z6 = z5;
            }
            if (r14 == 0) {
                constraintWidget$DimensionBehaviour = this.U[0];
                constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                r14 = r14;
                r14 = r14;
                z6 = z6;
                z6 = z6;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && i3 > 0) {
                    r14 = r14;
                    z6 = z6;
                    if (s() > i3) {
                        this.I0 = r9;
                        this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                        S(i3);
                        ?? r18 = r9;
                        z6 = r18 == true ? 1 : 0;
                        r14 = r18;
                    }
                }
                if (this.U[r9] == constraintWidget$DimensionBehaviour2 || i2 <= 0 || m() <= i2) {
                    i5 = 8;
                    r15 = r14;
                    z7 = z6;
                } else {
                    this.J0 = r9;
                    this.U[r9] = ConstraintWidget$DimensionBehaviour.FIXED;
                    N(i2);
                    i5 = 8;
                    r15 = 1;
                    z7 = true;
                }
            } else {
                i5 = 8;
                r15 = r14;
                z7 = z6;
            }
            if (i25 > i5) {
                z7 = false;
            }
            i24 = i25;
            cVar4 = cVar4;
            z17 = z2;
            r16 = r15;
            z18 = z7;
        }
        this.u0 = arrayList2;
        if (r16 != 0) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr4 = this.U;
            constraintWidget$DimensionBehaviourArr4[0] = constraintWidget$DimensionBehaviour6;
            constraintWidget$DimensionBehaviourArr4[1] = constraintWidget$DimensionBehaviour5;
        }
        H(cVar3.f8987m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        androidx.constraintlayout.core.widgets.analyzer.c cVar;
        int i14;
        boolean zY;
        int i15;
        int i16;
        ArrayList arrayList;
        int i17;
        androidx.constraintlayout.core.widgets.analyzer.c cVar2;
        int i18;
        androidx.constraintlayout.core.widgets.analyzer.c cVar3;
        int i19;
        int i20;
        androidx.constraintlayout.core.widgets.analyzer.m mVar;
        p pVar;
        boolean z;
        int i21;
        int i22;
        int i23;
        boolean z2;
        boolean z3;
        this.B0 = i7;
        this.C0 = i8;
        com.facebook.applinks.c cVar4 = this.v0;
        f fVar = (f) cVar4.f16242d;
        ArrayList arrayList2 = (ArrayList) cVar4.b;
        androidx.constraintlayout.core.widgets.analyzer.c cVar5 = this.y0;
        androidx.constraintlayout.core.widgets.analyzer.f fVar2 = this.w0;
        int size = this.u0.size();
        int iS = s();
        int iM = m();
        boolean zB = l.b(i2, 128);
        int i24 = (zB || l.b(i2, 64)) ? 1 : 0;
        if (i24 != 0) {
            int i25 = 0;
            while (true) {
                if (i25 < size) {
                    i10 = 0;
                    e eVar = (e) this.u0.get(i25);
                    i11 = 1;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar.U;
                    int i26 = i24;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    i9 = size;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z4 = (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) && (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) && eVar.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if ((eVar.z() && z4) || ((eVar.A() && z4) || (eVar instanceof n) || eVar.z() || eVar.A())) {
                        i12 = 0;
                    } else {
                        i25++;
                        i24 = i26;
                        size = i9;
                    }
                } else {
                    i9 = size;
                    i10 = 0;
                    i11 = 1;
                    i12 = i24;
                }
            }
        } else {
            i9 = size;
            i10 = 0;
            i11 = 1;
            i12 = i24;
        }
        int i27 = i12 & (((i3 == 1073741824 && i5 == 1073741824) || zB) ? i11 : i10);
        if (i27 != 0) {
            int iMin = Math.min(this.D[i10], i4);
            int iMin2 = Math.min(this.D[i11], i6);
            if (i3 != 1073741824 || s() == iMin) {
                z = i11;
            } else {
                S(iMin);
                boolean z5 = i11;
                fVar2.b = z5;
                z = z5;
            }
            if (i5 == 1073741824 && m() != iMin2) {
                N(iMin2);
                fVar2.b = z;
            }
            if (i3 == 1073741824 && i5 == 1073741824) {
                ArrayList<s> arrayList3 = fVar2.f9114e;
                f fVar3 = fVar2.f9111a;
                if (fVar2.b || fVar2.f9112c) {
                    for (e eVar2 : fVar3.u0) {
                        eVar2.j();
                        eVar2.f9173a = i10;
                        eVar2.f9175d.n();
                        eVar2.f9176e.m();
                        i27 = i27;
                        i10 = 0;
                    }
                    i13 = i27;
                    fVar3.j();
                    i23 = 0;
                    fVar3.f9173a = false;
                    fVar3.f9175d.n();
                    fVar3.f9176e.m();
                    fVar2.f9112c = false;
                } else {
                    i13 = i27;
                    i23 = i10;
                }
                fVar2.b(fVar2.f9113d);
                fVar3.a0 = i23;
                fVar3.b0 = i23;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL = fVar3.l(i23);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL2 = fVar3.l(1);
                if (fVar2.b) {
                    fVar2.c();
                }
                int iT = fVar3.t();
                int iU = fVar3.u();
                cVar = cVar5;
                fVar3.f9175d.f9149h.d(iT);
                fVar3.f9176e.f9149h.d(iU);
                fVar2.g();
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviourL == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviourL2 == constraintWidget$DimensionBehaviour3) {
                    if (zB) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (!((s) it.next()).k()) {
                                zB = false;
                                break;
                            }
                        }
                    }
                    if (zB && constraintWidget$DimensionBehaviourL == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        fVar3.O(ConstraintWidget$DimensionBehaviour.FIXED);
                        fVar3.S(fVar2.d(fVar3, 0));
                        fVar3.f9175d.f9146e.d(fVar3.s());
                    }
                    if (zB && constraintWidget$DimensionBehaviourL2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        fVar3.Q(ConstraintWidget$DimensionBehaviour.FIXED);
                        fVar3.N(fVar2.d(fVar3, 1));
                        fVar3.f9176e.f9146e.d(fVar3.m());
                    }
                } else {
                    iT = iT;
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = fVar3.U[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                    int iS2 = fVar3.s() + iT;
                    fVar3.f9175d.f9150i.d(iS2);
                    fVar3.f9175d.f9146e.d(iS2 - iT);
                    fVar2.g();
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = fVar3.U[1];
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                        int iM2 = fVar3.m() + iU;
                        fVar3.f9176e.f9150i.d(iM2);
                        fVar3.f9176e.f9146e.d(iM2 - iU);
                    }
                    fVar2.g();
                    z2 = true;
                } else {
                    z2 = false;
                }
                for (s sVar : arrayList3) {
                    if (sVar.b != fVar3 || sVar.f9148g) {
                        sVar.e();
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z3 = true;
                        break;
                    }
                    s sVar2 = (s) it2.next();
                    if (z2 || sVar2.b != fVar3) {
                        if (!sVar2.f9149h.f9126j || ((!sVar2.f9150i.f9126j && !(sVar2 instanceof androidx.constraintlayout.core.widgets.analyzer.j)) || (!sVar2.f9146e.f9126j && !(sVar2 instanceof androidx.constraintlayout.core.widgets.analyzer.d) && !(sVar2 instanceof androidx.constraintlayout.core.widgets.analyzer.j)))) {
                            z3 = false;
                            break;
                        }
                    }
                }
                fVar3.O(constraintWidget$DimensionBehaviourL);
                fVar3.Q(constraintWidget$DimensionBehaviourL2);
                zY = z3;
                i22 = 1073741824;
                i14 = 2;
            } else {
                i13 = i27;
                cVar = cVar5;
                f fVar4 = fVar2.f9111a;
                if (fVar2.b) {
                    for (e eVar3 : fVar4.u0) {
                        eVar3.j();
                        eVar3.f9173a = false;
                        androidx.constraintlayout.core.widgets.analyzer.m mVar2 = eVar3.f9175d;
                        mVar2.f9146e.f9126j = false;
                        mVar2.f9148g = false;
                        mVar2.n();
                        p pVar2 = eVar3.f9176e;
                        pVar2.f9146e.f9126j = false;
                        pVar2.f9148g = false;
                        pVar2.m();
                    }
                    i21 = 0;
                    fVar4.j();
                    fVar4.f9173a = false;
                    androidx.constraintlayout.core.widgets.analyzer.m mVar3 = fVar4.f9175d;
                    mVar3.f9146e.f9126j = false;
                    mVar3.f9148g = false;
                    mVar3.n();
                    p pVar3 = fVar4.f9176e;
                    pVar3.f9146e.f9126j = false;
                    pVar3.f9148g = false;
                    pVar3.m();
                    fVar2.c();
                } else {
                    i21 = 0;
                }
                fVar2.b(fVar2.f9113d);
                fVar4.a0 = i21;
                fVar4.b0 = i21;
                fVar4.f9175d.f9149h.d(i21);
                fVar4.f9176e.f9149h.d(i21);
                i22 = 1073741824;
                if (i3 == 1073741824) {
                    zY = Y(i21, zB);
                    i14 = 1;
                } else {
                    i14 = 0;
                    zY = true;
                }
                if (i5 == 1073741824) {
                    zY &= Y(1, zB);
                    i14++;
                }
            }
            if (zY) {
                T(i3 == i22, i5 == i22);
            }
        } else {
            i13 = i27;
            cVar = cVar5;
            i14 = 0;
            zY = false;
        }
        if (zY && i14 == 2) {
            return;
        }
        int i28 = this.H0;
        if (i9 > 0) {
            boolean zC0 = c0(64);
            androidx.constraintlayout.core.widgets.analyzer.c cVar6 = this.y0;
            int i29 = 0;
            for (int size2 = this.u0.size(); i29 < size2; size2 = i20) {
                e eVar4 = (e) this.u0.get(i29);
                if ((eVar4 instanceof j) || (eVar4 instanceof a) || eVar4.G || (zC0 && (mVar = eVar4.f9175d) != null && (pVar = eVar4.f9176e) != null && mVar.f9146e.f9126j && pVar.f9146e.f9126j)) {
                    i20 = size2;
                } else {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL3 = eVar4.l(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourL4 = eVar4.l(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    i20 = size2;
                    boolean z6 = constraintWidget$DimensionBehaviourL3 == constraintWidget$DimensionBehaviour7 && eVar4.s != 1 && constraintWidget$DimensionBehaviourL4 == constraintWidget$DimensionBehaviour7 && eVar4.t != 1;
                    if (!z6 && c0(1) && !(eVar4 instanceof n)) {
                        if (constraintWidget$DimensionBehaviourL3 == constraintWidget$DimensionBehaviour7 && eVar4.s == 0 && constraintWidget$DimensionBehaviourL4 != constraintWidget$DimensionBehaviour7 && !eVar4.z()) {
                            z6 = true;
                        }
                        if (constraintWidget$DimensionBehaviourL4 == constraintWidget$DimensionBehaviour7 && eVar4.t == 0 && constraintWidget$DimensionBehaviourL3 != constraintWidget$DimensionBehaviour7 && !eVar4.z()) {
                            z6 = true;
                        }
                        if ((constraintWidget$DimensionBehaviourL3 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviourL4 == constraintWidget$DimensionBehaviour7) && eVar4.Y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            z6 = true;
                        }
                    }
                    if (!z6) {
                        cVar4.i(0, eVar4, cVar6);
                    }
                    i29++;
                }
                i29++;
            }
            i15 = 0;
            cVar6.a();
        } else {
            i15 = 0;
        }
        cVar4.o(this);
        int size3 = arrayList2.size();
        if (i9 > 0) {
            cVar4.j(this, i15, iS, iM);
        }
        if (size3 > 0) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviourArr2[i15];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            int i30 = constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour9 ? 1 : i15;
            int i31 = constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour9 ? 1 : i15;
            int iMax = Math.max(s(), fVar.d0);
            int iMax2 = Math.max(m(), fVar.e0);
            int iMax3 = iMax;
            int i32 = i15;
            int i33 = i32;
            while (i32 < size3) {
                e eVar5 = (e) arrayList2.get(i32);
                if (eVar5 instanceof n) {
                    int iS3 = eVar5.s();
                    int iM3 = eVar5.m();
                    i18 = i31;
                    cVar3 = cVar;
                    int i34 = i33 | (cVar4.i(1, eVar5, cVar3) ? 1 : 0);
                    int iS4 = eVar5.s();
                    int iM4 = eVar5.m();
                    if (iS4 != iS3) {
                        eVar5.S(iS4);
                        if (i30 != 0 && eVar5.t() + eVar5.W > iMax3) {
                            iMax3 = Math.max(iMax3, eVar5.k(ConstraintAnchor$Type.RIGHT).e() + eVar5.t() + eVar5.W);
                        }
                        i19 = 1;
                    } else {
                        i19 = i34;
                    }
                    if (iM4 != iM3) {
                        eVar5.N(iM4);
                        if (i18 != 0 && eVar5.u() + eVar5.X > iMax2) {
                            iMax2 = Math.max(iMax2, eVar5.k(ConstraintAnchor$Type.BOTTOM).e() + eVar5.u() + eVar5.X);
                        }
                        i19 = 1;
                    }
                    i33 = (((n) eVar5).C0 ? 1 : 0) | i19;
                } else {
                    i18 = i31;
                    cVar3 = cVar;
                }
                i32++;
                cVar = cVar3;
                i31 = i18;
            }
            int i35 = i31;
            int i36 = 0;
            while (true) {
                androidx.constraintlayout.core.widgets.analyzer.c cVar7 = cVar;
                if (i36 >= 2) {
                    break;
                }
                int i37 = i33;
                int i38 = 0;
                while (i38 < size3) {
                    e eVar6 = (e) arrayList2.get(i38);
                    if ((!(eVar6 instanceof k) || (eVar6 instanceof n)) && !(eVar6 instanceof j)) {
                        i16 = size3;
                        if (eVar6.i0 != 8 && ((i13 == 0 || !eVar6.f9175d.f9146e.f9126j || !eVar6.f9176e.f9146e.f9126j) && !(eVar6 instanceof n))) {
                            int iS5 = eVar6.s();
                            int iM5 = eVar6.m();
                            arrayList = arrayList2;
                            int i39 = eVar6.c0;
                            i17 = i38;
                            int i40 = (cVar4.i(i36 == 1 ? 2 : 1, eVar6, cVar7) ? 1 : 0) | i37;
                            int iS6 = eVar6.s();
                            cVar2 = cVar7;
                            int iM6 = eVar6.m();
                            if (iS6 != iS5) {
                                eVar6.S(iS6);
                                if (i30 != 0 && eVar6.t() + eVar6.W > iMax3) {
                                    iMax3 = Math.max(iMax3, eVar6.k(ConstraintAnchor$Type.RIGHT).e() + eVar6.t() + eVar6.W);
                                }
                                i40 = 1;
                            }
                            if (iM6 != iM5) {
                                eVar6.N(iM6);
                                if (i35 != 0 && eVar6.u() + eVar6.X > iMax2) {
                                    iMax2 = Math.max(iMax2, eVar6.k(ConstraintAnchor$Type.BOTTOM).e() + eVar6.u() + eVar6.X);
                                }
                                i40 = 1;
                            }
                            i37 = (!eVar6.F || i39 == eVar6.c0) ? i40 : 1;
                        }
                        i38 = i17 + 1;
                        size3 = i16;
                        arrayList2 = arrayList;
                        cVar7 = cVar2;
                    } else {
                        i16 = size3;
                    }
                    cVar2 = cVar7;
                    arrayList = arrayList2;
                    i17 = i38;
                    i38 = i17 + 1;
                    size3 = i16;
                    arrayList2 = arrayList;
                    cVar7 = cVar2;
                }
                int i41 = size3;
                cVar = cVar7;
                ArrayList arrayList4 = arrayList2;
                if (i37 == 0) {
                    break;
                }
                i36++;
                cVar4.j(this, i36, iS, iM);
                size3 = i41;
                arrayList2 = arrayList4;
                i33 = 0;
            }
        }
        this.H0 = i28;
        androidx.constraintlayout.core.c.q = c0(512);
    }

    public final boolean c0(int i2) {
        return (this.H0 & i2) == i2;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void p(StringBuilder sb) {
        sb.append(this.f9182k + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.X);
        sb.append("\n");
        Iterator it = this.u0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).p(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}

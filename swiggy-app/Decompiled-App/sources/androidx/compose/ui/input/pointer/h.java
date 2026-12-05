package androidx.compose.ui.input.pointer;

import androidx.camera.camera2.internal.u1;
import androidx.collection.l0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.t1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.p f7535c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g1 f7538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f7539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7540h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.util.b f7536d = new androidx.compose.ui.input.pointer.util.b(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.u f7537e = new androidx.collection.u(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7541i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7542j = true;

    public h(androidx.compose.ui.p pVar) {
        this.f7535c = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0210 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x025e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Code duplicated, block: B:97:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    @Override // androidx.compose.ui.input.pointer.i
    public final boolean a(androidx.collection.u uVar, androidx.compose.ui.layout.c0 c0Var, u1 u1Var, boolean z) {
        androidx.compose.ui.input.pointer.util.b bVar;
        androidx.collection.u uVar2;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        j jVar;
        boolean z5;
        boolean z6;
        int i2;
        int i3;
        int i4;
        boolean zA = super.a(uVar, c0Var, u1Var, z);
        ?? C = this.f7535c;
        if (C.n) {
            ?? cVar = 0;
            while (C != 0) {
                if (C instanceof t1) {
                    this.f7538f = in.swiggy.android.widget.clustercard.di.a.p((t1) C);
                } else if ((C.f7912c & 16) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                    androidx.compose.ui.p pVar = ((androidx.compose.ui.node.j) C).p;
                    int i5 = 0;
                    C = C;
                    cVar = cVar;
                    while (pVar != null) {
                        if ((pVar.f7912c & 16) != 0) {
                            i5++;
                            cVar = cVar;
                            if (i5 == 1) {
                                C = pVar;
                            } else {
                                if (cVar == 0) {
                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                }
                                if (C != 0) {
                                    cVar.b(C);
                                    C = 0;
                                }
                                cVar.b(pVar);
                            }
                        }
                        pVar = pVar.f7915f;
                        C = C;
                        cVar = cVar;
                    }
                    if (i5 == 1) {
                    }
                }
                C = androidx.compose.ui.node.k.c(cVar);
            }
            if (this.f7538f != null) {
                int iH = uVar.h();
                int i6 = 0;
                while (true) {
                    bVar = this.f7536d;
                    uVar2 = this.f7537e;
                    if (i6 >= iH) {
                        break;
                    }
                    long jE = uVar.e(i6);
                    q qVar = (q) uVar.i(i6);
                    if (bVar.c(jE)) {
                        long jH = qVar.h();
                        long jE2 = qVar.e();
                        if ((((jH & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((jE2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            ArrayList arrayList = new ArrayList(qVar.c().size());
                            List listC = qVar.c();
                            int size = listC.size();
                            int i7 = 0;
                            while (i7 < size) {
                                b bVar2 = (b) listC.get(i7);
                                int i8 = size;
                                int i9 = i7;
                                long jC = bVar2.c();
                                if ((((jC & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long jE3 = bVar2.e();
                                    g1 g1Var = this.f7538f;
                                    g1Var.getClass();
                                    arrayList.add(new b(jE3, g1Var.c(c0Var, jC, true), bVar2.d(), bVar2.b(), bVar2.a()));
                                }
                                i7 = i9 + 1;
                                size = i8;
                                listC = listC;
                                i6 = i6;
                            }
                            i4 = i6;
                            g1 g1Var2 = this.f7538f;
                            g1Var2.getClass();
                            long jC2 = g1Var2.c(c0Var, jH, true);
                            g1 g1Var3 = this.f7538f;
                            g1Var3.getClass();
                            uVar2.f(jE, q.b(qVar, g1Var3.c(c0Var, jE2, true), jC2, arrayList));
                        } else {
                            i4 = i6;
                        }
                    } else {
                        i4 = i6;
                    }
                    i6 = i4 + 1;
                    zA = zA;
                    iH = iH;
                }
                boolean z7 = zA;
                if (uVar2.d()) {
                    bVar.b();
                    this.f7544a.g();
                    return true;
                }
                int iF = bVar.f();
                while (true) {
                    iF--;
                    if (-1 >= iF) {
                        break;
                    }
                    if (uVar.c(bVar.e(iF)) < 0) {
                        bVar.i(iF);
                    }
                }
                ArrayList arrayList2 = new ArrayList(uVar2.h());
                int iH2 = uVar2.h();
                for (int i10 = 0; i10 < iH2; i10++) {
                    arrayList2.add(uVar2.i(i10));
                }
                j jVar2 = new j(arrayList2, u1Var);
                int size2 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i11);
                    if (u1Var.c(((q) obj).d())) {
                        break;
                    }
                    i11++;
                }
                q qVar2 = (q) obj;
                if (qVar2 != null) {
                    if (z) {
                        z2 = false;
                        if (!this.f7541i && (qVar2.f() || qVar2.i())) {
                            g1 g1Var4 = this.f7538f;
                            g1Var4.getClass();
                            z3 = true;
                            this.f7541i = !y.e(g1Var4.f7712c, qVar2);
                        }
                        z5 = this.f7541i;
                        z6 = this.f7540h;
                        if (z5 == z6 && ((i3 = jVar2.f7549f) == 3 || i3 == 4 || i3 == 5)) {
                            jVar2.f7549f = z5 ? 4 : 5;
                        } else {
                            i2 = jVar2.f7549f;
                            if (i2 != 4 && z6 && !this.f7542j) {
                                jVar2.f7549f = 3;
                            } else if (i2 == 5 && z5 && qVar2.f()) {
                                jVar2.f7549f = 3;
                            }
                        }
                    } else {
                        z2 = false;
                        this.f7541i = false;
                    }
                    z3 = true;
                    z5 = this.f7541i;
                    z6 = this.f7540h;
                    if (z5 == z6) {
                        i2 = jVar2.f7549f;
                        if (i2 != 4) {
                            if (i2 == 5) {
                                jVar2.f7549f = 3;
                            }
                        } else if (i2 == 5) {
                            jVar2.f7549f = 3;
                        }
                    } else {
                        i2 = jVar2.f7549f;
                        if (i2 != 4) {
                            if (i2 == 5) {
                                jVar2.f7549f = 3;
                            }
                        } else if (i2 == 5) {
                            jVar2.f7549f = 3;
                        }
                    }
                } else {
                    z2 = false;
                    z3 = true;
                }
                if (!z7 && jVar2.f7549f == 3 && (jVar = this.f7539g) != null) {
                    ?? r1 = jVar.f7545a;
                    int size3 = r1.size();
                    ?? r4 = jVar2.f7545a;
                    if (size3 != r4.size()) {
                        z4 = z3;
                        break;
                    }
                    int size4 = r4.size();
                    ?? r5 = z2;
                    while (true) {
                        if (r5 >= size4) {
                            z4 = z2;
                            break;
                        }
                        if (!androidx.compose.ui.geometry.b.b(((q) r1.get(r5)).e(), ((q) r4.get(r5)).e())) {
                            z4 = z3;
                            break;
                        }
                        r5++;
                    }
                } else {
                    z4 = z3;
                    break;
                }
                this.f7539g = jVar2;
                return z4;
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.input.pointer.i
    public final void b(u1 u1Var) {
        super.b(u1Var);
        j jVar = this.f7539g;
        if (jVar == null) {
            return;
        }
        this.f7540h = this.f7541i;
        List list = jVar.f7545a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            q qVar = (q) list.get(i2);
            boolean zF = qVar.f();
            boolean zC = u1Var.c(qVar.d());
            boolean z = this.f7541i;
            if ((!zF && !zC) || (!zF && !z)) {
                this.f7536d.h(qVar.d());
            }
        }
        this.f7541i = false;
        this.f7542j = jVar.f7549f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        androidx.compose.runtime.collection.c cVar = this.f7544a;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((h) objArr[i3]).c();
        }
        ?? C = this.f7535c;
        ?? cVar2 = 0;
        while (C != 0) {
            if (C instanceof t1) {
                ((t1) C).k0();
            } else if ((C.f7912c & 16) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                androidx.compose.ui.p pVar = ((androidx.compose.ui.node.j) C).p;
                int i4 = 0;
                cVar2 = cVar2;
                C = C;
                while (pVar != null) {
                    if ((pVar.f7912c & 16) != 0) {
                        i4++;
                        cVar2 = cVar2;
                        if (i4 == 1) {
                            C = pVar;
                        } else {
                            if (cVar2 == 0) {
                                cVar2 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                            }
                            if (C != 0) {
                                cVar2.b(C);
                                C = 0;
                            }
                            cVar2.b(pVar);
                        }
                    }
                    pVar = pVar.f7915f;
                    cVar2 = cVar2;
                    C = C;
                }
                if (i4 == 1) {
                }
            }
            C = androidx.compose.ui.node.k.c(cVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(u1 u1Var) {
        Object[] objArr;
        androidx.compose.ui.node.f0 f0Var;
        androidx.collection.u uVar = this.f7537e;
        boolean z = false;
        z = false;
        z = false;
        if (!uVar.d()) {
            androidx.compose.ui.p pVar = this.f7535c;
            if (pVar.n) {
                g1 g1Var = pVar.f7917h;
                if ((g1Var == null || (f0Var = g1Var.p) == null) ? false : f0Var.I()) {
                    j jVar = this.f7539g;
                    jVar.getClass();
                    g1 g1Var2 = this.f7538f;
                    g1Var2.getClass();
                    long j2 = g1Var2.f7712c;
                    androidx.compose.ui.p pVarC = pVar;
                    androidx.compose.runtime.collection.c cVar = null;
                    while (pVarC != null) {
                        if (pVarC instanceof t1) {
                            ((t1) pVarC).x(jVar, PointerEventPass.Final, j2);
                            objArr = false;
                        } else {
                            objArr = true;
                        }
                        if (objArr != false) {
                            if (((pVarC.f7912c & 16) != 0) != false && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i2 = 0;
                                for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                    if (((pVar2.f7912c & 16) != 0) != false) {
                                        i2++;
                                        if (i2 == 1) {
                                            pVarC = pVar2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar.b(pVar2);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                        }
                        pVarC = androidx.compose.ui.node.k.c(cVar);
                    }
                    if (pVar.n) {
                        androidx.compose.runtime.collection.c cVar2 = this.f7544a;
                        Object[] objArr2 = cVar2.f6310a;
                        int i3 = cVar2.f6311c;
                        for (int i4 = 0; i4 < i3; i4++) {
                            ((h) objArr2[i4]).d(u1Var);
                        }
                    }
                    z = true;
                }
            }
        }
        b(u1Var);
        uVar.a();
        this.f7538f = null;
        return z;
    }

    public final boolean e(u1 u1Var, boolean z) {
        boolean z2;
        boolean z3;
        androidx.compose.ui.node.f0 f0Var;
        if (!this.f7537e.d()) {
            androidx.compose.ui.p pVarC = this.f7535c;
            if (pVarC.n) {
                g1 g1Var = pVarC.f7917h;
                if ((g1Var == null || (f0Var = g1Var.p) == null) ? false : f0Var.I()) {
                    j jVar = this.f7539g;
                    jVar.getClass();
                    g1 g1Var2 = this.f7538f;
                    g1Var2.getClass();
                    long j2 = g1Var2.f7712c;
                    androidx.compose.ui.p pVarC2 = pVarC;
                    androidx.compose.runtime.collection.c cVar = null;
                    while (pVarC2 != null) {
                        if (pVarC2 instanceof t1) {
                            ((t1) pVarC2).x(jVar, PointerEventPass.Initial, j2);
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            if (((pVarC2.f7912c & 16) != 0) && (pVarC2 instanceof androidx.compose.ui.node.j)) {
                                int i2 = 0;
                                for (androidx.compose.ui.p pVar = ((androidx.compose.ui.node.j) pVarC2).p; pVar != null; pVar = pVar.f7915f) {
                                    if ((pVar.f7912c & 16) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            pVarC2 = pVar;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                            }
                                            if (pVarC2 != null) {
                                                cVar.b(pVarC2);
                                                pVarC2 = null;
                                            }
                                            cVar.b(pVar);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                        }
                        pVarC2 = androidx.compose.ui.node.k.c(cVar);
                    }
                    if (pVarC.n) {
                        androidx.compose.runtime.collection.c cVar2 = this.f7544a;
                        Object[] objArr = cVar2.f6310a;
                        int i3 = cVar2.f6311c;
                        for (int i4 = 0; i4 < i3; i4++) {
                            h hVar = (h) objArr[i4];
                            this.f7538f.getClass();
                            hVar.e(u1Var, z);
                        }
                    }
                    if (pVarC.n) {
                        androidx.compose.runtime.collection.c cVar3 = null;
                        while (pVarC != null) {
                            if (pVarC instanceof t1) {
                                ((t1) pVarC).x(jVar, PointerEventPass.Main, j2);
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                if (((pVarC.f7912c & 16) != 0) && (pVarC instanceof androidx.compose.ui.node.j)) {
                                    int i5 = 0;
                                    for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                        if ((pVar2.f7912c & 16) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                pVarC = pVar2;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (pVarC != null) {
                                                    cVar3.b(pVarC);
                                                    pVarC = null;
                                                }
                                                cVar3.b(pVar2);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                            }
                            pVarC = androidx.compose.ui.node.k.c(cVar3);
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(long j2, l0 l0Var) {
        androidx.compose.ui.input.pointer.util.b bVar = this.f7536d;
        if (bVar.c(j2) && l0Var.g(this) < 0) {
            bVar.h(j2);
            this.f7537e.g(j2);
        }
        androidx.compose.runtime.collection.c cVar = this.f7544a;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            ((h) objArr[i3]).f(j2, l0Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f7535c + ", children=" + this.f7544a + ", pointerIds=" + this.f7536d + ')';
    }
}

package androidx.compose.runtime.snapshots;

import androidx.collection.q0;
import androidx.collection.x0;
import androidx.compose.foundation.text.v0;
import androidx.compose.runtime.s1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public class b extends f {
    public static final int[] n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f6696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f6697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q0 f6699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f6700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j f6701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f6702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f6704m;

    public b(long j2, j jVar, Function1 function1, Function1 function2) {
        super(j2, jVar);
        this.f6696e = function1;
        this.f6697f = function2;
        this.f6701j = j.f6736e;
        this.f6702k = n;
        this.f6703l = 1;
    }

    public final void A(long j2) {
        synchronized (m.f6749c) {
            this.f6701j = this.f6701j.f(j2);
        }
    }

    public void B(q0 q0Var) {
        this.f6699h = q0Var;
    }

    public b C(Function1 function1, Function1 function2) {
        c cVar;
        if (this.f6717c) {
            s1.a("Cannot use a disposed snapshot");
        }
        if (this.f6704m && this.f6718d < 0) {
            s1.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = m.f6749c;
        synchronized (obj) {
            long j2 = m.f6751e;
            m.f6751e = j2 + 1;
            m.f6750d = m.f6750d.f(j2);
            j jVarD = d();
            r(jVarD.f(j2));
            cVar = new c(j2, m.d(jVarD, g() + 1, j2), m.k(function1, e(), true), m.l(function2, i()), this);
        }
        if (this.f6704m || this.f6717c) {
            return cVar;
        }
        long jG = g();
        synchronized (obj) {
            long j3 = m.f6751e;
            m.f6751e = j3 + 1;
            s(j3);
            m.f6750d = m.f6750d.f(g());
        }
        r(m.d(d(), jG + 1, g()));
        return cVar;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void b() {
        m.f6750d = m.f6750d.b(g()).a(this.f6701j);
    }

    @Override // androidx.compose.runtime.snapshots.f
    public void c() {
        if (this.f6717c) {
            return;
        }
        this.f6717c = true;
        synchronized (m.f6749c) {
            o();
        }
        l();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public boolean f() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public int h() {
        return this.f6698g;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public Function1 i() {
        return this.f6697f;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public void k() {
        this.f6703l++;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008f A[LOOP:0: B:18:0x003a->B:35:0x008f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0092 A[EDGE_INSN: B:39:0x0092->B:36:0x0092 BREAK  A[LOOP:0: B:18:0x003a->B:35:0x008f], SYNTHETIC] */
    @Override // androidx.compose.runtime.snapshots.f
    public void l() {
        if (this.f6703l <= 0) {
            s1.a("no pending nested snapshots");
        }
        int i2 = this.f6703l - 1;
        this.f6703l = i2;
        if (i2 != 0 || this.f6704m) {
            return;
        }
        q0 q0VarX = x();
        if (q0VarX != null) {
            if (this.f6704m) {
                s1.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = q0VarX.b;
            long[] jArr = q0VarX.f2188a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j2 = jArr[i3];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j2) < 128) {
                                for (e0 e0VarC = ((c0) objArr[(i3 << 3) + i5]).c(); e0VarC != null; e0VarC = e0VarC.b) {
                                    long j3 = e0VarC.f6715a;
                                    if (j3 == jG || CollectionsKt.N(this.f6701j, Long.valueOf(j3))) {
                                        v0 v0Var = m.f6748a;
                                        e0VarC.f6715a = 0L;
                                    }
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public void m() {
        if (this.f6704m || this.f6717c) {
            return;
        }
        v();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public void n(c0 c0Var) {
        q0 q0VarX = x();
        if (q0VarX == null) {
            q0 q0Var = x0.f2207a;
            q0VarX = new q0();
            B(q0VarX);
        }
        q0VarX.a(c0Var);
    }

    @Override // androidx.compose.runtime.snapshots.f
    public final void p() {
        int length = this.f6702k.length;
        for (int i2 = 0; i2 < length; i2++) {
            m.u(this.f6702k[i2]);
        }
        o();
    }

    @Override // androidx.compose.runtime.snapshots.f
    public void t(int i2) {
        this.f6698g = i2;
    }

    @Override // androidx.compose.runtime.snapshots.f
    public f u(Function1 function1) {
        d dVar;
        if (this.f6717c) {
            s1.a("Cannot use a disposed snapshot");
        }
        if (this.f6704m && this.f6718d < 0) {
            s1.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = m.f6749c;
        synchronized (obj) {
            long j2 = m.f6751e;
            m.f6751e = j2 + 1;
            m.f6750d = m.f6750d.f(j2);
            dVar = new d(j2, m.d(d(), jG + 1, j2), m.k(function1, e(), true), this);
        }
        if (this.f6704m || this.f6717c) {
            return dVar;
        }
        long jG2 = g();
        synchronized (obj) {
            long j3 = m.f6751e;
            m.f6751e = j3 + 1;
            s(j3);
            m.f6750d = m.f6750d.f(g());
        }
        r(m.d(d(), jG2 + 1, g()));
        return dVar;
    }

    public final void v() {
        A(g());
        if (this.f6704m || this.f6717c) {
            return;
        }
        long jG = g();
        synchronized (m.f6749c) {
            long j2 = m.f6751e;
            m.f6751e = j2 + 1;
            s(j2);
            m.f6750d = m.f6750d.f(g());
        }
        r(m.d(d(), jG + 1, g()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0150 A[EDGE_INSN: B:101:0x0150->B:77:0x0150 BREAK  A[LOOP:4: B:66:0x0121->B:76:0x014d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x010e A[Catch: all -> 0x0104, LOOP:2: B:48:0x00dc->B:60:0x010e, LOOP_END, TryCatch #0 {all -> 0x0104, blocks: (B:43:0x00c0, B:45:0x00d0, B:48:0x00dc, B:50:0x00e8, B:52:0x00f2, B:54:0x00f8, B:57:0x0106, B:63:0x0117, B:66:0x0121, B:68:0x012b, B:70:0x0135, B:72:0x013b, B:73:0x0145, B:76:0x014d, B:77:0x0150, B:79:0x0154, B:81:0x015b, B:82:0x0167, B:60:0x010e), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x014d A[Catch: all -> 0x0104, LOOP:4: B:66:0x0121->B:76:0x014d, LOOP_END, TryCatch #0 {all -> 0x0104, blocks: (B:43:0x00c0, B:45:0x00d0, B:48:0x00dc, B:50:0x00e8, B:52:0x00f2, B:54:0x00f8, B:57:0x0106, B:63:0x0117, B:66:0x0121, B:68:0x012b, B:70:0x0135, B:72:0x013b, B:73:0x0145, B:76:0x014d, B:77:0x0150, B:79:0x0154, B:81:0x015b, B:82:0x0167, B:60:0x010e), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0115 A[EDGE_INSN: B:96:0x0115->B:62:0x0115 BREAK  A[LOOP:2: B:48:0x00dc->B:60:0x010e], SYNTHETIC] */
    public in.swiggy.android.network.interceptors.v w() {
        HashMap mapB;
        List list;
        q0 q0Var;
        long j2;
        long j3;
        q0 q0VarX = x();
        if (q0VarX != null) {
            long j4 = m.f6756j.b;
            mapB = m.b(j4, this, m.f6750d.b(j4));
        } else {
            mapB = null;
        }
        EmptyList emptyList = EmptyList.f87280a;
        synchronized (m.f6749c) {
            try {
                m.c(this);
                if (q0VarX == null || q0VarX.f2190d == 0) {
                    b();
                    a aVar = m.f6756j;
                    q0 q0Var2 = aVar.f6699h;
                    m.v(aVar, m.f6748a);
                    if (q0Var2 == null || !q0Var2.h()) {
                        list = emptyList;
                        q0Var = null;
                    } else {
                        list = m.f6754h;
                        q0Var = q0Var2;
                    }
                } else {
                    a aVar2 = m.f6756j;
                    in.swiggy.android.network.interceptors.v vVarZ = z(m.f6751e, q0VarX, mapB, m.f6750d.b(aVar2.b));
                    if (!vVarZ.equals(h.f6726d)) {
                        return vVarZ;
                    }
                    b();
                    q0Var = aVar2.f6699h;
                    m.v(aVar2, m.f6748a);
                    B(null);
                    aVar2.f6699h = null;
                    list = m.f6754h;
                }
                this.f6704m = true;
                if (q0Var != null) {
                    androidx.compose.runtime.collection.e eVar = new androidx.compose.runtime.collection.e(q0Var);
                    if (!q0Var.g()) {
                        int size = list.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((Function2) list.get(i2)).invoke(eVar, this);
                        }
                    }
                }
                if (q0VarX != null && q0VarX.h()) {
                    androidx.compose.runtime.collection.e eVar2 = new androidx.compose.runtime.collection.e(q0VarX);
                    int size2 = list.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((Function2) list.get(i3)).invoke(eVar2, this);
                    }
                }
                synchronized (m.f6749c) {
                    try {
                        p();
                        m.f();
                        if (q0Var != null) {
                            Object[] objArr = q0Var.b;
                            long[] jArr = q0Var.f2188a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i4 = 0;
                                j2 = 128;
                                while (true) {
                                    long j5 = jArr[i4];
                                    j3 = 255;
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i4 != length) {
                                            break;
                                            break;
                                        }
                                        i4++;
                                    } else {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((j5 & 255) < 128) {
                                                m.q((c0) objArr[(i4 << 3) + i6]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i5 != 8) {
                                            break;
                                        }
                                        if (i4 != length) {
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            } else {
                                j2 = 128;
                                j3 = 255;
                            }
                        } else {
                            j2 = 128;
                            j3 = 255;
                        }
                        if (q0VarX != null) {
                            Object[] objArr2 = q0VarX.b;
                            long[] jArr2 = q0VarX.f2188a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i7 = 0;
                                while (true) {
                                    long j6 = jArr2[i7];
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i7 != length2) {
                                            break;
                                            break;
                                        }
                                        i7++;
                                    } else {
                                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                        for (int i9 = 0; i9 < i8; i9++) {
                                            if ((j6 & j3) < j2) {
                                                m.q((c0) objArr2[(i7 << 3) + i9]);
                                            }
                                            j6 >>= 8;
                                        }
                                        if (i8 != 8) {
                                            break;
                                        }
                                        if (i7 != length2) {
                                            break;
                                        }
                                        i7++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f6700i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i10 = 0; i10 < size3; i10++) {
                                m.q((c0) arrayList.get(i10));
                            }
                        }
                        this.f6700i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return h.f6726d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public q0 x() {
        return this.f6699h;
    }

    @Override // androidx.compose.runtime.snapshots.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Function1 e() {
        return this.f6696e;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[LOOP:3: B:79:0x01a5->B:80:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final in.swiggy.android.network.interceptors.v z(long j2, q0 q0Var, HashMap map, j jVar) {
        ArrayList arrayList;
        ArrayList arrayListJ0;
        ArrayList arrayList2;
        int size;
        int i2;
        ArrayList arrayList3;
        int size2;
        int i3;
        c0 c0Var;
        e0 e0Var;
        j jVar2;
        Object[] objArr;
        long[] jArr;
        j jVar3;
        Object[] objArr2;
        long[] jArr2;
        int i4;
        long j3;
        ArrayList arrayList4;
        e0 e0VarF;
        j jVarD = d().f(g()).d(this.f6701j);
        Object[] objArr3 = q0Var.b;
        long[] jArr3 = q0Var.f2188a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i5 = 0;
            arrayList2 = null;
            arrayListJ0 = null;
            while (true) {
                long j4 = jArr3[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((j4 & 255) < 128) {
                            objArr2 = objArr3;
                            c0 c0Var2 = (c0) objArr3[(i5 << 3) + i7];
                            jArr2 = jArr3;
                            e0 e0VarC = c0Var2.c();
                            i4 = i7;
                            ArrayList arrayList5 = arrayList2;
                            e0 e0VarS = m.s(e0VarC, j2, jVar);
                            if (e0VarS == null) {
                                arrayList4 = arrayListJ0;
                                j3 = j4;
                            } else {
                                arrayList4 = arrayListJ0;
                                j3 = j4;
                                e0 e0VarS2 = m.s(e0VarC, g(), jVarD);
                                if (e0VarS2 != null && e0VarS2.f6715a != 1 && !e0VarS.equals(e0VarS2)) {
                                    jVar3 = jVarD;
                                    e0 e0VarS3 = m.s(e0VarC, g(), d());
                                    if (e0VarS3 == null) {
                                        m.r();
                                        throw null;
                                    }
                                    if (map == null || (e0VarF = (e0) map.get(e0VarS)) == null) {
                                        e0VarF = c0Var2.f(e0VarS2, e0VarS, e0VarS3);
                                    }
                                    if (e0VarF == null) {
                                        return new g(this);
                                    }
                                    if (!e0VarF.equals(e0VarS3)) {
                                        if (e0VarF.equals(e0VarS)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new Pair(c0Var2, e0VarS.b(g())));
                                            arrayListJ0 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayListJ0.add(c0Var2);
                                            arrayList2 = arrayList6;
                                        } else {
                                            arrayList2 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList2.add(!e0VarF.equals(e0VarS2) ? new Pair(c0Var2, e0VarF) : new Pair(c0Var2, e0VarS2.b(g())));
                                        }
                                    }
                                    arrayListJ0 = arrayList4;
                                }
                                arrayList2 = arrayList5;
                                arrayListJ0 = arrayList4;
                            }
                            jVar3 = jVarD;
                            arrayList2 = arrayList5;
                            arrayListJ0 = arrayList4;
                        } else {
                            jVar3 = jVarD;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i4 = i7;
                            j3 = j4;
                        }
                        j4 = j3 >> 8;
                        i7 = i4 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        jVarD = jVar3;
                    }
                    jVar2 = jVarD;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i6 != 8) {
                        break;
                    }
                } else {
                    jVar2 = jVarD;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i5 != length) {
                    i5++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    jVarD = jVar2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i3 = 0; i3 < size2; i3++) {
                    Pair pair = (Pair) arrayList2.get(i3);
                    c0Var = (c0) pair.f87263a;
                    e0Var = (e0) pair.b;
                    e0Var.f6715a = j2;
                    synchronized (m.f6749c) {
                        e0Var.b = c0Var.c();
                        c0Var.b(e0Var);
                    }
                }
            }
            if (arrayListJ0 != null) {
                size = arrayListJ0.size();
                for (i2 = 0; i2 < size; i2++) {
                    q0Var.l((c0) arrayListJ0.get(i2));
                }
                arrayList3 = this.f6700i;
                if (arrayList3 != null) {
                    arrayListJ0 = CollectionsKt.j0(arrayListJ0, arrayList3);
                }
                this.f6700i = arrayListJ0;
            }
            return h.f6726d;
        }
        arrayList = null;
        arrayListJ0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i3 < size2) {
                Pair pair2 = (Pair) arrayList2.get(i3);
                c0Var = (c0) pair2.f87263a;
                e0Var = (e0) pair2.b;
                e0Var.f6715a = j2;
                synchronized (m.f6749c) {
                    e0Var.b = c0Var.c();
                    c0Var.b(e0Var);
                }
            }
        }
        if (arrayListJ0 != null) {
            size = arrayListJ0.size();
            while (i2 < size) {
                q0Var.l((c0) arrayListJ0.get(i2));
            }
            arrayList3 = this.f6700i;
            if (arrayList3 != null) {
                arrayListJ0 = CollectionsKt.j0(arrayListJ0, arrayList3);
            }
            this.f6700i = arrayListJ0;
        }
        return h.f6726d;
    }
}

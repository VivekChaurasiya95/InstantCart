package androidx.compose.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s implements z1, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f6650a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f6651c = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f6652d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.r0 f6653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.composer.gapbuffer.h f6654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.p0 f6655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.collection.q0 f6656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.collection.q0 f6657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.collection.p0 f6658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.compose.runtime.composer.gapbuffer.changelist.a f6659k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.runtime.composer.gapbuffer.changelist.a f6660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.collection.p0 f6661m;
    public androidx.collection.p0 n;
    public boolean o;
    public j2 p;
    public r1 q;
    public s r;
    public int s;
    public final androidx.appcompat.app.w t;
    public final androidx.compose.runtime.internal.l u;
    public final i0 v;
    public int w;
    public Function2 x;

    public s(q qVar, a aVar) {
        this.f6650a = qVar;
        this.b = aVar;
        androidx.collection.r0 r0Var = new androidx.collection.r0(new androidx.collection.q0());
        this.f6653e = r0Var;
        androidx.compose.runtime.composer.gapbuffer.h hVar = new androidx.compose.runtime.composer.gapbuffer.h();
        if (qVar.e()) {
            hVar.f6406k = new androidx.collection.b0();
        }
        if (qVar.g()) {
            hVar.b();
        }
        this.f6654f = hVar;
        this.f6655g = com.bumptech.glide.d.B();
        this.f6656h = new androidx.collection.q0();
        this.f6657i = new androidx.collection.q0();
        this.f6658j = com.bumptech.glide.d.B();
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2 = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
        this.f6659k = aVar2;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar3 = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
        this.f6660l = aVar3;
        this.f6661m = com.bumptech.glide.d.B();
        this.n = com.bumptech.glide.d.B();
        androidx.appcompat.app.w wVar = new androidx.appcompat.app.w(qVar);
        this.t = wVar;
        this.u = new androidx.compose.runtime.internal.l();
        i0 i0Var = new i0(aVar, qVar, androidx.compose.runtime.composer.gapbuffer.j.d(hVar), r0Var, aVar2, aVar3, wVar, this);
        qVar.s(i0Var);
        this.v = i0Var;
        androidx.compose.runtime.internal.f fVar = j.f6593a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[EDGE_INSN: B:31:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void A(Object obj) {
        synchronized (this.f6652d) {
            try {
                w(obj);
                Object objG = this.f6658j.g(obj);
                if (objG != null) {
                    if (objG instanceof androidx.collection.q0) {
                        androidx.collection.q0 q0Var = (androidx.collection.q0) objG;
                        Object[] objArr = q0Var.b;
                        long[] jArr = q0Var.f2188a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i2 = 0;
                            while (true) {
                                long j2 = jArr[i2];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i2 != length) {
                                        break;
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        if ((255 & j2) < 128) {
                                            w((a0) objArr[(i2 << 3) + i4]);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i3 != 8) {
                                        break;
                                    } else if (i2 != length) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                        }
                    } else {
                        w((a0) objG);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.z1
    public final void a() {
        this.o = true;
        this.t.o();
    }

    @Override // androidx.compose.runtime.p
    public final void b(Function2 function2) {
        boolean zM = m();
        t();
        q qVar = this.f6650a;
        if (!zM) {
            this.x = function2;
            qVar.a(this, function2);
            return;
        }
        i0 i0Var = this.v;
        i0Var.z = 0;
        i0Var.y = true;
        this.x = function2;
        qVar.a(this, function2);
        i0Var.x();
    }

    @Override // androidx.compose.runtime.z1
    public final InvalidationResult c(y1 y1Var, Object obj) {
        s sVar;
        int i2 = y1Var.b;
        if ((i2 & 2) != 0) {
            y1Var.b = i2 | 4;
        }
        androidx.compose.runtime.composer.gapbuffer.b bVar = y1Var.f6838c;
        if (bVar == null || !bVar.a()) {
            return InvalidationResult.IGNORED;
        }
        androidx.compose.runtime.composer.gapbuffer.h hVar = this.f6654f;
        hVar.getClass();
        androidx.compose.runtime.composer.gapbuffer.b bVar2 = y1Var.f6838c;
        if (bVar2 != null && hVar.i(com.facebook.appevents.c.e(bVar2))) {
            if (y1Var.f6839d == null) {
                return InvalidationResult.IGNORED;
            }
            InvalidationResult invalidationResultV = v(y1Var, bVar, obj);
            if (invalidationResultV != InvalidationResult.IGNORED) {
                this.t.o();
            }
            return invalidationResultV;
        }
        synchronized (this.f6652d) {
            sVar = this.r;
        }
        if (sVar != null) {
            i0 i0Var = sVar.v;
            if (i0Var.F && i0Var.p0(y1Var, obj)) {
                return InvalidationResult.IMMINENT;
            }
        }
        return InvalidationResult.IGNORED;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[LOOP:0: B:30:0x0077->B:45:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[EDGE_INSN: B:52:0x00c8->B:46:0x00c8 BREAK  A[LOOP:0: B:30:0x0077->B:45:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    @Override // androidx.compose.runtime.z1
    public final void d(Object obj) {
        y1 y1VarE;
        int i2;
        boolean z;
        i0 i0Var = this.v;
        if (i0Var.A <= 0 && (y1VarE = i0Var.E()) != null) {
            int i3 = y1VarE.b | 1;
            y1VarE.b = i3;
            if ((i3 & 32) == 0) {
                androidx.collection.h0 h0Var = y1VarE.f6841f;
                if (h0Var == null) {
                    h0Var = new androidx.collection.h0();
                    y1VarE.f6841f = h0Var;
                }
                int i4 = y1VarE.f6840e;
                int iC = h0Var.c(obj);
                if (iC < 0) {
                    iC = ~iC;
                    i2 = -1;
                } else {
                    i2 = h0Var.f2141c[iC];
                }
                h0Var.b[iC] = obj;
                h0Var.f2141c[iC] = i4;
                if (i2 == y1VarE.f6840e) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.t.o();
            if (z) {
                return;
            }
            if (obj instanceof androidx.compose.runtime.snapshots.d0) {
                ((androidx.compose.runtime.snapshots.d0) obj).h(1);
            }
            com.bumptech.glide.d.s(this.f6655g, obj, y1VarE);
            if (obj instanceof a0) {
                a0 a0Var = (a0) obj;
                z zVarJ = a0Var.j();
                androidx.collection.p0 p0Var = this.f6658j;
                com.bumptech.glide.d.r0(p0Var, obj);
                androidx.collection.h0 h0Var2 = zVarJ.f6846e;
                Object[] objArr = h0Var2.b;
                long[] jArr = h0Var2.f2140a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j2 = jArr[i5];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                        } else {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j2 & 255) < 128) {
                                    androidx.compose.runtime.snapshots.c0 c0Var = (androidx.compose.runtime.snapshots.c0) objArr[(i5 << 3) + i8];
                                    if (c0Var instanceof androidx.compose.runtime.snapshots.d0) {
                                        ((androidx.compose.runtime.snapshots.d0) c0Var).h(1);
                                    }
                                    com.bumptech.glide.d.s(p0Var, c0Var, obj);
                                }
                                j2 >>= i6;
                                i8++;
                                i6 = i6;
                            }
                            if (i7 != i6) {
                                break;
                            } else if (i5 != length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                Object obj2 = zVarJ.f6847f;
                androidx.collection.p0 p0Var2 = y1VarE.f6842g;
                if (p0Var2 == null) {
                    p0Var2 = new androidx.collection.p0();
                    y1VarE.f6842g = p0Var2;
                }
                p0Var2.m(a0Var, obj2);
            }
        }
    }

    @Override // androidx.compose.runtime.p
    public final void dispose() {
        synchronized (this.f6652d) {
            try {
                if (this.v.F) {
                    s1.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                int i2 = 3;
                if (this.w != 3) {
                    this.w = 3;
                    this.x = j.b;
                    androidx.compose.runtime.composer.gapbuffer.changelist.a aVar = this.v.L;
                    if (aVar != null) {
                        i(aVar);
                    }
                    boolean z = this.f6654f.b == 0;
                    if (!z || !this.f6653e.f2193a.g()) {
                        androidx.compose.runtime.internal.l lVar = this.u;
                        try {
                            lVar.g(this.f6653e, this.v.G());
                            if (!z) {
                                androidx.compose.runtime.composer.gapbuffer.h hVar = this.f6654f;
                                androidx.compose.runtime.internal.l lVar2 = this.u;
                                androidx.compose.runtime.composer.gapbuffer.k kVarH = hVar.h();
                                try {
                                    kVarH.n(kVarH.t, new androidx.compose.foundation.layout.b3(lVar2, i2));
                                    kVarH.J();
                                    kVarH.e(true);
                                    this.b.k();
                                    this.b.e();
                                    lVar.c();
                                } catch (Throwable th) {
                                    kVarH.e(false);
                                    throw th;
                                }
                            }
                            lVar.b();
                            lVar.a();
                        } catch (Throwable th2) {
                            lVar.a();
                            throw th2;
                        }
                    }
                    i0 i0Var = this.v;
                    i0Var.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        i0Var.b.x(i0Var);
                        i0Var.E.clear();
                        i0Var.s.clear();
                        i0Var.f6542e.b.Q();
                        i0Var.v = null;
                        i0Var.f6539a.k();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f6650a.y(this);
    }

    public final void e() {
        this.f6651c.set(null);
        this.f6659k.b.Q();
        this.f6660l.b.Q();
        androidx.collection.r0 r0Var = this.f6653e;
        if (r0Var.f2193a.g()) {
            return;
        }
        androidx.compose.runtime.internal.l lVar = this.u;
        try {
            lVar.g(r0Var, this.v.G());
            lVar.b();
        } finally {
            lVar.a();
        }
    }

    public final void f(Object obj, boolean z) {
        Object objG = this.f6655g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof androidx.collection.q0;
        androidx.collection.q0 q0Var = this.f6656h;
        androidx.collection.q0 q0Var2 = this.f6657i;
        androidx.collection.p0 p0Var = this.f6661m;
        if (!z2) {
            y1 y1Var = (y1) objG;
            if (com.bumptech.glide.d.q0(p0Var, obj, y1Var) || y1Var.b(obj) == InvalidationResult.IGNORED) {
                return;
            }
            if (y1Var.f6842g == null || z) {
                q0Var.a(y1Var);
                return;
            } else {
                q0Var2.a(y1Var);
                return;
            }
        }
        androidx.collection.q0 q0Var3 = (androidx.collection.q0) objG;
        Object[] objArr = q0Var3.b;
        long[] jArr = q0Var3.f2188a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        y1 y1Var2 = (y1) objArr[(i2 << 3) + i4];
                        if (!com.bumptech.glide.d.q0(p0Var, obj, y1Var2) && y1Var2.b(obj) != InvalidationResult.IGNORED) {
                            if (y1Var2.f6842g == null || z) {
                                q0Var.a(y1Var2);
                            } else {
                                q0Var2.a(y1Var2);
                            }
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0233 A[LOOP:6: B:94:0x01df->B:111:0x0233, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0240 A[EDGE_INSN: B:204:0x0240->B:113:0x0240 BREAK  A[LOOP:6: B:94:0x01df->B:111:0x0233], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0122 A[EDGE_INSN: B:224:0x0122->B:219:0x0122 BREAK  A[LOOP:13: B:63:0x0151->B:74:0x0185], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185 A[LOOP:13: B:63:0x0151->B:74:0x0185, LOOP_END] */
    public final void g(Set set, boolean z) {
        long j2;
        long j3;
        long j4;
        char c2;
        long[] jArr;
        long[] jArr2;
        long j5;
        boolean zC;
        long[] jArr3;
        long j6;
        long[] jArr4;
        long[] jArr5;
        int i2;
        long j7;
        boolean zG;
        int i3;
        long j8;
        long[] jArr6;
        long[] jArr7;
        char c3;
        long j9;
        int i4;
        int i5;
        boolean z2 = set instanceof androidx.compose.runtime.collection.e;
        androidx.collection.p0 p0Var = this.f6658j;
        Object obj = null;
        int i6 = 8;
        if (z2) {
            androidx.collection.q0 q0Var = ((androidx.compose.runtime.collection.e) set).f6312a;
            Object[] objArr = q0Var.b;
            long[] jArr8 = q0Var.f2188a;
            int length = jArr8.length - 2;
            if (length >= 0) {
                int i7 = 0;
                j2 = 128;
                j3 = 255;
                while (true) {
                    long j10 = jArr8[i7];
                    char c4 = 7;
                    j4 = -9187201950435737472L;
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = 8 - ((~(i7 - length)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j10 & 255) < 128) {
                                Object obj2 = objArr[(i7 << 3) + i9];
                                c3 = c4;
                                if (obj2 instanceof y1) {
                                    ((y1) obj2).b(obj);
                                } else {
                                    f(obj2, z);
                                    Object objG = p0Var.g(obj2);
                                    if (objG != null) {
                                        if (objG instanceof androidx.collection.q0) {
                                            androidx.collection.q0 q0Var2 = (androidx.collection.q0) objG;
                                            Object[] objArr2 = q0Var2.b;
                                            long[] jArr9 = q0Var2.f2188a;
                                            int length2 = jArr9.length - 2;
                                            if (length2 >= 0) {
                                                int i10 = i6;
                                                i4 = length;
                                                int i11 = 0;
                                                while (true) {
                                                    long j11 = jArr9[i11];
                                                    j9 = j10;
                                                    long[] jArr10 = jArr9;
                                                    if ((((~j11) << c3) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                        int i13 = 0;
                                                        while (i13 < i12) {
                                                            if ((j11 & 255) < 128) {
                                                                f((a0) objArr2[(i11 << 3) + i13], z);
                                                            }
                                                            j11 >>= i10;
                                                            i13++;
                                                            jArr8 = jArr8;
                                                        }
                                                        jArr7 = jArr8;
                                                        if (i12 != i10) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr7 = jArr8;
                                                    }
                                                    if (i11 == length2) {
                                                        break;
                                                    }
                                                    i11++;
                                                    jArr9 = jArr10;
                                                    j10 = j9;
                                                    jArr8 = jArr7;
                                                    i10 = 8;
                                                }
                                            }
                                        } else {
                                            jArr7 = jArr8;
                                            j9 = j10;
                                            i4 = length;
                                            f((a0) objG, z);
                                        }
                                    }
                                    i5 = 8;
                                }
                                jArr7 = jArr8;
                                j9 = j10;
                                i4 = length;
                                i5 = 8;
                            } else {
                                jArr7 = jArr8;
                                c3 = c4;
                                j9 = j10;
                                i4 = length;
                                i5 = i6;
                            }
                            j10 = j9 >> i5;
                            i9++;
                            length = i4;
                            i6 = i5;
                            c4 = c3;
                            jArr8 = jArr7;
                            obj = null;
                        }
                        jArr6 = jArr8;
                        c2 = c4;
                        int i14 = length;
                        if (i8 != i6) {
                            break;
                        } else {
                            length = i14;
                        }
                    } else {
                        jArr6 = jArr8;
                        c2 = 7;
                    }
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                    jArr8 = jArr6;
                    obj = null;
                    i6 = 8;
                }
            } else {
                j2 = 128;
                j3 = 255;
                j4 = -9187201950435737472L;
                c2 = 7;
            }
        } else {
            j2 = 128;
            j3 = 255;
            j4 = -9187201950435737472L;
            c2 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof y1) {
                    ((y1) obj3).b(null);
                } else {
                    f(obj3, z);
                    Object objG2 = p0Var.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof androidx.collection.q0) {
                            androidx.collection.q0 q0Var3 = (androidx.collection.q0) objG2;
                            Object[] objArr3 = q0Var3.b;
                            long[] jArr11 = q0Var3.f2188a;
                            int length3 = jArr11.length - 2;
                            if (length3 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j12 = jArr11[i15];
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i15 != length3) {
                                            break;
                                            break;
                                        }
                                        i15++;
                                    } else {
                                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j12 & 255) < 128) {
                                                f((a0) objArr3[(i15 << 3) + i17], z);
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        } else if (i15 != length3) {
                                            break;
                                        } else {
                                            i15++;
                                        }
                                    }
                                }
                            }
                        } else {
                            f((a0) objG2, z);
                        }
                    }
                }
            }
        }
        androidx.collection.p0 p0Var2 = this.f6655g;
        androidx.collection.q0 q0Var4 = this.f6656h;
        if (z) {
            androidx.collection.q0 q0Var5 = this.f6657i;
            if (q0Var5.h()) {
                long[] jArr12 = p0Var2.f2182a;
                int length4 = jArr12.length - 2;
                if (length4 >= 0) {
                    int i18 = 0;
                    while (true) {
                        long j13 = jArr12[i18];
                        if ((((~j13) << c2) & j13 & j4) != j4) {
                            int i19 = 8 - ((~(i18 - length4)) >>> 31);
                            int i20 = 0;
                            while (i20 < i19) {
                                if ((j13 & j3) < j2) {
                                    int i21 = (i18 << 3) + i20;
                                    Object obj4 = p0Var2.b[i21];
                                    Object obj5 = p0Var2.f2183c[i21];
                                    if (obj5 instanceof androidx.collection.q0) {
                                        androidx.collection.q0 q0Var6 = (androidx.collection.q0) obj5;
                                        Object[] objArr4 = q0Var6.b;
                                        long[] jArr13 = q0Var6.f2188a;
                                        int length5 = jArr13.length - 2;
                                        if (length5 >= 0) {
                                            j7 = j13;
                                            int i22 = 0;
                                            while (true) {
                                                long j14 = jArr13[i22];
                                                jArr5 = jArr12;
                                                i2 = length4;
                                                if ((((~j14) << c2) & j14 & j4) != j4) {
                                                    int i23 = 8 - ((~(i22 - length5)) >>> 31);
                                                    for (int i24 = 0; i24 < i23; i24 = i3 + 1) {
                                                        if ((j14 & j3) < j2) {
                                                            i3 = i24;
                                                            int i25 = (i22 << 3) + i3;
                                                            j8 = j14;
                                                            y1 y1Var = (y1) objArr4[i25];
                                                            if (q0Var5.c(y1Var) || q0Var4.c(y1Var)) {
                                                                q0Var6.m(i25);
                                                            }
                                                        } else {
                                                            i3 = i24;
                                                            j8 = j14;
                                                        }
                                                        j14 = j8 >> 8;
                                                    }
                                                    if (i23 != 8) {
                                                        break;
                                                    }
                                                    if (i22 != length5) {
                                                        break;
                                                    }
                                                    i22++;
                                                    length4 = i2;
                                                    jArr12 = jArr5;
                                                } else if (i22 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i22++;
                                                    length4 = i2;
                                                    jArr12 = jArr5;
                                                }
                                            }
                                        } else {
                                            jArr5 = jArr12;
                                            i2 = length4;
                                            j7 = j13;
                                        }
                                        zG = q0Var6.g();
                                    } else {
                                        jArr5 = jArr12;
                                        i2 = length4;
                                        j7 = j13;
                                        obj5.getClass();
                                        y1 y1Var2 = (y1) obj5;
                                        zG = q0Var5.c(y1Var2) || q0Var4.c(y1Var2);
                                    }
                                    if (zG) {
                                        p0Var2.l(i21);
                                    }
                                } else {
                                    jArr5 = jArr12;
                                    i2 = length4;
                                    j7 = j13;
                                }
                                j13 = j7 >> 8;
                                i20++;
                                length4 = i2;
                                jArr12 = jArr5;
                            }
                            jArr4 = jArr12;
                            int i26 = length4;
                            if (i19 != 8) {
                                break;
                            } else {
                                length4 = i26;
                            }
                        } else {
                            jArr4 = jArr12;
                        }
                        if (i18 == length4) {
                            break;
                        }
                        i18++;
                        jArr12 = jArr4;
                    }
                }
                q0Var5.b();
                l();
                return;
            }
        }
        if (q0Var4.h()) {
            long[] jArr14 = p0Var2.f2182a;
            int length6 = jArr14.length - 2;
            if (length6 >= 0) {
                int i27 = 0;
                while (true) {
                    long j15 = jArr14[i27];
                    if ((((~j15) << c2) & j15 & j4) != j4) {
                        int i28 = 8 - ((~(i27 - length6)) >>> 31);
                        int i29 = 0;
                        while (i29 < i28) {
                            if ((j15 & j3) < j2) {
                                int i30 = (i27 << 3) + i29;
                                Object obj6 = p0Var2.b[i30];
                                Object obj7 = p0Var2.f2183c[i30];
                                if (obj7 instanceof androidx.collection.q0) {
                                    androidx.collection.q0 q0Var7 = (androidx.collection.q0) obj7;
                                    Object[] objArr5 = q0Var7.b;
                                    long[] jArr15 = q0Var7.f2188a;
                                    int length7 = jArr15.length - 2;
                                    if (length7 >= 0) {
                                        j5 = j15;
                                        int i31 = 0;
                                        while (true) {
                                            long j16 = jArr15[i31];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr16 = jArr15;
                                            if ((((~j16) << c2) & j16 & j4) != j4) {
                                                int i32 = 8 - ((~(i31 - length7)) >>> 31);
                                                int i33 = 0;
                                                while (i33 < i32) {
                                                    if ((j16 & j3) < j2) {
                                                        jArr3 = jArr14;
                                                        int i34 = (i31 << 3) + i33;
                                                        j6 = j16;
                                                        if (q0Var4.c((y1) objArr6[i34])) {
                                                            q0Var7.m(i34);
                                                        }
                                                    } else {
                                                        jArr3 = jArr14;
                                                        j6 = j16;
                                                    }
                                                    i33++;
                                                    jArr14 = jArr3;
                                                    j16 = j6 >> 8;
                                                }
                                                jArr2 = jArr14;
                                                if (i32 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr14;
                                            }
                                            if (i31 == length7) {
                                                break;
                                            }
                                            i31++;
                                            objArr5 = objArr6;
                                            jArr15 = jArr16;
                                            jArr14 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr14;
                                        j5 = j15;
                                    }
                                    zC = q0Var7.g();
                                } else {
                                    jArr2 = jArr14;
                                    j5 = j15;
                                    obj7.getClass();
                                    zC = q0Var4.c((y1) obj7);
                                }
                                if (zC) {
                                    p0Var2.l(i30);
                                }
                            } else {
                                jArr2 = jArr14;
                                j5 = j15;
                            }
                            i29++;
                            j15 = j5 >> 8;
                            jArr14 = jArr2;
                        }
                        jArr = jArr14;
                        if (i28 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr14;
                    }
                    if (i27 == length6) {
                        break;
                    }
                    i27++;
                    jArr14 = jArr;
                }
            }
            l();
            q0Var4.b();
        }
    }

    public final void h() {
        synchronized (this.f6652d) {
            try {
                i(this.f6659k);
                r();
            } catch (Throwable th) {
                try {
                    if (!this.f6653e.f2193a.g()) {
                        androidx.compose.runtime.internal.l lVar = this.u;
                        try {
                            lVar.g(this.f6653e, this.v.G());
                            lVar.b();
                        } finally {
                            lVar.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    e();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0142 A[EDGE_INSN: B:165:0x0142->B:83:0x0142 BREAK  A[LOOP:2: B:151:0x00f5->B:81:0x0138], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0138 A[Catch: all -> 0x0128, LOOP:2: B:151:0x00f5->B:81:0x0138, LOOP_END, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x00f5, B:67:0x0104, B:69:0x010e, B:71:0x0114, B:73:0x0124, B:77:0x012d, B:83:0x0142, B:91:0x0164, B:94:0x0177, B:81:0x0138, B:86:0x014c, B:100:0x0195, B:102:0x01a1), top: B:151:0x00f5 }] */
    public final void i(androidx.compose.runtime.composer.gapbuffer.changelist.a aVar) throws Throwable {
        b bVarC;
        androidx.compose.runtime.internal.l lVarD;
        androidx.compose.runtime.internal.l lVar;
        long[] jArr;
        int i2;
        long[] jArr2;
        androidx.compose.runtime.internal.l lVar2;
        long j2;
        char c2;
        long j3;
        int i3;
        boolean zG;
        long j4;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2 = this.f6660l;
        i0 i0Var = this.v;
        androidx.compose.runtime.tooling.e eVarG = i0Var.G();
        androidx.compose.runtime.internal.l lVar3 = this.u;
        lVar3.g(this.f6653e, eVarG);
        try {
            if (aVar.b.S()) {
                try {
                    if (aVar2.b.S() && this.q == null) {
                        lVar3.b();
                    }
                    return;
                } finally {
                    lVar3.a();
                }
            }
            r1 r1Var = this.q;
            if (r1Var == null || (bVarC = r1Var.c()) == null) {
                bVarC = this.b;
            }
            r1 r1Var2 = this.q;
            try {
                Trace.beginSection(bVarC.equals(r1Var2 != null ? r1Var2.c() : null) ? "Compose:recordChanges" : "Compose:applyChanges");
                try {
                    r1 r1Var3 = this.q;
                    if (r1Var3 == null || (lVarD = r1Var3.d()) == null) {
                        lVarD = lVar3;
                    }
                    androidx.compose.runtime.composer.gapbuffer.h hVar = this.f6654f;
                    androidx.compose.runtime.tooling.e eVarG2 = i0Var.G();
                    androidx.compose.runtime.composer.gapbuffer.k kVarH = androidx.compose.runtime.composer.gapbuffer.j.d(hVar).h();
                    int i4 = 0;
                    try {
                        aVar.Y(bVarC, kVarH, lVarD, eVarG2);
                        kVarH.e(true);
                        bVarC.e();
                        Trace.endSection();
                        lVar3.c();
                        lVar3.d();
                        if (this.o) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.o = false;
                                androidx.collection.p0 p0Var = this.f6655g;
                                long[] jArr3 = p0Var.f2182a;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i5 = 0;
                                    while (true) {
                                        long j5 = jArr3[i5];
                                        char c3 = 7;
                                        long j6 = -9187201950435737472L;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i6 = 8;
                                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                                            int i8 = i4;
                                            while (i8 < i7) {
                                                if ((j5 & 255) < 128) {
                                                    c2 = c3;
                                                    int i9 = (i5 << 3) + i8;
                                                    j3 = j6;
                                                    Object obj = p0Var.b[i9];
                                                    Object obj2 = p0Var.f2183c[i9];
                                                    if (obj2 instanceof androidx.collection.q0) {
                                                        androidx.collection.q0 q0Var = (androidx.collection.q0) obj2;
                                                        Object[] objArr = q0Var.b;
                                                        long[] jArr4 = q0Var.f2188a;
                                                        int i10 = i6;
                                                        int length2 = jArr4.length - 2;
                                                        i2 = i8;
                                                        jArr2 = jArr3;
                                                        lVar2 = lVar3;
                                                        if (length2 >= 0) {
                                                            int i11 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j7 = jArr4[i11];
                                                                    j2 = j5;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j7) << c2) & j7 & j3) == j3) {
                                                                        if (i11 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i11++;
                                                                        jArr4 = jArr5;
                                                                        j5 = j2;
                                                                        i10 = 8;
                                                                    } else {
                                                                        int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                                                        for (int i13 = 0; i13 < i12; i13++) {
                                                                            if ((j7 & 255) < 128) {
                                                                                j4 = j7;
                                                                                int i14 = (i11 << 3) + i13;
                                                                                if (!((y1) objArr[i14]).a()) {
                                                                                    q0Var.m(i14);
                                                                                }
                                                                            } else {
                                                                                j4 = j7;
                                                                            }
                                                                            j7 = j4 >> i10;
                                                                        }
                                                                        if (i12 != i10) {
                                                                            break;
                                                                        }
                                                                        if (i11 != length2) {
                                                                            break;
                                                                        }
                                                                        i11++;
                                                                        jArr4 = jArr5;
                                                                        j5 = j2;
                                                                        i10 = 8;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j2 = j5;
                                                        }
                                                        zG = q0Var.g();
                                                    } else {
                                                        i2 = i8;
                                                        jArr2 = jArr3;
                                                        lVar2 = lVar3;
                                                        j2 = j5;
                                                        obj2.getClass();
                                                        zG = !((y1) obj2).a();
                                                    }
                                                    if (zG) {
                                                        p0Var.l(i9);
                                                    }
                                                    i3 = 8;
                                                } else {
                                                    i2 = i8;
                                                    jArr2 = jArr3;
                                                    lVar2 = lVar3;
                                                    j2 = j5;
                                                    c2 = c3;
                                                    j3 = j6;
                                                    i3 = i6;
                                                }
                                                j5 = j2 >> i3;
                                                i8 = i2 + 1;
                                                i6 = i3;
                                                c3 = c2;
                                                j6 = j3;
                                                lVar3 = lVar2;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            lVar = lVar3;
                                            if (i7 != i6) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            lVar = lVar3;
                                        }
                                        if (i5 == length) {
                                            break;
                                        }
                                        i5++;
                                        lVar3 = lVar;
                                        jArr3 = jArr;
                                        i4 = 0;
                                    }
                                } else {
                                    lVar = lVar3;
                                }
                                l();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            lVar = lVar3;
                        }
                        try {
                            if (aVar2.b.S() && this.q == null) {
                                lVar.b();
                            }
                            return;
                        } finally {
                            lVar.a();
                        }
                    } catch (Throwable th3) {
                        try {
                            kVarH.e(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (aVar2.b.S() && this.q == null) {
                lVar3.b();
            }
            throw th;
        } finally {
            lVar3.a();
        }
    }

    @Override // androidx.compose.runtime.p
    public final boolean isDisposed() {
        return this.w == 3;
    }

    public final void j() {
        synchronized (this.f6652d) {
            try {
                androidx.compose.runtime.composer.gapbuffer.changelist.a aVar = this.f6660l;
                aVar.getClass();
                if (!aVar.b.S()) {
                    i(this.f6660l);
                }
            } catch (Throwable th) {
                try {
                    if (!this.f6653e.f2193a.g()) {
                        androidx.compose.runtime.internal.l lVar = this.u;
                        try {
                            lVar.g(this.f6653e, this.v.G());
                            lVar.b();
                        } finally {
                            lVar.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    e();
                    throw th2;
                }
            }
        }
    }

    public final void k() {
        synchronized (this.f6652d) {
            try {
                this.v.v = null;
                if (!this.f6653e.f2193a.g()) {
                    androidx.compose.runtime.internal.l lVar = this.u;
                    try {
                        lVar.g(this.f6653e, this.v.G());
                        lVar.b();
                        lVar.a();
                    } catch (Throwable th) {
                        lVar.a();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.f6653e.f2193a.g()) {
                        androidx.compose.runtime.internal.l lVar2 = this.u;
                        try {
                            lVar2.g(this.f6653e, this.v.G());
                            lVar2.b();
                        } finally {
                            lVar2.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    e();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1 A[LOOP:2: B:16:0x005a->B:30:0x00a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b0 A[EDGE_INSN: B:83:0x00b0->B:32:0x00b0 BREAK  A[LOOP:2: B:16:0x005a->B:30:0x00a1], SYNTHETIC] */
    public final void l() {
        char c2;
        long j2;
        long j3;
        long j4;
        long[] jArr;
        long[] jArr2;
        int i2;
        long j5;
        char c3;
        long j6;
        long j7;
        int i3;
        boolean zG;
        int i4;
        long j8;
        androidx.collection.p0 p0Var = this.f6658j;
        long[] jArr3 = p0Var.f2182a;
        int length = jArr3.length - 2;
        char c4 = 7;
        long j9 = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            long j10 = 128;
            while (true) {
                long j11 = jArr3[i6];
                j3 = 255;
                if ((((~j11) << c4) & j11 & j9) != j9) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j11 & 255) < j10) {
                            c3 = c4;
                            int i9 = (i6 << 3) + i8;
                            j6 = j9;
                            Object obj = p0Var.b[i9];
                            Object obj2 = p0Var.f2183c[i9];
                            boolean z = obj2 instanceof androidx.collection.q0;
                            androidx.collection.p0 p0Var2 = this.f6655g;
                            if (z) {
                                androidx.collection.q0 q0Var = (androidx.collection.q0) obj2;
                                Object[] objArr = q0Var.b;
                                long[] jArr4 = q0Var.f2188a;
                                j7 = j10;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j5 = j11;
                                    int i10 = i5;
                                    int i11 = 0;
                                    while (true) {
                                        long j12 = jArr4[i11];
                                        jArr2 = jArr3;
                                        i2 = length;
                                        if ((((~j12) << c3) & j12 & j6) == j6) {
                                            if (i11 != length2) {
                                                break;
                                                break;
                                            }
                                            i11++;
                                            jArr3 = jArr2;
                                            length = i2;
                                            i10 = 8;
                                        } else {
                                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j12 & 255) < j7) {
                                                    i4 = i13;
                                                    int i14 = (i11 << 3) + i4;
                                                    j8 = j12;
                                                    if (!p0Var2.c((a0) objArr[i14])) {
                                                        q0Var.m(i14);
                                                    }
                                                } else {
                                                    i4 = i13;
                                                    j8 = j12;
                                                }
                                                j12 = j8 >> i10;
                                                i13 = i4 + 1;
                                            }
                                            if (i12 != i10) {
                                                break;
                                            }
                                            if (i11 != length2) {
                                                break;
                                            }
                                            i11++;
                                            jArr3 = jArr2;
                                            length = i2;
                                            i10 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i2 = length;
                                    j5 = j11;
                                }
                                zG = q0Var.g();
                            } else {
                                jArr2 = jArr3;
                                i2 = length;
                                j5 = j11;
                                j7 = j10;
                                obj2.getClass();
                                zG = !p0Var2.c((a0) obj2);
                            }
                            if (zG) {
                                p0Var.l(i9);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i2 = length;
                            j5 = j11;
                            c3 = c4;
                            j6 = j9;
                            j7 = j10;
                            i3 = i5;
                        }
                        j11 = j5 >> i3;
                        i8++;
                        i5 = i3;
                        c4 = c3;
                        j9 = j6;
                        j10 = j7;
                        jArr3 = jArr2;
                        length = i2;
                    }
                    jArr = jArr3;
                    int i15 = length;
                    c2 = c4;
                    j2 = j9;
                    j4 = j10;
                    if (i7 != i5) {
                        break;
                    } else {
                        length = i15;
                    }
                } else {
                    jArr = jArr3;
                    c2 = c4;
                    j2 = j9;
                    j4 = j10;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                c4 = c2;
                j9 = j2;
                j10 = j4;
                jArr3 = jArr;
                i5 = 8;
            }
        } else {
            c2 = 7;
            j2 = -9187201950435737472L;
            j3 = 255;
            j4 = 128;
        }
        androidx.collection.q0 q0Var2 = this.f6657i;
        if (!q0Var2.h()) {
            return;
        }
        Object[] objArr2 = q0Var2.b;
        long[] jArr5 = q0Var2.f2188a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j13 = jArr5[i16];
            if ((((~j13) << c2) & j13 & j2) != j2) {
                int i17 = 8 - ((~(i16 - length3)) >>> 31);
                for (int i18 = 0; i18 < i17; i18++) {
                    if ((j13 & j3) < j4) {
                        int i19 = (i16 << 3) + i18;
                        if (!(((y1) objArr2[i19]).f6842g != null)) {
                            q0Var2.m(i19);
                        }
                    }
                    j13 >>= 8;
                }
                if (i17 != 8) {
                    return;
                }
            }
            if (i16 == length3) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final boolean m() {
        boolean z;
        synchronized (this.f6652d) {
            z = true;
            if (this.w != 1) {
                z = false;
            }
            if (z) {
                this.w = 0;
            }
        }
        return z;
    }

    public final void n(Function2 function2) {
        try {
            synchronized (this.f6652d) {
                q();
                androidx.collection.p0 p0Var = this.n;
                this.n = com.bumptech.glide.d.B();
                try {
                    i0 i0Var = this.v;
                    j2 j2Var = this.p;
                    if (!i0Var.f6542e.b.S()) {
                        o.a("Expected applyChanges() to have been called");
                    }
                    i0Var.P = j2Var;
                    try {
                        i0Var.p(p0Var, function2);
                        i0Var.P = null;
                    } catch (Throwable th) {
                        i0Var.P = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.n = p0Var;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.f6653e.f2193a.g()) {
                    androidx.compose.runtime.internal.l lVar = this.u;
                    try {
                        lVar.g(this.f6653e, this.v.G());
                        lVar.b();
                    } finally {
                        lVar.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                e();
                throw th4;
            }
        }
    }

    public final r1 o(boolean z, Function2 function2) {
        if (this.q != null) {
            s1.b("A pausable composition is in progress");
        }
        r1 r1Var = new r1(this, this.f6650a, this.v, this.f6653e, function2, z, this.b, this.f6652d);
        this.q = r1Var;
        return r1Var;
    }

    public final void p() {
        synchronized (this.f6652d) {
            try {
                if (this.q != null) {
                    s1.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z = this.f6654f.b == 0;
                if (!z || !this.f6653e.f2193a.g()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        androidx.compose.runtime.internal.l lVar = this.u;
                        try {
                            lVar.g(this.f6653e, this.v.G());
                            if (!z) {
                                androidx.compose.runtime.composer.gapbuffer.h hVar = this.f6654f;
                                androidx.compose.runtime.internal.l lVar2 = this.u;
                                androidx.compose.runtime.composer.gapbuffer.k kVarH = hVar.h();
                                try {
                                    kVarH.n(kVarH.t, new androidx.compose.foundation.contextmenu.f(8, lVar2, kVarH));
                                    kVarH.e(true);
                                    this.b.e();
                                    lVar.c();
                                } catch (Throwable th) {
                                    kVarH.e(false);
                                    throw th;
                                }
                            }
                            lVar.b();
                            lVar.a();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            lVar.a();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                this.f6655g.a();
                this.f6658j.a();
                this.n.a();
                this.f6659k.b.Q();
                this.f6660l.b.Q();
                i0 i0Var = this.v;
                i0Var.E.clear();
                i0Var.s.clear();
                i0Var.f6542e.b.Q();
                i0Var.v = null;
                this.w = 1;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public final void q() {
        Object obj = t.f6797a;
        AtomicReference atomicReference = this.f6651c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                o.b("pending composition has not been applied");
                androidx.work.impl.model.p.e();
                return;
            }
            if (andSet instanceof Set) {
                g((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                o.b("corrupt pendingModifications drain: " + atomicReference);
                androidx.work.impl.model.p.e();
                return;
            }
            for (Set set : (Set[]) andSet) {
                g(set, true);
            }
        }
    }

    public final void r() {
        AtomicReference atomicReference = this.f6651c;
        Object andSet = atomicReference.getAndSet(null);
        if (Intrinsics.e(andSet, t.f6797a)) {
            return;
        }
        if (andSet instanceof Set) {
            g((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                g(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.q == null) {
                o.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            o.b("corrupt pendingModifications drain: " + atomicReference);
            androidx.work.impl.model.p.e();
        }
    }

    public final void s() {
        EmptySet emptySet = EmptySet.f87282a;
        AtomicReference atomicReference = this.f6651c;
        Object andSet = atomicReference.getAndSet(emptySet);
        if (Intrinsics.e(andSet, t.f6797a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            g((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            o.b("corrupt pendingModifications drain: " + atomicReference);
            androidx.work.impl.model.p.e();
            return;
        }
        for (Set set : (Set[]) andSet) {
            g(set, false);
        }
    }

    public final void t() {
        String str;
        int i2 = this.w;
        if (i2 != 0) {
            if (i2 == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i2 != 2) {
                str = i2 != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            s1.b(str);
        }
        if (this.q == null) {
            return;
        }
        s1.b("A pausable composition is in progress");
    }

    public final void u(ArrayList arrayList) {
        androidx.collection.r0 r0Var = this.f6653e;
        i0 i0Var = this.v;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((b1) ((Pair) arrayList.get(i2)).f87263a).b().equals(this)) {
                o.a("Check failed");
                break;
            }
        }
        try {
            i0Var.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    i0Var.J(arrayList);
                    i0Var.j();
                    Trace.endSection();
                } catch (Throwable th) {
                    i0Var.a();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!r0Var.f2193a.g()) {
                    androidx.compose.runtime.internal.l lVar = this.u;
                    try {
                        lVar.g(r0Var, i0Var.G());
                        lVar.b();
                    } finally {
                        lVar.a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                e();
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1 A[Catch: all -> 0x0044, LOOP:0: B:48:0x008a->B:60:0x00c1, LOOP_END, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9 A[Catch: all -> 0x0044, EDGE_INSN: B:64:0x00c9->B:65:0x00ce BREAK  A[LOOP:0: B:48:0x008a->B:60:0x00c1], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0009, B:6:0x000e, B:8:0x0016, B:10:0x001d, B:14:0x0027, B:16:0x0031, B:13:0x0022, B:25:0x0049, B:27:0x004f, B:32:0x005a, B:36:0x0060, B:37:0x0068, B:40:0x006e, B:41:0x0074, B:43:0x007a, B:45:0x007e, B:48:0x008a, B:50:0x009a, B:52:0x00a6, B:54:0x00af, B:57:0x00b9, B:60:0x00c1, B:61:0x00c4, B:64:0x00c9), top: B:77:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c9 A[SYNTHETIC] */
    public final InvalidationResult v(y1 y1Var, androidx.compose.runtime.composer.gapbuffer.b bVar, Object obj) {
        synchronized (this.f6652d) {
            try {
                s sVar = this.r;
                s sVar2 = null;
                if (sVar != null) {
                    androidx.compose.runtime.composer.gapbuffer.h hVar = this.f6654f;
                    int i2 = this.s;
                    if (hVar.f6402g) {
                        o.a("Writer is active");
                    }
                    if (i2 < 0 || i2 >= hVar.b) {
                        o.a("Invalid group index");
                    }
                    androidx.compose.runtime.composer.gapbuffer.b bVarE = com.facebook.appevents.c.e(bVar);
                    if (hVar.i(bVarE)) {
                        int i3 = hVar.f6397a[(i2 * 5) + 3] + i2;
                        int i4 = bVarE.f6316a;
                        if (i2 > i4 || i4 >= i3) {
                            sVar = null;
                        }
                    } else {
                        sVar = null;
                    }
                    sVar2 = sVar;
                }
                if (sVar2 == null) {
                    i0 i0Var = this.v;
                    if (i0Var.F && i0Var.p0(y1Var, obj)) {
                        return InvalidationResult.IMMINENT;
                    }
                    if (obj != null) {
                        boolean z = obj instanceof a0;
                        androidx.collection.p0 p0Var = this.n;
                        if (z) {
                            Object objG = p0Var.g(y1Var);
                            if (objG == null) {
                                com.bumptech.glide.d.s(this.n, y1Var, obj);
                                break;
                            }
                            if (objG instanceof androidx.collection.q0) {
                                androidx.collection.q0 q0Var = (androidx.collection.q0) objG;
                                Object[] objArr = q0Var.b;
                                long[] jArr = q0Var.f2188a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    com.bumptech.glide.d.s(this.n, y1Var, obj);
                                    break;
                                }
                                int i5 = 0;
                                loop0: while (true) {
                                    long j2 = jArr[i5];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((255 & j2) < 128 && objArr[(i5 << 3) + i7] == w0.f6822e) {
                                                break loop0;
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i6 == 8) {
                                            if (i5 == length) {
                                                i5++;
                                            }
                                        }
                                        com.bumptech.glide.d.s(this.n, y1Var, obj);
                                        break;
                                    }
                                    if (i5 == length) {
                                        com.bumptech.glide.d.s(this.n, y1Var, obj);
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                if (objG != w0.f6822e) {
                                    com.bumptech.glide.d.s(this.n, y1Var, obj);
                                    break;
                                }
                            }
                        } else {
                            p0Var.m(y1Var, w0.f6822e);
                        }
                    } else {
                        this.n.m(y1Var, w0.f6822e);
                    }
                }
                if (sVar2 != null) {
                    return sVar2.v(y1Var, bVar, obj);
                }
                this.f6650a.n(this);
                return this.v.F ? InvalidationResult.DEFERRED : InvalidationResult.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void w(Object obj) {
        Object objG = this.f6655g.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof androidx.collection.q0;
        androidx.collection.p0 p0Var = this.f6661m;
        if (!z) {
            y1 y1Var = (y1) objG;
            if (y1Var.b(obj) == InvalidationResult.IMMINENT) {
                com.bumptech.glide.d.s(p0Var, obj, y1Var);
                return;
            }
            return;
        }
        androidx.collection.q0 q0Var = (androidx.collection.q0) objG;
        Object[] objArr = q0Var.b;
        long[] jArr = q0Var.f2188a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        y1 y1Var2 = (y1) objArr[(i2 << 3) + i4];
                        if (y1Var2.b(obj) == InvalidationResult.IMMINENT) {
                            com.bumptech.glide.d.s(p0Var, obj, y1Var2);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    public final boolean x(Set set) {
        boolean z = set instanceof androidx.compose.runtime.collection.e;
        androidx.collection.p0 p0Var = this.f6658j;
        androidx.collection.p0 p0Var2 = this.f6655g;
        if (z) {
            androidx.collection.q0 q0Var = ((androidx.compose.runtime.collection.e) set).f6312a;
            Object[] objArr = q0Var.b;
            long[] jArr = q0Var.f2188a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                loop0: while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                Object obj = objArr[(i2 << 3) + i4];
                                if (p0Var2.c(obj) || p0Var.c(obj)) {
                                    break loop0;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (p0Var2.c(obj2) || p0Var.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean y() {
        synchronized (this.f6652d) {
            r1 r1Var = this.q;
            boolean z = false;
            if (r1Var != null && !r1Var.f()) {
                r1Var.h();
                r1Var.c().g();
                return false;
            }
            q();
            try {
                androidx.collection.p0 p0Var = this.n;
                this.n = com.bumptech.glide.d.B();
                try {
                    i0 i0Var = this.v;
                    j2 j2Var = this.p;
                    androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = i0Var.f6542e.b;
                    if (!n0Var.S()) {
                        o.a("Expected applyChanges() to have been called");
                    }
                    if (p0Var.f2185e > 0 || !i0Var.s.isEmpty()) {
                        i0Var.P = j2Var;
                        try {
                            i0Var.p(p0Var, null);
                            i0Var.P = null;
                            z = !n0Var.S();
                        } catch (Throwable th) {
                            i0Var.P = null;
                            throw th;
                        }
                    }
                    if (!z) {
                        r();
                    }
                    return z;
                } catch (Throwable th2) {
                    this.n = p0Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.f6653e.f2193a.g()) {
                        androidx.compose.runtime.internal.l lVar = this.u;
                        try {
                            lVar.g(this.f6653e, this.v.G());
                            lVar.b();
                        } finally {
                            lVar.a();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    e();
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(androidx.compose.runtime.collection.e eVar) {
        Object obj;
        while (true) {
            Object obj2 = this.f6651c.get();
            if (obj2 == null || obj2.equals(t.f6797a)) {
                obj = eVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, eVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    androidx.core.view.d2.g(this.f6651c, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = eVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f6651c;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f6652d) {
                            r();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }
}

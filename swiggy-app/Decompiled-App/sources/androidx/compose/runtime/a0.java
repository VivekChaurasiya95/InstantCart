package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends androidx.compose.runtime.snapshots.d0 implements y2 {
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w0 f6274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public z f6275d = new z(androidx.compose.runtime.snapshots.m.j().g());

    public a0(w0 w0Var, Function0 function0) {
        this.b = function0;
        this.f6274c = w0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final void b(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        this.f6275d = (z) e0Var;
    }

    @Override // androidx.compose.runtime.snapshots.c0
    public final androidx.compose.runtime.snapshots.e0 c() {
        return this.f6275d;
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        Function1 function1E = androidx.compose.runtime.snapshots.m.j().e();
        if (function1E != null) {
            function1E.invoke(this);
        }
        androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
        return i((z) androidx.compose.runtime.snapshots.m.i(this.f6275d, fVarJ), fVarJ, true, this.b).f6847f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final z i(z zVar, androidx.compose.runtime.snapshots.f fVar, boolean z, Function0 function0) {
        z zVar2;
        w0 w0Var;
        int i2;
        if (zVar.c(this, fVar)) {
            if (z) {
                androidx.compose.runtime.collection.c cVarF = t.f();
                Object[] objArr = cVarF.f6310a;
                int i3 = cVarF.f6311c;
                for (int i4 = 0; i4 < i3; i4++) {
                    ((h0) objArr[i4]).b();
                }
                try {
                    androidx.collection.h0 h0Var = zVar.f6846e;
                    androidx.work.impl.model.z zVar3 = x2.f6834a;
                    androidx.compose.runtime.internal.h hVar = (androidx.compose.runtime.internal.h) zVar3.j();
                    if (hVar == null) {
                        hVar = new androidx.compose.runtime.internal.h();
                        zVar3.M(hVar);
                    }
                    int i5 = hVar.f6575a;
                    Object[] objArr2 = h0Var.b;
                    int[] iArr = h0Var.f2141c;
                    long[] jArr = h0Var.f2140a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i6 = 0;
                        while (true) {
                            long j2 = jArr[i6];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i6 != length) {
                                    break;
                                    break;
                                }
                                i6++;
                            } else {
                                int i7 = 8;
                                int i8 = 8 - ((~(i6 - length)) >>> 31);
                                int i9 = 0;
                                while (i9 < i8) {
                                    if ((j2 & 255) < 128) {
                                        int i10 = (i6 << 3) + i9;
                                        androidx.compose.runtime.snapshots.c0 c0Var = (androidx.compose.runtime.snapshots.c0) objArr2[i10];
                                        i2 = i7;
                                        hVar.f6575a = i5 + iArr[i10];
                                        Function1 function1E = fVar.e();
                                        if (function1E != null) {
                                            function1E.invoke(c0Var);
                                        }
                                    } else {
                                        i2 = i7;
                                    }
                                    j2 >>= i2;
                                    i9++;
                                    i7 = i2;
                                }
                                if (i8 != i7) {
                                    break;
                                }
                                if (i6 != length) {
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                    hVar.f6575a = i5;
                } finally {
                    Object[] objArr3 = cVarF.f6310a;
                    int i11 = cVarF.f6311c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        ((h0) objArr3[i12]).a();
                    }
                }
            }
            return zVar;
        }
        androidx.collection.h0 h0Var2 = new androidx.collection.h0();
        androidx.work.impl.model.z zVar4 = x2.f6834a;
        androidx.compose.runtime.internal.h hVar2 = (androidx.compose.runtime.internal.h) zVar4.j();
        if (hVar2 == null) {
            hVar2 = new androidx.compose.runtime.internal.h();
            zVar4.M(hVar2);
        }
        int i13 = hVar2.f6575a;
        androidx.compose.runtime.collection.c cVarF2 = t.f();
        Object[] objArr4 = cVarF2.f6310a;
        int i14 = cVarF2.f6311c;
        for (int i15 = 0; i15 < i14; i15++) {
            ((h0) objArr4[i15]).b();
        }
        try {
            hVar2.f6575a = i13 + 1;
            Object objI = androidx.compose.runtime.snapshots.q.i(new androidx.compose.foundation.text.z0(this, hVar2, h0Var2, i13, 1), function0);
            hVar2.f6575a = i13;
            Object[] objArr5 = cVarF2.f6310a;
            int i16 = cVarF2.f6311c;
            for (int i17 = 0; i17 < i16; i17++) {
                ((h0) objArr5[i17]).a();
            }
            Object obj = androidx.compose.runtime.snapshots.m.f6749c;
            synchronized (obj) {
                try {
                    androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
                    Object obj2 = zVar.f6847f;
                    if (obj2 == z.f6843h || (w0Var = this.f6274c) == null || !w0Var.a(objI, obj2)) {
                        z zVar5 = this.f6275d;
                        synchronized (obj) {
                            androidx.compose.runtime.snapshots.e0 e0VarM = androidx.compose.runtime.snapshots.m.m(zVar5, this);
                            e0VarM.a(zVar5);
                            e0VarM.f6715a = fVarJ.g();
                            zVar2 = (z) e0VarM;
                            zVar2.f6846e = h0Var2;
                            zVar2.f6848g = zVar2.d(this, fVarJ);
                            zVar2.f6847f = objI;
                        }
                        return zVar2;
                    }
                    zVar.f6846e = h0Var2;
                    zVar.f6848g = zVar.d(this, fVarJ);
                    zVar2 = zVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            androidx.compose.runtime.internal.h hVar3 = (androidx.compose.runtime.internal.h) x2.f6834a.j();
            if (hVar3 == null || hVar3.f6575a != 0) {
                return zVar2;
            }
            androidx.compose.runtime.snapshots.m.j().m();
            synchronized (obj) {
                androidx.compose.runtime.snapshots.f fVarJ2 = androidx.compose.runtime.snapshots.m.j();
                zVar2.f6844c = fVarJ2.g();
                zVar2.f6845d = fVarJ2.h();
                return zVar2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = cVarF2.f6310a;
            int i18 = cVarF2.f6311c;
            for (int i19 = 0; i19 < i18; i19++) {
                ((h0) objArr6[i19]).a();
            }
            throw th2;
        }
    }

    public final z j() {
        androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
        return i((z) androidx.compose.runtime.snapshots.m.i(this.f6275d, fVarJ), fVarJ, false, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        z zVar = (z) androidx.compose.runtime.snapshots.m.h(this.f6275d);
        sb.append(zVar.c(this, androidx.compose.runtime.snapshots.m.j()) ? String.valueOf(zVar.f6847f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}

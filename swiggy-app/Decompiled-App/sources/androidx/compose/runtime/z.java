package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class z extends androidx.compose.runtime.snapshots.e0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f6843h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.collection.h0 f6846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6848g;

    public z(long j2) {
        super(j2);
        androidx.collection.h0 h0Var = androidx.collection.t0.f2197a;
        h0Var.getClass();
        this.f6846e = h0Var;
        this.f6847f = f6843h;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final void a(androidx.compose.runtime.snapshots.e0 e0Var) {
        e0Var.getClass();
        z zVar = (z) e0Var;
        this.f6846e = zVar.f6846e;
        this.f6847f = zVar.f6847f;
        this.f6848g = zVar.f6848g;
    }

    @Override // androidx.compose.runtime.snapshots.e0
    public final androidx.compose.runtime.snapshots.e0 b(long j2) {
        return new z(j2);
    }

    public final boolean c(a0 a0Var, androidx.compose.runtime.snapshots.f fVar) {
        boolean z;
        boolean z2;
        Object obj = androidx.compose.runtime.snapshots.m.f6749c;
        synchronized (obj) {
            z = true;
            z2 = (this.f6844c == fVar.g() && this.f6845d == fVar.h()) ? false : true;
        }
        if (this.f6847f == f6843h || (z2 && this.f6848g != d(a0Var, fVar))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.f6844c = fVar.g();
            this.f6845d = fVar.h();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d8 A[PHI: r11
  0x00d8: PHI (r11v1 int) = (r11v0 int), (r11v2 int) binds: [B:30:0x00a9, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[Catch: all -> 0x00cc, LOOP:3: B:29:0x009c->B:44:0x00de, LOOP_END, TryCatch #0 {all -> 0x00cc, blocks: (B:12:0x0025, B:15:0x0032, B:17:0x0041, B:19:0x004f, B:21:0x0059, B:24:0x0076, B:26:0x007a, B:29:0x009c, B:31:0x00ab, B:33:0x00b5, B:35:0x00bb, B:38:0x00cf, B:47:0x00f8, B:44:0x00de, B:46:0x00e8), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014c A[LOOP:5: B:62:0x014a->B:63:0x014c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8 A[EDGE_INSN: B:84:0x00f8->B:47:0x00f8 BREAK  A[LOOP:3: B:29:0x009c->B:44:0x00de], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.runtime.z] */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.snapshots.e0] */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.runtime.snapshots.e0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v3, types: [int] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public final int d(a0 a0Var, androidx.compose.runtime.snapshots.f fVar) {
        androidx.collection.h0 h0Var;
        int iIdentityHashCode;
        Object[] objArr;
        int i2;
        int i3;
        long[] jArr;
        int i4;
        Object[] objArr2;
        long[] jArr2;
        ?? r25;
        Object[] objArr3;
        long j2;
        long j3;
        int i5;
        ?? r26;
        ?? I;
        synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
            h0Var = this.f6846e;
        }
        int i6 = 7;
        if (h0Var.f2143e == 0) {
            return 7;
        }
        androidx.compose.runtime.collection.c cVarF = t.f();
        Object[] objArr4 = cVarF.f6310a;
        int i7 = cVarF.f6311c;
        boolean z = false;
        for (int i8 = 0; i8 < i7; i8++) {
            ((h0) objArr4[i8]).b();
        }
        try {
            Object[] objArr5 = h0Var.b;
            int[] iArr = h0Var.f2141c;
            long[] jArr3 = h0Var.f2140a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                iIdentityHashCode = 7;
                int i9 = 0;
                while (true) {
                    long j4 = jArr3[i9];
                    long j5 = -9187201950435737472L;
                    if ((((~j4) << i6) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8;
                        int i11 = 8 - ((~(i9 - length)) >>> 31);
                        i4 = i6;
                        ?? r3 = z;
                        while (r3 < i11) {
                            if ((j4 & 255) < 128) {
                                ?? r18 = (i9 << 3) + r3;
                                j3 = j5;
                                androidx.compose.runtime.snapshots.c0 c0Var = (androidx.compose.runtime.snapshots.c0) objArr5[r18];
                                int i12 = i10;
                                if (iArr[r18] != 1) {
                                    jArr2 = jArr3;
                                    r25 = r3;
                                    objArr3 = objArr5;
                                    j2 = j4;
                                } else {
                                    if (c0Var instanceof a0) {
                                        a0 a0Var2 = (a0) c0Var;
                                        I = a0Var2.i((z) androidx.compose.runtime.snapshots.m.i(a0Var2.f6275d, fVar), fVar, z, a0Var2.b);
                                        androidx.collection.h0 h0Var2 = I.f6846e;
                                        Object[] objArr6 = h0Var2.b;
                                        long[] jArr4 = h0Var2.f2140a;
                                        int length2 = jArr4.length - 2;
                                        jArr2 = jArr3;
                                        r26 = r3;
                                        objArr3 = objArr5;
                                        if (length2 >= 0) {
                                            int i13 = 0;
                                            while (true) {
                                                long j6 = jArr4[i13];
                                                j2 = j4;
                                                int iIdentityHashCode2 = iIdentityHashCode;
                                                if ((((~j6) << i4) & j6 & j3) == j3) {
                                                    iIdentityHashCode = iIdentityHashCode2;
                                                    if (i13 != length2) {
                                                        break;
                                                        break;
                                                    }
                                                    i13++;
                                                    j4 = j2;
                                                    i12 = 8;
                                                } else {
                                                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                    for (int i15 = 0; i15 < i14; i15++) {
                                                        if ((j6 & 255) < 128) {
                                                            iIdentityHashCode2 = (iIdentityHashCode2 * 31) + System.identityHashCode((androidx.compose.runtime.snapshots.c0) objArr6[(i13 << 3) + i15]);
                                                        }
                                                        j6 >>= i12;
                                                    }
                                                    if (i14 != i12) {
                                                        iIdentityHashCode = iIdentityHashCode2;
                                                        break;
                                                    }
                                                    iIdentityHashCode = iIdentityHashCode2;
                                                    if (i13 != length2) {
                                                        break;
                                                    }
                                                    i13++;
                                                    j4 = j2;
                                                    i12 = 8;
                                                }
                                            }
                                        } else {
                                            j2 = j4;
                                        }
                                    } else {
                                        jArr2 = jArr3;
                                        r26 = r3;
                                        objArr3 = objArr5;
                                        j2 = j4;
                                        I = androidx.compose.runtime.snapshots.m.i(c0Var.c(), fVar);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(I)) * 31) + Long.hashCode(I.f6715a);
                                    r25 = r26;
                                }
                                i5 = 8;
                            } else {
                                jArr2 = jArr3;
                                r25 = r3;
                                objArr3 = objArr5;
                                j2 = j4;
                                j3 = j5;
                                i5 = i10;
                            }
                            j4 = j2 >> i5;
                            i10 = i5;
                            j5 = j3;
                            objArr5 = objArr3;
                            z = false;
                            r3 = r25 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        objArr2 = objArr5;
                        if (i11 != i10) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i4 = i6;
                        objArr2 = objArr5;
                    }
                    if (i9 != length) {
                        i9++;
                        i6 = i4;
                        jArr3 = jArr;
                        objArr5 = objArr2;
                        z = false;
                    } else {
                        i6 = iIdentityHashCode;
                    }
                }
                objArr = cVarF.f6310a;
                i2 = cVarF.f6311c;
                for (i3 = 0; i3 < i2; i3++) {
                    ((h0) objArr[i3]).a();
                }
                return iIdentityHashCode;
            }
            iIdentityHashCode = i6;
            objArr = cVarF.f6310a;
            i2 = cVarF.f6311c;
            while (i3 < i2) {
                ((h0) objArr[i3]).a();
            }
            return iIdentityHashCode;
        } catch (Throwable th) {
            Object[] objArr7 = cVarF.f6310a;
            int i16 = cVarF.f6311c;
            for (int i17 = 0; i17 < i16; i17++) {
                ((h0) objArr7[i17]).a();
            }
            throw th;
        }
    }
}

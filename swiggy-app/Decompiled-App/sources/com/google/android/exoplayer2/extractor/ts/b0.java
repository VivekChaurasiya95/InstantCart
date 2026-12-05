package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17555a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f17557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.grid.w f17558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseArray f17559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseBooleanArray f17560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f17561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f17562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.flac.b f17563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.l f17564k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17566m;
    public boolean n;
    public boolean o;
    public e0 p;
    public int q;
    public int r;

    public b0(int i2, com.google.android.exoplayer2.util.w wVar, androidx.compose.foundation.lazy.grid.w wVar2) {
        this.f17558e = wVar2;
        this.f17555a = i2;
        if (i2 == 1 || i2 == 2) {
            this.b = Collections.singletonList(wVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(wVar);
        }
        this.f17556c = new com.bumptech.glide.util.a(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f17560g = sparseBooleanArray;
        this.f17561h = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f17559f = sparseArray;
        this.f17557d = new SparseIntArray();
        this.f17562i = new w(1);
        this.f17564k = com.google.android.exoplayer2.extractor.l.Z0;
        this.r = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (e0) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new a0(new in.swiggy.android.web.intentChooser.a(this)));
        this.p = null;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        com.google.android.exoplayer2.extractor.flac.b bVar;
        long j4;
        SparseArray sparseArray = this.f17559f;
        List list = this.b;
        com.google.android.exoplayer2.util.c.i(this.f17555a != 2);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            com.google.android.exoplayer2.util.w wVar = (com.google.android.exoplayer2.util.w) list.get(i2);
            synchronized (wVar) {
                j4 = wVar.b;
            }
            boolean z = j4 == -9223372036854775807L;
            if (!z) {
                long jC = wVar.c();
                z = (jC == -9223372036854775807L || jC == 0 || jC == j3) ? false : true;
            }
            if (z) {
                wVar.d(j3);
            }
        }
        if (j3 != 0 && (bVar = this.f17563j) != null) {
            bVar.d(j3);
        }
        this.f17556c.x(0);
        this.f17557d.clear();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((e0) sparseArray.valueAt(i3)).b();
        }
        this.q = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) throws EOFException, InterruptedIOException {
        byte[] bArr = this.f17556c.f15602a;
        com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
        gVar.i(bArr, 0, 940, false);
        for (int i2 = 0; i2 < 188; i2++) {
            int i3 = 0;
            while (true) {
                if (i3 >= 5) {
                    gVar.w(i2);
                    return true;
                }
                if (bArr[(i3 * 188) + i2] != 71) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f17564k = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.exoplayer2.extractor.ts.e0] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws ParserException, EOFException, InterruptedIOException {
        com.google.android.exoplayer2.extractor.k kVar2;
        int i2;
        int i3;
        ?? r3;
        int i4;
        boolean z;
        long j2;
        long jS;
        long j3 = ((com.google.android.exoplayer2.extractor.g) kVar).f17290c;
        boolean z2 = this.f17566m;
        int i5 = this.f17555a;
        if (z2) {
            long j4 = -9223372036854775807L;
            w wVar = this.f17562i;
            if (j3 != -1 && i5 != 2 && !wVar.f17749d) {
                int i6 = this.r;
                com.google.android.exoplayer2.util.w wVar2 = wVar.b;
                com.bumptech.glide.util.a aVar = wVar.f17748c;
                if (i6 <= 0) {
                    wVar.a(kVar);
                    return 0;
                }
                if (!wVar.f17751f) {
                    com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
                    long j5 = gVar.f17290c;
                    int iMin = (int) Math.min(112800L, j5);
                    long j6 = j5 - ((long) iMin);
                    if (gVar.f17291d != j6) {
                        mVar.f17312a = j6;
                        return 1;
                    }
                    aVar.x(iMin);
                    gVar.f17293f = 0;
                    gVar.i(aVar.f15602a, 0, iMin, false);
                    int i7 = aVar.b;
                    int i8 = aVar.f15603c;
                    for (int i9 = i8 - 188; i9 >= i7; i9--) {
                        byte[] bArr = aVar.f15602a;
                        int i10 = 0;
                        for (int i11 = -4; i11 <= 4; i11++) {
                            int i12 = (i11 * 188) + i9;
                            if (i12 >= i7 && i12 < i8 && bArr[i12] == 71) {
                                i10++;
                                if (i10 == 5) {
                                    long jS2 = in.swiggy.android.instamart_widgets.di.b.S(aVar, i9, i6);
                                    if (jS2 == -9223372036854775807L) {
                                        break;
                                    }
                                    j4 = jS2;
                                    break;
                                }
                            } else {
                                i10 = 0;
                            }
                        }
                    }
                    wVar.f17753h = j4;
                    wVar.f17751f = true;
                    return 0;
                }
                if (wVar.f17753h == -9223372036854775807L) {
                    wVar.a(kVar);
                    return 0;
                }
                if (wVar.f17750e) {
                    long j7 = wVar.f17752g;
                    if (j7 == -9223372036854775807L) {
                        wVar.a(kVar);
                        return 0;
                    }
                    long jB = wVar2.b(wVar.f17753h) - wVar2.b(j7);
                    wVar.f17754i = jB;
                    if (jB < 0) {
                        StringBuilder sb = new StringBuilder(65);
                        sb.append("Invalid duration: ");
                        sb.append(jB);
                        sb.append(". Using TIME_UNSET instead.");
                        LogInstrumentation.w("TsDurationReader", sb.toString());
                        wVar.f17754i = -9223372036854775807L;
                    }
                    wVar.a(kVar);
                    return 0;
                }
                com.google.android.exoplayer2.extractor.g gVar2 = (com.google.android.exoplayer2.extractor.g) kVar;
                int iMin2 = (int) Math.min(112800L, gVar2.f17290c);
                if (gVar2.f17291d != 0) {
                    mVar.f17312a = 0L;
                    return 1;
                }
                aVar.x(iMin2);
                gVar2.f17293f = 0;
                gVar2.i(aVar.f15602a, 0, iMin2, false);
                int i13 = aVar.f15603c;
                for (int i14 = aVar.b; i14 < i13; i14++) {
                    if (aVar.f15602a[i14] == 71) {
                        jS = in.swiggy.android.instamart_widgets.di.b.S(aVar, i14, i6);
                        if (jS != -9223372036854775807L) {
                            wVar.f17752g = jS;
                            wVar.f17750e = true;
                            return 0;
                        }
                    }
                }
                jS = -9223372036854775807L;
                wVar.f17752g = jS;
                wVar.f17750e = true;
                return 0;
            }
            if (this.n) {
                i2 = i5;
                i3 = 1;
                z = false;
                j2 = 0;
                j3 = j3;
            } else {
                this.n = true;
                long j8 = wVar.f17754i;
                if (j8 != -9223372036854775807L) {
                    com.google.android.exoplayer2.util.w wVar3 = wVar.b;
                    int i15 = this.r;
                    com.moengage.core.internal.utils.a aVar2 = new com.moengage.core.internal.utils.a(24);
                    androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j();
                    jVar.f4173a = i15;
                    jVar.b = wVar3;
                    jVar.f4174c = new com.bumptech.glide.util.a();
                    j3 = j3;
                    z = false;
                    i2 = i5;
                    j2 = 0;
                    i3 = 1;
                    com.google.android.exoplayer2.extractor.flac.b bVar = new com.google.android.exoplayer2.extractor.flac.b(aVar2, jVar, j8, j8 + 1, 0L, j3, 188L, 940);
                    this.f17563j = bVar;
                    this.f17564k.v(bVar.f17249a);
                } else {
                    i3 = 1;
                    i2 = i5;
                    z = false;
                    j2 = 0;
                    j3 = j3;
                    this.f17564k.v(new com.google.android.exoplayer2.extractor.n(j8));
                }
            }
            if (this.o) {
                this.o = z;
                a(j2, j2);
                if (((com.google.android.exoplayer2.extractor.g) kVar).f17291d != j2) {
                    mVar.f17312a = j2;
                    return i3;
                }
            }
            com.google.android.exoplayer2.extractor.flac.b bVar2 = this.f17563j;
            if (bVar2 != null && bVar2.f17250c != null) {
                return bVar2.b(kVar, mVar);
            }
            kVar2 = kVar;
            r3 = z;
        } else {
            kVar2 = kVar;
            i2 = i5;
            i3 = 1;
            r3 = 0;
        }
        com.bumptech.glide.util.a aVar3 = this.f17556c;
        byte[] bArr2 = aVar3.f15602a;
        if (9400 - aVar3.b < 188) {
            int iA = aVar3.a();
            if (iA > 0) {
                System.arraycopy(bArr2, aVar3.b, bArr2, r3, iA);
            }
            aVar3.y(iA, bArr2);
        }
        while (aVar3.a() < 188) {
            int i16 = aVar3.f15603c;
            int i17 = ((com.google.android.exoplayer2.extractor.g) kVar2).read(bArr2, i16, 9400 - i16);
            if (i17 == -1) {
                return -1;
            }
            aVar3.z(i16 + i17);
        }
        int i18 = aVar3.b;
        int i19 = aVar3.f15603c;
        byte[] bArr3 = aVar3.f15602a;
        int i20 = i18;
        while (i20 < i19 && bArr3[i20] != 71) {
            i20++;
        }
        aVar3.A(i20);
        int i21 = i20 + 188;
        if (i21 > i19) {
            int i22 = (i20 - i18) + this.q;
            this.q = i22;
            i4 = i2;
            if (i4 == 2 && i22 > 376) {
                throw ParserException.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            i4 = i2;
            this.q = r3;
        }
        int i23 = aVar3.f15603c;
        if (i21 > i23) {
            return r3;
        }
        int iD = aVar3.d();
        if ((8388608 & iD) != 0) {
            aVar3.A(i21);
            return r3;
        }
        ?? r8 = (4194304 & iD) != 0 ? i3 : r3;
        int i24 = (2096896 & iD) >> 8;
        ?? r10 = (iD & 32) != 0 ? i3 : r3;
        ?? r7 = (iD & 16) != 0 ? (e0) this.f17559f.get(i24) : 0;
        if (r7 == 0) {
            aVar3.A(i21);
            return r3;
        }
        if (i4 != 2) {
            int i25 = iD & 15;
            SparseIntArray sparseIntArray = this.f17557d;
            int i26 = sparseIntArray.get(i24, i25 - 1);
            sparseIntArray.put(i24, i25);
            if (i26 == i25) {
                aVar3.A(i21);
                return r3;
            }
            if (i25 != ((i26 + 1) & 15)) {
                r7.b();
            }
        }
        if (r10 != 0) {
            int iQ = aVar3.q();
            r8 = (r8 == true ? 1 : 0) | ((aVar3.q() & 64) != 0 ? 2 : r3);
            aVar3.B(iQ - 1);
        }
        boolean z3 = this.f17566m;
        if (i4 == 2 || z3 || !this.f17561h.get(i24, r3)) {
            aVar3.z(i21);
            r7.c(r8, aVar3);
            aVar3.z(i23);
        }
        if (i4 != 2 && !z3 && this.f17566m && j3 != -1) {
            this.o = i3;
        }
        aVar3.A(i21);
        return r3;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}

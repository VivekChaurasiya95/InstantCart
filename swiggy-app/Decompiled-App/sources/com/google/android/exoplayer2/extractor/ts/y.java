package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements com.google.android.exoplayer2.extractor.j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.flac.b f17768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.l f17769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17770k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.w f17761a = new com.google.android.exoplayer2.util.w(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17762c = new com.bumptech.glide.util.a(4096);
    public final SparseArray b = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f17763d = new w(0);

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        long j4;
        SparseArray sparseArray = this.b;
        com.google.android.exoplayer2.util.w wVar = this.f17761a;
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
        com.google.android.exoplayer2.extractor.flac.b bVar = this.f17768i;
        if (bVar != null) {
            bVar.d(j3);
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            x xVar = (x) sparseArray.valueAt(i2);
            xVar.f17759f = false;
            xVar.f17755a.b();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) throws EOFException, InterruptedIOException {
        byte[] bArr = new byte[14];
        com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
        gVar.i(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            gVar.b(bArr[13] & 7, false);
            gVar.i(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        this.f17769j = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0233  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws EOFException, InterruptedIOException {
        char c2;
        ?? r3;
        h jVar;
        long j2;
        com.google.android.exoplayer2.util.c.j(this.f17769j);
        long j3 = ((com.google.android.exoplayer2.extractor.g) kVar).f17290c;
        long j4 = -9223372036854775807L;
        w wVar = this.f17763d;
        if (j3 != -1) {
            c2 = 3;
            if (!wVar.f17749d) {
                com.google.android.exoplayer2.util.w wVar2 = wVar.b;
                com.bumptech.glide.util.a aVar = wVar.f17748c;
                if (!wVar.f17751f) {
                    com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
                    long j5 = gVar.f17290c;
                    int iMin = (int) Math.min(20000L, j5);
                    long j6 = j5 - ((long) iMin);
                    if (gVar.f17291d != j6) {
                        mVar.f17312a = j6;
                        return 1;
                    }
                    aVar.x(iMin);
                    gVar.f17293f = 0;
                    gVar.i(aVar.f15602a, 0, iMin, false);
                    int i2 = aVar.b;
                    for (int i3 = aVar.f15603c - 4; i3 >= i2; i3--) {
                        if (w.b(i3, aVar.f15602a) == 442) {
                            aVar.A(i3 + 4);
                            long jC = w.c(aVar);
                            if (jC != -9223372036854775807L) {
                                j4 = jC;
                                break;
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
                        LogInstrumentation.w("PsDurationReader", sb.toString());
                        wVar.f17754i = -9223372036854775807L;
                    }
                    wVar.a(kVar);
                    return 0;
                }
                com.google.android.exoplayer2.extractor.g gVar2 = (com.google.android.exoplayer2.extractor.g) kVar;
                int iMin2 = (int) Math.min(20000L, gVar2.f17290c);
                if (gVar2.f17291d != 0) {
                    mVar.f17312a = 0L;
                    return 1;
                }
                aVar.x(iMin2);
                gVar2.f17293f = 0;
                gVar2.i(aVar.f15602a, 0, iMin2, false);
                int i4 = aVar.f15603c;
                for (int i5 = aVar.b; i5 < i4 - 3; i5++) {
                    if (w.b(i5, aVar.f15602a) == 442) {
                        aVar.A(i5 + 4);
                        long jC2 = w.c(aVar);
                        if (jC2 != -9223372036854775807L) {
                            j2 = jC2;
                            wVar.f17752g = j2;
                            wVar.f17750e = true;
                            return 0;
                        }
                    }
                }
                j2 = -9223372036854775807L;
                wVar.f17752g = j2;
                wVar.f17750e = true;
                return 0;
            }
        } else {
            c2 = 3;
        }
        if (this.f17770k) {
            r3 = 0;
        } else {
            this.f17770k = true;
            long j8 = wVar.f17754i;
            if (j8 != -9223372036854775807L) {
                r3 = 0;
                com.google.android.exoplayer2.extractor.flac.b bVar = new com.google.android.exoplayer2.extractor.flac.b(new com.moengage.core.internal.utils.a(24), new in.swiggy.android.mndutils.m(wVar.b), j8, j8 + 1, 0L, j3, 188L, 1000);
                this.f17768i = bVar;
                this.f17769j.v(bVar.f17249a);
            } else {
                r3 = 0;
                this.f17769j.v(new com.google.android.exoplayer2.extractor.n(j8));
            }
        }
        com.google.android.exoplayer2.extractor.flac.b bVar2 = this.f17768i;
        if (bVar2 != null && bVar2.f17250c != null) {
            return bVar2.b(kVar, mVar);
        }
        com.google.android.exoplayer2.extractor.g gVar3 = (com.google.android.exoplayer2.extractor.g) kVar;
        gVar3.f17293f = r3;
        long jP = j3 != -1 ? j3 - gVar3.p() : -1L;
        if (jP != -1 && jP < 4) {
            return -1;
        }
        com.bumptech.glide.util.a aVar2 = this.f17762c;
        if (!gVar3.i(aVar2.f15602a, r3, 4, true)) {
            return -1;
        }
        aVar2.A(r3);
        int iD = aVar2.d();
        if (iD == 441) {
            return -1;
        }
        if (iD == 442) {
            gVar3.i(aVar2.f15602a, r3, 10, r3);
            aVar2.A(9);
            gVar3.w((aVar2.q() & 7) + 14);
            return r3;
        }
        if (iD == 443) {
            gVar3.i(aVar2.f15602a, r3, 2, r3);
            aVar2.A(r3);
            gVar3.w(aVar2.v() + 6);
            return r3;
        }
        if (((iD & (-256)) >> 8) != 1) {
            gVar3.w(1);
            return r3;
        }
        int i6 = iD & 255;
        SparseArray sparseArray = this.b;
        x xVar = (x) sparseArray.get(i6);
        if (!this.f17764e) {
            if (xVar == null) {
                h hVar = null;
                if (i6 == 189) {
                    jVar = new b(null, r3);
                    this.f17765f = true;
                    this.f17767h = gVar3.f17291d;
                } else if ((iD & 224) == 192) {
                    jVar = new t(null);
                    this.f17765f = true;
                    this.f17767h = gVar3.f17291d;
                } else if ((iD & 240) == 224) {
                    jVar = new j(null);
                    this.f17766g = true;
                    this.f17767h = gVar3.f17291d;
                } else if (hVar != null) {
                    hVar.e(this.f17769j, new d0(i6, 256));
                    xVar = new x(hVar, this.f17761a);
                    sparseArray.put(i6, xVar);
                }
                hVar = jVar;
                if (hVar != null) {
                    hVar.e(this.f17769j, new d0(i6, 256));
                    xVar = new x(hVar, this.f17761a);
                    sparseArray.put(i6, xVar);
                }
            }
            if (gVar3.f17291d > ((this.f17765f && this.f17766g) ? this.f17767h + 8192 : FileUtils.ONE_MB)) {
                this.f17764e = true;
                this.f17769j.x();
            }
        }
        gVar3.i(aVar2.f15602a, r3, 2, r3);
        aVar2.A(r3);
        int iV = aVar2.v() + 6;
        if (xVar == null) {
            gVar3.w(iV);
            return r3;
        }
        aVar2.x(iV);
        gVar3.m(aVar2.f15602a, r3, iV, r3);
        aVar2.A(6);
        h hVar2 = xVar.f17755a;
        com.google.android.exoplayer2.extractor.x xVar2 = xVar.f17756c;
        aVar2.c(r3, xVar2.f17811d, 3);
        xVar2.o(r3);
        xVar2.r(8);
        xVar.f17757d = xVar2.h();
        xVar.f17758e = xVar2.h();
        xVar2.r(6);
        aVar2.c(r3, xVar2.f17811d, xVar2.i(8));
        xVar2.o(r3);
        com.google.android.exoplayer2.util.w wVar3 = xVar.b;
        xVar.f17760g = 0L;
        if (xVar.f17757d) {
            xVar2.r(4);
            long jI = ((long) xVar2.i(3)) << 30;
            xVar2.r(1);
            long jI2 = jI | ((long) (xVar2.i(15) << 15));
            xVar2.r(1);
            long jI3 = jI2 | ((long) xVar2.i(15));
            xVar2.r(1);
            if (!xVar.f17759f && xVar.f17758e) {
                xVar2.r(4);
                long jI4 = ((long) xVar2.i(3)) << 30;
                xVar2.r(1);
                long jI5 = jI4 | ((long) (xVar2.i(15) << 15));
                xVar2.r(1);
                long jI6 = ((long) xVar2.i(15)) | jI5;
                xVar2.r(1);
                wVar3.b(jI6);
                xVar.f17759f = true;
            }
            xVar.f17760g = wVar3.b(jI3);
        }
        hVar2.g(4, xVar.f17760g);
        hVar2.d(aVar2);
        hVar2.f();
        aVar2.z(aVar2.f15602a.length);
        return r3;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}

package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ts.b0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.w;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.util.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends com.google.android.exoplayer2.source.chunk.k {
    public static final AtomicInteger L = new AtomicInteger();
    public final boolean A;
    public final boolean B;
    public b C;
    public r D;
    public int E;
    public boolean F;
    public volatile boolean G;
    public boolean H;
    public ImmutableList I;
    public boolean J;
    public boolean K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18465k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18466l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f18467m;
    public final boolean n;
    public final int o;
    public final com.google.android.exoplayer2.upstream.j p;
    public final com.google.android.exoplayer2.upstream.m q;
    public final b r;
    public final boolean s;
    public final boolean t;
    public final w u;
    public final j v;
    public final List w;
    public final DrmInitData x;
    public final com.google.android.exoplayer2.metadata.id3.b y;
    public final com.bumptech.glide.util.a z;

    public k(j jVar, com.google.android.exoplayer2.upstream.j jVar2, com.google.android.exoplayer2.upstream.m mVar, o0 o0Var, boolean z, com.google.android.exoplayer2.upstream.j jVar3, com.google.android.exoplayer2.upstream.m mVar2, boolean z2, Uri uri, List list, int i2, Object obj, long j2, long j3, long j4, int i3, boolean z3, int i4, boolean z4, boolean z5, w wVar, DrmInitData drmInitData, b bVar, com.google.android.exoplayer2.metadata.id3.b bVar2, com.bumptech.glide.util.a aVar, boolean z6, x xVar) {
        super(jVar2, mVar, o0Var, i2, obj, j2, j3, j4);
        this.A = z;
        this.o = i3;
        this.K = z3;
        this.f18466l = i4;
        this.q = mVar2;
        this.p = jVar3;
        this.F = mVar2 != null;
        this.B = z2;
        this.f18467m = uri;
        this.s = z5;
        this.u = wVar;
        this.t = z4;
        this.v = jVar;
        this.w = list;
        this.x = drmInitData;
        this.r = bVar;
        this.y = bVar2;
        this.z = aVar;
        this.n = z6;
        this.I = ImmutableList.m();
        this.f18465k = L.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (com.google.common.base.n.f(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.G = true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.k
    public final boolean b() {
        throw null;
    }

    public final void c(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, boolean z, boolean z2) {
        com.google.android.exoplayer2.upstream.m mVarC;
        long j2;
        int i2 = this.E;
        boolean z3 = false;
        if (z) {
            z3 = i2 != 0;
            mVarC = mVar;
        } else {
            mVarC = mVar.c(i2);
        }
        try {
            com.google.android.exoplayer2.extractor.g gVarF = f(jVar, mVarC, z2);
            if (z3) {
                gVarF.w(this.E);
            }
            do {
                try {
                    try {
                        if (this.G) {
                            break;
                        }
                    } catch (EOFException e2) {
                        if ((this.f18211d.f18082e & 16384) == 0) {
                            throw e2;
                        }
                        this.C.f18440a.a(0L, 0L);
                        j2 = gVarF.f17291d;
                    }
                } catch (Throwable th) {
                    this.E = (int) (gVarF.f17291d - mVar.f19616f);
                    throw th;
                }
            } while (this.C.f18440a.f(gVarF, b.f18439d) == 0);
            j2 = gVarF.f17291d;
            this.E = (int) (j2 - mVar.f19616f);
            in.swiggy.android.dovoucher.di.a.g(jVar);
        } catch (Throwable th2) {
            in.swiggy.android.dovoucher.di.a.g(jVar);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int e(int i2) {
        com.google.android.exoplayer2.util.c.i(!this.n);
        if (i2 >= this.I.size()) {
            return 0;
        }
        return ((Integer) this.I.get(i2)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.exoplayer2.extractor.g f(com.google.android.exoplayer2.upstream.j jVar, com.google.android.exoplayer2.upstream.m mVar, boolean z) throws InterruptedIOException {
        int i2;
        long jK;
        int i3;
        b bVar;
        b bVar2;
        w wVar;
        com.google.android.exoplayer2.extractor.j aVar;
        boolean zC;
        boolean z2;
        List listSingletonList;
        int i4;
        com.google.android.exoplayer2.extractor.j eVar;
        long jU = jVar.u(mVar);
        int i5 = 1;
        if (z) {
            try {
                w wVar2 = this.u;
                boolean z3 = this.s;
                long j2 = this.f18214g;
                synchronized (wVar2) {
                    try {
                        com.google.android.exoplayer2.util.c.i(wVar2.f19756a == 9223372036854775806L);
                        if (wVar2.b == -9223372036854775807L) {
                            if (z3) {
                                wVar2.f19758d.set(Long.valueOf(j2));
                            } else {
                                while (wVar2.b == -9223372036854775807L) {
                                    wVar2.wait();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        }
        com.google.android.exoplayer2.extractor.g gVar = new com.google.android.exoplayer2.extractor.g(jVar, mVar.f19616f, jU);
        if (this.C == null) {
            com.bumptech.glide.util.a aVar2 = this.z;
            gVar.f17293f = 0;
            try {
                aVar2.x(10);
                gVar.i(aVar2.f15602a, 0, 10, false);
                if (aVar2.s() != 4801587) {
                    jK = -9223372036854775807L;
                    break;
                }
                aVar2.B(3);
                int iP = aVar2.p();
                int i6 = iP + 10;
                byte[] bArr = aVar2.f15602a;
                if (i6 > bArr.length) {
                    aVar2.x(i6);
                    System.arraycopy(bArr, 0, aVar2.f15602a, 0, 10);
                }
                gVar.i(aVar2.f15602a, 10, iP, false);
                Metadata metadataH0 = this.y.h0(iP, aVar2.f15602a);
                if (metadataH0 == null) {
                    jK = -9223372036854775807L;
                    break;
                }
                Metadata.Entry[] entryArr = metadataH0.f17953a;
                int length = entryArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        jK = -9223372036854775807L;
                        break;
                    }
                    Metadata.Entry entry = entryArr[i7];
                    if (entry instanceof PrivFrame) {
                        PrivFrame privFrame = (PrivFrame) entry;
                        if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.b)) {
                            System.arraycopy(privFrame.f18007c, 0, aVar2.f15602a, 0, 8);
                            aVar2.A(0);
                            aVar2.z(8);
                            jK = aVar2.k() & 8589934591L;
                            break;
                        }
                    }
                    i7++;
                }
            } catch (EOFException unused2) {
            }
            gVar.f17293f = 0;
            b bVar3 = this.r;
            if (bVar3 != null) {
                w wVar3 = bVar3.f18441c;
                o0 o0Var = bVar3.b;
                com.google.android.exoplayer2.extractor.j jVar2 = bVar3.f18440a;
                com.google.android.exoplayer2.util.c.i(!((jVar2 instanceof b0) || (jVar2 instanceof com.google.android.exoplayer2.extractor.mp4.i)));
                com.google.android.exoplayer2.extractor.j jVar3 = bVar3.f18440a;
                if (jVar3 instanceof t) {
                    eVar = new t(o0Var.f18080c, wVar3);
                } else if (jVar3 instanceof com.google.android.exoplayer2.extractor.ts.d) {
                    eVar = new com.google.android.exoplayer2.extractor.ts.d(0);
                } else if (jVar3 instanceof com.google.android.exoplayer2.extractor.ts.a) {
                    eVar = new com.google.android.exoplayer2.extractor.ts.a();
                } else if (jVar3 instanceof com.google.android.exoplayer2.extractor.ts.c) {
                    eVar = new com.google.android.exoplayer2.extractor.ts.c();
                } else {
                    if (!(jVar3 instanceof com.google.android.exoplayer2.extractor.mp3.e)) {
                        String simpleName = jVar3.getClass().getSimpleName();
                        throw new IllegalStateException(simpleName.length() != 0 ? "Unexpected extractor type for recreation: ".concat(simpleName) : new String("Unexpected extractor type for recreation: "));
                    }
                    eVar = new com.google.android.exoplayer2.extractor.mp3.e(0);
                }
                bVar2 = new b(eVar, o0Var, wVar3);
                i3 = 1;
                i2 = 0;
            } else {
                j jVar4 = this.v;
                Uri uri = mVar.f19612a;
                o0 o0Var2 = this.f18211d;
                List list = this.w;
                w wVar4 = this.u;
                Map mapK = jVar.k();
                ((c) jVar4).getClass();
                int iH = com.google.android.exoplayer2.util.b.h(o0Var2.f18089l);
                List list2 = (List) mapK.get(Constants.Network.CONTENT_TYPE_HEADER);
                int iH2 = com.google.android.exoplayer2.util.b.h((list2 == null || list2.isEmpty()) ? null : (String) list2.get(0));
                int i8 = com.google.android.exoplayer2.util.b.i(uri);
                int[] iArr = c.b;
                ArrayList arrayList = new ArrayList(7);
                c.a(iH, arrayList);
                c.a(iH2, arrayList);
                c.a(i8, arrayList);
                for (int i9 = 0; i9 < 7; i9++) {
                    c.a(iArr[i9], arrayList);
                }
                gVar.f17293f = 0;
                int i10 = 0;
                com.google.android.exoplayer2.extractor.j jVar5 = null;
                while (true) {
                    if (i10 >= arrayList.size()) {
                        i3 = i5;
                        i2 = 0;
                        jVar5.getClass();
                        bVar = new b(jVar5, o0Var2, wVar4);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i10)).intValue();
                    if (iIntValue == 0) {
                        i10 = i10;
                        arrayList = arrayList;
                        i3 = i5;
                        wVar = wVar4;
                        aVar = new com.google.android.exoplayer2.extractor.ts.a();
                    } else if (iIntValue != i5) {
                        i3 = i5;
                        if (iIntValue == 2) {
                            i10 = i10;
                            arrayList = arrayList;
                            wVar = wVar4;
                            aVar = new com.google.android.exoplayer2.extractor.ts.d(0);
                        } else if (iIntValue == 7) {
                            i10 = i10;
                            arrayList = arrayList;
                            wVar = wVar4;
                            aVar = new com.google.android.exoplayer2.extractor.mp3.e(0L);
                        } else if (iIntValue != 8) {
                            if (iIntValue == 11) {
                                if (list != null) {
                                    i4 = 48;
                                    listSingletonList = list;
                                } else {
                                    n0 n0Var = new n0();
                                    n0Var.f18067k = "application/cea-608";
                                    listSingletonList = Collections.singletonList(new o0(n0Var));
                                    i4 = 16;
                                }
                                String str = o0Var2.f18086i;
                                if (!TextUtils.isEmpty(str)) {
                                    if (com.google.android.exoplayer2.util.m.b(str, "audio/mp4a-latm") == null) {
                                        i4 |= 2;
                                    }
                                    if (com.google.android.exoplayer2.util.m.b(str, "video/avc") == null) {
                                        i4 |= 4;
                                    }
                                }
                                aVar = new b0(2, wVar4, new androidx.compose.foundation.lazy.grid.w(i4, listSingletonList));
                            } else if (iIntValue != 13) {
                                i10 = i10;
                                arrayList = arrayList;
                                wVar = wVar4;
                                aVar = null;
                            } else {
                                aVar = new t(o0Var2.f18080c, wVar4);
                            }
                            wVar = wVar4;
                        } else {
                            i10 = i10;
                            arrayList = arrayList;
                            w wVar5 = wVar4;
                            Metadata metadata = o0Var2.f18087j;
                            if (metadata == null) {
                                z2 = false;
                                break;
                            }
                            int i11 = 0;
                            while (true) {
                                Metadata.Entry[] entryArr2 = metadata.f17953a;
                                if (i11 >= entryArr2.length) {
                                    z2 = false;
                                    break;
                                }
                                Metadata.Entry entry2 = entryArr2[i11];
                                if (entry2 instanceof HlsTrackMetadataEntry) {
                                    z2 = !((HlsTrackMetadataEntry) entry2).f18430c.isEmpty();
                                    break;
                                }
                                i11++;
                            }
                            int i12 = z2 ? 4 : 0;
                            wVar = wVar5;
                            aVar = new com.google.android.exoplayer2.extractor.mp4.i(i12, wVar5, null, list != null ? list : Collections.EMPTY_LIST, null);
                        }
                    } else {
                        i10 = i10;
                        arrayList = arrayList;
                        i3 = i5;
                        wVar = wVar4;
                        aVar = new com.google.android.exoplayer2.extractor.ts.c();
                    }
                    aVar.getClass();
                    try {
                        zC = aVar.c(gVar);
                        i2 = 0;
                        gVar.f17293f = 0;
                    } catch (EOFException unused3) {
                        i2 = 0;
                        gVar.f17293f = 0;
                        zC = false;
                    } catch (Throwable th2) {
                        gVar.f17293f = 0;
                        throw th2;
                    }
                    if (zC) {
                        bVar = new b(aVar, o0Var2, wVar);
                        break;
                    }
                    if (jVar5 == null && (iIntValue == iH || iIntValue == iH2 || iIntValue == i8 || iIntValue == 11)) {
                        jVar5 = aVar;
                    }
                    wVar4 = wVar;
                    list = list;
                    i10++;
                    i5 = i3;
                    arrayList = arrayList;
                }
                bVar2 = bVar;
            }
            this.C = bVar2;
            com.google.android.exoplayer2.extractor.j jVar6 = bVar2.f18440a;
            int i13 = ((jVar6 instanceof com.google.android.exoplayer2.extractor.ts.d) || (jVar6 instanceof com.google.android.exoplayer2.extractor.ts.a) || (jVar6 instanceof com.google.android.exoplayer2.extractor.ts.c) || (jVar6 instanceof com.google.android.exoplayer2.extractor.mp3.e)) ? i3 : i2;
            r rVar = this.D;
            if (i13 != 0) {
                long jB = jK != -9223372036854775807 ? this.u.b(jK) : this.f18214g;
                if (rVar.V != jB) {
                    rVar.V = jB;
                    q[] qVarArr = rVar.v;
                    int length2 = qVarArr.length;
                    int i14 = i2;
                    while (i14 < length2) {
                        q qVar = qVarArr[i14];
                        if (qVar.F != jB) {
                            qVar.F = jB;
                            qVar.z = i3;
                        }
                        i14++;
                        i3 = 1;
                    }
                }
            } else if (rVar.V != 0) {
                rVar.V = 0L;
                q[] qVarArr2 = rVar.v;
                int length3 = qVarArr2.length;
                for (int i15 = i2; i15 < length3; i15++) {
                    q qVar2 = qVarArr2[i15];
                    if (qVar2.F != 0) {
                        qVar2.F = 0L;
                        qVar2.z = true;
                    }
                }
            }
            this.D.x.clear();
            this.C.f18440a.d(this.D);
        } else {
            i2 = 0;
        }
        r rVar2 = this.D;
        DrmInitData drmInitData = this.x;
        if (!com.google.android.exoplayer2.util.x.a(rVar2.W, drmInitData)) {
            rVar2.W = drmInitData;
            int i16 = i2;
            while (true) {
                q[] qVarArr3 = rVar2.v;
                if (i16 >= qVarArr3.length) {
                    break;
                }
                if (rVar2.O[i16]) {
                    q qVar3 = qVarArr3[i16];
                    qVar3.I = drmInitData;
                    qVar3.z = true;
                }
                i16++;
            }
        }
        return gVar;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        b bVar;
        this.D.getClass();
        if (this.C == null && (bVar = this.r) != null) {
            com.google.android.exoplayer2.extractor.j jVar = bVar.f18440a;
            if ((jVar instanceof b0) || (jVar instanceof com.google.android.exoplayer2.extractor.mp4.i)) {
                this.C = bVar;
                this.F = false;
            }
        }
        com.google.android.exoplayer2.upstream.m mVar = this.q;
        com.google.android.exoplayer2.upstream.j jVar2 = this.p;
        if (this.F) {
            jVar2.getClass();
            mVar.getClass();
            c(jVar2, mVar, this.B, false);
            this.E = 0;
            this.F = false;
        }
        if (this.G) {
            return;
        }
        if (!this.t) {
            c(this.f18216i, this.b, this.A, true);
        }
        this.H = !this.G;
    }
}

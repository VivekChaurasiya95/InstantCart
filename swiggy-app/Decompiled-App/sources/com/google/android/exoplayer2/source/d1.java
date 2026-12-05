package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import androidx.compose.animation.core.d2;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d1 implements com.google.android.exoplayer2.extractor.v {
    public com.google.android.exoplayer2.o0 A;
    public com.google.android.exoplayer2.o0 B;
    public int C;
    public boolean D;
    public boolean E;
    public long F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f18242a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c1 f18246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.exoplayer2.o0 f18247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i.c f18248h;
    public int p;
    public int q;
    public int r;
    public int s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final androidx.camera.core.impl.w b = new androidx.camera.core.impl.w();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18249i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f18250j = new int[1000];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f18251k = new long[1000];
    public long[] n = new long[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f18253m = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f18252l = new int[1000];
    public com.google.android.exoplayer2.extractor.u[] o = new com.google.android.exoplayer2.extractor.u[1000];

    public d1(com.google.android.exoplayer2.upstream.n nVar, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.f18244d = gVar;
        this.f18245e = jVar;
        this.f18242a = new a1(nVar);
        com.google.android.exoplayer2.extractor.mp3.d dVar = new com.google.android.exoplayer2.extractor.mp3.d(2);
        androidx.compose.foundation.lazy.staggeredgrid.j jVar2 = new androidx.compose.foundation.lazy.staggeredgrid.j();
        jVar2.b = new SparseArray();
        jVar2.f4174c = dVar;
        jVar2.f4173a = -1;
        this.f18243c = jVar2;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.y = true;
        this.x = true;
    }

    public final synchronized boolean A(long j2, boolean z) throws Throwable {
        try {
            try {
                synchronized (this) {
                    try {
                        this.s = 0;
                        a1 a1Var = this.f18242a;
                        a1Var.f18155e = a1Var.f18154d;
                        int iP = p(0);
                        int i2 = this.s;
                        int i3 = this.p;
                        if (!(i2 != i3) || j2 < this.n[iP] || (j2 > this.v && !z)) {
                            return false;
                        }
                        int iK = k(true, iP, i3 - i2, j2);
                        if (iK == -1) {
                            return false;
                        }
                        this.t = j2;
                        this.s += iK;
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void B(int i2) {
        boolean z;
        if (i2 >= 0) {
            try {
                if (this.s + i2 <= this.p) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        com.google.android.exoplayer2.util.c.e(z);
        this.s += i2;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final int a(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z) throws EOFException {
        a1 a1Var = this.f18242a;
        int iC = a1Var.c(i2);
        d2 d2Var = a1Var.f18156f;
        com.google.android.exoplayer2.upstream.a aVar = (com.google.android.exoplayer2.upstream.a) d2Var.f2506c;
        int i3 = gVar.read(aVar.f19485a, ((int) (a1Var.f18157g - d2Var.f2505a)) + aVar.b, iC);
        if (i3 == -1) {
            if (z) {
                return -1;
            }
            kotlinx.io.a.o();
            return 0;
        }
        long j2 = a1Var.f18157g + ((long) i3);
        a1Var.f18157g = j2;
        d2 d2Var2 = a1Var.f18156f;
        if (j2 == d2Var2.b) {
            a1Var.f18156f = (d2) d2Var2.f2507d;
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:4:0x000a, B:8:0x0017, B:13:0x0029, B:15:0x0042, B:19:0x005d, B:81:0x0111, B:73:0x00fe, B:76:0x0106, B:18:0x005b), top: B:91:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    @Override // com.google.android.exoplayer2.extractor.v
    public final void b(com.google.android.exoplayer2.o0 o0Var) {
        boolean z;
        androidx.compose.material.f1 f1VarF;
        int iA;
        com.google.android.exoplayer2.o0 o0VarL = l(o0Var);
        boolean z2 = false;
        this.z = false;
        this.A = o0Var;
        synchronized (this) {
            try {
                this.y = false;
                if (!com.google.android.exoplayer2.util.x.a(o0VarL, this.B)) {
                    if (((SparseArray) this.f18243c.b).size() == 0) {
                        this.B = o0VarL;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.f18243c.b;
                        if (((b1) sparseArray.valueAt(sparseArray.size() - 1)).f18177a.equals(o0VarL)) {
                            SparseArray sparseArray2 = (SparseArray) this.f18243c.b;
                            this.B = ((b1) sparseArray2.valueAt(sparseArray2.size() - 1)).f18177a;
                        } else {
                            this.B = o0VarL;
                        }
                    }
                    com.google.android.exoplayer2.o0 o0Var2 = this.B;
                    String str = o0Var2.f18089l;
                    String str2 = o0Var2.f18086i;
                    ArrayList arrayList = com.google.android.exoplayer2.util.m.f19722a;
                    if (str != null) {
                        switch (str) {
                            case "audio/eac3-joc":
                            case "audio/mpeg-L1":
                            case "audio/mpeg-L2":
                            case "audio/ac3":
                            case "audio/raw":
                            case "audio/eac3":
                            case "audio/flac":
                            case "audio/mpeg":
                            case "audio/g711-alaw":
                            case "audio/g711-mlaw":
                                z = true;
                                break;
                            case "audio/mp4a-latm":
                                if (str2 != null && (f1VarF = com.google.android.exoplayer2.util.m.f(str2)) != null && (iA = f1VarF.a()) != 0 && iA != 16) {
                                    z = true;
                                    break;
                                } else {
                                    z = false;
                                    break;
                                }
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        z = false;
                    }
                    this.D = z;
                    this.E = false;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c1 c1Var = this.f18246f;
        if (c1Var == null || !z2) {
            return;
        }
        c1Var.l();
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        while (true) {
            a1 a1Var = this.f18242a;
            if (i2 <= 0) {
                a1Var.getClass();
                return;
            }
            int iC = a1Var.c(i2);
            d2 d2Var = a1Var.f18156f;
            com.google.android.exoplayer2.upstream.a aVar2 = (com.google.android.exoplayer2.upstream.a) d2Var.f2506c;
            aVar.c(((int) (a1Var.f18157g - d2Var.f2505a)) + aVar2.b, aVar2.f19485a, iC);
            i2 -= iC;
            long j2 = a1Var.f18157g + ((long) iC);
            a1Var.f18157g = j2;
            d2 d2Var2 = a1Var.f18156f;
            if (j2 == d2Var2.b) {
                a1Var.f18156f = (d2) d2Var2.f2507d;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0182 A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:69:0x00cd, B:71:0x00d1, B:75:0x00e7, B:78:0x00ee, B:82:0x00f6, B:87:0x0131, B:110:0x01a8, B:112:0x01b1, B:89:0x014c, B:91:0x0150, B:93:0x0155, B:95:0x016e, B:99:0x0177, B:100:0x017c, B:102:0x0182, B:106:0x0190, B:108:0x0195, B:109:0x01a5, B:92:0x0153), top: B:118:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:104:0x018d  */
    /* JADX WARN: Code duplicated, block: B:105:0x018f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195 A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:69:0x00cd, B:71:0x00d1, B:75:0x00e7, B:78:0x00ee, B:82:0x00f6, B:87:0x0131, B:110:0x01a8, B:112:0x01b1, B:89:0x014c, B:91:0x0150, B:93:0x0155, B:95:0x016e, B:99:0x0177, B:100:0x017c, B:102:0x0182, B:106:0x0190, B:108:0x0195, B:109:0x01a5, B:92:0x0153), top: B:118:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:89:0x014c A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:69:0x00cd, B:71:0x00d1, B:75:0x00e7, B:78:0x00ee, B:82:0x00f6, B:87:0x0131, B:110:0x01a8, B:112:0x01b1, B:89:0x014c, B:91:0x0150, B:93:0x0155, B:95:0x016e, B:99:0x0177, B:100:0x017c, B:102:0x0182, B:106:0x0190, B:108:0x0195, B:109:0x01a5, B:92:0x0153), top: B:118:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0150 A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:69:0x00cd, B:71:0x00d1, B:75:0x00e7, B:78:0x00ee, B:82:0x00f6, B:87:0x0131, B:110:0x01a8, B:112:0x01b1, B:89:0x014c, B:91:0x0150, B:93:0x0155, B:95:0x016e, B:99:0x0177, B:100:0x017c, B:102:0x0182, B:106:0x0190, B:108:0x0195, B:109:0x01a5, B:92:0x0153), top: B:118:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0153 A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:69:0x00cd, B:71:0x00d1, B:75:0x00e7, B:78:0x00ee, B:82:0x00f6, B:87:0x0131, B:110:0x01a8, B:112:0x01b1, B:89:0x014c, B:91:0x0150, B:93:0x0155, B:95:0x016e, B:99:0x0177, B:100:0x017c, B:102:0x0182, B:106:0x0190, B:108:0x0195, B:109:0x01a5, B:92:0x0153), top: B:118:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:95:0x016e A[Catch: all -> 0x00eb, TryCatch #1 {all -> 0x00eb, blocks: (B:69:0x00cd, B:71:0x00d1, B:75:0x00e7, B:78:0x00ee, B:82:0x00f6, B:87:0x0131, B:110:0x01a8, B:112:0x01b1, B:89:0x014c, B:91:0x0150, B:93:0x0155, B:95:0x016e, B:99:0x0177, B:100:0x017c, B:102:0x0182, B:106:0x0190, B:108:0x0195, B:109:0x01a5, B:92:0x0153), top: B:118:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0174  */
    /* JADX WARN: Code duplicated, block: B:98:0x0176  */
    @Override // com.google.android.exoplayer2.extractor.v
    public void e(long j2, int i2, int i3, int i4, com.google.android.exoplayer2.extractor.u uVar) {
        int i5;
        com.google.android.exoplayer2.drm.f fVar;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar;
        int i6;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.z) {
            com.google.android.exoplayer2.o0 o0Var = this.A;
            com.google.android.exoplayer2.util.c.j(o0Var);
            b(o0Var);
        }
        int i7 = i2 & 1;
        boolean z4 = i7 != 0;
        if (this.x) {
            if (!z4) {
                return;
            } else {
                this.x = false;
            }
        }
        long j3 = j2 + this.F;
        if (!this.D) {
            i5 = i2;
        } else {
            if (j3 < this.t) {
                return;
            }
            if (i7 == 0) {
                if (!this.E) {
                    String strValueOf = String.valueOf(this.B);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 50);
                    sb.append("Overriding unexpected non-sync sample for format: ");
                    sb.append(strValueOf);
                    LogInstrumentation.w("SampleQueue", sb.toString());
                    this.E = true;
                }
                i5 = i2 | 1;
            } else {
                i5 = i2;
            }
        }
        if (this.G) {
            if (!z4) {
                return;
            }
            synchronized (this) {
                if (this.p == 0) {
                    z3 = j3 > this.u;
                } else {
                    synchronized (this) {
                        long jMax = Math.max(this.u, n(this.s));
                        if (jMax >= j3) {
                            z3 = false;
                        } else {
                            int i8 = this.p;
                            int iP = p(i8 - 1);
                            while (i8 > this.s && this.n[iP] >= j3) {
                                i8--;
                                iP--;
                                if (iP == -1) {
                                    iP = this.f18249i - 1;
                                }
                            }
                            i(this.q + i8);
                            z3 = true;
                        }
                    }
                }
            }
            if (!z3) {
                return;
            } else {
                this.G = false;
            }
        }
        long j4 = (this.f18242a.f18157g - ((long) i3)) - ((long) i4);
        synchronized (this) {
            try {
                int i9 = this.p;
                if (i9 > 0) {
                    int iP2 = p(i9 - 1);
                    com.google.android.exoplayer2.util.c.e(this.f18251k[iP2] + ((long) this.f18252l[iP2]) <= j4);
                }
                this.w = (536870912 & i5) != 0;
                this.v = Math.max(this.v, j3);
                int iP3 = p(this.p);
                this.n[iP3] = j3;
                this.f18251k[iP3] = j4;
                this.f18252l[iP3] = i3;
                this.f18253m[iP3] = i5;
                this.o[iP3] = uVar;
                this.f18250j[iP3] = this.C;
                if (((SparseArray) this.f18243c.b).size() == 0) {
                    if (this.f18244d != null) {
                        fVar = com.google.android.exoplayer2.drm.f.f17175a;
                    } else {
                        fVar = com.google.android.exoplayer2.drm.f.f17175a;
                    }
                    jVar = this.f18243c;
                    i6 = this.q + this.p;
                    com.google.android.exoplayer2.o0 o0Var2 = this.B;
                    o0Var2.getClass();
                    b1 b1Var = new b1(o0Var2, fVar);
                    sparseArray = (SparseArray) jVar.b;
                    if (jVar.f4173a == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        com.google.android.exoplayer2.util.c.i(z2);
                        jVar.f4173a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i6 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        com.google.android.exoplayer2.util.c.e(z);
                        if (iKeyAt == i6) {
                            ((com.google.android.exoplayer2.extractor.mp3.d) jVar.f4174c).b(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i6, b1Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.f18243c.b;
                    if (!((b1) sparseArray2.valueAt(sparseArray2.size() - 1)).f18177a.equals(this.B)) {
                        if (this.f18244d != null) {
                            fVar = com.google.android.exoplayer2.drm.f.f17175a;
                        } else {
                            fVar = com.google.android.exoplayer2.drm.f.f17175a;
                        }
                        jVar = this.f18243c;
                        i6 = this.q + this.p;
                        com.google.android.exoplayer2.o0 o0Var3 = this.B;
                        o0Var3.getClass();
                        b1 b1Var2 = new b1(o0Var3, fVar);
                        sparseArray = (SparseArray) jVar.b;
                        if (jVar.f4173a == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            com.google.android.exoplayer2.util.c.i(z2);
                            jVar.f4173a = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i6 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            com.google.android.exoplayer2.util.c.e(z);
                            if (iKeyAt == i6) {
                                ((com.google.android.exoplayer2.extractor.mp3.d) jVar.f4174c).b(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i6, b1Var2);
                    }
                }
                int i10 = this.p + 1;
                this.p = i10;
                int i11 = this.f18249i;
                if (i10 == i11) {
                    int i12 = i11 + 1000;
                    int[] iArr = new int[i12];
                    long[] jArr = new long[i12];
                    long[] jArr2 = new long[i12];
                    int[] iArr2 = new int[i12];
                    int[] iArr3 = new int[i12];
                    com.google.android.exoplayer2.extractor.u[] uVarArr = new com.google.android.exoplayer2.extractor.u[i12];
                    int i13 = this.r;
                    int i14 = i11 - i13;
                    System.arraycopy(this.f18251k, i13, jArr, 0, i14);
                    System.arraycopy(this.n, this.r, jArr2, 0, i14);
                    System.arraycopy(this.f18253m, this.r, iArr2, 0, i14);
                    System.arraycopy(this.f18252l, this.r, iArr3, 0, i14);
                    System.arraycopy(this.o, this.r, uVarArr, 0, i14);
                    System.arraycopy(this.f18250j, this.r, iArr, 0, i14);
                    int i15 = this.r;
                    System.arraycopy(this.f18251k, 0, jArr, i14, i15);
                    System.arraycopy(this.n, 0, jArr2, i14, i15);
                    System.arraycopy(this.f18253m, 0, iArr2, i14, i15);
                    System.arraycopy(this.f18252l, 0, iArr3, i14, i15);
                    System.arraycopy(this.o, 0, uVarArr, i14, i15);
                    System.arraycopy(this.f18250j, 0, iArr, i14, i15);
                    this.f18251k = jArr;
                    this.n = jArr2;
                    this.f18253m = iArr2;
                    this.f18252l = iArr3;
                    this.o = uVarArr;
                    this.f18250j = iArr;
                    this.r = 0;
                    this.f18249i = i12;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long f(int i2) {
        this.u = Math.max(this.u, n(i2));
        this.p -= i2;
        int i3 = this.q + i2;
        this.q = i3;
        int i4 = this.r + i2;
        this.r = i4;
        int i5 = this.f18249i;
        if (i4 >= i5) {
            this.r = i4 - i5;
        }
        int i6 = this.s - i2;
        this.s = i6;
        int i7 = 0;
        if (i6 < 0) {
            this.s = 0;
        }
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18243c;
        SparseArray sparseArray = (SparseArray) jVar.b;
        while (i7 < sparseArray.size() - 1) {
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((com.google.android.exoplayer2.extractor.mp3.d) jVar.f4174c).b(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = jVar.f4173a;
            if (i9 > 0) {
                jVar.f4173a = i9 - 1;
            }
            i7 = i8;
        }
        if (this.p != 0) {
            return this.f18251k[this.r];
        }
        int i10 = this.r;
        if (i10 == 0) {
            i10 = this.f18249i;
        }
        int i11 = i10 - 1;
        return this.f18251k[i11] + ((long) this.f18252l[i11]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void g(long j2, boolean z) throws Throwable {
        Throwable th;
        a1 a1Var = this.f18242a;
        synchronized (this) {
            try {
                try {
                    int i2 = this.p;
                    long jF = -1;
                    if (i2 != 0) {
                        long[] jArr = this.n;
                        int i3 = this.r;
                        if (j2 >= jArr[i3]) {
                            if (z) {
                                try {
                                    int i4 = this.s;
                                    if (i4 != i2) {
                                        i2 = i4 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int iK = k(false, i3, i2, j2);
                            if (iK != -1) {
                                jF = f(iK);
                            }
                        }
                    }
                    a1Var.b(jF);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void h() {
        long jF;
        a1 a1Var = this.f18242a;
        synchronized (this) {
            int i2 = this.p;
            jF = i2 == 0 ? -1L : f(i2);
        }
        a1Var.b(jF);
    }

    public final long i(int i2) {
        int i3 = this.q;
        int i4 = this.p;
        int i5 = (i3 + i4) - i2;
        boolean z = false;
        com.google.android.exoplayer2.util.c.e(i5 >= 0 && i5 <= i4 - this.s);
        int i6 = this.p - i5;
        this.p = i6;
        this.v = Math.max(this.u, n(i6));
        if (i5 == 0 && this.w) {
            z = true;
        }
        this.w = z;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18243c;
        SparseArray sparseArray = (SparseArray) jVar.b;
        for (int size = sparseArray.size() - 1; size >= 0 && i2 < sparseArray.keyAt(size); size--) {
            ((com.google.android.exoplayer2.extractor.mp3.d) jVar.f4174c).b(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jVar.f4173a = sparseArray.size() > 0 ? Math.min(jVar.f4173a, sparseArray.size() - 1) : -1;
        int i7 = this.p;
        if (i7 == 0) {
            return 0L;
        }
        int iP = p(i7 - 1);
        return this.f18251k[iP] + ((long) this.f18252l[iP]);
    }

    public final void j(int i2) {
        d2 d2Var;
        long jI = i(i2);
        a1 a1Var = this.f18242a;
        int i3 = a1Var.b;
        com.google.android.exoplayer2.util.c.e(jI <= a1Var.f18157g);
        a1Var.f18157g = jI;
        if (jI != 0) {
            d2 d2Var2 = a1Var.f18154d;
            if (jI != d2Var2.f2505a) {
                while (true) {
                    long j2 = a1Var.f18157g;
                    long j3 = d2Var2.b;
                    d2Var = (d2) d2Var2.f2507d;
                    if (j2 <= j3) {
                        break;
                    } else {
                        d2Var2 = d2Var;
                    }
                }
                d2Var.getClass();
                a1Var.a(d2Var);
                d2 d2Var3 = new d2(d2Var2.b, i3);
                d2Var2.f2507d = d2Var3;
                if (a1Var.f18157g == d2Var2.b) {
                    d2Var2 = d2Var3;
                }
                a1Var.f18156f = d2Var2;
                if (a1Var.f18155e == d2Var) {
                    a1Var.f18155e = d2Var3;
                    return;
                }
                return;
            }
        }
        a1Var.a(a1Var.f18154d);
        d2 d2Var4 = new d2(a1Var.f18157g, i3);
        a1Var.f18154d = d2Var4;
        a1Var.f18155e = d2Var4;
        a1Var.f18156f = d2Var4;
    }

    public final int k(boolean z, int i2, int i3, long j2) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j3 = this.n[i2];
            if (j3 > j2) {
                break;
            }
            if (!z || (this.f18253m[i2] & 1) != 0) {
                if (j3 == j2) {
                    return i5;
                }
                i4 = i5;
            }
            i2++;
            if (i2 == this.f18249i) {
                i2 = 0;
            }
        }
        return i4;
    }

    public com.google.android.exoplayer2.o0 l(com.google.android.exoplayer2.o0 o0Var) {
        if (this.F == 0 || o0Var.p == Long.MAX_VALUE) {
            return o0Var;
        }
        com.google.android.exoplayer2.n0 n0VarA = o0Var.a();
        n0VarA.o = o0Var.p + this.F;
        return new com.google.android.exoplayer2.o0(n0VarA);
    }

    public final synchronized long m() {
        return this.v;
    }

    public final long n(int i2) {
        long jMax = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int iP = p(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            jMax = Math.max(jMax, this.n[iP]);
            if ((this.f18253m[iP] & 1) != 0) {
                return jMax;
            }
            iP--;
            if (iP == -1) {
                iP = this.f18249i - 1;
            }
        }
        return jMax;
    }

    public final int o() {
        return this.q + this.s;
    }

    public final int p(int i2) {
        int i3 = this.r + i2;
        int i4 = this.f18249i;
        return i3 < i4 ? i3 : i3 - i4;
    }

    public final synchronized int q(long j2, boolean z) {
        try {
            try {
                int iP = p(this.s);
                int i2 = this.s;
                int i3 = this.p;
                if (!(i2 != i3) || j2 < this.n[iP]) {
                    return 0;
                }
                if (j2 > this.v && z) {
                    return i3 - i2;
                }
                int iK = k(true, iP, i3 - i2, j2);
                if (iK == -1) {
                    return 0;
                }
                return iK;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized com.google.android.exoplayer2.o0 r() {
        return this.y ? null : this.B;
    }

    public final synchronized boolean s(boolean z) {
        com.google.android.exoplayer2.o0 o0Var;
        boolean z2 = false;
        if (this.s != this.p) {
            if (((b1) this.f18243c.q(o())).f18177a != this.f18247g) {
                return true;
            }
            return t(p(this.s));
        }
        if (z || this.w || ((o0Var = this.B) != null && o0Var != this.f18247g)) {
            z2 = true;
        }
        return z2;
    }

    public final boolean t(int i2) {
        i.c cVar = this.f18248h;
        if (cVar == null || cVar.F() == 4) {
            return true;
        }
        if ((this.f18253m[i2] & 1073741824) != 0) {
            return false;
        }
        this.f18248h.getClass();
        return false;
    }

    public final void u() throws DrmSession$DrmSessionException {
        i.c cVar = this.f18248h;
        if (cVar == null || cVar.F() != 1) {
            return;
        }
        DrmSession$DrmSessionException drmSession$DrmSessionExceptionB = this.f18248h.B();
        drmSession$DrmSessionExceptionB.getClass();
        throw drmSession$DrmSessionExceptionB;
    }

    public final void v(com.google.android.exoplayer2.o0 o0Var, in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        com.google.android.exoplayer2.o0 o0Var2;
        com.google.android.exoplayer2.o0 o0Var3 = this.f18247g;
        boolean z = o0Var3 == null;
        DrmInitData drmInitData = z ? null : o0Var3.o;
        this.f18247g = o0Var;
        DrmInitData drmInitData2 = o0Var.o;
        com.google.android.exoplayer2.drm.g gVar = this.f18244d;
        if (gVar != null) {
            int iA = gVar.a(o0Var);
            com.google.android.exoplayer2.n0 n0VarA = o0Var.a();
            n0VarA.D = iA;
            o0Var2 = new com.google.android.exoplayer2.o0(n0VarA);
        } else {
            o0Var2 = o0Var;
        }
        jVar.f69688c = o0Var2;
        jVar.b = this.f18248h;
        if (gVar == null) {
            return;
        }
        if (z || !com.google.android.exoplayer2.util.x.a(drmInitData, drmInitData2)) {
            i.c cVar = this.f18248h;
            androidx.compose.foundation.lazy.staggeredgrid.j jVar2 = this.f18245e;
            i.c cVarD = gVar.d(jVar2, o0Var);
            this.f18248h = cVarD;
            jVar.b = cVarD;
            if (cVar != null) {
                cVar.I(jVar2);
            }
        }
    }

    public final synchronized int w() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.s != this.p ? this.f18250j[p(this.s)] : this.C;
    }

    public final int x(in.swiggy.android.widget.compact.item.compose.factory.j jVar, com.google.android.exoplayer2.decoder.e eVar, int i2, boolean z) {
        int i3;
        boolean z2 = (i2 & 2) != 0;
        androidx.camera.core.impl.w wVar = this.b;
        synchronized (this) {
            try {
                eVar.f17157e = false;
                i3 = -3;
                if (this.s != this.p) {
                    com.google.android.exoplayer2.o0 o0Var = ((b1) this.f18243c.q(o())).f18177a;
                    if (z2 || o0Var != this.f18247g) {
                        v(o0Var, jVar);
                        i3 = -5;
                    } else {
                        int iP = p(this.s);
                        if (t(iP)) {
                            eVar.b = this.f18253m[iP];
                            long j2 = this.n[iP];
                            eVar.f17158f = j2;
                            if (j2 < this.t) {
                                eVar.a(Integer.MIN_VALUE);
                            }
                            wVar.f1635a = this.f18252l[iP];
                            wVar.b = this.f18251k[iP];
                            wVar.f1636c = this.o[iP];
                            i3 = -4;
                        } else {
                            eVar.f17157e = true;
                        }
                    }
                } else if (z || this.w) {
                    eVar.b = 4;
                    i3 = -4;
                } else {
                    com.google.android.exoplayer2.o0 o0Var2 = this.B;
                    if (o0Var2 != null && (z2 || o0Var2 != this.f18247g)) {
                        v(o0Var2, jVar);
                        i3 = -5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i3 == -4 && !eVar.c(4)) {
            boolean z3 = (i2 & 1) != 0;
            if ((i2 & 4) == 0) {
                a1 a1Var = this.f18242a;
                androidx.camera.core.impl.w wVar2 = this.b;
                if (z3) {
                    a1.f(a1Var.f18155e, eVar, wVar2, a1Var.f18153c);
                } else {
                    a1Var.f18155e = a1.f(a1Var.f18155e, eVar, wVar2, a1Var.f18153c);
                }
            }
            if (!z3) {
                this.s++;
            }
        }
        return i3;
    }

    public final void y() {
        z(true);
        i.c cVar = this.f18248h;
        if (cVar != null) {
            cVar.I(this.f18245e);
            this.f18248h = null;
            this.f18247g = null;
        }
    }

    public final void z(boolean z) {
        a1 a1Var = this.f18242a;
        a1Var.a(a1Var.f18154d);
        d2 d2Var = a1Var.f18154d;
        int i2 = a1Var.b;
        com.google.android.exoplayer2.util.c.i(((com.google.android.exoplayer2.upstream.a) d2Var.f2506c) == null);
        d2Var.f2505a = 0L;
        d2Var.b = i2;
        d2 d2Var2 = a1Var.f18154d;
        a1Var.f18155e = d2Var2;
        a1Var.f18156f = d2Var2;
        a1Var.f18157g = 0L;
        a1Var.f18152a.b();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18243c;
        SparseArray sparseArray = (SparseArray) jVar.b;
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            ((com.google.android.exoplayer2.extractor.mp3.d) jVar.f4174c).b(sparseArray.valueAt(i3));
        }
        jVar.f4173a = -1;
        sparseArray.clear();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
        }
    }
}

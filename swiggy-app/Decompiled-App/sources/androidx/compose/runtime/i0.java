package androidx.compose.runtime;

import android.os.Trace;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements m {
    public int A;
    public int B;
    public boolean C;
    public final h0 D;
    public final ArrayList E;
    public boolean F;
    public androidx.compose.runtime.composer.gapbuffer.g G;
    public androidx.compose.runtime.composer.gapbuffer.h H;
    public androidx.compose.runtime.composer.gapbuffer.k I;
    public boolean J;
    public androidx.compose.runtime.internal.k K;
    public androidx.compose.runtime.composer.gapbuffer.changelist.a L;
    public final androidx.compose.runtime.composer.gapbuffer.changelist.b M;
    public androidx.compose.runtime.composer.gapbuffer.b N;
    public androidx.compose.runtime.composer.gapbuffer.changelist.c O;
    public j2 P;
    public final androidx.compose.runtime.tooling.e Q;
    public final CoroutineContext R;
    public boolean S;
    public long T;
    public k0 U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6539a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.composer.gapbuffer.h f6540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.r0 f6541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.composer.gapbuffer.changelist.a f6542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.composer.gapbuffer.changelist.a f6543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.appcompat.app.w f6544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f6545h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m0 f6547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6550m;
    public int[] o;
    public androidx.collection.z p;
    public boolean q;
    public boolean r;
    public androidx.collection.b0 v;
    public boolean w;
    public boolean y;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f6546i = new ArrayList();
    public final p0 n = new p0();
    public final ArrayList s = new ArrayList();
    public final p0 t = new p0();
    public androidx.compose.runtime.internal.k u = androidx.compose.runtime.internal.k.f6578g;
    public final p0 x = new p0();
    public int z = -1;

    public i0(a aVar, q qVar, androidx.compose.runtime.composer.gapbuffer.h hVar, androidx.collection.r0 r0Var, androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2, androidx.compose.runtime.composer.gapbuffer.changelist.a aVar3, androidx.appcompat.app.w wVar, s sVar) {
        this.f6539a = aVar;
        this.b = qVar;
        this.f6540c = hVar;
        this.f6541d = r0Var;
        this.f6542e = aVar2;
        this.f6543f = aVar3;
        this.f6544g = wVar;
        this.f6545h = sVar;
        this.C = qVar.g() || qVar.e();
        this.D = new h0(this, 0);
        this.E = new ArrayList();
        androidx.compose.runtime.composer.gapbuffer.g gVarF = hVar.f();
        gVarF.c();
        this.G = gVarF;
        androidx.compose.runtime.composer.gapbuffer.h hVar2 = new androidx.compose.runtime.composer.gapbuffer.h();
        if (qVar.g()) {
            hVar2.b();
        }
        if (qVar.e()) {
            hVar2.f6406k = new androidx.collection.b0();
        }
        this.H = hVar2;
        androidx.compose.runtime.composer.gapbuffer.k kVarH = hVar2.h();
        kVarH.e(true);
        this.I = kVarH;
        this.M = new androidx.compose.runtime.composer.gapbuffer.changelist.b(this, aVar2);
        androidx.compose.runtime.composer.gapbuffer.g gVarF2 = this.H.f();
        try {
            androidx.compose.runtime.composer.gapbuffer.b bVarA = gVarF2.a(0);
            gVarF2.c();
            this.N = bVarA;
            this.O = new androidx.compose.runtime.composer.gapbuffer.changelist.c();
            this.Q = new androidx.compose.runtime.tooling.e(this);
            CoroutineContext coroutineContextK = qVar.k();
            CoroutineContext coroutineContextG = G();
            this.R = coroutineContextK.plus(coroutineContextG == null ? EmptyCoroutineContext.f87364a : coroutineContextG);
        } catch (Throwable th) {
            gVarF2.c();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    public static final b1 W(int i2, i0 i0Var) {
        ArrayList arrayList;
        int i3 = i0Var.G.i(i2);
        androidx.compose.runtime.composer.gapbuffer.g gVar = i0Var.G;
        Object objP = gVar.p(i2, gVar.b);
        if (i3 != 126665345 || !(objP instanceof z0)) {
            return null;
        }
        if (i0Var.G.d(i2)) {
            ArrayList arrayList2 = new ArrayList();
            X(i0Var, arrayList2, i2);
            if (arrayList2.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = arrayList2;
            }
        } else {
            arrayList = null;
        }
        androidx.compose.runtime.composer.gapbuffer.g gVar2 = i0Var.G;
        Object objP2 = gVar2.p(i2, gVar2.b);
        objP2.getClass();
        z0 z0Var = (z0) objP2;
        Object objH = i0Var.G.h(i2, 0);
        androidx.compose.runtime.composer.gapbuffer.b bVarA = i0Var.G.a(i2);
        int i4 = i0Var.G.b[(i2 * 5) + 3] + i2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = i0Var.s;
        int i5 = t.i(i2, arrayList4);
        if (i5 < 0) {
            i5 = -(i5 + 1);
        }
        while (i5 < arrayList4.size()) {
            q0 q0Var = (q0) arrayList4.get(i5);
            if (q0Var.b >= i4) {
                break;
            }
            arrayList3.add(new Pair(q0Var.f6628a, q0Var.f6629c));
            i5++;
        }
        return new b1(z0Var, objH, i0Var.f6545h, i0Var.f6540c, bVarA, arrayList3, i0Var.n(i2), arrayList);
    }

    public static final void X(i0 i0Var, ArrayList arrayList, int i2) {
        int i3 = i0Var.G.b[(i2 * 5) + 3] + i2;
        int i4 = i2 + 1;
        while (i4 < i3) {
            if (i0Var.G.j(i4)) {
                b1 b1VarW = W(i4, i0Var);
                if (b1VarW != null) {
                    arrayList.add(b1VarW);
                }
            } else if (i0Var.G.d(i4)) {
                X(i0Var, arrayList, i4);
            }
            i4 += i0Var.G.b[(i4 * 5) + 3];
        }
    }

    public static final int Y(i0 i0Var, int i2, int i3, boolean z, int i4) {
        int i5;
        long[] jArr;
        Object[] objArr;
        int i6;
        Object[] objArr2;
        int i7;
        androidx.compose.runtime.composer.gapbuffer.g gVar = i0Var.G;
        int i8 = 0;
        if (gVar.j(i3)) {
            int i9 = gVar.i(i3);
            Object objP = gVar.p(i3, gVar.b);
            if (i9 == 126665345 && (objP instanceof z0)) {
                b1 b1VarW = W(i3, i0Var);
                if (b1VarW != null) {
                    i0Var.b.c(b1VarW);
                    i0Var.M.e();
                    androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = i0Var.M;
                    s sVar = i0Var.f6545h;
                    q qVar = i0Var.b;
                    androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
                    n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.w.f6373c);
                    com.facebook.appevents.internal.e.T(n0Var, sVar, qVar, b1VarW);
                }
                if (!z || i3 == i2) {
                    return gVar.o(i3);
                }
                androidx.compose.runtime.composer.gapbuffer.changelist.b bVar2 = i0Var.M;
                bVar2.c();
                bVar2.b();
                i0 i0Var2 = bVar2.f6318a;
                int iO = i0Var2.G.l(i3) ? 1 : i0Var2.G.o(i3);
                if (iO > 0) {
                    bVar2.f(i4, iO);
                }
                return 0;
            }
            if (i9 == 206 && Intrinsics.e(objP, o.f6623e)) {
                Object objH = gVar.h(i3, 0);
                n0 n0Var2 = objH instanceof n0 ? (n0) objH : null;
                f2 f2Var = n0Var2 != null ? n0Var2.f6617a : null;
                f0 f0Var = f2Var instanceof f0 ? (f0) f2Var : null;
                if (f0Var != null) {
                    androidx.collection.q0 q0VarA = f0Var.a().A();
                    Object[] objArr3 = q0VarA.b;
                    long[] jArr2 = q0VarA.f2188a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j2 = jArr2[i10];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8;
                                int i12 = 8 - ((~(i10 - length)) >>> 31);
                                int i13 = i8;
                                while (i13 < i12) {
                                    if ((255 & j2) < 128) {
                                        i0 i0Var3 = (i0) objArr3[(i10 << 3) + i13];
                                        androidx.compose.runtime.composer.gapbuffer.h hVar = i0Var3.f6540c;
                                        if (hVar.b <= 0 || (hVar.f6397a[1] & 67108864) == 0) {
                                            objArr2 = objArr3;
                                            i7 = i8;
                                        } else {
                                            s sVar2 = i0Var3.f6545h;
                                            synchronized (sVar2.f6652d) {
                                                sVar2.s();
                                                androidx.collection.p0 p0Var = sVar2.n;
                                                sVar2.n = com.bumptech.glide.d.B();
                                                try {
                                                    sVar2.v.q0(p0Var);
                                                } catch (Throwable th) {
                                                    sVar2.n = p0Var;
                                                    throw th;
                                                }
                                            }
                                            androidx.compose.runtime.composer.gapbuffer.changelist.a aVar = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
                                            i0Var3.L = aVar;
                                            androidx.compose.runtime.composer.gapbuffer.g gVarF = i0Var3.f6540c.f();
                                            try {
                                                i0Var3.G = gVarF;
                                                androidx.compose.runtime.composer.gapbuffer.changelist.b bVar3 = i0Var3.M;
                                                androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2 = bVar3.b;
                                                try {
                                                    bVar3.b = aVar;
                                                    i0Var3.V(0);
                                                    androidx.compose.runtime.composer.gapbuffer.changelist.b bVar4 = i0Var3.M;
                                                    bVar4.b();
                                                    if (bVar4.f6319c) {
                                                        objArr2 = objArr3;
                                                        bVar4.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.d0.f6334c);
                                                        if (bVar4.f6319c) {
                                                            bVar4.d(false);
                                                            bVar4.d(false);
                                                            bVar4.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.m.f6350c);
                                                            i7 = 0;
                                                            bVar4.f6319c = false;
                                                        }
                                                        bVar3.b = aVar2;
                                                        gVarF.c();
                                                    } else {
                                                        objArr2 = objArr3;
                                                    }
                                                    i7 = 0;
                                                    bVar3.b = aVar2;
                                                    gVarF.c();
                                                } catch (Throwable th2) {
                                                    bVar3.b = aVar2;
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                gVarF.c();
                                                throw th3;
                                            }
                                        }
                                        i0Var.b.u(i0Var3.f6545h);
                                    } else {
                                        jArr2 = jArr2;
                                        objArr2 = objArr3;
                                        i7 = i8;
                                        i11 = i11;
                                    }
                                    j2 >>= i11;
                                    i13++;
                                    i11 = i11;
                                    objArr3 = objArr2;
                                    i8 = i7;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                objArr = objArr3;
                                i6 = i8;
                                if (i12 != i11) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                objArr = objArr3;
                                i6 = i8;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                            objArr3 = objArr;
                            i8 = i6;
                            jArr2 = jArr;
                        }
                    }
                }
                return gVar.o(i3);
            }
            i5 = 1;
            if (!gVar.l(i3)) {
                return gVar.o(i3);
            }
        } else {
            i5 = 1;
            if (gVar.d(i3)) {
                int i14 = gVar.b[(i3 * 5) + 3] + i3;
                int iY = 0;
                for (int i15 = i3 + 1; i15 < i14; i15 += gVar.b[(i15 * 5) + 3]) {
                    boolean zL = gVar.l(i15);
                    if (zL) {
                        i0Var.M.c();
                        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar5 = i0Var.M;
                        Object objN = gVar.n(i15);
                        bVar5.c();
                        bVar5.f6324h.add(objN);
                    }
                    iY += Y(i0Var, i2, i15, zL || z, zL ? 0 : i4 + iY);
                    if (zL) {
                        i0Var.M.c();
                        i0Var.M.a();
                    }
                }
                if (!gVar.l(i3)) {
                    return iY;
                }
            } else if (!gVar.l(i3)) {
                return gVar.o(i3);
            }
        }
        return i5;
    }

    public final void A(boolean z, m0 m0Var) {
        this.f6546i.add(this.f6547j);
        this.f6547j = m0Var;
        int i2 = this.f6549l;
        p0 p0Var = this.n;
        p0Var.c(i2);
        p0Var.c(this.f6550m);
        p0Var.c(this.f6548k);
        if (z) {
            this.f6548k = 0;
        }
        this.f6549l = 0;
        this.f6550m = 0;
    }

    public final void B() {
        androidx.compose.runtime.composer.gapbuffer.h hVar = new androidx.compose.runtime.composer.gapbuffer.h();
        if (this.C) {
            hVar.b();
        }
        if (this.b.e()) {
            hVar.f6406k = new androidx.collection.b0();
        }
        this.H = hVar;
        androidx.compose.runtime.composer.gapbuffer.k kVarH = hVar.h();
        kVarH.e(true);
        this.I = kVarH;
    }

    public final androidx.compose.runtime.tooling.c C() {
        k0 k0Var = this.U;
        if (k0Var != null) {
            return k0Var;
        }
        k0 k0Var2 = new k0(this.f6545h);
        this.U = k0Var2;
        return k0Var2;
    }

    public final androidx.compose.runtime.internal.k D() {
        return m();
    }

    public final y1 E() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (y1) androidx.camera.camera2.internal.l.g(1, arrayList);
    }

    public final boolean F() {
        if (!I() || this.w) {
            return true;
        }
        y1 y1VarE = E();
        return (y1VarE == null || (y1VarE.b & 4) == 0) ? false : true;
    }

    public final androidx.compose.runtime.tooling.e G() {
        if (this.b.l()) {
            return this.Q;
        }
        return null;
    }

    public final boolean H() {
        return this.S;
    }

    public final boolean I() {
        y1 y1VarE;
        return (this.S || this.y || this.w || (y1VarE = E()) == null || (y1VarE.b & 8) != 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x013a A[Catch: all -> 0x00b1, TryCatch #5 {all -> 0x00b1, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0057, B:14:0x006a, B:23:0x00a6, B:85:0x021f, B:28:0x00b7, B:29:0x00ba, B:10:0x005c, B:12:0x0062, B:13:0x0067, B:30:0x00bb, B:32:0x00c1, B:35:0x00cf, B:38:0x00dc, B:40:0x00e0, B:41:0x00e6, B:45:0x00f0, B:47:0x00fa, B:53:0x0119, B:56:0x0131, B:58:0x013a, B:60:0x0145, B:62:0x0156, B:67:0x016e, B:84:0x021c, B:111:0x0265, B:112:0x0268, B:65:0x015b, B:114:0x026a, B:115:0x026d, B:52:0x0115, B:48:0x0108, B:44:0x00eb, B:116:0x026e, B:55:0x012a, B:68:0x019a, B:83:0x0216, B:109:0x025e, B:110:0x0264), top: B:131:0x000a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0145 A[Catch: all -> 0x00b1, TryCatch #5 {all -> 0x00b1, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0057, B:14:0x006a, B:23:0x00a6, B:85:0x021f, B:28:0x00b7, B:29:0x00ba, B:10:0x005c, B:12:0x0062, B:13:0x0067, B:30:0x00bb, B:32:0x00c1, B:35:0x00cf, B:38:0x00dc, B:40:0x00e0, B:41:0x00e6, B:45:0x00f0, B:47:0x00fa, B:53:0x0119, B:56:0x0131, B:58:0x013a, B:60:0x0145, B:62:0x0156, B:67:0x016e, B:84:0x021c, B:111:0x0265, B:112:0x0268, B:65:0x015b, B:114:0x026a, B:115:0x026d, B:52:0x0115, B:48:0x0108, B:44:0x00eb, B:116:0x026e, B:55:0x012a, B:68:0x019a, B:83:0x0216, B:109:0x025e, B:110:0x0264), top: B:131:0x000a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0154  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:65:0x015b A[Catch: all -> 0x00b1, TryCatch #5 {all -> 0x00b1, blocks: (B:3:0x000a, B:5:0x001b, B:7:0x0057, B:14:0x006a, B:23:0x00a6, B:85:0x021f, B:28:0x00b7, B:29:0x00ba, B:10:0x005c, B:12:0x0062, B:13:0x0067, B:30:0x00bb, B:32:0x00c1, B:35:0x00cf, B:38:0x00dc, B:40:0x00e0, B:41:0x00e6, B:45:0x00f0, B:47:0x00fa, B:53:0x0119, B:56:0x0131, B:58:0x013a, B:60:0x0145, B:62:0x0156, B:67:0x016e, B:84:0x021c, B:111:0x0265, B:112:0x0268, B:65:0x015b, B:114:0x026a, B:115:0x026d, B:52:0x0115, B:48:0x0108, B:44:0x00eb, B:116:0x026e, B:55:0x012a, B:68:0x019a, B:83:0x0216, B:109:0x025e, B:110:0x0264), top: B:131:0x000a, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:82:0x020a A[Catch: all -> 0x0233, TRY_LEAVE, TryCatch #6 {all -> 0x0233, blocks: (B:80:0x01fd, B:82:0x020a, B:105:0x0257, B:106:0x0259), top: B:132:0x01fd }] */
    public final void J(ArrayList arrayList) {
        androidx.compose.runtime.composer.gapbuffer.b bVarA;
        androidx.compose.runtime.composer.gapbuffer.b bVarE;
        ArrayList arrayList2;
        androidx.compose.runtime.composer.gapbuffer.g gVarF;
        androidx.compose.runtime.composer.gapbuffer.g gVarF2;
        androidx.compose.runtime.composer.gapbuffer.g gVar;
        int[] iArr;
        androidx.collection.b0 b0Var;
        androidx.compose.runtime.composer.gapbuffer.g gVar2;
        int[] iArr2;
        androidx.collection.b0 b0Var2;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2;
        boolean z;
        boolean z2;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar3;
        androidx.compose.runtime.composer.gapbuffer.h hVar;
        androidx.compose.runtime.composer.gapbuffer.g gVar3;
        i0 i0Var = this;
        q qVar = i0Var.b;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar4 = i0Var.f6543f;
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = i0Var.M;
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar5 = bVar.b;
        try {
            bVar.b = aVar4;
            aVar4.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.b0.f6329c);
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Pair pair = (Pair) arrayList.get(i3);
                b1 b1Var = (b1) pair.f87263a;
                b1 b1Var2 = (b1) pair.b;
                androidx.compose.runtime.composer.gapbuffer.b bVarE2 = com.facebook.appevents.c.e(b1Var.a());
                androidx.compose.runtime.composer.gapbuffer.h hVarD = androidx.compose.runtime.composer.gapbuffer.j.d(b1Var.g());
                int iA = hVarD.a(bVarE2);
                androidx.compose.runtime.internal.h hVar2 = new androidx.compose.runtime.internal.h();
                bVar.b();
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
                n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.j.f6345c);
                com.facebook.appevents.internal.e.S(n0Var, i2, hVar2, 1, bVarE2);
                if (b1Var2 == null) {
                    if (hVarD == i0Var.H) {
                        if (!i0Var.I.w) {
                            o.a("Check failed");
                        }
                        i0Var.B();
                    }
                    androidx.compose.runtime.composer.gapbuffer.g gVarF3 = hVarD.f();
                    try {
                        gVarF3.r(iA);
                        bVar.f6322f = iA;
                        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar6 = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
                        androidx.compose.animation.core.j0 j0Var = new androidx.compose.animation.core.j0(i0Var, aVar6, gVarF3, b1Var, 2);
                        gVar3 = gVarF3;
                        try {
                            i0Var = this;
                            i0Var.P(null, null, null, EmptyList.f87280a, j0Var);
                            androidx.compose.runtime.composer.gapbuffer.changelist.a aVar7 = bVar.b;
                            aVar7.getClass();
                            if (!aVar6.b.S()) {
                                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = aVar7.b;
                                n0Var2.T(androidx.compose.runtime.composer.gapbuffer.changelist.f.f6337c);
                                com.facebook.appevents.internal.e.S(n0Var2, i2, aVar6, 1, hVar2);
                            }
                            gVar3.c();
                        } catch (Throwable th) {
                            th = th;
                            gVar3.c();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        gVar3 = gVarF3;
                    }
                } else {
                    a1 a1VarP = qVar.p(b1Var2);
                    androidx.compose.runtime.composer.gapbuffer.h hVarD2 = a1VarP != null ? androidx.compose.runtime.composer.gapbuffer.j.d(a1VarP.a()) : null;
                    androidx.compose.runtime.composer.gapbuffer.h hVarD3 = hVarD2 == null ? androidx.compose.runtime.composer.gapbuffer.j.d(b1Var2.g()) : hVarD2;
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (hVarD2 != null) {
                                                                if (hVarD2.f6402g) {
                                                                    o.a("use active SlotWriter to create an anchor location instead");
                                                                }
                                                                if (hVarD2.b <= 0) {
                                                                    s1.a("Parameter index is out of range");
                                                                }
                                                                ArrayList arrayList3 = hVarD2.f6404i;
                                                                int iE = androidx.compose.runtime.composer.gapbuffer.j.e(arrayList3, i2, hVarD2.b);
                                                                if (iE < 0) {
                                                                    bVarA = new androidx.compose.runtime.composer.gapbuffer.b(i2);
                                                                    arrayList3.add(-(iE + 1), bVarA);
                                                                } else {
                                                                    bVarA = (androidx.compose.runtime.composer.gapbuffer.b) arrayList3.get(iE);
                                                                }
                                                                if (bVarA != null) {
                                                                }
                                                                bVarE = com.facebook.appevents.c.e(bVarA);
                                                                arrayList2 = new ArrayList();
                                                                gVarF = hVarD3.f();
                                                                androidx.compose.runtime.composer.gapbuffer.h hVar3 = hVarD3;
                                                                t.e(gVarF, arrayList2, hVar3.a(bVarE));
                                                                gVarF.c();
                                                                if (arrayList2.isEmpty()) {
                                                                    bVarE = bVarE;
                                                                } else {
                                                                    aVar3 = bVar.b;
                                                                    aVar3.getClass();
                                                                    if (!arrayList2.isEmpty()) {
                                                                        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var3 = aVar3.b;
                                                                        n0Var3.T(androidx.compose.runtime.composer.gapbuffer.changelist.g.f6339c);
                                                                        com.facebook.appevents.internal.e.S(n0Var3, 1, arrayList2, 0, hVar2);
                                                                    }
                                                                    hVar = i0Var.f6540c;
                                                                    if (hVarD != hVar) {
                                                                        int iA2 = hVar.a(bVarE2);
                                                                        i0Var.r0(iA2, i0Var.v0(iA2) + arrayList2.size());
                                                                    }
                                                                }
                                                                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var4 = bVar.b.b;
                                                                n0Var4.T(androidx.compose.runtime.composer.gapbuffer.changelist.h.f6341c);
                                                                int i4 = n0Var4.f6360i - n0Var4.f6355d[n0Var4.f6356e - 1].b;
                                                                Object[] objArr = n0Var4.f6359h;
                                                                objArr[i4] = a1VarP;
                                                                objArr[i4 + 1] = qVar;
                                                                objArr[i4 + 3] = b1Var;
                                                                objArr[i4 + 2] = b1Var2;
                                                                gVarF2 = hVar3.f();
                                                                gVar = i0Var.G;
                                                                iArr = i0Var.o;
                                                                b0Var = i0Var.v;
                                                                i0Var.o = null;
                                                                i0Var.v = null;
                                                                i0Var.G = gVarF2;
                                                                int iA3 = hVar3.a(com.facebook.appevents.c.e(bVarE));
                                                                gVarF2.r(iA3);
                                                                bVar.f6322f = iA3;
                                                                aVar = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
                                                                aVar2 = bVar.b;
                                                                bVar.b = aVar;
                                                                z = bVar.f6321e;
                                                                bVar.f6321e = false;
                                                                gVar2 = gVar;
                                                                z2 = z;
                                                                iArr2 = iArr;
                                                                b0Var2 = b0Var;
                                                                i0Var.P(b1Var2.b(), b1Var.b(), Integer.valueOf(gVarF2.f6390g), b1Var2.d(), new androidx.activity.compose.g(9, i0Var, b1Var));
                                                                bVar.f6321e = z2;
                                                                bVar.b = aVar2;
                                                                aVar2.getClass();
                                                                if (!aVar.b.S()) {
                                                                    androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var5 = aVar2.b;
                                                                    n0Var5.T(androidx.compose.runtime.composer.gapbuffer.changelist.f.f6337c);
                                                                    com.facebook.appevents.internal.e.S(n0Var5, 0, aVar, 1, hVar2);
                                                                }
                                                                i0Var.G = gVar2;
                                                                i0Var.o = iArr2;
                                                                i0Var.v = b0Var2;
                                                                gVarF2.c();
                                                            } else {
                                                                b1Var2 = b1Var2;
                                                            }
                                                            bVar.b = aVar2;
                                                            aVar2.getClass();
                                                            if (!aVar.b.S()) {
                                                                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var6 = aVar2.b;
                                                                n0Var6.T(androidx.compose.runtime.composer.gapbuffer.changelist.f.f6337c);
                                                                com.facebook.appevents.internal.e.S(n0Var6, 0, aVar, 1, hVar2);
                                                            }
                                                            i0Var.G = gVar2;
                                                            i0Var.o = iArr2;
                                                            i0Var.v = b0Var2;
                                                            gVarF2.c();
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            i0Var.G = gVar2;
                                                            i0Var.o = iArr2;
                                                            i0Var.v = b0Var2;
                                                            throw th;
                                                        }
                                                        bVar.f6321e = z2;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bVar.b = aVar2;
                                                        throw th;
                                                    }
                                                    i0Var.P(b1Var2.b(), b1Var.b(), Integer.valueOf(gVarF2.f6390g), b1Var2.d(), new androidx.activity.compose.g(9, i0Var, b1Var));
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    bVar.f6321e = z2;
                                                    throw th;
                                                }
                                                gVar2 = gVar;
                                                z2 = z;
                                                iArr2 = iArr;
                                                b0Var2 = b0Var;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                b0Var2 = b0Var;
                                                gVar2 = gVar;
                                                iArr2 = iArr;
                                                z2 = z;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            b0Var2 = b0Var;
                                            z2 = z;
                                            gVar2 = gVar;
                                            iArr2 = iArr;
                                        }
                                        bVar.f6321e = false;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        iArr2 = iArr;
                                        b0Var2 = b0Var;
                                        z2 = z;
                                        gVar2 = gVar;
                                    }
                                    bVar.b = aVar;
                                    z = bVar.f6321e;
                                } catch (Throwable th9) {
                                    th = th9;
                                    gVar2 = gVar;
                                    iArr2 = iArr;
                                    b0Var2 = b0Var;
                                }
                                i0Var.G = gVarF2;
                                int iA4 = hVar3.a(com.facebook.appevents.c.e(bVarE));
                                gVarF2.r(iA4);
                                bVar.f6322f = iA4;
                                aVar = new androidx.compose.runtime.composer.gapbuffer.changelist.a();
                                aVar2 = bVar.b;
                            } catch (Throwable th10) {
                                th = th10;
                                gVar2 = gVar;
                                iArr2 = iArr;
                                b0Var2 = b0Var;
                            }
                            gVar = i0Var.G;
                            iArr = i0Var.o;
                            b0Var = i0Var.v;
                            i0Var.o = null;
                            i0Var.v = null;
                        } catch (Throwable th11) {
                            gVarF2.c();
                            throw th11;
                        }
                        t.e(gVarF, arrayList2, hVar3.a(bVarE));
                        gVarF.c();
                        if (arrayList2.isEmpty()) {
                            aVar3 = bVar.b;
                            aVar3.getClass();
                            if (!arrayList2.isEmpty()) {
                                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var7 = aVar3.b;
                                n0Var7.T(androidx.compose.runtime.composer.gapbuffer.changelist.g.f6339c);
                                com.facebook.appevents.internal.e.S(n0Var7, 1, arrayList2, 0, hVar2);
                            }
                            hVar = i0Var.f6540c;
                            if (hVarD != hVar) {
                                int iA5 = hVar.a(bVarE2);
                                i0Var.r0(iA5, i0Var.v0(iA5) + arrayList2.size());
                            }
                        } else {
                            bVarE = bVarE;
                        }
                        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var8 = bVar.b.b;
                        n0Var8.T(androidx.compose.runtime.composer.gapbuffer.changelist.h.f6341c);
                        int i5 = n0Var8.f6360i - n0Var8.f6355d[n0Var8.f6356e - 1].b;
                        Object[] objArr2 = n0Var8.f6359h;
                        objArr2[i5] = a1VarP;
                        objArr2[i5 + 1] = qVar;
                        objArr2[i5 + 3] = b1Var;
                        objArr2[i5 + 2] = b1Var2;
                        gVarF2 = hVar3.f();
                    } catch (Throwable th12) {
                        gVarF.c();
                        throw th12;
                    }
                    bVarA = b1Var2.a();
                    bVarE = com.facebook.appevents.c.e(bVarA);
                    arrayList2 = new ArrayList();
                    gVarF = hVarD3.f();
                    androidx.compose.runtime.composer.gapbuffer.h hVar4 = hVarD3;
                }
                bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.d0.f6334c);
                i3++;
                size = size;
                qVar = qVar;
                i2 = 0;
            }
            bVar.b();
            bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.n.f6354c);
            bVar.f6322f = 0;
            bVar.b = aVar5;
        } catch (Throwable th13) {
            bVar.b = aVar5;
            throw th13;
        }
    }

    public final void K(z0 z0Var, androidx.compose.runtime.internal.k kVar, Object obj, boolean z) {
        g0(126665345, z0Var);
        M();
        u0(obj);
        long j2 = this.T;
        try {
            this.T = 126665345L;
            if (this.S) {
                androidx.compose.runtime.composer.gapbuffer.k.z(this.I);
            }
            boolean z2 = (this.S || Intrinsics.e(this.G.f(), kVar)) ? false : true;
            if (z2) {
                S(kVar);
            }
            d0(o.f6621c, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 0, kVar);
            this.K = null;
            if (!this.S || z) {
                boolean z3 = this.w;
                this.w = z2;
                androidx.compose.runtime.internal.m.a(this, new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.f(7, z0Var, obj), true, -59194059));
                this.w = z3;
            } else {
                this.J = true;
                androidx.compose.runtime.composer.gapbuffer.k kVar2 = this.I;
                this.b.m(new b1(z0Var, obj, this.f6545h, this.H, kVar2.b(kVar2.G(kVar2.v, kVar2.b)), EmptyList.f87280a, m(), null));
            }
            s(false);
            this.K = null;
            this.T = j2;
            s(false);
        } catch (Throwable th) {
            try {
                in.swiggy.android.instamart_widgets.di.b.n(th, new androidx.activity.e(this, 19));
                throw th;
            } catch (Throwable th2) {
                s(false);
                this.K = null;
                this.T = j2;
                s(false);
                throw th2;
            }
        }
    }

    public final Object L(Object obj, Object obj2) {
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        int i2 = gVar.f6390g;
        Object objL = t.l(i2 < gVar.f6391h ? gVar.p(i2, gVar.b) : null, obj, obj2);
        return objL == null ? new r0(obj, obj2) : objL;
    }

    public final Object M() {
        boolean z = this.S;
        w0 w0Var = l.f6605a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof i2)) {
                return objM;
            }
        } else if (this.r) {
            o.a("A call to createNode(), emitNode() or useNode() expected");
            return w0Var;
        }
        return w0Var;
    }

    public final List N() {
        q qVar = this.b;
        p pVarI = qVar.i();
        s sVar = pVarI != null ? (s) pVarI : null;
        if (sVar == null) {
            return EmptyList.f87280a;
        }
        androidx.compose.runtime.composer.gapbuffer.h hVar = sVar.f6654f;
        Integer numY = coil3.svg.internal.a.y(androidx.compose.runtime.composer.gapbuffer.j.d(hVar), qVar);
        if (numY == null) {
            return EmptyList.f87280a;
        }
        androidx.compose.runtime.composer.gapbuffer.g gVarF = androidx.compose.runtime.composer.gapbuffer.j.d(hVar).f();
        try {
            return CollectionsKt.j0(sVar.v.N(), coil3.svg.internal.a.X(gVarF, numY.intValue(), 0));
        } finally {
            gVarF.c();
        }
    }

    public final int O(int i2) {
        int iQ = this.G.q(i2) + 1;
        int i3 = 0;
        while (iQ < i2) {
            if (!this.G.k(iQ)) {
                i3++;
            }
            iQ += this.G.b[(iQ * 5) + 3];
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #1 {all -> 0x0027, blocks: (B:3:0x0005, B:6:0x0015, B:8:0x0023, B:12:0x002c, B:11:0x0029, B:15:0x0033, B:18:0x003b, B:21:0x0043, B:23:0x004b, B:25:0x0051, B:26:0x0055, B:27:0x0056, B:29:0x005c, B:22:0x0047), top: B:36:0x0005, inners: #0 }] */
    public final Object P(s sVar, s sVar2, Integer num, List list, Function0 function0) {
        Object objInvoke;
        boolean z = this.F;
        int i2 = this.f6548k;
        try {
            this.F = true;
            this.f6548k = 0;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Pair pair = (Pair) list.get(i3);
                y1 y1Var = (y1) pair.f87263a;
                Object obj = pair.b;
                if (obj != null) {
                    p0(y1Var, obj);
                } else {
                    p0(y1Var, null);
                }
            }
            if (sVar == null) {
                objInvoke = function0.invoke();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (sVar2 == null || sVar2.equals(sVar) || iIntValue < 0) {
                    objInvoke = function0.invoke();
                } else {
                    sVar.r = sVar2;
                    sVar.s = iIntValue;
                    try {
                        objInvoke = function0.invoke();
                        sVar.r = null;
                        sVar.s = 0;
                    } catch (Throwable th) {
                        sVar.r = null;
                        sVar.s = 0;
                        throw th;
                    }
                }
                if (objInvoke == null) {
                    objInvoke = function0.invoke();
                }
            }
            this.F = z;
            this.f6548k = i2;
            return objInvoke;
        } catch (Throwable th2) {
            this.F = z;
            this.f6548k = i2;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:205:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[LOOP:7: B:37:0x00cb->B:56:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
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
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0177
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void Q() {
        /*
            Method dump skipped, instruction units count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.i0.Q():void");
    }

    public final void R() {
        V(this.G.f6390g);
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        bVar.d(false);
        bVar.e();
        bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.z.f6376c);
        int i2 = bVar.f6322f;
        androidx.compose.runtime.composer.gapbuffer.g gVar = bVar.f6318a.G;
        bVar.f6322f = gVar.b[(gVar.f6390g * 5) + 3] + i2;
    }

    public final void S(androidx.compose.runtime.internal.k kVar) {
        androidx.collection.b0 b0Var = this.v;
        if (b0Var == null) {
            b0Var = new androidx.collection.b0();
            this.v = b0Var;
        }
        b0Var.i(this.G.f6390g, kVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final void T(int i2, int i3, int i4) {
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        if (i2 == i3) {
            i4 = i2;
        } else if (i2 != i4 && i3 != i4) {
            if (gVar.q(i2) == i3) {
                i4 = i3;
            } else if (gVar.q(i3) == i2) {
                i4 = i2;
            } else if (gVar.q(i2) == gVar.q(i3)) {
                i4 = gVar.q(i2);
            } else {
                int iQ = i2;
                int i5 = 0;
                while (iQ > 0 && iQ != i4) {
                    iQ = gVar.q(iQ);
                    i5++;
                }
                int iQ2 = i3;
                int i6 = 0;
                while (iQ2 > 0 && iQ2 != i4) {
                    iQ2 = gVar.q(iQ2);
                    i6++;
                }
                int i7 = i5 - i6;
                int iQ3 = i2;
                for (int i8 = 0; i8 < i7; i8++) {
                    iQ3 = gVar.q(iQ3);
                }
                int i9 = i6 - i5;
                int iQ4 = i3;
                for (int i10 = 0; i10 < i9; i10++) {
                    iQ4 = gVar.q(iQ4);
                }
                i4 = iQ3;
                for (int iQ5 = iQ4; i4 != iQ5; iQ5 = gVar.q(iQ5)) {
                    i4 = gVar.q(i4);
                }
            }
        }
        while (i2 > 0 && i2 != i4) {
            if (gVar.l(i2)) {
                this.M.a();
            }
            i2 = gVar.q(i2);
        }
        q(i3, i4);
    }

    public final Object U() {
        boolean z = this.S;
        w0 w0Var = l.f6605a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof i2)) {
                return objM instanceof n0 ? ((n0) objM).f6617a : objM;
            }
        } else if (this.r) {
            o.a("A call to createNode(), emitNode() or useNode() expected");
            return w0Var;
        }
        return w0Var;
    }

    public final void V(int i2) {
        boolean zL = this.G.l(i2);
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        if (zL) {
            bVar.c();
            Object objN = this.G.n(i2);
            bVar.c();
            bVar.f6324h.add(objN);
        }
        Y(this, i2, i2, zL, 0);
        bVar.c();
        if (zL) {
            bVar.a();
        }
    }

    public final boolean Z(int i2, boolean z) {
        y1 y1VarE;
        if ((i2 & 1) == 0 && (this.S || this.y)) {
            j2 j2Var = this.P;
            if (j2Var != null && (y1VarE = E()) != null && j2Var.e()) {
                int i3 = y1VarE.b;
                if ((i3 & 512) != 0) {
                    return true;
                }
                int i4 = i3 | 1;
                y1VarE.b = i4;
                y1VarE.b = (this.y ? i3 | 129 : i4 & (-129)) | 256;
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = this.M.b.b;
                n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.y.f6375c);
                com.facebook.appevents.internal.e.R(n0Var, 0, y1VarE);
                this.b.t(y1VarE);
                return false;
            }
        } else if (!z && I()) {
            return false;
        }
        return true;
    }

    public final void a() {
        j();
        this.f6546i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar = this.O;
        cVar.f6331e.Q();
        cVar.f6330d.Q();
        this.T = 0L;
        this.A = 0;
        this.r = false;
        this.S = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        if (!gVar.f6389f) {
            gVar.c();
        }
        if (this.I.w) {
            return;
        }
        B();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    public final void a0() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.f6549l = this.G.s() + this.f6549l;
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        int iG = gVar.g();
        int[] iArr = gVar.b;
        int i2 = gVar.f6390g;
        Object objP = i2 < gVar.f6391h ? gVar.p(i2, iArr) : null;
        Object objF = gVar.f();
        int i3 = this.f6550m;
        w0 w0Var = l.f6605a;
        if (objP == null) {
            if (objF == null || iG != 207 || objF.equals(w0Var)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) iG), 3) ^ ((long) i3);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) objF.hashCode()), 3) ^ ((long) i3);
            }
            i0(null, (iArr[(gVar.f6390g * 5) + 1] & 1073741824) != 0);
            Q();
            gVar.e();
            if (objP != null) {
                if (objP instanceof Enum) {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
                } else {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
                }
            }
            if (objF == null && iG == 207 && !objF.equals(w0Var)) {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i3), 3) ^ ((long) objF.hashCode()), 3);
                return;
            } else {
                this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i3), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
        this.T = jRotateLeft;
        i0(null, (iArr[(gVar.f6390g * 5) + 1] & 1073741824) != 0);
        Q();
        gVar.e();
        if (objP != null) {
            if (objF == null) {
            }
            this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i3), 3), 3);
        } else if (objP instanceof Enum) {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
        } else {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
        }
    }

    public final void b(Object obj, Function2 function2) {
        if (this.S) {
            androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = this.O.f6330d;
            n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.h0.f6342c);
            com.facebook.appevents.internal.e.R(n0Var, 0, obj);
            function2.getClass();
            kotlin.jvm.internal.u.m(2, function2);
            com.facebook.appevents.internal.e.R(n0Var, 1, function2);
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        bVar.b();
        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = bVar.b.b;
        n0Var2.T(androidx.compose.runtime.composer.gapbuffer.changelist.h0.f6342c);
        function2.getClass();
        kotlin.jvm.internal.u.m(2, function2);
        com.facebook.appevents.internal.e.S(n0Var2, 0, obj, 1, function2);
    }

    public final void b0() {
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        int i2 = gVar.f6392i;
        this.f6549l = i2 >= 0 ? gVar.b[(i2 * 5) + 1] & 67108863 : 0;
        gVar.t();
    }

    public final boolean c(double d2) {
        Object objM = M();
        if ((objM instanceof Double) && d2 == ((Number) objM).doubleValue()) {
            return false;
        }
        u0(Double.valueOf(d2));
        return true;
    }

    public final void c0() {
        if (this.f6549l != 0) {
            o.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        y1 y1VarE = E();
        if (y1VarE != null) {
            int i2 = y1VarE.b;
            if ((i2 & 128) == 0) {
                y1VarE.b = i2 | 16;
            }
        }
        if (this.s.isEmpty()) {
            b0();
        } else {
            Q();
        }
    }

    public final boolean d(float f2) {
        Object objM = M();
        if ((objM instanceof Float) && f2 == ((Number) objM).floatValue()) {
            return false;
        }
        u0(Float.valueOf(f2));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:168:0x0315  */
    /* JADX WARN: Code duplicated, block: B:169:0x031b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0321  */
    /* JADX WARN: Code duplicated, block: B:174:0x0328  */
    /* JADX WARN: Code duplicated, block: B:176:0x032b  */
    /* JADX WARN: Code duplicated, block: B:177:0x032d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0359  */
    /* JADX WARN: Code duplicated, block: B:182:0x035b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    public final void d0(Object obj, int i2, int i3, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        m0 m0Var;
        m0 m0Var2;
        ArrayList arrayList;
        androidx.collection.b0 b0Var;
        int i4;
        Object objValueOf;
        androidx.collection.p0 p0Var;
        Object objG;
        androidx.collection.l0 l0Var;
        androidx.compose.runtime.composer.gapbuffer.k kVar;
        int i5;
        Object obj3;
        int i6;
        int i7;
        Object[] objArr;
        Object[] objArr2;
        int i8;
        int i9;
        androidx.compose.runtime.composer.gapbuffer.g gVar;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        androidx.compose.runtime.composer.gapbuffer.g gVar2;
        int i13;
        Object objP;
        androidx.compose.runtime.composer.gapbuffer.k kVar2;
        int i14;
        m0 m0Var3;
        Object obj4 = obj;
        if (this.r) {
            o.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i15 = this.f6550m;
        Object obj5 = l.f6605a;
        if (obj4 == null) {
            if (obj2 == null || i2 != 207 || obj2.equals(obj5)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i2), 3) ^ ((long) i15);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i15);
            }
            if (obj4 == null) {
                this.f6550m++;
            }
            if (i3 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.S) {
                this.G.f6394k++;
                kVar2 = this.I;
                i14 = kVar2.t;
                if (z) {
                    kVar2.S(obj5, obj5, true, i2);
                } else if (obj2 != null) {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    kVar2.S(obj4, obj2, false, i2);
                } else {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    kVar2.S(obj4, obj5, false, i2);
                }
                m0Var3 = this.f6547j;
                if (m0Var3 != null) {
                    int i16 = (-2) - i14;
                    androidx.compose.runtime.composer.gapbuffer.e eVar = new androidx.compose.runtime.composer.gapbuffer.e(-1, i2, i16, -1);
                    m0Var3.f6613e.i(i16, new androidx.compose.runtime.composer.a(-1, this.f6548k - m0Var3.b, 0));
                    m0Var3.f6612d.add(eVar);
                }
                A(z, null);
                return;
            }
            if (i3 != 1 && this.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.f6547j == null) {
                int iG = this.G.g();
                if (!z2 && iG == i2) {
                    gVar2 = this.G;
                    i13 = gVar2.f6390g;
                    if (i13 < gVar2.f6391h) {
                        objP = gVar2.p(i13, gVar2.b);
                    } else {
                        objP = null;
                    }
                    if (Intrinsics.e(obj4, objP)) {
                        i0(obj2, z);
                        z3 = z2;
                    }
                }
                gVar = this.G;
                iArr = gVar.b;
                arrayList2 = new ArrayList();
                if (gVar.f6394k <= 0) {
                    i10 = gVar.f6390g;
                    while (i10 < gVar.f6391h) {
                        int i17 = i10 * 5;
                        int i18 = iArr[i17];
                        Object objP2 = gVar.p(i10, iArr);
                        i11 = iArr[i17 + 1];
                        if ((i11 & 1073741824) != 0) {
                            i12 = 1;
                        } else {
                            i12 = i11 & 67108863;
                        }
                        arrayList2.add(new androidx.compose.runtime.composer.gapbuffer.e(objP2, i18, i10, i12));
                        i10 += iArr[i17 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.f6547j = new m0(this.f6548k, arrayList2);
            } else {
                z3 = z2;
            }
            m0Var = this.f6547j;
            if (m0Var != null) {
                arrayList = m0Var.f6612d;
                b0Var = m0Var.f6613e;
                i4 = m0Var.b;
                if (obj4 != null) {
                    objValueOf = new r0(Integer.valueOf(i2), obj4);
                } else {
                    objValueOf = Integer.valueOf(i2);
                }
                p0Var = ((androidx.compose.runtime.collection.a) m0Var.f6614f.getF87262a()).f6308a;
                objG = p0Var.g(objValueOf);
                if (objG == null) {
                    objG = null;
                } else if (objG instanceof androidx.collection.l0) {
                    l0Var = (androidx.collection.l0) objG;
                    Object objK = l0Var.k(0);
                    if (l0Var.h()) {
                        p0Var.k(objValueOf);
                    }
                    if (l0Var.b == 1) {
                        p0Var.m(objValueOf, l0Var.e());
                    }
                    objG = objK;
                } else {
                    p0Var.k(objValueOf);
                }
                androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) objG;
                if (!z3 || eVar2 == null) {
                    this.G.f6394k++;
                    this.S = true;
                    this.K = null;
                    if (this.I.w) {
                        androidx.compose.runtime.composer.gapbuffer.k kVarH = this.H.h();
                        this.I = kVarH;
                        kVarH.O();
                        this.J = false;
                        this.K = null;
                    }
                    this.I.d();
                    kVar = this.I;
                    int i19 = kVar.t;
                    if (z) {
                        kVar.S(obj5, obj5, true, i2);
                        i5 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj5 = obj;
                        }
                        i5 = 0;
                        kVar.S(obj5, obj2, false, i2);
                    } else {
                        i5 = 0;
                        if (obj == null) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj;
                        }
                        kVar.S(obj3, obj5, false, i2);
                    }
                    this.N = this.I.b(i19);
                    int i20 = (-2) - i19;
                    androidx.compose.runtime.composer.gapbuffer.e eVar3 = new androidx.compose.runtime.composer.gapbuffer.e(-1, i2, i20, -1);
                    b0Var.i(i20, new androidx.compose.runtime.composer.a(-1, this.f6548k - i4, i5));
                    arrayList.add(eVar3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i6 = i5;
                    } else {
                        i6 = this.f6548k;
                    }
                    m0Var2 = new m0(i6, arrayList3);
                } else {
                    int i21 = eVar2.f6381c;
                    arrayList.add(eVar2);
                    androidx.compose.runtime.composer.a aVar = (androidx.compose.runtime.composer.a) b0Var.b(i21);
                    this.f6548k = (aVar != null ? aVar.b : -1) + i4;
                    androidx.compose.runtime.composer.a aVar2 = (androidx.compose.runtime.composer.a) b0Var.b(i21);
                    int i22 = aVar2 != null ? aVar2.f6313a : -1;
                    int i23 = m0Var.f6611c;
                    int i24 = i22 - i23;
                    int i25 = 8;
                    if (i22 <= i23) {
                        i7 = i24;
                        if (i23 > i22) {
                            Object[] objArr3 = b0Var.f2179c;
                            long[] jArr = b0Var.f2178a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j2 = jArr[i26];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length)) >>> 31);
                                        int i28 = 0;
                                        while (i28 < i27) {
                                            if ((j2 & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                androidx.compose.runtime.composer.a aVar3 = (androidx.compose.runtime.composer.a) objArr3[(i26 << 3) + i28];
                                                int i29 = aVar3.f6313a;
                                                if (i29 == i22) {
                                                    aVar3.f6313a = i23;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i22 + 1 <= i29 && i29 < i23) {
                                                        aVar3.f6313a = i29 - 1;
                                                    }
                                                }
                                            }
                                            j2 >>= 8;
                                            i28++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i27 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i26 == length) {
                                        break;
                                    }
                                    i26++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = b0Var.f2179c;
                        long[] jArr2 = b0Var.f2178a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j3 = jArr2[i30];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length2)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j3 & 255) < 128) {
                                            i9 = i25;
                                            androidx.compose.runtime.composer.a aVar4 = (androidx.compose.runtime.composer.a) objArr4[(i30 << 3) + i32];
                                            i8 = i24;
                                            int i33 = aVar4.f6313a;
                                            if (i33 == i22) {
                                                aVar4.f6313a = i23;
                                            } else if (i23 <= i33 && i33 < i22) {
                                                aVar4.f6313a = i33 + 1;
                                            }
                                        } else {
                                            i8 = i24;
                                            i9 = i25;
                                        }
                                        j3 >>= i9;
                                        i32++;
                                        i24 = i8;
                                        i25 = i9;
                                    }
                                    i7 = i24;
                                    if (i31 != i25) {
                                        break;
                                    }
                                } else {
                                    i7 = i24;
                                }
                                if (i30 == length2) {
                                    break;
                                }
                                i30++;
                                i24 = i7;
                                i25 = 8;
                            }
                        } else {
                            i7 = i24;
                        }
                    }
                    androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
                    bVar.f6322f = (i21 - bVar.f6318a.G.f6390g) + bVar.f6322f;
                    this.G.r(i21);
                    if (i7 > 0) {
                        bVar.d(false);
                        bVar.e();
                        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
                        n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.u.f6371c);
                        n0Var.f6357f[n0Var.f6358g - n0Var.f6355d[n0Var.f6356e - 1].f6348a] = i7;
                    }
                    i0(obj2, z);
                    m0Var2 = null;
                }
            } else {
                m0Var2 = null;
            }
            A(z, m0Var2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode())), 3);
        this.T = jRotateLeft;
        if (obj4 == null) {
            this.f6550m++;
        }
        if (i3 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.S) {
            this.G.f6394k++;
            kVar2 = this.I;
            i14 = kVar2.t;
            if (z) {
                kVar2.S(obj5, obj5, true, i2);
            } else if (obj2 != null) {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                kVar2.S(obj4, obj2, false, i2);
            } else {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                kVar2.S(obj4, obj5, false, i2);
            }
            m0Var3 = this.f6547j;
            if (m0Var3 != null) {
                int i110 = (-2) - i14;
                androidx.compose.runtime.composer.gapbuffer.e eVar4 = new androidx.compose.runtime.composer.gapbuffer.e(-1, i2, i110, -1);
                m0Var3.f6613e.i(i110, new androidx.compose.runtime.composer.a(-1, this.f6548k - m0Var3.b, 0));
                m0Var3.f6612d.add(eVar4);
            }
            A(z, null);
            return;
        }
        if (i3 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.f6547j == null) {
            int iG2 = this.G.g();
            if (!z2) {
                gVar2 = this.G;
                i13 = gVar2.f6390g;
                if (i13 < gVar2.f6391h) {
                    objP = gVar2.p(i13, gVar2.b);
                } else {
                    objP = null;
                }
                if (Intrinsics.e(obj4, objP)) {
                    i0(obj2, z);
                    z3 = z2;
                }
            }
            gVar = this.G;
            iArr = gVar.b;
            arrayList2 = new ArrayList();
            if (gVar.f6394k <= 0) {
                i10 = gVar.f6390g;
                while (i10 < gVar.f6391h) {
                    int i111 = i10 * 5;
                    int i112 = iArr[i111];
                    Object objP3 = gVar.p(i10, iArr);
                    i11 = iArr[i111 + 1];
                    if ((i11 & 1073741824) != 0) {
                        i12 = 1;
                    } else {
                        i12 = i11 & 67108863;
                    }
                    arrayList2.add(new androidx.compose.runtime.composer.gapbuffer.e(objP3, i112, i10, i12));
                    i10 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.f6547j = new m0(this.f6548k, arrayList2);
        } else {
            z3 = z2;
        }
        m0Var = this.f6547j;
        if (m0Var != null) {
            arrayList = m0Var.f6612d;
            b0Var = m0Var.f6613e;
            i4 = m0Var.b;
            if (obj4 != null) {
                objValueOf = new r0(Integer.valueOf(i2), obj4);
            } else {
                objValueOf = Integer.valueOf(i2);
            }
            p0Var = ((androidx.compose.runtime.collection.a) m0Var.f6614f.getF87262a()).f6308a;
            objG = p0Var.g(objValueOf);
            if (objG == null) {
                objG = null;
            } else if (objG instanceof androidx.collection.l0) {
                l0Var = (androidx.collection.l0) objG;
                Object objK2 = l0Var.k(0);
                if (l0Var.h()) {
                    p0Var.k(objValueOf);
                }
                if (l0Var.b == 1) {
                    p0Var.m(objValueOf, l0Var.e());
                }
                objG = objK2;
            } else {
                p0Var.k(objValueOf);
            }
            androidx.compose.runtime.composer.gapbuffer.e eVar5 = (androidx.compose.runtime.composer.gapbuffer.e) objG;
            if (z3) {
            }
            this.G.f6394k++;
            this.S = true;
            this.K = null;
            if (this.I.w) {
                androidx.compose.runtime.composer.gapbuffer.k kVarH2 = this.H.h();
                this.I = kVarH2;
                kVarH2.O();
                this.J = false;
                this.K = null;
            }
            this.I.d();
            kVar = this.I;
            int i113 = kVar.t;
            if (z) {
                kVar.S(obj5, obj5, true, i2);
                i5 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj5 = obj;
                }
                i5 = 0;
                kVar.S(obj5, obj2, false, i2);
            } else {
                i5 = 0;
                if (obj == null) {
                    obj3 = obj5;
                } else {
                    obj3 = obj;
                }
                kVar.S(obj3, obj5, false, i2);
            }
            this.N = this.I.b(i113);
            int i210 = (-2) - i113;
            androidx.compose.runtime.composer.gapbuffer.e eVar6 = new androidx.compose.runtime.composer.gapbuffer.e(-1, i2, i210, -1);
            b0Var.i(i210, new androidx.compose.runtime.composer.a(-1, this.f6548k - i4, i5));
            arrayList.add(eVar6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i6 = i5;
            } else {
                i6 = this.f6548k;
            }
            m0Var2 = new m0(i6, arrayList4);
        } else {
            m0Var2 = null;
        }
        A(z, m0Var2);
    }

    public final boolean e(int i2) {
        Object objM = M();
        if ((objM instanceof Integer) && i2 == ((Number) objM).intValue()) {
            return false;
        }
        u0(Integer.valueOf(i2));
        return true;
    }

    public final void e0() {
        d0(null, -127, 0, null);
    }

    public final boolean f(long j2) {
        Object objM = M();
        if ((objM instanceof Long) && j2 == ((Number) objM).longValue()) {
            return false;
        }
        u0(Long.valueOf(j2));
        return true;
    }

    public final void f0(int i2, l1 l1Var) {
        d0(l1Var, i2, 0, null);
    }

    public final boolean g(Object obj) {
        if (Intrinsics.e(M(), obj)) {
            return false;
        }
        u0(obj);
        return true;
    }

    public final void g0(int i2, Object obj) {
        d0(obj, i2, 0, null);
    }

    public final boolean h(boolean z) {
        Object objM = M();
        if ((objM instanceof Boolean) && z == ((Boolean) objM).booleanValue()) {
            return false;
        }
        u0(Boolean.valueOf(z));
        return true;
    }

    public final void h0() {
        d0(null, 125, 1, null);
        this.r = true;
    }

    public final boolean i(Object obj) {
        if (M() == obj) {
            return false;
        }
        u0(obj);
        return true;
    }

    public final void i0(Object obj, boolean z) {
        if (z) {
            androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
            if (gVar.f6394k <= 0) {
                if ((gVar.b[(gVar.f6390g * 5) + 1] & 1073741824) == 0) {
                    s1.a("Expected a node group");
                }
                gVar.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
            bVar.getClass();
            bVar.d(false);
            androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
            n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.g0.f6340c);
            com.facebook.appevents.internal.e.R(n0Var, 0, obj);
        }
        this.G.u();
    }

    public final void j() {
        this.f6547j = null;
        this.f6548k = 0;
        this.f6549l = 0;
        this.T = 0L;
        this.r = false;
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        bVar.f6319c = false;
        bVar.f6320d.b = 0;
        bVar.f6322f = 0;
        bVar.f6321e = true;
        bVar.f6323g = 0;
        bVar.f6324h.clear();
        bVar.f6325i = -1;
        bVar.f6326j = -1;
        bVar.f6327k = -1;
        bVar.f6328l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final void j0(int i2) {
        int i3;
        int i4;
        if (this.f6547j != null) {
            d0(null, i2, 0, null);
            return;
        }
        if (this.r) {
            o.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i2), 3) ^ ((long) this.f6550m);
        this.f6550m++;
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        boolean z = this.S;
        w0 w0Var = l.f6605a;
        if (z) {
            gVar.f6394k++;
            this.I.S(w0Var, w0Var, false, i2);
            A(false, null);
            return;
        }
        if (gVar.g() == i2 && ((i4 = gVar.f6390g) >= gVar.f6391h || (gVar.b[(i4 * 5) + 1] & 536870912) == 0)) {
            gVar.u();
            A(false, null);
            return;
        }
        if (gVar.f6394k <= 0 && (i3 = gVar.f6390g) != gVar.f6391h) {
            int i5 = this.f6548k;
            R();
            this.M.f(i5, gVar.s());
            t.a(i3, gVar.f6390g, this.s);
        }
        gVar.f6394k++;
        this.S = true;
        this.K = null;
        if (this.I.w) {
            androidx.compose.runtime.composer.gapbuffer.k kVarH = this.H.h();
            this.I = kVarH;
            kVarH.O();
            this.J = false;
            this.K = null;
        }
        androidx.compose.runtime.composer.gapbuffer.k kVar = this.I;
        kVar.d();
        int i6 = kVar.t;
        kVar.S(w0Var, w0Var, false, i2);
        this.N = kVar.b(i6);
        A(false, null);
    }

    public final Object k(v1 v1Var) {
        return t.u(m(), v1Var);
    }

    public final void k0(int i2) {
        d0(null, i2, 0, null);
    }

    public final void l(Function0 function0) {
        if (!this.r) {
            o.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.S) {
            o.a("createNode() can only be called when inserting");
        }
        p0 p0Var = this.n;
        int i2 = p0Var.f6625a[p0Var.b - 1];
        androidx.compose.runtime.composer.gapbuffer.k kVar = this.I;
        androidx.compose.runtime.composer.gapbuffer.b bVarB = kVar.b(kVar.v);
        this.f6549l++;
        androidx.compose.runtime.composer.gapbuffer.changelist.c cVar = this.O;
        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = cVar.f6330d;
        n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.r.f6364d);
        com.facebook.appevents.internal.e.R(n0Var, 0, function0);
        n0Var.f6357f[n0Var.f6358g - n0Var.f6355d[n0Var.f6356e - 1].f6348a] = i2;
        com.facebook.appevents.internal.e.R(n0Var, 1, bVarB);
        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = cVar.f6331e;
        n0Var2.T(androidx.compose.runtime.composer.gapbuffer.changelist.r.f6365e);
        n0Var2.f6357f[n0Var2.f6358g - n0Var2.f6355d[n0Var2.f6356e - 1].f6348a] = i2;
        com.facebook.appevents.internal.e.R(n0Var2, 0, bVarB);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public final i0 l0(int i2) {
        y1 y1Var;
        boolean z;
        j0(i2);
        boolean z2 = this.S;
        androidx.appcompat.app.w wVar = this.f6544g;
        ArrayList arrayList = this.E;
        s sVar = this.f6545h;
        if (z2) {
            y1 y1Var2 = new y1(sVar);
            arrayList.add(y1Var2);
            u0(y1Var2);
            y1Var2.f6840e = this.B;
            y1Var2.b &= -17;
            wVar.o();
            return this;
        }
        int i3 = this.G.f6392i;
        ArrayList arrayList2 = this.s;
        int i4 = t.i(i3, arrayList2);
        q0 q0Var = i4 >= 0 ? (q0) arrayList2.remove(i4) : null;
        Object objM = this.G.m();
        if (Intrinsics.e(objM, l.f6605a)) {
            y1Var = new y1(sVar);
            u0(y1Var);
        } else {
            objM.getClass();
            y1Var = (y1) objM;
        }
        if (q0Var == null) {
            int i5 = y1Var.b;
            boolean z3 = (i5 & 64) != 0;
            if (z3) {
                y1Var.b = i5 & (-65);
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i6 = y1Var.b;
        y1Var.b = z ? i6 | 8 : i6 & (-9);
        arrayList.add(y1Var);
        y1Var.f6840e = this.B;
        y1Var.b &= -17;
        wVar.o();
        int i7 = y1Var.b;
        if ((i7 & 256) != 0) {
            y1Var.b = (i7 & (-257)) | 512;
            androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = this.M.b.b;
            n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.e0.f6336c);
            com.facebook.appevents.internal.e.R(n0Var, 0, y1Var);
            if (!this.y) {
                int i8 = y1Var.b;
                if ((i8 & 128) != 0) {
                    this.y = true;
                    this.z = this.G.f6392i;
                    y1Var.b = i8 | 1024;
                }
            }
        }
        return this;
    }

    public final androidx.compose.runtime.internal.k m() {
        androidx.compose.runtime.internal.k kVar = this.K;
        return kVar != null ? kVar : n(this.G.f6392i);
    }

    public final void m0(Object obj) {
        if (!this.S && this.G.g() == 207 && !Intrinsics.e(this.G.f(), obj) && this.z < 0) {
            this.z = this.G.f6390g;
            this.y = true;
        }
        d0(null, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 0, obj);
    }

    public final androidx.compose.runtime.internal.k n(int i2) {
        androidx.compose.runtime.internal.k kVar;
        boolean z = this.S;
        l1 l1Var = o.f6621c;
        if (z && this.J) {
            int iG = this.I.v;
            while (iG > 0) {
                if (this.I.s(iG) == 202 && Intrinsics.e(this.I.t(iG), l1Var)) {
                    Object objQ = this.I.q(iG);
                    objQ.getClass();
                    androidx.compose.runtime.internal.k kVar2 = (androidx.compose.runtime.internal.k) objQ;
                    this.K = kVar2;
                    return kVar2;
                }
                androidx.compose.runtime.composer.gapbuffer.k kVar3 = this.I;
                iG = kVar3.G(iG, kVar3.b);
            }
        }
        if (this.G.f6386c > 0) {
            while (i2 > 0) {
                if (this.G.i(i2) == 202) {
                    androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
                    if (Intrinsics.e(gVar.p(i2, gVar.b), l1Var)) {
                        androidx.collection.b0 b0Var = this.v;
                        if (b0Var == null || (kVar = (androidx.compose.runtime.internal.k) b0Var.b(i2)) == null) {
                            androidx.compose.runtime.composer.gapbuffer.g gVar2 = this.G;
                            Object objB = gVar2.b(i2, gVar2.b);
                            objB.getClass();
                            kVar = (androidx.compose.runtime.internal.k) objB;
                        }
                        this.K = kVar;
                        return kVar;
                    }
                }
                i2 = this.G.q(i2);
            }
        }
        androidx.compose.runtime.internal.k kVar4 = this.u;
        this.K = kVar4;
        return kVar4;
    }

    public final void n0() {
        d0(null, 125, 2, null);
        this.r = true;
    }

    public final androidx.compose.runtime.tooling.a o() {
        if (!this.b.l()) {
            return null;
        }
        ListBuilder listBuilderB = kotlin.collections.z.b();
        listBuilderB.addAll(coil3.svg.internal.a.m(this.I));
        listBuilderB.addAll(coil3.svg.internal.a.k(this.G));
        listBuilderB.addAll(N());
        return new androidx.compose.runtime.tooling.a(kotlin.collections.z.a(listBuilderB), this.C);
    }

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
    public final void o0() {
        this.f6550m = 0;
        this.G = this.f6540c.f();
        d0(null, 100, 0, null);
        q qVar = this.b;
        qVar.w();
        androidx.compose.runtime.internal.k kVarJ = qVar.j();
        this.x.c(this.w ? 1 : 0);
        this.w = g(kVarJ);
        this.K = null;
        if (!this.q) {
            this.q = qVar.f();
        }
        if (!this.C) {
            this.C = qVar.g();
        }
        if (this.C) {
            z2 z2VarA = androidx.compose.runtime.tooling.f.a();
            z2VarA.getClass();
            kVarJ = kVarJ.j(z2VarA, new a3(G()));
        }
        this.u = kVarJ;
        Set set = (Set) t.u(kVarJ, androidx.compose.runtime.tooling.g.f6807a);
        if (set != null) {
            set.add(C());
            qVar.r(set);
        }
        d0(null, Long.hashCode(qVar.h()), 0, null);
    }

    public final void p(androidx.collection.p0 p0Var, Function2 function2) {
        ArrayList arrayList = this.s;
        if (this.F) {
            o.a("Reentrant composition is not supported");
        }
        this.f6544g.o();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(androidx.compose.runtime.snapshots.m.j().g());
            this.v = null;
            q0(p0Var);
            this.f6548k = 0;
            this.F = true;
            try {
                o0();
                Object objM = M();
                if (objM != function2 && function2 != null) {
                    u0(function2);
                }
                h0 h0Var = this.D;
                androidx.compose.runtime.collection.c cVarF = t.f();
                try {
                    cVarF.b(h0Var);
                    l1 l1Var = o.f6620a;
                    if (function2 != null) {
                        f0(200, l1Var);
                        androidx.compose.runtime.internal.m.a(this, function2);
                        s(false);
                    } else if (!this.w || objM == null || objM.equals(l.f6605a)) {
                        a0();
                    } else {
                        f0(200, l1Var);
                        kotlin.jvm.internal.u.m(2, objM);
                        androidx.compose.runtime.internal.m.a(this, (Function2) objM);
                        s(false);
                    }
                    cVarF.k(cVarF.f6311c - 1);
                    y();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        o.a("Check failed");
                    }
                    B();
                    Trace.endSection();
                } catch (Throwable th) {
                    cVarF.k(cVarF.f6311c - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    in.swiggy.android.instamart_widgets.di.b.n(th2, new androidx.compose.foundation.relocation.b(this, 8));
                    throw th2;
                } catch (Throwable th3) {
                    this.F = false;
                    arrayList.clear();
                    a();
                    if (!this.I.w) {
                        o.a("Check failed");
                    }
                    B();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final boolean p0(y1 y1Var, Object obj) {
        androidx.compose.runtime.composer.gapbuffer.b bVar = y1Var.f6838c;
        if (bVar == null) {
            return false;
        }
        int iA = this.G.f6385a.a(com.facebook.appevents.c.e(bVar));
        if (!this.F || iA < this.G.f6390g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int i2 = t.i(iA, arrayList);
        if (i2 < 0) {
            int i3 = -(i2 + 1);
            if (!(obj instanceof a0)) {
                obj = null;
            }
            arrayList.add(i3, new q0(y1Var, iA, obj));
            return true;
        }
        q0 q0Var = (q0) arrayList.get(i2);
        if (!(obj instanceof a0)) {
            q0Var.f6629c = null;
            return true;
        }
        Object obj2 = q0Var.f6629c;
        if (obj2 == null) {
            q0Var.f6629c = obj;
            return true;
        }
        if (obj2 instanceof androidx.collection.q0) {
            ((androidx.collection.q0) obj2).a(obj);
            return true;
        }
        androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
        androidx.collection.q0 q0Var3 = new androidx.collection.q0(2);
        q0Var3.k(obj2);
        q0Var3.k(obj);
        q0Var.f6629c = q0Var3;
        return true;
    }

    public final void q(int i2, int i3) {
        if (i2 <= 0 || i2 == i3) {
            return;
        }
        q(this.G.q(i2), i3);
        if (this.G.l(i2)) {
            Object objN = this.G.n(i2);
            androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
            bVar.c();
            bVar.f6324h.add(objN);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    public final void q0(androidx.collection.p0 p0Var) {
        ArrayList arrayList = this.s;
        for (int i2 = kotlin.collections.a0.i(arrayList); -1 < i2; i2--) {
            q0 q0Var = (q0) arrayList.get(i2);
            androidx.compose.runtime.composer.gapbuffer.b bVar = q0Var.f6628a.f6838c;
            androidx.compose.runtime.composer.gapbuffer.b bVarE = bVar != null ? com.facebook.appevents.c.e(bVar) : null;
            if (bVarE == null || !bVarE.a()) {
                arrayList.remove(i2);
            } else {
                int i3 = q0Var.b;
                int i4 = bVarE.f6316a;
                if (i3 != i4) {
                    q0Var.b = i4;
                }
            }
        }
        Object[] objArr = p0Var.b;
        Object[] objArr2 = p0Var.f2183c;
        long[] jArr = p0Var.f2182a;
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
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j2) < 128) {
                            int i8 = (i5 << 3) + i7;
                            Object obj = objArr[i8];
                            Object obj2 = objArr2[i8];
                            obj.getClass();
                            y1 y1Var = (y1) obj;
                            androidx.compose.runtime.composer.gapbuffer.b bVar2 = y1Var.f6838c;
                            if (bVar2 != null) {
                                int i9 = com.facebook.appevents.c.e(bVar2).f6316a;
                                if (obj2 == w0.f6822e) {
                                    obj2 = null;
                                }
                                arrayList.add(new q0(y1Var, i9, obj2));
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        kotlin.collections.e0.t(arrayList, t.b);
    }

    public final void r() {
        this.y = this.z >= 0;
    }

    public final void r0(int i2, int i3) {
        if (v0(i2) != i3) {
            if (i2 < 0) {
                androidx.collection.z zVar = this.p;
                if (zVar == null) {
                    zVar = new androidx.collection.z();
                    this.p = zVar;
                }
                zVar.f(i2, i3);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                iArr = new int[this.G.f6386c];
                kotlin.collections.u.m(-1, 0, 6, iArr);
                this.o = iArr;
            }
            iArr[i2] = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0384  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v22 */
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
    public final void s(boolean z) {
        long jRotateRight;
        p0 p0Var;
        int i2;
        ArrayList arrayList;
        int i3;
        ?? r5;
        int i4;
        p0 p0Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i9;
        int i10;
        Object[] objArr;
        long[] jArr;
        int i11;
        Object[] objArr2;
        long[] jArr2;
        int i12;
        Object[] objArr3;
        long[] jArr3;
        int i13;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        p0 p0Var3 = this.n;
        int i14 = p0Var3.f6625a[p0Var3.b - 2] - 1;
        boolean z2 = this.S;
        w0 w0Var = l.f6605a;
        if (z2) {
            androidx.compose.runtime.composer.gapbuffer.k kVar = this.I;
            int i15 = kVar.v;
            int iS = kVar.s(i15);
            Object objT = this.I.t(i15);
            Object objQ = this.I.q(i15);
            if (objT != null) {
                jRotateRight2 = Long.rotateRight(this.T, 3) ^ ((long) (objT instanceof Enum ? ((Enum) objT).ordinal() : objT.hashCode()));
            } else if (objQ == null || iS != 207 || objQ.equals(w0Var)) {
                jRotateRight2 = Long.rotateRight(this.T ^ ((long) i14), 3) ^ ((long) iS);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i14), 3) ^ ((long) objQ.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight2, 3);
        } else {
            androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
            int i16 = gVar.f6392i;
            int i17 = gVar.i(i16);
            androidx.compose.runtime.composer.gapbuffer.g gVar2 = this.G;
            Object objP = gVar2.p(i16, gVar2.b);
            androidx.compose.runtime.composer.gapbuffer.g gVar3 = this.G;
            Object objB = gVar3.b(i16, gVar3.b);
            if (objP != null) {
                jRotateRight = Long.rotateRight(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode()));
            } else if (objB == null || i17 != 207 || objB.equals(w0Var)) {
                jRotateRight = Long.rotateRight(this.T ^ ((long) i14), 3) ^ ((long) i17);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i14), 3) ^ ((long) objB.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight, 3);
        }
        int i18 = this.f6549l;
        m0 m0Var = this.f6547j;
        ArrayList arrayList4 = this.s;
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        if (m0Var != null) {
            androidx.collection.b0 b0Var = m0Var.f6613e;
            int i19 = m0Var.b;
            ArrayList arrayList5 = m0Var.f6610a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = m0Var.f6612d;
                HashSet hashSetC = androidx.compose.runtime.snapshots.t.c(arrayList6);
                androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
                androidx.collection.q0 q0Var2 = new androidx.collection.q0();
                int size = arrayList6.size();
                i3 = -1;
                int size2 = arrayList5.size();
                i2 = 1;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                while (i20 < size2) {
                    androidx.compose.runtime.composer.gapbuffer.e eVar = (androidx.compose.runtime.composer.gapbuffer.e) arrayList5.get(i20);
                    if (hashSetC.contains(eVar)) {
                        p0Var2 = p0Var3;
                        i5 = i20;
                        if (!q0Var2.c(eVar)) {
                            int i23 = i21;
                            if (i23 < size) {
                                androidx.compose.runtime.composer.gapbuffer.e eVar2 = (androidx.compose.runtime.composer.gapbuffer.e) arrayList6.get(i23);
                                if (eVar2 != eVar) {
                                    androidx.compose.runtime.composer.a aVar = (androidx.compose.runtime.composer.a) b0Var.b(eVar2.f6381c);
                                    int i24 = aVar != null ? aVar.b : -1;
                                    q0Var2.a(eVar2);
                                    i9 = i22;
                                    if (i24 != i9) {
                                        androidx.compose.runtime.composer.a aVar2 = (androidx.compose.runtime.composer.a) b0Var.b(eVar2.f6381c);
                                        int i25 = aVar2 != null ? aVar2.f6314c : eVar2.f6382d;
                                        i6 = size2;
                                        int i26 = i24 + i19;
                                        i7 = size;
                                        int i27 = i9 + i19;
                                        if (i25 > 0) {
                                            i8 = i19;
                                            int i28 = bVar.f6328l;
                                            if (i28 > 0) {
                                                arrayList2 = arrayList5;
                                                if (bVar.f6326j == i26 - i28 && bVar.f6327k == i27 - i28) {
                                                    bVar.f6328l = i28 + i25;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            bVar.c();
                                            bVar.f6326j = i26;
                                            bVar.f6327k = i27;
                                            bVar.f6328l = i25;
                                        } else {
                                            i8 = i19;
                                            arrayList2 = arrayList5;
                                            bVar.getClass();
                                        }
                                        if (i24 <= i9) {
                                            int i29 = i25;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSetC;
                                            if (i9 > i24) {
                                                Object[] objArr5 = b0Var.f2179c;
                                                long[] jArr5 = b0Var.f2178a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i30 = 0;
                                                    while (true) {
                                                        long j2 = jArr5[i30];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i31 = 8 - ((~(i30 - length)) >>> 31);
                                                            int i32 = 0;
                                                            while (i32 < i31) {
                                                                if ((j2 & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    androidx.compose.runtime.composer.a aVar3 = (androidx.compose.runtime.composer.a) objArr5[(i30 << 3) + i32];
                                                                    jArr2 = jArr5;
                                                                    int i33 = aVar3.b;
                                                                    i12 = i24;
                                                                    if (i24 <= i33 && i33 < i12 + i29) {
                                                                        aVar3.b = (i33 - i12) + i9;
                                                                    } else if (i12 + 1 <= i33 && i33 < i9) {
                                                                        aVar3.b = i33 - i29;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i12 = i24;
                                                                }
                                                                j2 >>= 8;
                                                                i32++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i24 = i12;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i11 = i24;
                                                            if (i31 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i11 = i24;
                                                        }
                                                        if (i30 == length) {
                                                            break;
                                                        }
                                                        i30++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i24 = i11;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = b0Var.f2179c;
                                            long[] jArr6 = b0Var.f2178a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSetC;
                                                int i34 = 0;
                                                while (true) {
                                                    long j3 = jArr6[i34];
                                                    int i35 = i25;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i36 = 8 - ((~(i34 - length2)) >>> 31);
                                                        int i37 = 0;
                                                        while (i37 < i36) {
                                                            if ((j3 & 255) < 128) {
                                                                i13 = i37;
                                                                androidx.compose.runtime.composer.a aVar4 = (androidx.compose.runtime.composer.a) objArr6[(i34 << 3) + i37];
                                                                objArr4 = objArr6;
                                                                int i38 = aVar4.b;
                                                                jArr4 = jArr6;
                                                                if (i24 <= i38 && i38 < i24 + i35) {
                                                                    aVar4.b = (i38 - i24) + i9;
                                                                } else if (i9 <= i38 && i38 < i24) {
                                                                    aVar4.b = i38 + i35;
                                                                }
                                                            } else {
                                                                i13 = i37;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j3 >>= 8;
                                                            i37 = i13 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i36 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i34 == length2) {
                                                        break;
                                                    }
                                                    i34++;
                                                    arrayList4 = arrayList4;
                                                    i25 = i35;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i10 = i5;
                                    } else {
                                        i6 = size2;
                                        i7 = size;
                                        i8 = i19;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSetC;
                                    i10 = i5;
                                } else {
                                    arrayList4 = arrayList4;
                                    i6 = size2;
                                    i7 = size;
                                    i8 = i19;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSetC;
                                    i9 = i22;
                                    i10 = i5 + 1;
                                }
                                i21 = i23 + 1;
                                androidx.compose.runtime.composer.a aVar5 = (androidx.compose.runtime.composer.a) b0Var.b(eVar2.f6381c);
                                int i39 = i9 + (aVar5 != null ? aVar5.f6314c : eVar2.f6382d);
                                i20 = i10;
                                m0Var = m0Var;
                                size2 = i6;
                                size = i7;
                                i19 = i8;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSetC = hashSet;
                                arrayList4 = arrayList4;
                                i22 = i39;
                                p0Var3 = p0Var2;
                            } else {
                                i21 = i23;
                                p0Var3 = p0Var2;
                                i20 = i5;
                            }
                        }
                    } else {
                        p0Var2 = p0Var3;
                        androidx.compose.runtime.composer.a aVar6 = (androidx.compose.runtime.composer.a) b0Var.b(eVar.f6381c);
                        int i40 = aVar6 != null ? aVar6.b : -1;
                        int i41 = eVar.f6381c;
                        i5 = i20;
                        bVar.f(i40 + i19, eVar.f6382d);
                        m0Var.a(i41, 0);
                        bVar.f6322f = (i41 - bVar.f6318a.G.f6390g) + bVar.f6322f;
                        this.G.r(i41);
                        R();
                        this.G.s();
                        t.a(i41, this.G.b[(i41 * 5) + 3] + i41, arrayList4);
                    }
                    i20 = i5 + 1;
                    p0Var3 = p0Var2;
                }
                p0Var = p0Var3;
                arrayList = arrayList4;
                bVar.c();
                if (arrayList5.size() > 0) {
                    androidx.compose.runtime.composer.gapbuffer.g gVar4 = this.G;
                    bVar.f6322f = (gVar4.f6391h - bVar.f6318a.G.f6390g) + bVar.f6322f;
                    gVar4.t();
                }
            } else {
                p0Var = p0Var3;
                i2 = 1;
                arrayList = arrayList4;
                i3 = -1;
            }
        } else {
            p0Var = p0Var3;
            i2 = 1;
            arrayList = arrayList4;
            i3 = -1;
        }
        boolean z3 = this.S;
        if (!z3) {
            androidx.compose.runtime.composer.gapbuffer.g gVar5 = this.G;
            int i42 = gVar5.f6396m - gVar5.f6395l;
            if (i42 > 0) {
                if (i42 > 0) {
                    bVar.d(false);
                    bVar.e();
                    androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
                    n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.f0.f6338c);
                    n0Var.f6357f[n0Var.f6358g - n0Var.f6355d[n0Var.f6356e - 1].f6348a] = i42;
                } else {
                    bVar.getClass();
                }
            }
        }
        int i43 = this.f6548k;
        while (true) {
            androidx.compose.runtime.composer.gapbuffer.g gVar6 = this.G;
            if (gVar6.f6394k > 0 || (i4 = gVar6.f6390g) == gVar6.f6391h) {
                break;
            }
            R();
            bVar.f(i43, this.G.s());
            t.a(i4, this.G.f6390g, arrayList);
        }
        if (z3) {
            if (z) {
                androidx.compose.runtime.composer.gapbuffer.changelist.c cVar = this.O;
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = cVar.f6331e;
                if (n0Var2.f6356e == 0) {
                    o.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var3 = cVar.f6330d;
                androidx.compose.runtime.composer.gapbuffer.changelist.k0[] k0VarArr = n0Var2.f6355d;
                int i44 = n0Var2.f6356e - 1;
                n0Var2.f6356e = i44;
                androidx.compose.runtime.composer.gapbuffer.changelist.k0 k0Var = k0VarArr[i44];
                k0VarArr[i44] = null;
                n0Var3.T(k0Var);
                Object[] objArr7 = n0Var2.f6359h;
                Object[] objArr8 = n0Var3.f6359h;
                int i45 = n0Var3.f6360i;
                int i46 = k0Var.b;
                int i47 = n0Var2.f6360i;
                int i48 = i47 - i46;
                System.arraycopy(objArr7, i48, objArr8, i45 - i46, i47 - i48);
                Object[] objArr9 = n0Var2.f6359h;
                int i49 = n0Var2.f6360i;
                Arrays.fill(objArr9, i49 - i46, i49, (Object) null);
                int[] iArr = n0Var2.f6357f;
                int[] iArr2 = n0Var3.f6357f;
                int i50 = n0Var3.f6358g;
                int i51 = k0Var.f6348a;
                int i52 = n0Var2.f6358g;
                kotlin.collections.u.e(i50 - i51, iArr, i52 - i51, iArr2, i52);
                n0Var2.f6360i -= i46;
                n0Var2.f6358g -= i51;
                i18 = i2;
            }
            androidx.compose.runtime.composer.gapbuffer.g gVar7 = this.G;
            if (gVar7.f6394k <= 0) {
                s1.a("Unbalanced begin/end empty");
            }
            gVar7.f6394k--;
            androidx.compose.runtime.composer.gapbuffer.k kVar2 = this.I;
            int i53 = kVar2.v;
            kVar2.j();
            if (this.G.f6394k <= 0) {
                int i54 = (-2) - i53;
                this.I.k();
                this.I.e(i2);
                androidx.compose.runtime.composer.gapbuffer.b bVar2 = this.N;
                boolean zS = this.O.f6330d.S();
                androidx.compose.runtime.composer.gapbuffer.h hVar = this.H;
                if (zS) {
                    bVar.b();
                    r5 = 0;
                    bVar.d(false);
                    bVar.e();
                    bVar.c();
                    androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var4 = bVar.b.b;
                    n0Var4.T(androidx.compose.runtime.composer.gapbuffer.changelist.s.f6369c);
                    com.facebook.appevents.internal.e.S(n0Var4, 0, bVar2, 1, hVar);
                } else {
                    androidx.compose.runtime.composer.gapbuffer.changelist.c cVar2 = this.O;
                    bVar.b();
                    bVar.d(false);
                    bVar.e();
                    bVar.c();
                    androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var5 = bVar.b.b;
                    n0Var5.T(androidx.compose.runtime.composer.gapbuffer.changelist.t.f6370c);
                    com.facebook.appevents.internal.e.T(n0Var5, bVar2, hVar, cVar2);
                    this.O = new androidx.compose.runtime.composer.gapbuffer.changelist.c();
                    r5 = 0;
                }
                this.S = r5;
                if (this.f6540c.b != 0) {
                    r0(i54, r5);
                    s0(i54, i18);
                }
            }
        } else {
            if (z) {
                bVar.a();
            }
            int i55 = bVar.f6318a.G.f6392i;
            p0 p0Var4 = bVar.f6320d;
            int i56 = i3;
            if (p0Var4.a(i56) > i55) {
                o.a("Missed recording an endGroup");
            }
            if (p0Var4.a(i56) == i55) {
                bVar.d(false);
                p0Var4.b();
                bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.m.f6350c);
            }
            int i57 = this.G.f6392i;
            if (i18 != v0(i57)) {
                s0(i57, i18);
            }
            if (z) {
                i18 = 1;
            }
            this.G.e();
            bVar.c();
        }
        ArrayList arrayList7 = this.f6546i;
        m0 m0Var2 = (m0) arrayList7.remove(arrayList7.size() - 1);
        if (m0Var2 != null && !z3) {
            m0Var2.f6611c++;
        }
        this.f6547j = m0Var2;
        this.f6548k = p0Var.b() + i18;
        this.f6550m = p0Var.b();
        this.f6549l = p0Var.b() + i18;
    }

    public final void s0(int i2, int i3) {
        int iV0 = v0(i2);
        if (iV0 != i3) {
            int i4 = i3 - iV0;
            ArrayList arrayList = this.f6546i;
            int size = arrayList.size() - 1;
            while (i2 != -1) {
                int iV1 = v0(i2) + i4;
                r0(i2, iV1);
                for (int i5 = size; -1 < i5; i5--) {
                    m0 m0Var = (m0) arrayList.get(i5);
                    if (m0Var != null && m0Var.a(i2, iV1)) {
                        size = i5 - 1;
                        break;
                    }
                }
                androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
                if (i2 < 0) {
                    i2 = gVar.f6392i;
                } else if (gVar.l(i2)) {
                    return;
                } else {
                    i2 = this.G.q(i2);
                }
            }
        }
    }

    public final void t() {
        s(false);
        y1 y1VarE = E();
        if (y1VarE != null) {
            int i2 = y1VarE.b;
            if ((i2 & 1) != 0) {
                y1VarE.b = i2 | 2;
            }
        }
    }

    public final void t0(Object obj) {
        if (obj instanceof f2) {
            n0 n0Var = new n0((f2) obj, this.f6550m - 1);
            if (this.S) {
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = this.M.b.b;
                n0Var2.T(androidx.compose.runtime.composer.gapbuffer.changelist.x.f6374c);
                com.facebook.appevents.internal.e.R(n0Var2, 0, n0Var);
            }
            this.f6541d.add(obj);
            obj = n0Var;
        }
        u0(obj);
    }

    public final void u() {
        s(true);
    }

    public final void u0(Object obj) {
        if (this.S) {
            this.I.U(obj);
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        boolean z = gVar.n;
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        if (!z) {
            androidx.compose.runtime.composer.gapbuffer.b bVarA = gVar.a(gVar.f6392i);
            androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
            n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.e.f6335c);
            com.facebook.appevents.internal.e.S(n0Var, 0, bVarA, 1, obj);
            return;
        }
        int iB = (gVar.f6395l - androidx.compose.runtime.composer.gapbuffer.j.b(gVar.f6392i, gVar.b)) - 1;
        if (bVar.f6318a.G.f6392i - bVar.f6322f >= 0) {
            bVar.d(true);
            androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = bVar.b.b;
            n0Var2.T(androidx.compose.runtime.composer.gapbuffer.changelist.r.f6367g);
            com.facebook.appevents.internal.e.R(n0Var2, 0, obj);
            n0Var2.f6357f[n0Var2.f6358g - n0Var2.f6355d[n0Var2.f6356e - 1].f6348a] = iB;
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.g gVar2 = this.G;
        androidx.compose.runtime.composer.gapbuffer.b bVarA2 = gVar2.a(gVar2.f6392i);
        androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var3 = bVar.b.b;
        n0Var3.T(androidx.compose.runtime.composer.gapbuffer.changelist.r.f6366f);
        com.facebook.appevents.internal.e.S(n0Var3, 0, obj, 1, bVarA2);
        n0Var3.f6357f[n0Var3.f6358g - n0Var3.f6355d[n0Var3.f6356e - 1].f6348a] = iB;
    }

    public final void v() {
        s(false);
    }

    public final int v0(int i2) {
        int i3;
        if (i2 >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i3 = iArr[i2]) < 0) ? this.G.o(i2) : i3;
        }
        androidx.collection.z zVar = this.p;
        if (zVar == null || zVar.c(i2) < 0) {
            return 0;
        }
        int iC = zVar.c(i2);
        if (iC >= 0) {
            return zVar.f2213c[iC];
        }
        in.swiggy.android.swiggylynx.utils.f.T("Cannot find value for key " + i2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[LOOP:0: B:15:0x003e->B:27:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[EDGE_INSN: B:28:0x0082->B:29:0x0083 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:62:0x0082 A[SYNTHETIC] */
    public final y1 w() {
        y1 y1Var;
        androidx.compose.runtime.composer.gapbuffer.b bVarA;
        Function1 function1;
        ArrayList arrayList = this.E;
        final y1 y1Var2 = !arrayList.isEmpty() ? (y1) arrayList.remove(arrayList.size() - 1) : null;
        if (y1Var2 != null) {
            y1Var2.b &= -9;
            this.f6544g.o();
            final int i2 = this.B;
            final androidx.collection.h0 h0Var = y1Var2.f6841f;
            if (h0Var == null || (y1Var2.b & 16) != 0) {
                function1 = null;
                break;
            }
            Object[] objArr = h0Var.b;
            int[] iArr = h0Var.f2141c;
            long[] jArr = h0Var.f2140a;
            int length = jArr.length - 2;
            if (length < 0) {
                function1 = null;
                break;
            }
            int i3 = 0;
            loop0: while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            if (iArr[i6] != i2) {
                                function1 = new Function1() { // from class: androidx.compose.runtime.x1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        p pVar;
                                        p pVar2;
                                        int i7;
                                        p pVar3 = (p) obj2;
                                        y1 y1Var3 = y1Var2;
                                        int i8 = y1Var3.f6840e;
                                        int i9 = i2;
                                        if (i8 == i9) {
                                            androidx.collection.h0 h0Var2 = y1Var3.f6841f;
                                            androidx.collection.h0 h0Var3 = h0Var;
                                            if (Intrinsics.e(h0Var3, h0Var2) && (pVar3 instanceof s)) {
                                                long[] jArr2 = h0Var3.f2140a;
                                                int length2 = jArr2.length - 2;
                                                if (length2 >= 0) {
                                                    int i10 = 0;
                                                    while (true) {
                                                        long j3 = jArr2[i10];
                                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i11 = 8;
                                                            int i12 = 8 - ((~(i10 - length2)) >>> 31);
                                                            int i13 = 0;
                                                            while (i13 < i12) {
                                                                if ((255 & j3) < 128) {
                                                                    int i14 = (i10 << 3) + i13;
                                                                    Object obj3 = h0Var3.b[i14];
                                                                    boolean z = h0Var3.f2141c[i14] != i9;
                                                                    if (z) {
                                                                        s sVar = (s) pVar3;
                                                                        i7 = i11;
                                                                        androidx.collection.p0 p0Var = sVar.f6655g;
                                                                        com.bumptech.glide.d.q0(p0Var, obj3, y1Var3);
                                                                        pVar2 = pVar3;
                                                                        if (obj3 instanceof a0) {
                                                                            a0 a0Var = (a0) obj3;
                                                                            if (!p0Var.c(a0Var)) {
                                                                                com.bumptech.glide.d.r0(sVar.f6658j, a0Var);
                                                                            }
                                                                            androidx.collection.p0 p0Var2 = y1Var3.f6842g;
                                                                            if (p0Var2 != null) {
                                                                                p0Var2.k(obj3);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        pVar2 = pVar3;
                                                                        i7 = i11;
                                                                    }
                                                                    if (z) {
                                                                        h0Var3.g(i14);
                                                                    }
                                                                } else {
                                                                    pVar2 = pVar3;
                                                                    i7 = i11;
                                                                }
                                                                j3 >>= i7;
                                                                i13++;
                                                                i11 = i7;
                                                                pVar3 = pVar2;
                                                            }
                                                            pVar = pVar3;
                                                            if (i12 != i11) {
                                                                break;
                                                            }
                                                        } else {
                                                            pVar = pVar3;
                                                        }
                                                        if (i10 == length2) {
                                                            break;
                                                        }
                                                        i10++;
                                                        pVar3 = pVar;
                                                    }
                                                }
                                            }
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                break loop0;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i4 == 8) {
                        if (i3 == length) {
                            i3++;
                        }
                    }
                    function1 = null;
                    break;
                }
                if (i3 == length) {
                    function1 = null;
                    break;
                }
                i3++;
            }
            androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
            if (function1 != null) {
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var = bVar.b.b;
                n0Var.T(androidx.compose.runtime.composer.gapbuffer.changelist.l.f6349c);
                com.facebook.appevents.internal.e.S(n0Var, 0, function1, 1, this.f6545h);
            }
            int i7 = y1Var2.b;
            if ((i7 & 512) != 0) {
                y1Var2.b = i7 & (-513);
                androidx.compose.runtime.composer.gapbuffer.changelist.n0 n0Var2 = bVar.b.b;
                n0Var2.T(androidx.compose.runtime.composer.gapbuffer.changelist.o.f6361c);
                com.facebook.appevents.internal.e.R(n0Var2, 0, y1Var2);
                int i8 = y1Var2.b;
                y1Var2.b = i8 & (-129);
                if ((i8 & 1024) != 0) {
                    y1Var2.b = i8 & (-1153);
                    if (this.z == this.G.f6392i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (y1Var2 != null) {
            int i9 = y1Var2.b;
            if ((i9 & 16) == 0 && ((i9 & 1) != 0 || this.q)) {
                if (y1Var2.f6838c == null) {
                    if (this.S) {
                        androidx.compose.runtime.composer.gapbuffer.k kVar = this.I;
                        bVarA = kVar.b(kVar.v);
                    } else {
                        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
                        bVarA = gVar.a(gVar.f6392i);
                    }
                    y1Var2.f6838c = bVarA;
                }
                y1Var2.b &= -5;
                y1Var = y1Var2;
            } else {
                y1Var = null;
            }
        } else {
            y1Var = null;
        }
        s(false);
        return y1Var;
    }

    public final void w0() {
        if (!this.r) {
            o.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.S) {
            o.a("useNode() called while inserting");
        }
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
        Object objN = gVar.n(gVar.f6392i);
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        bVar.c();
        bVar.f6324h.add(objN);
        if (this.y && (objN instanceof k)) {
            bVar.b();
            bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.j0.f6346c);
        }
    }

    public final void x() {
        if (this.F || this.z != 0) {
            s1.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.z = -1;
        this.y = false;
    }

    public final void y() {
        s(false);
        this.b.d();
        s(false);
        androidx.compose.runtime.composer.gapbuffer.changelist.b bVar = this.M;
        if (bVar.f6319c) {
            bVar.d(false);
            bVar.d(false);
            bVar.b.b.T(androidx.compose.runtime.composer.gapbuffer.changelist.m.f6350c);
            bVar.f6319c = false;
        }
        bVar.b();
        if (bVar.f6320d.b != 0) {
            o.a("Missed recording an endGroup()");
        }
        if (!this.f6546i.isEmpty()) {
            o.a("Start/end imbalance");
        }
        j();
        this.G.c();
        this.w = this.x.b() != 0;
    }

    public final void z(int i2) {
        if (i2 < 0) {
            int i3 = -i2;
            androidx.compose.runtime.composer.gapbuffer.k kVar = this.I;
            while (true) {
                int i4 = kVar.v;
                if (i4 <= i3) {
                    return;
                } else {
                    s(kVar.y(i4));
                }
            }
        } else {
            if (this.S) {
                androidx.compose.runtime.composer.gapbuffer.k kVar2 = this.I;
                while (this.S) {
                    s(kVar2.y(kVar2.v));
                }
            }
            androidx.compose.runtime.composer.gapbuffer.g gVar = this.G;
            while (true) {
                int i5 = gVar.f6392i;
                if (i5 <= i2) {
                    return;
                } else {
                    s(gVar.l(i5));
                }
            }
        }
    }
}

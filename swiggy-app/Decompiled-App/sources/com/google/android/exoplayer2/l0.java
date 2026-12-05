package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements Handler.Callback, com.google.android.exoplayer2.source.d0, p1 {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public k0 J;
    public long K;
    public int L;
    public boolean M;
    public ExoPlaybackException N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e[] f17883a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e[] f17884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.n f17885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.x f17886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f17887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.q f17888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.v f17889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HandlerThread f17890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Looper f17891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b2 f17892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a2 f17893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f17894m;
    public final io.ktor.client.c n;
    public final ArrayList o;
    public final com.google.android.exoplayer2.util.t p;
    public final t q;
    public final c1 r;
    public final androidx.camera.core.imagecapture.n s;
    public final i t;
    public final long u;
    public v1 v;
    public i1 w;
    public i0 x;
    public boolean y;
    public boolean z = false;
    public long O = -9223372036854775807L;

    public l0(e[] eVarArr, com.google.android.exoplayer2.trackselection.n nVar, com.google.android.exoplayer2.trackselection.x xVar, j jVar, com.google.android.exoplayer2.upstream.q qVar, int i2, boolean z, com.google.android.exoplayer2.analytics.v vVar, v1 v1Var, i iVar, long j2, Looper looper, com.google.android.exoplayer2.util.t tVar, t tVar2, com.google.android.exoplayer2.analytics.x xVar2) {
        this.q = tVar2;
        this.f17883a = eVarArr;
        this.f17885d = nVar;
        this.f17886e = xVar;
        this.f17887f = jVar;
        this.f17888g = qVar;
        this.D = i2;
        this.E = z;
        this.v = v1Var;
        this.t = iVar;
        this.u = j2;
        this.p = tVar;
        this.f17894m = jVar.f17865g;
        i1 i1VarI = i1.i(xVar);
        this.w = i1VarI;
        this.x = new i0(i1VarI);
        this.f17884c = new e[eVarArr.length];
        for (int i3 = 0; i3 < eVarArr.length; i3++) {
            e eVar = eVarArr[i3];
            eVar.f17180d = i3;
            eVar.f17181e = xVar2;
            this.f17884c[i3] = eVar;
        }
        this.n = new io.ktor.client.c(this, tVar);
        this.o = new ArrayList();
        this.b = Collections.newSetFromMap(new IdentityHashMap());
        this.f17892k = new b2();
        this.f17893l = new a2();
        nVar.f19279a = this;
        nVar.b = qVar;
        this.M = true;
        Handler handler = new Handler(looper);
        this.r = new c1(handler, vVar);
        this.s = new androidx.camera.core.imagecapture.n(this, vVar, handler, xVar2);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f17890i = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f17891j = looper2;
        this.f17889h = tVar.a(looper2, this);
    }

    public static void E(c2 c2Var, h0 h0Var, b2 b2Var, a2 a2Var) {
        int i2 = c2Var.m(c2Var.g(h0Var.f17829d, a2Var).f16859c, b2Var, 0L).p;
        Object obj = c2Var.f(i2, a2Var, true).b;
        long j2 = a2Var.f16860d;
        long j3 = j2 != -9223372036854775807L ? j2 - 1 : Long.MAX_VALUE;
        h0Var.b = i2;
        h0Var.f17828c = j3;
        h0Var.f17829d = obj;
    }

    public static boolean F(h0 h0Var, c2 c2Var, c2 c2Var2, int i2, boolean z, b2 b2Var, a2 a2Var) {
        Object obj = h0Var.f17829d;
        r1 r1Var = h0Var.f17827a;
        if (obj == null) {
            long j2 = r1Var.f18130i;
            Pair pairH = H(c2Var, new k0(r1Var.f18125d, r1Var.f18129h, j2 == Long.MIN_VALUE ? -9223372036854775807L : com.google.android.exoplayer2.util.x.D(j2)), false, i2, z, b2Var, a2Var);
            if (pairH == null) {
                return false;
            }
            int iB = c2Var.b(pairH.first);
            long jLongValue = ((Long) pairH.second).longValue();
            Object obj2 = pairH.first;
            h0Var.b = iB;
            h0Var.f17828c = jLongValue;
            h0Var.f17829d = obj2;
            if (r1Var.f18130i == Long.MIN_VALUE) {
                E(c2Var, h0Var, b2Var, a2Var);
                return true;
            }
        } else {
            int iB2 = c2Var.b(obj);
            if (iB2 == -1) {
                return false;
            }
            if (r1Var.f18130i == Long.MIN_VALUE) {
                E(c2Var, h0Var, b2Var, a2Var);
                return true;
            }
            h0Var.b = iB2;
            c2Var2.g(h0Var.f17829d, a2Var);
            if (a2Var.f16862f && c2Var2.m(a2Var.f16859c, b2Var, 0L).o == c2Var2.b(h0Var.f17829d)) {
                Pair pairI = c2Var.i(b2Var, a2Var, c2Var.g(h0Var.f17829d, a2Var).f16859c, h0Var.f17828c + a2Var.f16861e);
                int iB3 = c2Var.b(pairI.first);
                long jLongValue2 = ((Long) pairI.second).longValue();
                Object obj3 = pairI.first;
                h0Var.b = iB3;
                h0Var.f17828c = jLongValue2;
                h0Var.f17829d = obj3;
            }
        }
        return true;
    }

    public static Pair H(c2 c2Var, k0 k0Var, boolean z, int i2, boolean z2, b2 b2Var, a2 a2Var) {
        Object objI;
        c2 c2Var2 = k0Var.f17878a;
        if (c2Var.p()) {
            return null;
        }
        c2 c2Var3 = c2Var2.p() ? c2Var : c2Var2;
        try {
            Pair pairI = c2Var3.i(b2Var, a2Var, k0Var.b, k0Var.f17879c);
            if (!c2Var.equals(c2Var3)) {
                if (c2Var.b(pairI.first) == -1) {
                    if (!z || (objI = I(b2Var, a2Var, i2, z2, pairI.first, c2Var3, c2Var)) == null) {
                        return null;
                    }
                    return c2Var.i(b2Var, a2Var, c2Var.g(objI, a2Var).f16859c, -9223372036854775807L);
                }
                if (c2Var3.g(pairI.first, a2Var).f16862f && c2Var3.m(a2Var.f16859c, b2Var, 0L).o == c2Var3.b(pairI.first)) {
                    return c2Var.i(b2Var, a2Var, c2Var.g(pairI.first, a2Var).f16859c, k0Var.f17879c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static Object I(b2 b2Var, a2 a2Var, int i2, boolean z, Object obj, c2 c2Var, c2 c2Var2) {
        int iB = c2Var.b(obj);
        int iH = c2Var.h();
        int i3 = 0;
        int iD = iB;
        int iB2 = -1;
        while (i3 < iH && iB2 == -1) {
            b2 b2Var2 = b2Var;
            a2 a2Var2 = a2Var;
            int i4 = i2;
            boolean z2 = z;
            c2 c2Var3 = c2Var;
            iD = c2Var3.d(iD, a2Var2, b2Var2, i4, z2);
            if (iD == -1) {
                break;
            }
            iB2 = c2Var2.b(c2Var3.l(iD));
            i3++;
            c2Var = c2Var3;
            a2Var = a2Var2;
            b2Var = b2Var2;
            i2 = i4;
            z = z2;
        }
        if (iB2 == -1) {
            return null;
        }
        return c2Var2.l(iB2);
    }

    public static void P(e eVar, long j2) {
        eVar.f17187k = true;
        if (eVar instanceof com.google.android.exoplayer2.text.j) {
            com.google.android.exoplayer2.text.j jVar = (com.google.android.exoplayer2.text.j) eVar;
            com.google.android.exoplayer2.util.c.i(jVar.f17187k);
            jVar.A = j2;
        }
    }

    public static void b(r1 r1Var) {
        boolean z;
        synchronized (r1Var) {
            z = r1Var.f18134m;
        }
        if (z) {
            return;
        }
        try {
            r1Var.f18123a.b(r1Var.f18126e, r1Var.f18127f);
        } finally {
            r1Var.b(true);
        }
    }

    public static boolean r(e eVar) {
        return eVar.f17182f != 0;
    }

    public final void A() throws ExoPlaybackException {
        int i2;
        float f2 = this.n.a().f17874a;
        c1 c1Var = this.r;
        a1 a1Var = c1Var.f17115h;
        a1 a1Var2 = c1Var.f17116i;
        boolean z = true;
        for (a1 a1Var3 = a1Var; a1Var3 != null && a1Var3.f16848d; a1Var3 = a1Var3.f16856l) {
            com.google.android.exoplayer2.trackselection.x xVarG = a1Var3.g(f2, this.w.f17848a);
            com.google.android.exoplayer2.trackselection.x xVar = a1Var3.n;
            com.google.android.exoplayer2.trackselection.p[] pVarArr = xVarG.f19315c;
            boolean z2 = false;
            if (xVar != null && xVar.f19315c.length == pVarArr.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= pVarArr.length) {
                        if (a1Var3 == a1Var2) {
                            z = false;
                        }
                    } else if (xVarG.a(xVar, i3)) {
                        i3++;
                    }
                }
            }
            c1 c1Var2 = this.r;
            if (z) {
                a1 a1Var4 = c1Var2.f17115h;
                boolean zK = c1Var2.k(a1Var4);
                boolean[] zArr = new boolean[this.f17883a.length];
                long jA = a1Var4.a(xVarG, this.w.s, zK, zArr);
                i1 i1Var = this.w;
                if (i1Var.f17851e != 4 && jA != i1Var.s) {
                    z2 = true;
                }
                i1 i1Var2 = this.w;
                i2 = 4;
                this.w = p(i1Var2.b, jA, i1Var2.f17849c, i1Var2.f17850d, z2, 5);
                if (z2) {
                    D(jA);
                }
                boolean[] zArr2 = new boolean[this.f17883a.length];
                int i4 = 0;
                while (true) {
                    e[] eVarArr = this.f17883a;
                    if (i4 >= eVarArr.length) {
                        break;
                    }
                    e eVar = eVarArr[i4];
                    boolean zR = r(eVar);
                    zArr2[i4] = zR;
                    com.google.android.exoplayer2.source.e1 e1Var = a1Var4.f16847c[i4];
                    if (zR) {
                        if (e1Var != eVar.f17183g) {
                            c(eVar);
                        } else if (zArr[i4]) {
                            long j2 = this.K;
                            eVar.f17187k = false;
                            eVar.f17186j = j2;
                            eVar.n(j2, false);
                        }
                    }
                    i4++;
                }
                e(zArr2);
            } else {
                i2 = 4;
                c1Var2.k(a1Var3);
                if (a1Var3.f16848d) {
                    a1Var3.a(xVarG, Math.max(a1Var3.f16850f.b, this.K - a1Var3.o), false, new boolean[a1Var3.f16853i.length]);
                }
            }
            k(true);
            if (this.w.f17851e != i2) {
                t();
                h0();
                this.f17889h.c(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[PHI: r4 r5 r7
  0x00c3: PHI (r4v4 com.google.android.exoplayer2.source.h0) = (r4v3 com.google.android.exoplayer2.source.h0), (r4v11 com.google.android.exoplayer2.source.h0) binds: [B:35:0x0098, B:37:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r5v2 long) = (r5v1 long), (r5v10 long) binds: [B:35:0x0098, B:37:0x00bd] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:35:0x0098, B:37:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    public final void B(boolean z, boolean z2, boolean z3, boolean z4) {
        long j2;
        boolean z5;
        this.f17889h.f19755a.removeMessages(2);
        this.N = null;
        this.B = false;
        io.ktor.client.c cVar = this.n;
        cVar.b = false;
        com.google.android.exoplayer2.util.s sVar = (com.google.android.exoplayer2.util.s) cVar.f85802c;
        if (sVar.b) {
            sVar.b(sVar.d());
            sVar.b = false;
        }
        this.K = 1000000000000L;
        for (e eVar : this.f17883a) {
            try {
                c(eVar);
            } catch (ExoPlaybackException | RuntimeException e2) {
                com.google.android.exoplayer2.util.b.d("ExoPlayerImplInternal", "Disable failed.", e2);
            }
        }
        if (z) {
            for (e eVar2 : this.f17883a) {
                if (this.b.remove(eVar2)) {
                    try {
                        eVar2.v();
                    } catch (RuntimeException e3) {
                        com.google.android.exoplayer2.util.b.d("ExoPlayerImplInternal", "Reset failed.", e3);
                    }
                }
            }
        }
        this.I = 0;
        i1 i1Var = this.w;
        com.google.android.exoplayer2.source.h0 h0Var = i1Var.b;
        long jLongValue = i1Var.s;
        if (this.w.b.a()) {
            j2 = this.w.f17849c;
        } else {
            i1 i1Var2 = this.w;
            a2 a2Var = this.f17893l;
            com.google.android.exoplayer2.source.h0 h0Var2 = i1Var2.b;
            c2 c2Var = i1Var2.f17848a;
            if (c2Var.p() || c2Var.g(h0Var2.f18409a, a2Var).f16862f) {
                j2 = this.w.f17849c;
            } else {
                j2 = this.w.s;
            }
        }
        if (z2) {
            this.J = null;
            Pair pairG = g(this.w.f17848a);
            h0Var = (com.google.android.exoplayer2.source.h0) pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            j2 = -9223372036854775807L;
            if (h0Var.equals(this.w.b)) {
                z5 = false;
            } else {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        long j3 = jLongValue;
        com.google.android.exoplayer2.source.h0 h0Var3 = h0Var;
        this.r.b();
        this.C = false;
        i1 i1Var3 = this.w;
        c2 c2Var2 = i1Var3.f17848a;
        int i2 = i1Var3.f17851e;
        ExoPlaybackException exoPlaybackException = z4 ? null : i1Var3.f17852f;
        com.google.android.exoplayer2.source.m1 m1Var = z5 ? com.google.android.exoplayer2.source.m1.f18638d : i1Var3.f17854h;
        com.google.android.exoplayer2.trackselection.x xVar = z5 ? this.f17886e : i1Var3.f17855i;
        List listM = z5 ? ImmutableList.m() : i1Var3.f17856j;
        i1 i1Var4 = this.w;
        this.w = new i1(c2Var2, h0Var3, j2, j3, i2, exoPlaybackException, false, m1Var, xVar, listM, h0Var3, i1Var4.f17858l, i1Var4.f17859m, i1Var4.n, j3, 0L, j3, this.H, false);
        if (z3) {
            androidx.camera.core.imagecapture.n nVar = this.s;
            HashMap map = (HashMap) nVar.f1379i;
            for (f1 f1Var : map.values()) {
                try {
                    ((com.google.android.exoplayer2.source.a) f1Var.f17814a).q(f1Var.b);
                } catch (RuntimeException e4) {
                    com.google.android.exoplayer2.util.b.d("MediaSourceList", "Failed to release child source.", e4);
                }
                com.google.android.exoplayer2.source.j0 j0Var = f1Var.f17814a;
                androidx.appcompat.view.f fVar = f1Var.f17815c;
                ((com.google.android.exoplayer2.source.a) j0Var).u(fVar);
                ((com.google.android.exoplayer2.source.a) f1Var.f17814a).s(fVar);
            }
            map.clear();
            ((HashSet) nVar.f1380j).clear();
            nVar.f1372a = false;
        }
    }

    public final void C() {
        a1 a1Var = this.r.f17115h;
        this.A = a1Var != null && a1Var.f16850f.f17091h && this.z;
    }

    public final void D(long j2) {
        a1 a1Var = this.r.f17115h;
        long j3 = j2 + (a1Var == null ? 1000000000000L : a1Var.o);
        this.K = j3;
        ((com.google.android.exoplayer2.util.s) this.n.f85802c).b(j3);
        for (e eVar : this.f17883a) {
            if (r(eVar)) {
                long j4 = this.K;
                eVar.f17187k = false;
                eVar.f17186j = j4;
                eVar.n(j4, false);
            }
        }
        for (a1 a1Var2 = r0.f17115h; a1Var2 != null; a1Var2 = a1Var2.f16856l) {
            for (com.google.android.exoplayer2.trackselection.p pVar : a1Var2.n.f19315c) {
                if (pVar != null) {
                    pVar.i();
                }
            }
        }
    }

    public final void G(c2 c2Var, c2 c2Var2) {
        if (c2Var.p() && c2Var2.p()) {
            return;
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            c2 c2Var3 = c2Var;
            c2 c2Var4 = c2Var2;
            if (!F((h0) arrayList.get(size), c2Var3, c2Var4, this.D, this.E, this.f17892k, this.f17893l)) {
                ((h0) arrayList.get(size)).f17827a.b(false);
                arrayList.remove(size);
            }
            size--;
            c2Var = c2Var3;
            c2Var2 = c2Var4;
        }
        Collections.sort(arrayList);
    }

    public final void J(boolean z) throws ExoPlaybackException {
        com.google.android.exoplayer2.source.h0 h0Var = this.r.f17115h.f16850f.f17085a;
        long jL = L(h0Var, this.w.s, true, false);
        if (jL != this.w.s) {
            i1 i1Var = this.w;
            this.w = p(h0Var, jL, i1Var.f17849c, i1Var.f17850d, z, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af A[Catch: all -> 0x00a4, TRY_ENTER, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:32:0x00af, B:34:0x00b3, B:35:0x00b6, B:37:0x00be, B:41:0x00cc, B:45:0x00d4), top: B:99:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:75:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    public final void K(k0 k0Var) throws Throwable {
        long jLongValue;
        com.google.android.exoplayer2.source.h0 h0VarM;
        long j2;
        boolean z;
        long j3;
        long j4;
        i1 i1Var;
        a1 a1Var;
        long jB;
        i1 i1Var2;
        int i2;
        long j5;
        boolean z2;
        com.google.android.exoplayer2.source.h0 h0Var;
        int i3;
        long j6;
        boolean z3;
        c1 c1Var;
        boolean z4;
        long jL;
        boolean z5;
        boolean z6;
        com.google.android.exoplayer2.source.h0 h0Var2;
        long j7;
        l0 l0Var = this;
        l0Var.x.a(1);
        Pair pairH = H(l0Var.w.f17848a, k0Var, true, l0Var.D, l0Var.E, l0Var.f17892k, l0Var.f17893l);
        try {
            if (pairH != null) {
                Object obj = pairH.first;
                jLongValue = ((Long) pairH.second).longValue();
                long j8 = k0Var.f17879c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                h0VarM = l0Var.r.m(l0Var.w.f17848a, obj, jLongValue);
                if (h0VarM.a()) {
                    l0Var.w.f17848a.g(h0VarM.f18409a, l0Var.f17893l);
                    jLongValue = l0Var.f17893l.f(h0VarM.b) == h0VarM.f18410c ? l0Var.f17893l.f16863g.b : 0L;
                    z = true;
                    j3 = j8;
                } else {
                    j2 = 0;
                    z = k0Var.f17879c == -9223372036854775807L;
                    j3 = j8;
                }
                if (l0Var.w.f17848a.p()) {
                    i1Var = l0Var.w;
                    if (pairH == null) {
                        if (i1Var.f17851e != 1) {
                            l0Var.Z(4);
                        }
                        l0Var.B(false, true, false, true);
                    } else {
                        if (h0VarM.equals(i1Var.b)) {
                            try {
                                a1Var = l0Var.r.f17115h;
                                if (a1Var == null && a1Var.f16848d && jLongValue != j2) {
                                    jB = a1Var.f16846a.b(jLongValue, l0Var.v);
                                } else {
                                    jB = jLongValue;
                                }
                                if (com.google.android.exoplayer2.util.x.O(jB) != com.google.android.exoplayer2.util.x.O(l0Var.w.s) && ((i2 = (i1Var2 = l0Var.w).f17851e) == 2 || i2 == 3)) {
                                    j5 = i1Var2.s;
                                    z2 = z;
                                    h0Var = h0VarM;
                                    i3 = 2;
                                    j6 = j5;
                                }
                            } catch (Throwable th) {
                                th = th;
                                h0VarM = h0VarM;
                                j4 = jLongValue;
                                l0Var.w = l0Var.p(h0VarM, j4, j3, j4, z, 2);
                                throw th;
                            }
                        } else {
                            jB = jLongValue;
                        }
                        try {
                            if (l0Var.w.f17851e == 4) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c1Var = l0Var.r;
                            if (c1Var.f17115h != c1Var.f17116i) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            jL = l0Var.L(h0VarM, jB, z4, z3);
                            if (jLongValue != jL) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            z6 = z | z5;
                            try {
                                i1 i1Var3 = l0Var.w;
                                h0Var2 = h0VarM;
                                try {
                                    c2 c2Var = i1Var3.f17848a;
                                    j7 = j3;
                                    try {
                                        l0Var.i0(c2Var, h0Var2, c2Var, i1Var3.b, j7);
                                        h0Var = h0Var2;
                                        j3 = j7;
                                        z2 = z6;
                                        j5 = jL;
                                        i3 = 2;
                                        j6 = j5;
                                        l0Var = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        h0VarM = h0Var2;
                                        j3 = j7;
                                        z = z6;
                                        j4 = jL;
                                        l0Var.w = l0Var.p(h0VarM, j4, j3, j4, z, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    h0VarM = h0Var2;
                                    j3 = j3;
                                    z = z6;
                                    j4 = jL;
                                    l0Var.w = l0Var.p(h0VarM, j4, j3, j4, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j3 = j3;
                            j4 = jLongValue;
                            l0Var.w = l0Var.p(h0VarM, j4, j3, j4, z, 2);
                            throw th;
                        }
                    }
                    l0Var.w = l0Var.p(h0Var, j5, j3, j6, z2, i3);
                    return;
                }
                l0Var.J = k0Var;
                z2 = z;
                h0Var = h0VarM;
                j5 = jLongValue;
                i3 = 2;
                j6 = j5;
                l0Var = this;
                l0Var.w = l0Var.p(h0Var, j5, j3, j6, z2, i3);
                return;
            }
            Pair pairG = l0Var.g(l0Var.w.f17848a);
            h0VarM = (com.google.android.exoplayer2.source.h0) pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            z = !l0Var.w.f17848a.p();
            j3 = -9223372036854775807L;
            if (l0Var.w.f17848a.p()) {
                i1Var = l0Var.w;
                if (pairH == null) {
                    if (i1Var.f17851e != 1) {
                        l0Var.Z(4);
                    }
                    l0Var.B(false, true, false, true);
                } else {
                    if (h0VarM.equals(i1Var.b)) {
                        a1Var = l0Var.r.f17115h;
                        if (a1Var == null) {
                            jB = jLongValue;
                        } else {
                            jB = jLongValue;
                        }
                        if (com.google.android.exoplayer2.util.x.O(jB) != com.google.android.exoplayer2.util.x.O(l0Var.w.s)) {
                        }
                    } else {
                        jB = jLongValue;
                    }
                    if (l0Var.w.f17851e == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1Var = l0Var.r;
                    if (c1Var.f17115h != c1Var.f17116i) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    jL = l0Var.L(h0VarM, jB, z4, z3);
                    if (jLongValue != jL) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z | z5;
                    i1 i1Var4 = l0Var.w;
                    h0Var2 = h0VarM;
                    c2 c2Var2 = i1Var4.f17848a;
                    j7 = j3;
                    l0Var.i0(c2Var2, h0Var2, c2Var2, i1Var4.b, j7);
                    h0Var = h0Var2;
                    j3 = j7;
                    z2 = z6;
                    j5 = jL;
                    i3 = 2;
                    j6 = j5;
                    l0Var = this;
                }
                l0Var.w = l0Var.p(h0Var, j5, j3, j6, z2, i3);
                return;
            }
            l0Var.J = k0Var;
            z2 = z;
            h0Var = h0VarM;
            j5 = jLongValue;
            i3 = 2;
            j6 = j5;
            l0Var = this;
            l0Var.w = l0Var.p(h0Var, j5, j3, j6, z2, i3);
            return;
        } catch (Throwable th6) {
            th = th6;
        }
        j2 = 0;
    }

    public final long L(com.google.android.exoplayer2.source.h0 h0Var, long j2, boolean z, boolean z2) throws ExoPlaybackException {
        e0();
        this.B = false;
        if (z2 || this.w.f17851e == 3) {
            Z(2);
        }
        c1 c1Var = this.r;
        a1 a1Var = c1Var.f17115h;
        a1 a1Var2 = a1Var;
        while (a1Var2 != null && !h0Var.equals(a1Var2.f16850f.f17085a)) {
            a1Var2 = a1Var2.f16856l;
        }
        if (z || a1Var != a1Var2 || (a1Var2 != null && a1Var2.o + j2 < 0)) {
            e[] eVarArr = this.f17883a;
            for (e eVar : eVarArr) {
                c(eVar);
            }
            if (a1Var2 != null) {
                while (c1Var.f17115h != a1Var2) {
                    c1Var.a();
                }
                c1Var.k(a1Var2);
                a1Var2.o = 1000000000000L;
                e(new boolean[eVarArr.length]);
            }
        }
        if (a1Var2 != null) {
            com.google.android.exoplayer2.source.e0 e0Var = a1Var2.f16846a;
            c1Var.k(a1Var2);
            if (!a1Var2.f16848d) {
                a1Var2.f16850f = a1Var2.f16850f.b(j2);
            } else if (a1Var2.f16849e) {
                j2 = e0Var.d(j2);
                e0Var.o(j2 - this.f17894m);
            }
            D(j2);
            t();
        } else {
            c1Var.b();
            D(j2);
        }
        k(false);
        this.f17889h.c(2);
        return j2;
    }

    public final void M(r1 r1Var) {
        if (r1Var.f18130i == -9223372036854775807L) {
            N(r1Var);
            return;
        }
        boolean zP = this.w.f17848a.p();
        ArrayList arrayList = this.o;
        if (zP) {
            arrayList.add(new h0(r1Var));
            return;
        }
        h0 h0Var = new h0(r1Var);
        c2 c2Var = this.w.f17848a;
        if (!F(h0Var, c2Var, c2Var, this.D, this.E, this.f17892k, this.f17893l)) {
            r1Var.b(false);
        } else {
            arrayList.add(h0Var);
            Collections.sort(arrayList);
        }
    }

    public final void N(r1 r1Var) {
        Looper looper = r1Var.f18128g;
        Looper looper2 = this.f17891j;
        com.google.android.exoplayer2.util.v vVar = this.f17889h;
        if (looper != looper2) {
            vVar.a(15, r1Var).b();
            return;
        }
        b(r1Var);
        int i2 = this.w.f17851e;
        if (i2 == 3 || i2 == 2) {
            vVar.c(2);
        }
    }

    public final void O(r1 r1Var) {
        Looper looper = r1Var.f18128g;
        if (!looper.getThread().isAlive()) {
            LogInstrumentation.w("TAG", "Trying to send message on a dead thread.");
            r1Var.b(false);
        } else {
            com.google.android.exoplayer2.util.v vVarA = this.p.a(looper, null);
            vVarA.f19755a.post(new com.appsflyer.internal.i(3, this, r1Var));
        }
    }

    public final void Q(AtomicBoolean atomicBoolean, boolean z) {
        if (this.F != z) {
            this.F = z;
            if (!z) {
                for (e eVar : this.f17883a) {
                    if (!r(eVar) && this.b.remove(eVar)) {
                        eVar.v();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void R(g0 g0Var) throws Throwable {
        this.x.a(1);
        int i2 = g0Var.f17817c;
        com.google.android.exoplayer2.source.j1 j1Var = g0Var.b;
        ArrayList arrayList = g0Var.f17816a;
        if (i2 != -1) {
            this.J = new k0(new s1(arrayList, j1Var), g0Var.f17817c, g0Var.f17818d);
        }
        androidx.camera.core.imagecapture.n nVar = this.s;
        ArrayList arrayList2 = (ArrayList) nVar.f1373c;
        nVar.i(0, arrayList2.size());
        m(nVar.a(arrayList2.size(), arrayList, j1Var), false);
    }

    public final void S(boolean z) {
        if (z == this.H) {
            return;
        }
        this.H = z;
        i1 i1Var = this.w;
        int i2 = i1Var.f17851e;
        if (z || i2 == 4 || i2 == 1) {
            this.w = i1Var.c(z);
        } else {
            this.f17889h.c(2);
        }
    }

    public final void T(boolean z) throws ExoPlaybackException {
        this.z = z;
        C();
        if (this.A) {
            c1 c1Var = this.r;
            if (c1Var.f17116i != c1Var.f17115h) {
                J(true);
                k(false);
            }
        }
    }

    public final void U(int i2, int i3, boolean z, boolean z2) {
        this.x.a(z2 ? 1 : 0);
        i0 i0Var = this.x;
        i0Var.f17842a = true;
        i0Var.f17846f = true;
        i0Var.f17845e = i3;
        this.w = this.w.d(i2, z);
        this.B = false;
        for (a1 a1Var = this.r.f17115h; a1Var != null; a1Var = a1Var.f16856l) {
            for (com.google.android.exoplayer2.trackselection.p pVar : a1Var.n.f19315c) {
                if (pVar != null) {
                    pVar.l(z);
                }
            }
        }
        if (!a0()) {
            e0();
            h0();
            return;
        }
        int i4 = this.w.f17851e;
        com.google.android.exoplayer2.util.v vVar = this.f17889h;
        if (i4 == 3) {
            c0();
            vVar.c(2);
        } else if (i4 == 2) {
            vVar.c(2);
        }
    }

    public final void V(j1 j1Var) {
        io.ktor.client.c cVar = this.n;
        cVar.c(j1Var);
        j1 j1VarA = cVar.a();
        o(j1VarA, j1VarA.f17874a, true, true);
    }

    public final void W(int i2) throws ExoPlaybackException {
        this.D = i2;
        c2 c2Var = this.w.f17848a;
        c1 c1Var = this.r;
        c1Var.f17113f = i2;
        if (!c1Var.n(c2Var)) {
            J(true);
        }
        k(false);
    }

    public final void X(boolean z) throws ExoPlaybackException {
        this.E = z;
        c2 c2Var = this.w.f17848a;
        c1 c1Var = this.r;
        c1Var.f17114g = z;
        if (!c1Var.n(c2Var)) {
            J(true);
        }
        k(false);
    }

    public final void Y(com.google.android.exoplayer2.source.j1 j1Var) throws Throwable {
        this.x.a(1);
        androidx.camera.core.imagecapture.n nVar = this.s;
        int size = ((ArrayList) nVar.f1373c).size();
        if (j1Var.getLength() != size) {
            j1Var = j1Var.e().g(0, size);
        }
        nVar.f1381k = j1Var;
        m(nVar.b(), false);
    }

    public final void Z(int i2) {
        i1 i1Var = this.w;
        if (i1Var.f17851e != i2) {
            if (i2 != 2) {
                this.O = -9223372036854775807L;
            }
            this.w = i1Var.g(i2);
        }
    }

    public final void a(g0 g0Var, int i2) throws Throwable {
        this.x.a(1);
        androidx.camera.core.imagecapture.n nVar = this.s;
        if (i2 == -1) {
            i2 = ((ArrayList) nVar.f1373c).size();
        }
        m(nVar.a(i2, g0Var.f17816a, g0Var.b), false);
    }

    public final boolean a0() {
        i1 i1Var = this.w;
        return i1Var.f17858l && i1Var.f17859m == 0;
    }

    public final boolean b0(c2 c2Var, com.google.android.exoplayer2.source.h0 h0Var) {
        if (h0Var.a() || c2Var.p()) {
            return false;
        }
        int i2 = c2Var.g(h0Var.f18409a, this.f17893l).f16859c;
        b2 b2Var = this.f17892k;
        c2Var.n(i2, b2Var);
        return b2Var.a() && b2Var.f17100i && b2Var.f17097f != -9223372036854775807L;
    }

    public final void c(e eVar) {
        if (r(eVar)) {
            io.ktor.client.c cVar = this.n;
            if (eVar == ((e) cVar.f85804e)) {
                cVar.f85805f = null;
                cVar.f85804e = null;
                cVar.f85801a = true;
            }
            int i2 = eVar.f17182f;
            if (i2 == 2) {
                com.google.android.exoplayer2.util.c.i(i2 == 2);
                eVar.f17182f = 1;
                eVar.q();
            }
            com.google.android.exoplayer2.util.c.i(eVar.f17182f == 1);
            eVar.b.i();
            eVar.f17182f = 0;
            eVar.f17183g = null;
            eVar.f17184h = null;
            eVar.f17187k = false;
            eVar.l();
            this.I--;
        }
    }

    public final void c0() {
        this.B = false;
        io.ktor.client.c cVar = this.n;
        cVar.b = true;
        ((com.google.android.exoplayer2.util.s) cVar.f85802c).e();
        for (e eVar : this.f17883a) {
            if (r(eVar)) {
                com.google.android.exoplayer2.util.c.i(eVar.f17182f == 1);
                eVar.f17182f = 2;
                eVar.p();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x022e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0234  */
    /* JADX WARN: Code duplicated, block: B:128:0x0238  */
    /* JADX WARN: Code duplicated, block: B:131:0x023c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0244  */
    /* JADX WARN: Code duplicated, block: B:155:0x0281  */
    /* JADX WARN: Code duplicated, block: B:158:0x028a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0290  */
    /* JADX WARN: Code duplicated, block: B:161:0x0292  */
    /* JADX WARN: Code duplicated, block: B:166:0x029c  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b1 A[LOOP:5: B:173:0x02af->B:174:0x02b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:179:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:182:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:200:0x030e  */
    /* JADX WARN: Code duplicated, block: B:203:0x032a  */
    /* JADX WARN: Code duplicated, block: B:205:0x0333  */
    /* JADX WARN: Code duplicated, block: B:210:0x0343  */
    /* JADX WARN: Code duplicated, block: B:395:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:430:0x0676  */
    /* JADX WARN: Code duplicated, block: B:431:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:459:0x0263 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x02da A[EDGE_INSN: B:462:0x02da->B:181:0x02da BREAK  A[LOOP:4: B:153:0x027c->B:180:0x02d7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r40v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r41v0, types: [com.google.android.exoplayer2.l0, com.google.android.exoplayer2.source.d0] */
    /* JADX WARN: Type inference failed for: r8v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    public final void d() throws ExoPlaybackException {
        int i2;
        long j2;
        int i3;
        long j3;
        int i4;
        int i5;
        int i6;
        ?? S;
        int i7;
        int i8;
        int i9;
        int i10;
        i1 i1Var;
        boolean z;
        int i11;
        com.google.android.exoplayer2.source.e1 e1Var;
        int i12;
        long j4;
        int i13;
        long j5;
        e[] eVarArr;
        a1 a1Var;
        a1 a1Var2;
        c1 c1Var;
        int i14;
        a1 a1Var3;
        a1 a1Var4;
        a1 a1VarA;
        int i15;
        com.google.android.exoplayer2.source.h0 h0Var;
        com.google.android.exoplayer2.source.h0 h0Var2;
        com.google.android.exoplayer2.trackselection.x xVar;
        com.google.android.exoplayer2.source.e1[] e1VarArr;
        int i16;
        int i17;
        e[] eVarArr2;
        e eVar;
        int i18;
        com.google.android.exoplayer2.trackselection.p pVar;
        int length;
        o0[] o0VarArr;
        int i19;
        int i20;
        com.google.android.exoplayer2.source.e1 e1Var2;
        this.p.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j6 = Long.MIN_VALUE;
        long j7 = -9223372036854775807L;
        if (this.w.f17848a.p() || !this.s.f1372a) {
            jUptimeMillis = jUptimeMillis;
            j6 = Long.MIN_VALUE;
            i2 = 1;
            j2 = -9223372036854775807L;
        } else {
            c1 c1Var2 = this.r;
            long j8 = this.K;
            a1 a1Var5 = c1Var2.f17117j;
            if (a1Var5 != null) {
                com.google.android.exoplayer2.util.c.i(a1Var5.f16856l == null);
                if (a1Var5.f16848d) {
                    a1Var5.f16846a.w(j8 - a1Var5.o);
                }
            }
            c1 c1Var3 = this.r;
            a1 a1Var6 = c1Var3.f17117j;
            if (a1Var6 == null || (!a1Var6.f16850f.f17092i && a1Var6.f16848d && ((!a1Var6.f16849e || a1Var6.f16846a.s() == Long.MIN_VALUE) && c1Var3.f17117j.f16850f.f17088e != -9223372036854775807L && c1Var3.f17118k < 100))) {
                c1 c1Var4 = this.r;
                long j9 = this.K;
                i1 i1Var2 = this.w;
                a1 a1Var7 = c1Var4.f17117j;
                b1 b1VarD = a1Var7 == null ? c1Var4.d(i1Var2.f17848a, i1Var2.b, i1Var2.f17849c, i1Var2.s) : c1Var4.c(i1Var2.f17848a, a1Var7, j9);
                if (b1VarD != null) {
                    c1 c1Var5 = this.r;
                    e[] eVarArr3 = this.f17884c;
                    com.google.android.exoplayer2.trackselection.n nVar = this.f17885d;
                    com.google.android.exoplayer2.upstream.n nVar2 = this.f17887f.f17860a;
                    androidx.camera.core.imagecapture.n nVar3 = this.s;
                    com.google.android.exoplayer2.trackselection.x xVar2 = this.f17886e;
                    a1 a1Var8 = c1Var5.f17117j;
                    if (a1Var8 == null) {
                        j5 = 1000000000000L;
                        i13 = 1;
                    } else {
                        i13 = 1;
                        j5 = (a1Var8.o + a1Var8.f16850f.f17088e) - b1VarD.b;
                    }
                    a1 a1Var9 = new a1(eVarArr3, j5, nVar, nVar2, nVar3, b1VarD, xVar2);
                    a1 a1Var10 = c1Var5.f17117j;
                    if (a1Var10 == null) {
                        c1Var5.f17115h = a1Var9;
                        c1Var5.f17116i = a1Var9;
                    } else if (a1Var9 != a1Var10.f16856l) {
                        a1Var10.b();
                        a1Var10.f16856l = a1Var9;
                        a1Var10.c();
                    }
                    c1Var5.f17119l = null;
                    c1Var5.f17117j = a1Var9;
                    c1Var5.f17118k += i13;
                    c1Var5.j();
                    a1Var9.f16846a.h(this, b1VarD.b);
                    if (this.r.f17115h == a1Var9) {
                        D(b1VarD.b);
                    }
                    k(false);
                }
                if (this.C) {
                    this.C = q();
                    f0();
                } else {
                    t();
                }
                eVarArr = this.f17883a;
                c1 c1Var6 = this.r;
                a1Var = c1Var6.f17116i;
                if (a1Var != null) {
                    if (a1Var.f16856l == null && !this.A) {
                        if (a1Var.f16848d) {
                            int i21 = 0;
                            while (true) {
                                if (i21 >= eVarArr.length) {
                                    a1 a1Var11 = a1Var.f16856l;
                                    if (!a1Var11.f16848d && this.K < a1Var11.e()) {
                                        break;
                                    }
                                    com.google.android.exoplayer2.trackselection.x xVar3 = a1Var.n;
                                    a1 a1Var12 = c1Var6.f17116i;
                                    com.google.android.exoplayer2.util.c.i((a1Var12 == null || a1Var12.f16856l == null) ? 0 : i13);
                                    c1Var6.f17116i = c1Var6.f17116i.f16856l;
                                    c1Var6.j();
                                    a1 a1Var13 = c1Var6.f17116i;
                                    com.google.android.exoplayer2.trackselection.x xVar4 = a1Var13.n;
                                    c2 c2Var = this.w.f17848a;
                                    i0(c2Var, a1Var13.f16850f.f17085a, c2Var, a1Var.f16850f.f17085a, -9223372036854775807L);
                                    if (a1Var13.f16848d && a1Var13.f16846a.g() != j7) {
                                        long jE = a1Var13.e();
                                        for (e eVar2 : eVarArr) {
                                            if (eVar2.f17183g != null) {
                                                P(eVar2, jE);
                                            }
                                        }
                                        break;
                                    }
                                    for (int i22 = 0; i22 < eVarArr.length; i22++) {
                                        boolean zB = xVar3.b(i22);
                                        boolean zB2 = xVar4.b(i22);
                                        if (zB && !eVarArr[i22].f17187k) {
                                            int i23 = this.f17884c[i22].f17178a == -2 ? i13 : 0;
                                            u1 u1Var = xVar3.b[i22];
                                            u1 u1Var2 = xVar4.b[i22];
                                            if (!zB2 || !u1Var2.equals(u1Var) || i23 != 0) {
                                                P(eVarArr[i22], a1Var13.e());
                                            }
                                        }
                                    }
                                    break;
                                }
                                e eVar3 = eVarArr[i21];
                                com.google.android.exoplayer2.source.e1 e1Var3 = a1Var.f16847c[i21];
                                if (eVar3.f17183g != e1Var3) {
                                    break;
                                }
                                if (e1Var3 != null && !eVar3.i()) {
                                    a1 a1Var14 = a1Var.f16856l;
                                    if (!a1Var.f16850f.f17089f || !a1Var14.f16848d || (!(eVar3 instanceof com.google.android.exoplayer2.text.j) && eVar3.f17186j < a1Var14.e())) {
                                        break;
                                    }
                                }
                                i21++;
                            }
                        }
                    } else if (a1Var.f16850f.f17092i || this.A) {
                        for (i20 = 0; i20 < eVarArr.length; i20++) {
                            e eVar4 = eVarArr[i20];
                            e1Var2 = a1Var.f16847c[i20];
                            if (e1Var2 == null && eVar4.f17183g == e1Var2 && eVar4.i()) {
                                long j10 = a1Var.f16850f.f17088e;
                                P(eVar4, (j10 == j7 || j10 == j6) ? j7 : a1Var.o + j10);
                            }
                        }
                    }
                }
                c1 c1Var7 = this.r;
                a1Var2 = c1Var7.f17116i;
                if (a1Var2 != null && c1Var7.f17115h != a1Var2 && !a1Var2.f16851g) {
                    xVar = a1Var2.n;
                    e1VarArr = a1Var2.f16847c;
                    i16 = 0;
                    i17 = 0;
                    while (true) {
                        eVarArr2 = this.f17883a;
                        if (i16 < eVarArr2.length) {
                            break;
                        }
                        eVar = eVarArr2[i16];
                        if (r(eVar)) {
                            if (eVar.f17183g != e1VarArr[i16]) {
                                i18 = i13;
                            } else {
                                i18 = 0;
                            }
                            if (xVar.b(i16) || i18 != 0) {
                                if (!eVar.f17187k) {
                                    pVar = xVar.f19315c[i16];
                                    if (pVar != null) {
                                        length = pVar.length();
                                    } else {
                                        length = 0;
                                    }
                                    o0VarArr = new o0[length];
                                    for (i19 = 0; i19 < length; i19++) {
                                        o0VarArr[i19] = pVar.e(i19);
                                    }
                                    eVar.u(o0VarArr, e1VarArr[i16], a1Var2.e(), a1Var2.o);
                                } else if (eVar.j()) {
                                    c(eVar);
                                } else {
                                    i17 = i13;
                                }
                            }
                        }
                        i16++;
                    }
                    if (i17 == 0) {
                        e(new boolean[eVarArr2.length]);
                    }
                }
                c1Var = this.r;
                i14 = 0;
                while (a0() && !this.A && (a1Var3 = c1Var.f17115h) != null && (a1Var4 = a1Var3.f16856l) != null && this.K >= a1Var4.e() && a1Var4.f16851g) {
                    if (i14 != 0) {
                        u();
                    }
                    a1VarA = c1Var.a();
                    a1VarA.getClass();
                    if (this.w.b.f18409a.equals(a1VarA.f16850f.f17085a.f18409a)) {
                        h0Var = this.w.b;
                        if (h0Var.b == -1) {
                            h0Var2 = a1VarA.f16850f.f17085a;
                            if (h0Var2.b == -1 || h0Var.f18412e == h0Var2.f18412e) {
                                i15 = 0;
                            } else {
                                i15 = i13;
                            }
                        } else {
                            i15 = 0;
                        }
                    } else {
                        i15 = 0;
                    }
                    b1 b1Var = a1VarA.f16850f;
                    com.google.android.exoplayer2.source.h0 h0Var3 = b1Var.f17085a;
                    int i24 = i15;
                    long j11 = b1Var.b;
                    this.w = p(h0Var3, j11, b1Var.f17086c, j11, i24 ^ 1, 0);
                    C();
                    h0();
                    i14 = i13;
                    i13 = i14;
                }
                i2 = i13;
                j2 = j7;
            } else {
                j7 = -9223372036854775807L;
            }
            jUptimeMillis = jUptimeMillis;
            j6 = Long.MIN_VALUE;
            i13 = 1;
            if (this.C) {
                this.C = q();
                f0();
            } else {
                t();
            }
            eVarArr = this.f17883a;
            c1 c1Var8 = this.r;
            a1Var = c1Var8.f17116i;
            if (a1Var != null) {
                if (a1Var.f16856l == null) {
                    if (a1Var.f16850f.f17092i) {
                        while (i20 < eVarArr.length) {
                            e eVar5 = eVarArr[i20];
                            e1Var2 = a1Var.f16847c[i20];
                            if (e1Var2 == null) {
                            }
                        }
                    } else {
                        while (i20 < eVarArr.length) {
                            e eVar6 = eVarArr[i20];
                            e1Var2 = a1Var.f16847c[i20];
                            if (e1Var2 == null) {
                            }
                        }
                    }
                } else if (a1Var.f16850f.f17092i) {
                    while (i20 < eVarArr.length) {
                        e eVar7 = eVarArr[i20];
                        e1Var2 = a1Var.f16847c[i20];
                        if (e1Var2 == null) {
                        }
                    }
                } else {
                    while (i20 < eVarArr.length) {
                        e eVar8 = eVarArr[i20];
                        e1Var2 = a1Var.f16847c[i20];
                        if (e1Var2 == null) {
                        }
                    }
                }
            }
            c1 c1Var9 = this.r;
            a1Var2 = c1Var9.f17116i;
            if (a1Var2 != null) {
                xVar = a1Var2.n;
                e1VarArr = a1Var2.f16847c;
                i16 = 0;
                i17 = 0;
                while (true) {
                    eVarArr2 = this.f17883a;
                    if (i16 < eVarArr2.length) {
                        break;
                        break;
                    }
                    eVar = eVarArr2[i16];
                    if (r(eVar)) {
                        if (eVar.f17183g != e1VarArr[i16]) {
                            i18 = i13;
                        } else {
                            i18 = 0;
                        }
                        if (xVar.b(i16)) {
                            if (!eVar.f17187k) {
                                pVar = xVar.f19315c[i16];
                                if (pVar != null) {
                                    length = pVar.length();
                                } else {
                                    length = 0;
                                }
                                o0VarArr = new o0[length];
                                while (i19 < length) {
                                    o0VarArr[i19] = pVar.e(i19);
                                }
                                eVar.u(o0VarArr, e1VarArr[i16], a1Var2.e(), a1Var2.o);
                            } else if (eVar.j()) {
                                c(eVar);
                            } else {
                                i17 = i13;
                            }
                        } else if (!eVar.f17187k) {
                            pVar = xVar.f19315c[i16];
                            if (pVar != null) {
                                length = pVar.length();
                            } else {
                                length = 0;
                            }
                            o0VarArr = new o0[length];
                            while (i19 < length) {
                                o0VarArr[i19] = pVar.e(i19);
                            }
                            eVar.u(o0VarArr, e1VarArr[i16], a1Var2.e(), a1Var2.o);
                        } else if (eVar.j()) {
                            c(eVar);
                        } else {
                            i17 = i13;
                        }
                    }
                    i16++;
                }
                if (i17 == 0) {
                    e(new boolean[eVarArr2.length]);
                }
            }
            c1Var = this.r;
            i14 = 0;
            while (a0()) {
                if (i14 != 0) {
                    u();
                }
                a1VarA = c1Var.a();
                a1VarA.getClass();
                if (this.w.b.f18409a.equals(a1VarA.f16850f.f17085a.f18409a)) {
                    h0Var = this.w.b;
                    if (h0Var.b == -1) {
                        h0Var2 = a1VarA.f16850f.f17085a;
                        if (h0Var2.b == -1) {
                            i15 = 0;
                        } else {
                            i15 = 0;
                        }
                    } else {
                        i15 = 0;
                    }
                } else {
                    i15 = 0;
                }
                b1 b1Var2 = a1VarA.f16850f;
                com.google.android.exoplayer2.source.h0 h0Var4 = b1Var2.f17085a;
                int i25 = i15;
                long j12 = b1Var2.b;
                this.w = p(h0Var4, j12, b1Var2.f17086c, j12, i25 ^ 1, 0);
                C();
                h0();
                i14 = i13;
                i13 = i14;
            }
            i2 = i13;
            j2 = j7;
        }
        int i26 = this.w.f17851e;
        if (i26 == i2 || i26 == 4) {
            this.f17889h.f19755a.removeMessages(2);
            return;
        }
        a1 a1Var15 = this.r.f17115h;
        if (a1Var15 == null) {
            com.google.android.exoplayer2.util.v vVar = this.f17889h;
            vVar.f19755a.removeMessages(2);
            vVar.f19755a.sendEmptyMessageAtTime(2, jUptimeMillis + 10);
            return;
        }
        com.google.android.exoplayer2.util.c.b("doSomeWork");
        h0();
        if (a1Var15.f16848d) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            a1Var15.f16846a.o(this.w.s - this.f17894m);
            int i27 = i2;
            i4 = i27;
            int i28 = 0;
            while (true) {
                e[] eVarArr4 = this.f17883a;
                if (i28 >= eVarArr4.length) {
                    break;
                }
                e eVar9 = eVarArr4[i28];
                if (r(eVar9)) {
                    i12 = i2;
                    j4 = j2;
                    eVar9.t(this.K, jElapsedRealtime);
                    i27 = (i27 == 0 || !eVar9.j()) ? 0 : i12;
                    int i29 = a1Var15.f16847c[i28] != eVar9.f17183g ? i12 : 0;
                    int i30 = (i29 != 0 || ((i29 != 0 || !eVar9.i()) ? 0 : i12) != 0 || eVar9.k() || eVar9.j()) ? i12 : 0;
                    i4 = (i4 == 0 || i30 == 0) ? 0 : i12;
                    if (i30 == 0) {
                        com.google.android.exoplayer2.source.e1 e1Var4 = eVar9.f17183g;
                        e1Var4.getClass();
                        e1Var4.a();
                    }
                } else {
                    i12 = i2;
                    j4 = j2;
                }
                i28++;
                i2 = i12;
                j2 = j4;
            }
            i3 = i2;
            j3 = j2;
            i5 = i27;
        } else {
            i3 = i2;
            j3 = j2;
            a1Var15.f16846a.k();
            i4 = i3;
            i5 = i4;
        }
        long j13 = a1Var15.f16850f.f17088e;
        int i31 = (i5 == 0 || !a1Var15.f16848d || (j13 != j3 && j13 > this.w.s)) ? 0 : i3;
        if (i31 != 0 && this.A) {
            this.A = false;
            U(this.w.f17859m, 5, false, false);
        }
        if (i31 == 0 || !a1Var15.f16850f.f17092i) {
            i1 i1Var3 = this.w;
            if (i1Var3.f17851e == 2) {
                c1 c1Var10 = this.r;
                if (this.I == 0) {
                    i6 = i3;
                    S = s();
                } else {
                    if (i4 == 0) {
                        i6 = i3;
                    } else if (i1Var3.f17853g) {
                        long j14 = b0(i1Var3.f17848a, c1Var10.f17115h.f16850f.f17085a) ? this.t.f17836h : j3;
                        a1 a1Var16 = c1Var10.f17117j;
                        int i32 = (!a1Var16.f16848d || (a1Var16.f16849e && a1Var16.f16846a.s() != j6) || !a1Var16.f16850f.f17092i) ? 0 : i3;
                        int i33 = (!a1Var16.f16850f.f17085a.a() || a1Var16.f16848d) ? 0 : i3;
                        if (i32 == 0 && i33 == 0) {
                            j jVar = this.f17887f;
                            long j15 = this.w.q;
                            a1 a1Var17 = this.r.f17117j;
                            i6 = i3;
                            long j16 = j14;
                            long jMax = a1Var17 == null ? 0L : Math.max(0L, j15 - (this.K - a1Var17.o));
                            float f2 = this.n.a().f17874a;
                            boolean z2 = this.B;
                            jVar.getClass();
                            long jV = com.google.android.exoplayer2.util.x.v(jMax, f2);
                            long jMin = z2 ? jVar.f17863e : jVar.f17862d;
                            if (j16 != j3) {
                                jMin = Math.min(j16 / 2, jMin);
                            }
                            if (jMin > 0 && jV < jMin) {
                                com.google.android.exoplayer2.upstream.n nVar4 = jVar.f17860a;
                                synchronized (nVar4) {
                                    i7 = nVar4.f19624d * nVar4.b;
                                }
                                if (i7 >= jVar.f17866h) {
                                }
                            }
                        } else {
                            i6 = i3;
                        }
                        S = i6 == true ? 1 : 0;
                    } else {
                        int i34 = i3;
                        i6 = i34 == true ? 1 : 0;
                        S = i34;
                    }
                    S = 0;
                }
                if (S != 0) {
                    Z(3);
                    this.N = null;
                    if (a0()) {
                        c0();
                    }
                }
            } else {
                i6 = i3;
            }
            if (this.w.f17851e == 3 && (this.I != 0 ? i4 == 0 : !s())) {
                this.B = a0();
                Z(2);
                if (this.B) {
                    for (a1 a1Var18 = this.r.f17115h; a1Var18 != null; a1Var18 = a1Var18.f16856l) {
                        for (com.google.android.exoplayer2.trackselection.p pVar2 : a1Var18.n.f19315c) {
                            if (pVar2 != null) {
                                pVar2.t();
                            }
                        }
                    }
                    i iVar = this.t;
                    long j17 = iVar.f17836h;
                    if (j17 != j3) {
                        long j18 = j17 + iVar.b;
                        iVar.f17836h = j18;
                        long j19 = iVar.f17835g;
                        if (j19 != j3 && j18 > j19) {
                            iVar.f17836h = j19;
                        }
                        iVar.f17840l = j3;
                    }
                }
                e0();
            }
        } else {
            Z(4);
            e0();
            i6 = i3;
        }
        if (this.w.f17851e == 2) {
            int i35 = 0;
            while (true) {
                e[] eVarArr5 = this.f17883a;
                if (i35 >= eVarArr5.length) {
                    break;
                }
                if (r(eVarArr5[i35]) && (e1Var = this.f17883a[i35].f17183g) == a1Var15.f16847c[i35]) {
                    e1Var.getClass();
                    e1Var.a();
                }
                i35++;
            }
            i1 i1Var4 = this.w;
            if (i1Var4.f17853g || i1Var4.r >= 500000 || !q()) {
                i8 = 0;
            } else {
                i8 = i6;
            }
        } else {
            i8 = 0;
        }
        if (i8 == 0) {
            this.O = -9223372036854775807L;
        } else {
            long j20 = this.O;
            com.google.android.exoplayer2.util.t tVar = this.p;
            if (j20 == -9223372036854775807L) {
                tVar.getClass();
                this.O = SystemClock.elapsedRealtime();
            } else {
                tVar.getClass();
                if (SystemClock.elapsedRealtime() - this.O >= 4000) {
                    defpackage.e.f("Playback stuck buffering and not loading");
                    return;
                }
            }
        }
        boolean z3 = this.H;
        i1 i1Var5 = this.w;
        if (z3 != i1Var5.o) {
            this.w = i1Var5.c(z3);
        }
        if (!a0() || this.w.f17851e != 3) {
            int i36 = this.w.f17851e;
            i9 = 2;
            if (i36 != 2) {
                if (this.I == 0 || i36 == 4) {
                    this.f17889h.f19755a.removeMessages(2);
                } else {
                    com.google.android.exoplayer2.util.v vVar2 = this.f17889h;
                    vVar2.f19755a.removeMessages(2);
                    vVar2.f19755a.sendEmptyMessageAtTime(2, jUptimeMillis + 1000);
                }
                i10 = 0;
            }
            i1Var = this.w;
            if (i1Var.p != i10) {
                this.w = new i1(i1Var.f17848a, i1Var.b, i1Var.f17849c, i1Var.f17850d, i1Var.f17851e, i1Var.f17852f, i1Var.f17853g, i1Var.f17854h, i1Var.f17855i, i1Var.f17856j, i1Var.f17857k, i1Var.f17858l, i1Var.f17859m, i1Var.n, i1Var.q, i1Var.r, i1Var.s, i1Var.o, i10);
                z = false;
            } else {
                z = false;
            }
            this.G = z;
            com.google.android.exoplayer2.util.c.m();
        }
        i9 = 2;
        if (this.H && this.G) {
            i11 = 0;
        } else {
            com.google.android.exoplayer2.util.v vVar3 = this.f17889h;
            vVar3.f19755a.removeMessages(i9);
            vVar3.f19755a.sendEmptyMessageAtTime(i9, jUptimeMillis + 10);
            i11 = i6;
        }
        i10 = i11 ^ 1;
        i1Var = this.w;
        if (i1Var.p != i10) {
            this.w = new i1(i1Var.f17848a, i1Var.b, i1Var.f17849c, i1Var.f17850d, i1Var.f17851e, i1Var.f17852f, i1Var.f17853g, i1Var.f17854h, i1Var.f17855i, i1Var.f17856j, i1Var.f17857k, i1Var.f17858l, i1Var.f17859m, i1Var.n, i1Var.q, i1Var.r, i1Var.s, i1Var.o, i10);
            z = false;
        } else {
            z = false;
        }
        this.G = z;
        com.google.android.exoplayer2.util.c.m();
    }

    public final void d0(boolean z, boolean z2) {
        B(z || !this.F, false, true, false);
        this.x.a(z2 ? 1 : 0);
        this.f17887f.b(true);
        Z(1);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    public final void e(boolean[] zArr) throws ExoPlaybackException {
        e[] eVarArr;
        Set set;
        com.google.android.exoplayer2.trackselection.x xVar;
        int i2;
        e[] eVarArr2;
        com.google.android.exoplayer2.util.l lVar;
        c1 c1Var = this.r;
        a1 a1Var = c1Var.f17116i;
        com.google.android.exoplayer2.trackselection.x xVar2 = a1Var.n;
        int i3 = 0;
        while (true) {
            eVarArr = this.f17883a;
            int length = eVarArr.length;
            set = this.b;
            if (i3 >= length) {
                break;
            }
            if (!xVar2.b(i3) && set.remove(eVarArr[i3])) {
                eVarArr[i3].v();
            }
            i3++;
        }
        int i4 = 0;
        while (i4 < eVarArr.length) {
            if (xVar2.b(i4)) {
                boolean z = zArr[i4];
                e eVar = eVarArr[i4];
                if (r(eVar)) {
                    xVar = xVar2;
                    i2 = i4;
                    eVarArr2 = eVarArr;
                } else {
                    a1 a1Var2 = c1Var.f17116i;
                    boolean z2 = a1Var2 == c1Var.f17115h;
                    com.google.android.exoplayer2.trackselection.x xVar3 = a1Var2.n;
                    u1 u1Var = xVar3.b[i4];
                    com.google.android.exoplayer2.trackselection.p pVar = xVar3.f19315c[i4];
                    int length2 = pVar != null ? pVar.length() : 0;
                    o0[] o0VarArr = new o0[length2];
                    for (int i5 = 0; i5 < length2; i5++) {
                        o0VarArr[i5] = pVar.e(i5);
                    }
                    boolean z3 = a0() && this.w.f17851e == 3;
                    boolean z4 = !z && z3;
                    this.I++;
                    set.add(eVar);
                    com.google.android.exoplayer2.source.e1 e1Var = a1Var2.f16847c[i4];
                    xVar = xVar2;
                    long j2 = this.K;
                    long jE = a1Var2.e();
                    i2 = i4;
                    eVarArr2 = eVarArr;
                    long j3 = a1Var2.o;
                    com.google.android.exoplayer2.util.c.i(eVar.f17182f == 0);
                    eVar.f17179c = u1Var;
                    eVar.f17182f = 1;
                    eVar.m(z4, z2);
                    eVar.u(o0VarArr, e1Var, jE, j3);
                    eVar.f17187k = false;
                    eVar.f17186j = j2;
                    eVar.n(j2, z4);
                    eVar.b(11, new f0(this));
                    io.ktor.client.c cVar = this.n;
                    cVar.getClass();
                    com.google.android.exoplayer2.util.l lVarG = eVar.g();
                    if (lVarG != null && lVarG != (lVar = (com.google.android.exoplayer2.util.l) cVar.f85805f)) {
                        if (lVar != null) {
                            throw new ExoPlaybackException(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
                        }
                        cVar.f85805f = lVarG;
                        cVar.f85804e = eVar;
                        ((com.google.android.exoplayer2.audio.g0) lVarG).c((j1) ((com.google.android.exoplayer2.util.s) cVar.f85802c).f19752e);
                    }
                    if (z3) {
                        com.google.android.exoplayer2.util.c.i(eVar.f17182f == 1);
                        eVar.f17182f = 2;
                        eVar.p();
                    }
                }
            } else {
                xVar = xVar2;
                i2 = i4;
                eVarArr2 = eVarArr;
            }
            i4 = i2 + 1;
            xVar2 = xVar;
            eVarArr = eVarArr2;
        }
        a1Var.f16851g = true;
    }

    public final void e0() {
        int i2;
        io.ktor.client.c cVar = this.n;
        cVar.b = false;
        com.google.android.exoplayer2.util.s sVar = (com.google.android.exoplayer2.util.s) cVar.f85802c;
        if (sVar.b) {
            sVar.b(sVar.d());
            sVar.b = false;
        }
        for (e eVar : this.f17883a) {
            if (r(eVar) && (i2 = eVar.f17182f) == 2) {
                com.google.android.exoplayer2.util.c.i(i2 == 2);
                eVar.f17182f = 1;
                eVar.q();
            }
        }
    }

    public final long f(c2 c2Var, Object obj, long j2) {
        a2 a2Var = this.f17893l;
        int i2 = c2Var.g(obj, a2Var).f16859c;
        b2 b2Var = this.f17892k;
        c2Var.n(i2, b2Var);
        if (b2Var.f17097f != -9223372036854775807L && b2Var.a() && b2Var.f17100i) {
            return com.google.android.exoplayer2.util.x.D(com.google.android.exoplayer2.util.x.s(b2Var.f17098g) - b2Var.f17097f) - (j2 + a2Var.f16861e);
        }
        return -9223372036854775807L;
    }

    public final void f0() {
        a1 a1Var = this.r.f17117j;
        boolean z = this.C || (a1Var != null && a1Var.f16846a.e());
        i1 i1Var = this.w;
        if (z != i1Var.f17853g) {
            this.w = new i1(i1Var.f17848a, i1Var.b, i1Var.f17849c, i1Var.f17850d, i1Var.f17851e, i1Var.f17852f, z, i1Var.f17854h, i1Var.f17855i, i1Var.f17856j, i1Var.f17857k, i1Var.f17858l, i1Var.f17859m, i1Var.n, i1Var.q, i1Var.r, i1Var.s, i1Var.o, i1Var.p);
        }
    }

    public final Pair g(c2 c2Var) {
        if (c2Var.p()) {
            return Pair.create(i1.t, 0L);
        }
        Pair pairI = c2Var.i(this.f17892k, this.f17893l, c2Var.a(this.E), -9223372036854775807L);
        com.google.android.exoplayer2.source.h0 h0VarM = this.r.m(c2Var, pairI.first, 0L);
        long jLongValue = ((Long) pairI.second).longValue();
        if (h0VarM.a()) {
            Object obj = h0VarM.f18409a;
            a2 a2Var = this.f17893l;
            c2Var.g(obj, a2Var);
            jLongValue = h0VarM.f18410c == a2Var.f(h0VarM.b) ? a2Var.f16863g.b : 0L;
        }
        return Pair.create(h0VarM, Long.valueOf(jLongValue));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void g0(com.google.android.exoplayer2.trackselection.x xVar) {
        com.google.android.exoplayer2.trackselection.p[] pVarArr = xVar.f19315c;
        j jVar = this.f17887f;
        int iMax = jVar.f17864f;
        if (iMax == -1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                e[] eVarArr = this.f17883a;
                int i4 = 13107200;
                if (i2 < eVarArr.length) {
                    if (pVarArr[i2] != null) {
                        switch (eVarArr[i2].f17178a) {
                            case 0:
                                i4 = 144310272;
                                i3 += i4;
                                break;
                            case 1:
                                i3 += i4;
                                break;
                            case 2:
                                i4 = 131072000;
                                i3 += i4;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i4 = 131072;
                                i3 += i4;
                                break;
                            default:
                                kotlinx.io.a.w();
                                break;
                        }
                        return;
                    }
                    i2++;
                } else {
                    iMax = Math.max(13107200, i3);
                }
            }
        }
        jVar.f17866h = iMax;
        jVar.f17860a.a(iMax);
    }

    public final void h(com.google.android.exoplayer2.source.e0 e0Var) {
        a1 a1Var = this.r.f17117j;
        if (a1Var == null || a1Var.f16846a != e0Var) {
            return;
        }
        long j2 = this.K;
        if (a1Var != null) {
            com.google.android.exoplayer2.util.c.i(a1Var.f16856l == null);
            if (a1Var.f16848d) {
                a1Var.f16846a.w(j2 - a1Var.o);
            }
        }
        t();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0148, code lost:
    
        r9 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0() {
        j1 j1VarA;
        a1 a1Var = this.r.f17115h;
        if (a1Var == null) {
            return;
        }
        long jG = a1Var.f16848d ? a1Var.f16846a.g() : -9223372036854775807L;
        if (jG != -9223372036854775807L) {
            D(jG);
            if (jG != this.w.s) {
                i1 i1Var = this.w;
                this.w = p(i1Var.b, jG, i1Var.f17849c, jG, true, 5);
            }
        } else {
            io.ktor.client.c cVar = this.n;
            boolean z = a1Var != this.r.f17116i;
            com.google.android.exoplayer2.util.s sVar = (com.google.android.exoplayer2.util.s) cVar.f85802c;
            e eVar = (e) cVar.f85804e;
            if (eVar == null || eVar.j() || (!((e) cVar.f85804e).k() && (z || ((e) cVar.f85804e).i()))) {
                cVar.f85801a = true;
                if (cVar.b) {
                    sVar.e();
                }
            } else {
                com.google.android.exoplayer2.util.l lVar = (com.google.android.exoplayer2.util.l) cVar.f85805f;
                lVar.getClass();
                long jD = lVar.d();
                if (!cVar.f85801a) {
                    sVar.b(jD);
                    j1VarA = lVar.a();
                    if (!j1VarA.equals((j1) sVar.f19752e)) {
                        sVar.c(j1VarA);
                        ((l0) cVar.f85803d).f17889h.a(16, j1VarA).b();
                    }
                } else if (jD >= sVar.d()) {
                    cVar.f85801a = false;
                    if (cVar.b) {
                        sVar.e();
                    }
                    sVar.b(jD);
                    j1VarA = lVar.a();
                    if (!j1VarA.equals((j1) sVar.f19752e)) {
                        sVar.c(j1VarA);
                        ((l0) cVar.f85803d).f17889h.a(16, j1VarA).b();
                    }
                } else if (sVar.b) {
                    sVar.b(sVar.d());
                    sVar.b = false;
                }
            }
            long jD2 = cVar.d();
            this.K = jD2;
            long j2 = jD2 - a1Var.o;
            long j3 = this.w.s;
            ArrayList arrayList = this.o;
            if (!arrayList.isEmpty() && !this.w.b.a()) {
                if (this.M) {
                    j3--;
                    this.M = false;
                }
                i1 i1Var2 = this.w;
                int iB = i1Var2.f17848a.b(i1Var2.b.f18409a);
                int iMin = Math.min(this.L, arrayList.size());
                h0 h0Var = iMin > 0 ? (h0) arrayList.get(iMin - 1) : null;
                while (h0Var != null) {
                    int i2 = h0Var.b;
                    if (i2 <= iB && (i2 != iB || h0Var.f17828c <= j3)) {
                        break;
                    }
                    int i3 = iMin - 1;
                    h0Var = i3 > 0 ? (h0) arrayList.get(iMin - 2) : null;
                    iMin = i3;
                }
                if (iMin < arrayList.size()) {
                    h0 h0Var2 = (h0) arrayList.get(iMin);
                    while (h0Var2 != null && h0Var2.f17829d != null) {
                        int i4 = h0Var2.b;
                        if (i4 >= iB && (i4 != iB || h0Var2.f17828c > j3)) {
                            break;
                        }
                        iMin++;
                        h0Var2 = iMin < arrayList.size() ? (h0) arrayList.get(iMin) : null;
                    }
                    while (h0Var2 != null) {
                        r1 r1Var = h0Var2.f17827a;
                        if (h0Var2.f17829d == null || h0Var2.b != iB) {
                            break;
                        }
                        long j4 = h0Var2.f17828c;
                        if (j4 <= j3 || j4 > j2) {
                            break;
                        }
                        try {
                            N(r1Var);
                            arrayList.remove(iMin);
                            h0Var2 = iMin < arrayList.size() ? (h0) arrayList.get(iMin) : null;
                        } catch (Throwable th) {
                            r1Var.getClass();
                            arrayList.remove(iMin);
                            throw th;
                        }
                    }
                    this.L = iMin;
                }
            }
            this.w.s = j2;
        }
        this.w.q = this.r.f17117j.d();
        i1 i1Var3 = this.w;
        long j5 = i1Var3.q;
        a1 a1Var2 = this.r.f17117j;
        i1Var3.r = a1Var2 == null ? 0L : Math.max(0L, j5 - (this.K - a1Var2.o));
        i1 i1Var4 = this.w;
        if (i1Var4.f17858l && i1Var4.f17851e == 3 && b0(i1Var4.f17848a, i1Var4.b)) {
            i1 i1Var5 = this.w;
            float f2 = 1.0f;
            if (i1Var5.n.f17874a == 1.0f) {
                i iVar = this.t;
                long jF = f(i1Var5.f17848a, i1Var5.b.f18409a, i1Var5.s);
                long j6 = this.w.q;
                a1 a1Var3 = this.r.f17117j;
                long jMax = a1Var3 == null ? 0L : Math.max(0L, j6 - (this.K - a1Var3.o));
                if (iVar.f17831c != r10) {
                    long j7 = jF - jMax;
                    long j8 = iVar.f17841m;
                    if (j8 == r10) {
                        iVar.f17841m = j7;
                        iVar.n = 0L;
                    } else {
                        long jMax2 = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                        iVar.f17841m = jMax2;
                        iVar.n = (long) ((9.999871E-4f * Math.abs(j7 - jMax2)) + (0.999f * iVar.n));
                    }
                    if (iVar.f17840l == r10 || SystemClock.elapsedRealtime() - iVar.f17840l >= 1000) {
                        iVar.f17840l = SystemClock.elapsedRealtime();
                        long j9 = (iVar.n * 3) + iVar.f17841m;
                        if (iVar.f17836h > j9) {
                            float fD = com.google.android.exoplayer2.util.x.D(1000L);
                            long[] jArr = {j9, iVar.f17833e, iVar.f17836h - (((long) ((iVar.f17839k - 1.0f) * fD)) + ((long) ((iVar.f17837i - 1.0f) * fD)))};
                            long j10 = jArr[r13];
                            for (int i5 = 1; i5 < 3; i5++) {
                                long j11 = jArr[i5];
                                if (j11 > j10) {
                                    j10 = j11;
                                }
                            }
                            iVar.f17836h = j10;
                        } else {
                            long j12 = com.google.android.exoplayer2.util.x.j(jF - ((long) (Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iVar.f17839k - 1.0f) / 1.0E-7f)), iVar.f17836h, j9);
                            iVar.f17836h = j12;
                            long j13 = iVar.f17835g;
                            if (j13 != -9223372036854775807 && j12 > j13) {
                                iVar.f17836h = j13;
                            }
                        }
                        long j14 = jF - iVar.f17836h;
                        if (Math.abs(j14) < iVar.f17830a) {
                            iVar.f17839k = 1.0f;
                        } else {
                            iVar.f17839k = com.google.android.exoplayer2.util.x.h((1.0E-7f * j14) + 1.0f, iVar.f17838j, iVar.f17837i);
                        }
                        f2 = iVar.f17839k;
                    } else {
                        f2 = iVar.f17839k;
                    }
                }
                if (this.n.a().f17874a != f2) {
                    this.n.c(new j1(f2, this.w.n.b));
                    o(this.w.n, this.n.a().f17874a, false, false);
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        int i2;
        a1 a1Var;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 0:
                    x();
                    break;
                case 1:
                    U(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    d();
                    break;
                case 3:
                    K((k0) message.obj);
                    break;
                case 4:
                    V((j1) message.obj);
                    break;
                case 5:
                    this.v = (v1) message.obj;
                    break;
                case 6:
                    d0(false, true);
                    break;
                case 7:
                    y();
                    return true;
                case 8:
                    n((com.google.android.exoplayer2.source.e0) message.obj);
                    break;
                case 9:
                    h((com.google.android.exoplayer2.source.e0) message.obj);
                    break;
                case 10:
                    A();
                    break;
                case 11:
                    W(message.arg1);
                    break;
                case 12:
                    X(message.arg1 != 0);
                    break;
                case 13:
                    Q((AtomicBoolean) message.obj, message.arg1 != 0);
                    break;
                case 14:
                    M((r1) message.obj);
                    break;
                case 15:
                    O((r1) message.obj);
                    break;
                case 16:
                    j1 j1Var = (j1) message.obj;
                    o(j1Var, j1Var.f17874a, true, false);
                    break;
                case 17:
                    R((g0) message.obj);
                    break;
                case 18:
                    a((g0) message.obj, message.arg1);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    androidx.activity.a.z(message.obj);
                    w();
                    throw null;
                case 20:
                    z(message.arg1, message.arg2, (com.google.android.exoplayer2.source.j1) message.obj);
                    break;
                case 21:
                    Y((com.google.android.exoplayer2.source.j1) message.obj);
                    break;
                case 22:
                    v();
                    break;
                case 23:
                    T(message.arg1 != 0);
                    break;
                case 24:
                    S(message.arg1 == 1);
                    break;
                case 25:
                    J(true);
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e2) {
            e = e2;
            if (e.f16835c == 1 && (a1Var = this.r.f17116i) != null) {
                e = e.b(a1Var.f16850f.f17085a);
            }
            if (e.f16841i && this.N == null) {
                com.google.android.exoplayer2.util.b.r("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.N = e;
                com.google.android.exoplayer2.util.v vVar = this.f17889h;
                com.google.android.exoplayer2.util.u uVarA = vVar.a(25, e);
                Handler handler = vVar.f19755a;
                Message message2 = uVarA.f19754a;
                message2.getClass();
                handler.sendMessageAtFrontOfQueue(message2);
                uVarA.a();
            } else {
                ExoPlaybackException exoPlaybackException = this.N;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.N;
                }
                com.google.android.exoplayer2.util.b.d("ExoPlayerImplInternal", "Playback error", e);
                d0(true, false);
                this.w = this.w.e(e);
            }
        } catch (ParserException e3) {
            boolean z = e3.f16842a;
            int i4 = e3.b;
            if (i4 == 1) {
                i2 = z ? 3001 : 3003;
            } else {
                if (i4 == 4) {
                    i2 = z ? 3002 : 3004;
                }
                i(e3, i3);
            }
            i3 = i2;
            i(e3, i3);
        } catch (DrmSession$DrmSessionException e4) {
            i(e4, e4.f17173a);
        } catch (BehindLiveWindowException e5) {
            i(e5, 1002);
        } catch (DataSourceException e6) {
            i(e6, e6.f19484a);
        } catch (IOException e7) {
            i(e7, 2000);
        } catch (RuntimeException e8) {
            ExoPlaybackException exoPlaybackException2 = new ExoPlaybackException(2, e8, ((e8 instanceof IllegalStateException) || (e8 instanceof IllegalArgumentException)) ? RibbonData.CONTENT_MODE_TEXT : 1000);
            com.google.android.exoplayer2.util.b.d("ExoPlayerImplInternal", "Playback error", exoPlaybackException2);
            d0(true, false);
            this.w = this.w.e(exoPlaybackException2);
        }
        u();
        return true;
    }

    public final void i(IOException iOException, int i2) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, iOException, i2);
        a1 a1Var = this.r.f17115h;
        if (a1Var != null) {
            exoPlaybackException = exoPlaybackException.b(a1Var.f16850f.f17085a);
        }
        com.google.android.exoplayer2.util.b.d("ExoPlayerImplInternal", "Playback error", exoPlaybackException);
        d0(false, false);
        this.w = this.w.e(exoPlaybackException);
    }

    public final void i0(c2 c2Var, com.google.android.exoplayer2.source.h0 h0Var, c2 c2Var2, com.google.android.exoplayer2.source.h0 h0Var2, long j2) {
        boolean zB0 = b0(c2Var, h0Var);
        Object obj = h0Var.f18409a;
        if (!zB0) {
            j1 j1Var = h0Var.a() ? j1.f17873d : this.w.n;
            io.ktor.client.c cVar = this.n;
            if (cVar.a().equals(j1Var)) {
                return;
            }
            cVar.c(j1Var);
            return;
        }
        a2 a2Var = this.f17893l;
        int i2 = c2Var.g(obj, a2Var).f16859c;
        b2 b2Var = this.f17892k;
        c2Var.n(i2, b2Var);
        u0 u0Var = b2Var.f17102k;
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        i iVar = this.t;
        iVar.getClass();
        iVar.f17831c = com.google.android.exoplayer2.util.x.D(u0Var.f19320a);
        iVar.f17834f = com.google.android.exoplayer2.util.x.D(u0Var.b);
        iVar.f17835g = com.google.android.exoplayer2.util.x.D(u0Var.f19321c);
        float f2 = u0Var.f19322d;
        if (f2 == -3.4028235E38f) {
            f2 = 0.97f;
        }
        iVar.f17838j = f2;
        float f3 = u0Var.f19323e;
        if (f3 == -3.4028235E38f) {
            f3 = 1.03f;
        }
        iVar.f17837i = f3;
        if (f2 == 1.0f && f3 == 1.0f) {
            iVar.f17831c = -9223372036854775807L;
        }
        iVar.a();
        if (j2 != -9223372036854775807L) {
            iVar.f17832d = f(c2Var, obj, j2);
            iVar.a();
            return;
        }
        if (com.google.android.exoplayer2.util.x.a(!c2Var2.p() ? c2Var2.m(c2Var2.g(h0Var2.f18409a, a2Var).f16859c, b2Var, 0L).f17093a : null, b2Var.f17093a)) {
            return;
        }
        iVar.f17832d = -9223372036854775807L;
        iVar.a();
    }

    @Override // com.google.android.exoplayer2.source.f1
    public final void j(com.google.android.exoplayer2.source.g1 g1Var) {
        this.f17889h.a(9, (com.google.android.exoplayer2.source.e0) g1Var).b();
    }

    public final synchronized void j0(com.google.common.base.q qVar, long j2) {
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
        boolean z = false;
        while (!((Boolean) qVar.get()).booleanValue() && j2 > 0) {
            try {
                this.p.getClass();
                wait(j2);
            } catch (InterruptedException unused) {
                z = true;
            }
            this.p.getClass();
            j2 = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final void k(boolean z) {
        a1 a1Var = this.r.f17117j;
        com.google.android.exoplayer2.source.h0 h0Var = a1Var == null ? this.w.b : a1Var.f16850f.f17085a;
        boolean zEquals = this.w.f17857k.equals(h0Var);
        if (!zEquals) {
            this.w = this.w.a(h0Var);
        }
        i1 i1Var = this.w;
        i1Var.q = a1Var == null ? i1Var.s : a1Var.d();
        i1 i1Var2 = this.w;
        long j2 = i1Var2.q;
        a1 a1Var2 = this.r.f17117j;
        i1Var2.r = a1Var2 != null ? Math.max(0L, j2 - (this.K - a1Var2.o)) : 0L;
        if ((!zEquals || z) && a1Var != null && a1Var.f16848d) {
            g0(a1Var.n);
        }
    }

    @Override // com.google.android.exoplayer2.source.d0
    public final void l(com.google.android.exoplayer2.source.e0 e0Var) {
        this.f17889h.a(8, e0Var).b();
    }

    /* JADX WARN: Code duplicated, block: B:166:0x02fe A[Catch: all -> 0x0304, TRY_ENTER, TryCatch #1 {all -> 0x0304, blocks: (B:166:0x02fe, B:179:0x031c, B:181:0x0326, B:183:0x032c, B:185:0x0336, B:186:0x0343), top: B:262:0x0289 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0369  */
    /* JADX WARN: Code duplicated, block: B:202:0x036d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0376  */
    /* JADX WARN: Code duplicated, block: B:209:0x0381  */
    /* JADX WARN: Code duplicated, block: B:211:0x038b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:226:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [com.google.android.exoplayer2.i1] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v23 */
    /* JADX WARN: Type inference failed for: r19v24 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.google.android.exoplayer2.c2] */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.google.android.exoplayer2.i1] */
    /* JADX WARN: Type inference failed for: r2v53, types: [com.google.android.exoplayer2.c1] */
    /* JADX WARN: Type inference failed for: r39v0, types: [com.google.android.exoplayer2.l0] */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40, types: [com.google.android.exoplayer2.c2] */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r9v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v24 */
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
    public final void m(c2 c2Var, boolean z) throws Throwable {
        Object obj;
        b2 b2Var;
        long j2;
        int iA;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA2;
        boolean z5;
        c2 c2Var2;
        long j3;
        ?? r7;
        boolean z6;
        long j4;
        j0 j0Var;
        int i3;
        long jLongValue;
        boolean z7;
        int i4;
        boolean z8;
        boolean z9;
        long j5;
        int iA3;
        boolean z10;
        ?? r19;
        ?? r11;
        com.google.android.exoplayer2.source.h0 h0Var;
        long j6;
        ?? r12;
        ?? r110;
        boolean z11;
        boolean z12;
        ?? r111;
        ?? r13;
        ?? r8;
        long j7;
        e[] eVarArr;
        c1 c1Var;
        c2 c2Var3;
        ?? r112;
        ?? r14;
        ?? r9;
        long j8;
        Object obj2;
        ?? r10;
        int i5;
        ?? r113;
        ?? r15;
        ?? r16;
        i1 i1Var = this.w;
        k0 k0Var = this.J;
        c1 c1Var2 = this.r;
        int i6 = this.D;
        boolean z13 = this.E;
        b2 b2Var2 = this.f17892k;
        a2 a2Var = this.f17893l;
        boolean z14 = 4;
        if (c2Var.p()) {
            com.google.android.exoplayer2.source.h0 h0Var2 = i1.t;
            c2Var2 = c2Var;
            j0Var = new j0(h0Var2, 0L, -9223372036854775807L, false, true, false);
            j2 = 0;
            r19 = h0Var2;
        } else {
            com.google.android.exoplayer2.source.h0 h0Var3 = i1Var.b;
            Object obj3 = h0Var3.f18409a;
            c2 c2Var4 = i1Var.f17848a;
            boolean zP = c2Var4.p();
            boolean z15 = zP || c2Var4.g(h0Var3.f18409a, a2Var).f16862f;
            long jLongValue2 = (i1Var.b.a() || z15) ? i1Var.f17849c : i1Var.s;
            if (k0Var != null) {
                Pair pairH = H(c2Var, k0Var, true, i6, z13, b2Var2, a2Var);
                if (pairH == null) {
                    iA3 = c2Var.a(z13);
                    j5 = jLongValue2;
                    obj = obj3;
                    z9 = false;
                    z10 = true;
                    z8 = false;
                } else {
                    long j9 = k0Var.f17879c;
                    obj = pairH.first;
                    if (j9 == -9223372036854775807L) {
                        int i7 = c2Var.g(obj, a2Var).f16859c;
                        jLongValue = jLongValue2;
                        obj = obj3;
                        z7 = false;
                        i4 = i7;
                    } else {
                        jLongValue = ((Long) pairH.second).longValue();
                        z7 = true;
                        i4 = -1;
                    }
                    z8 = z7;
                    z9 = i1Var.f17851e == 4;
                    j5 = jLongValue;
                    iA3 = i4;
                    z10 = false;
                }
                z2 = z9;
                z3 = z10;
                z4 = z8;
                iA = iA3;
                i2 = -1;
                j2 = 0;
                jLongValue2 = j5;
                b2Var = b2Var2;
            } else {
                obj = obj3;
                if (i1Var.f17848a.p()) {
                    iA = c2Var.a(z13);
                    b2Var = b2Var2;
                } else if (c2Var.b(obj) == -1) {
                    Object objI = I(b2Var2, a2Var, i6, z13, obj, i1Var.f17848a, c2Var);
                    b2Var = b2Var2;
                    a2Var = a2Var;
                    if (objI == null) {
                        iA2 = c2Var.a(z13);
                        z5 = true;
                    } else {
                        iA2 = c2Var.g(objI, a2Var).f16859c;
                        z5 = false;
                    }
                    iA = iA2;
                    z3 = z5;
                    jLongValue2 = jLongValue2;
                    obj = obj;
                    i2 = -1;
                    j2 = 0;
                    z2 = false;
                    z4 = false;
                } else {
                    b2Var = b2Var2;
                    if (jLongValue2 == -9223372036854775807L) {
                        iA = c2Var.g(obj, a2Var).f16859c;
                    } else if (z15) {
                        i1Var.f17848a.g(h0Var3.f18409a, a2Var);
                        if (i1Var.f17848a.m(a2Var.f16859c, b2Var, 0L).o == i1Var.f17848a.b(h0Var3.f18409a)) {
                            j2 = 0;
                            Pair pairI = c2Var.i(b2Var, a2Var, c2Var.g(obj, a2Var).f16859c, jLongValue2 + a2Var.f16861e);
                            obj = pairI.first;
                            jLongValue2 = ((Long) pairI.second).longValue();
                        } else {
                            j2 = 0;
                            jLongValue2 = jLongValue2;
                            obj = obj;
                        }
                        iA = -1;
                        i2 = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        j2 = 0;
                        iA = -1;
                        i2 = -1;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    }
                }
                i2 = -1;
                j2 = 0;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if (iA != i2) {
                int i8 = iA;
                c2Var2 = c2Var;
                Pair pairI2 = c2Var2.i(b2Var, a2Var, i8, -9223372036854775807L);
                obj = pairI2.first;
                jLongValue2 = ((Long) pairI2.second).longValue();
                j3 = -9223372036854775807L;
            } else {
                c2Var2 = c2Var;
                j3 = jLongValue2;
            }
            com.google.android.exoplayer2.source.h0 h0VarM = c1Var2.m(c2Var2, obj, jLongValue2);
            int i9 = h0VarM.f18412e;
            r7 = (!h0Var3.f18409a.equals(obj) || h0Var3.a() || h0VarM.a() || !(i9 == i2 || ((i3 = h0Var3.f18412e) != i2 && i9 >= i3))) ? 0 : 1;
            a2 a2VarG = c2Var2.g(obj, a2Var);
            if (z15 || jLongValue2 != j3) {
                z6 = false;
            } else {
                Object obj4 = h0Var3.f18409a;
                int i10 = h0Var3.f18410c;
                int i11 = h0Var3.b;
                if (obj4.equals(h0VarM.f18409a) && (!(h0Var3.a() && a2VarG.g(i11)) ? h0VarM.a() && a2VarG.g(h0VarM.b) : !(a2VarG.e(i11, i10) == 4 || a2VarG.e(i11, i10) == 2))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            if (r7 != 0 || z6) {
                h0VarM = h0Var3;
            }
            if (!h0VarM.a()) {
                j4 = jLongValue2;
            } else if (h0VarM.equals(h0Var3)) {
                jLongValue2 = i1Var.s;
                j4 = jLongValue2;
            } else {
                c2Var2.g(h0VarM.f18409a, a2Var);
                j4 = h0VarM.f18410c == a2Var.f(h0VarM.b) ? a2Var.f16863g.b : j2;
            }
            j0Var = new j0(h0VarM, j4, j3, z2, z3, z4);
            r19 = zP;
        }
        com.google.android.exoplayer2.source.h0 h0Var4 = j0Var.f17868a;
        long j10 = j0Var.f17869c;
        boolean z16 = j0Var.f17870d;
        long jL = j0Var.b;
        boolean z17 = (this.w.b.equals(h0Var4) && jL == this.w.s) ? false : true;
        try {
            if (j0Var.f17871e) {
                try {
                    z11 = true;
                    if (this.w.f17851e != 1) {
                        try {
                            Z(4);
                        } catch (Throwable th) {
                            th = th;
                            r11 = c2Var2;
                            h0Var = h0Var4;
                            j6 = j10;
                            r110 = 1;
                            r12 = 0;
                        }
                    }
                    z12 = false;
                    try {
                        B(false, false, false, true);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = c2Var2;
                        h0Var = h0Var4;
                        j6 = j10;
                        r110 = z11;
                        r12 = z12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z11 = true;
                    z12 = false;
                }
            } else {
                z11 = true;
                z12 = false;
            }
            try {
                if (z17) {
                    r7 = c2Var2;
                    r19 = z11;
                    z14 = z12;
                    boolean zP2 = r7.p();
                    r16 = r7;
                    r15 = z14;
                    r113 = r19;
                    if (zP2) {
                        h0Var = h0Var4;
                        r9 = r16;
                        r14 = r15;
                        r112 = r113;
                    } else {
                        for (a1 a1Var = this.r.f17115h; a1Var != null; a1Var = a1Var.f16856l) {
                            if (a1Var.f16850f.f17085a.equals(h0Var4)) {
                                a1Var.f16850f = this.r.g(r7, a1Var.f16850f);
                                a1Var.h();
                            }
                        }
                        try {
                            c1 c1Var3 = this.r;
                            h0Var = h0Var4;
                            try {
                                jL = L(h0Var, jL, c1Var3.f17115h != c1Var3.f17116i ? r19 == true ? 1 : 0 : z14, z16);
                                r9 = r7;
                                r14 = z14;
                                r112 = r19;
                            } catch (Throwable th4) {
                                th = th4;
                                jL = jL;
                                r8 = r7;
                                r13 = z14;
                                r111 = r19;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            h0Var = h0Var4;
                            r8 = r7;
                            r13 = z14;
                            r111 = r19;
                        }
                    }
                    i1 i1Var2 = this.w;
                    c2 c2Var5 = i1Var2.f17848a;
                    com.google.android.exoplayer2.source.h0 h0Var5 = i1Var2.b;
                    if (j0Var.f17872f) {
                        j8 = jL;
                    } else {
                        j8 = -9223372036854775807L;
                    }
                    i0(r9, h0Var, c2Var5, h0Var5, j8);
                    if (z17) {
                        i1 i1Var3 = this.w;
                        obj2 = i1Var3.b.f18409a;
                        c2 c2Var6 = i1Var3.f17848a;
                        if (z17) {
                            r10 = r14;
                        } else {
                            r10 = r14;
                        }
                        long j11 = this.w.f17850d;
                        if (r9.b(obj2) == -1) {
                            i5 = 4;
                        } else {
                            i5 = 3;
                        }
                        this.w = p(h0Var, jL, j10, j11, r10, i5);
                    } else {
                        i1 i1Var4 = this.w;
                        obj2 = i1Var4.b.f18409a;
                        c2 c2Var7 = i1Var4.f17848a;
                        if (z17) {
                            r10 = r14;
                        } else {
                            r10 = r14;
                        }
                        long j12 = this.w.f17850d;
                        if (r9.b(obj2) == -1) {
                            i5 = 4;
                        } else {
                            i5 = 3;
                        }
                        this.w = p(h0Var, jL, j10, j12, r10, i5);
                    }
                    C();
                    G(r9, this.w.f17848a);
                    this.w = this.w.h(r9);
                    if (!r9.p()) {
                        this.J = null;
                    }
                    k(r14);
                    return;
                }
                try {
                    c1 c1Var4 = this.r;
                    r19 = z11;
                    z14 = z12;
                    try {
                        long j13 = this.K;
                        try {
                            e[] eVarArr2 = this.f17883a;
                            a1 a1Var2 = c1Var4.f17116i;
                            try {
                                if (a1Var2 != null) {
                                    long j14 = a1Var2.o;
                                    if (a1Var2.f16848d) {
                                        long jMax = j14;
                                        ?? r3 = z14;
                                        while (true) {
                                            if (r3 < eVarArr2.length) {
                                                if (r(eVarArr2[r3])) {
                                                    e eVar = eVarArr2[r3];
                                                    eVarArr = eVarArr2;
                                                    if (eVar.f17183g == a1Var2.f16847c[r3]) {
                                                        c1Var = c1Var4;
                                                        long j15 = eVar.f17186j;
                                                        if (j15 == Long.MIN_VALUE) {
                                                            c2Var = c2Var;
                                                            c1Var4 = c1Var;
                                                            j13 = j13;
                                                            j7 = Long.MIN_VALUE;
                                                            break;
                                                        }
                                                        jMax = Math.max(j15, jMax);
                                                        h0Var = h0Var4;
                                                        r8 = r7;
                                                        r13 = z14;
                                                        r111 = r19;
                                                        j6 = j10;
                                                        r11 = r8;
                                                        r12 = r13;
                                                        r110 = r111;
                                                    }
                                                    c1Var4 = c1Var;
                                                    eVarArr2 = eVarArr;
                                                    r3++;
                                                } else {
                                                    eVarArr = eVarArr2;
                                                }
                                                c1Var = c1Var4;
                                                c1Var4 = c1Var;
                                                eVarArr2 = eVarArr;
                                                r3++;
                                            } else {
                                                j7 = jMax;
                                                j13 = j13;
                                            }
                                        }
                                    } else {
                                        j7 = j14;
                                        j13 = j13;
                                        c2Var = c2Var;
                                    }
                                    c2Var3 = c2Var;
                                    r16 = c2Var3;
                                    r15 = z14;
                                    r113 = r19;
                                    if (!c1Var4.o(c2Var, j13, j7)) {
                                        J(z14);
                                        r16 = c2Var3;
                                        r15 = z14;
                                        r113 = r19;
                                    }
                                    h0Var = h0Var4;
                                    r9 = r16;
                                    r14 = r15;
                                    r112 = r113;
                                    i1 i1Var5 = this.w;
                                    c2 c2Var8 = i1Var5.f17848a;
                                    com.google.android.exoplayer2.source.h0 h0Var6 = i1Var5.b;
                                    if (j0Var.f17872f) {
                                        j8 = jL;
                                    } else {
                                        j8 = -9223372036854775807L;
                                    }
                                    i0(r9, h0Var, c2Var8, h0Var6, j8);
                                    if (z17 || j10 != this.w.f17849c) {
                                        i1 i1Var6 = this.w;
                                        obj2 = i1Var6.b.f18409a;
                                        c2 c2Var9 = i1Var6.f17848a;
                                        if (z17 || !z || c2Var9.p() || c2Var9.g(obj2, this.f17893l).f16862f) {
                                            r10 = r14;
                                        } else {
                                            r10 = r112;
                                        }
                                        long j16 = this.w.f17850d;
                                        if (r9.b(obj2) == -1) {
                                            i5 = 4;
                                        } else {
                                            i5 = 3;
                                        }
                                        this.w = p(h0Var, jL, j10, j16, r10, i5);
                                    }
                                    C();
                                    G(r9, this.w.f17848a);
                                    this.w = this.w.h(r9);
                                    if (!r9.p()) {
                                        this.J = null;
                                    }
                                    k(r14);
                                    return;
                                }
                                j7 = j2;
                                c2Var3 = c2Var;
                                r16 = c2Var3;
                                r15 = z14;
                                r113 = r19;
                                if (!c1Var4.o(c2Var, j13, j7)) {
                                    J(z14);
                                    r16 = c2Var3;
                                    r15 = z14;
                                    r113 = r19;
                                }
                                h0Var = h0Var4;
                                r9 = r16;
                                r14 = r15;
                                r112 = r113;
                                i1 i1Var7 = this.w;
                                c2 c2Var10 = i1Var7.f17848a;
                                com.google.android.exoplayer2.source.h0 h0Var7 = i1Var7.b;
                                if (j0Var.f17872f) {
                                    j8 = jL;
                                } else {
                                    j8 = -9223372036854775807L;
                                }
                                i0(r9, h0Var, c2Var10, h0Var7, j8);
                                if (z17) {
                                    i1 i1Var8 = this.w;
                                    obj2 = i1Var8.b.f18409a;
                                    c2 c2Var11 = i1Var8.f17848a;
                                    if (z17) {
                                        r10 = r14;
                                    } else {
                                        r10 = r14;
                                    }
                                    long j17 = this.w.f17850d;
                                    if (r9.b(obj2) == -1) {
                                        i5 = 4;
                                    } else {
                                        i5 = 3;
                                    }
                                    this.w = p(h0Var, jL, j10, j17, r10, i5);
                                } else {
                                    i1 i1Var9 = this.w;
                                    obj2 = i1Var9.b.f18409a;
                                    c2 c2Var12 = i1Var9.f17848a;
                                    if (z17) {
                                        r10 = r14;
                                    } else {
                                        r10 = r14;
                                    }
                                    long j18 = this.w.f17850d;
                                    if (r9.b(obj2) == -1) {
                                        i5 = 4;
                                    } else {
                                        i5 = 3;
                                    }
                                    this.w = p(h0Var, jL, j10, j18, r10, i5);
                                }
                                C();
                                G(r9, this.w.f17848a);
                                this.w = this.w.h(r9);
                                if (!r9.p()) {
                                    this.J = null;
                                }
                                k(r14);
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                r7 = c2Var;
                            }
                            break;
                        } catch (Throwable th7) {
                            th = th7;
                            r7 = c2Var;
                            z14 = z14;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r7 = c2Var;
                    r19 = z11;
                    z14 = z12;
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
            r11 = c2Var2;
            h0Var = h0Var4;
            j6 = j10;
            r12 = 0;
            r110 = 1;
        }
        i1 i1Var10 = this.w;
        c2 c2Var13 = i1Var10.f17848a;
        com.google.android.exoplayer2.source.h0 h0Var8 = i1Var10.b;
        com.google.android.exoplayer2.source.h0 h0Var9 = h0Var;
        ?? r2 = r11;
        i0(r2, h0Var9, c2Var13, h0Var8, j0Var.f17872f ? jL : -9223372036854775807L);
        if (z17 || j6 != this.w.f17849c) {
            i1 i1Var11 = this.w;
            Object obj5 = i1Var11.b.f18409a;
            c2 c2Var14 = i1Var11.f17848a;
            this.w = p(h0Var9, jL, j6, this.w.f17850d, (!z17 || !z || c2Var14.p() || c2Var14.g(obj5, this.f17893l).f16862f) ? r12 : r110, r2.b(obj5) == -1 ? 4 : 3);
        }
        C();
        G(r2, this.w.f17848a);
        this.w = this.w.h(r2);
        if (!r2.p()) {
            this.J = null;
        }
        k(r12);
        throw th;
    }

    public final void n(com.google.android.exoplayer2.source.e0 e0Var) throws ExoPlaybackException {
        l0 l0Var;
        c1 c1Var = this.r;
        a1 a1Var = c1Var.f17117j;
        if (a1Var == null || a1Var.f16846a != e0Var) {
            return;
        }
        float f2 = this.n.a().f17874a;
        c2 c2Var = this.w.f17848a;
        a1Var.f16848d = true;
        a1Var.f16857m = a1Var.f16846a.r();
        com.google.android.exoplayer2.trackselection.x xVarG = a1Var.g(f2, c2Var);
        b1 b1Var = a1Var.f16850f;
        long jMax = b1Var.b;
        long j2 = b1Var.f17088e;
        if (j2 != -9223372036854775807L && jMax >= j2) {
            jMax = Math.max(0L, j2 - 1);
        }
        long jA = a1Var.a(xVarG, jMax, false, new boolean[a1Var.f16853i.length]);
        long j3 = a1Var.o;
        b1 b1Var2 = a1Var.f16850f;
        a1Var.o = (b1Var2.b - jA) + j3;
        a1Var.f16850f = b1Var2.b(jA);
        g0(a1Var.n);
        if (a1Var == c1Var.f17115h) {
            D(a1Var.f16850f.b);
            e(new boolean[this.f17883a.length]);
            i1 i1Var = this.w;
            com.google.android.exoplayer2.source.h0 h0Var = i1Var.b;
            long j4 = a1Var.f16850f.b;
            l0Var = this;
            l0Var.w = l0Var.p(h0Var, j4, i1Var.f17849c, j4, false, 5);
        } else {
            l0Var = this;
        }
        l0Var.t();
    }

    public final void o(j1 j1Var, float f2, boolean z, boolean z2) {
        int i2;
        if (z) {
            if (z2) {
                this.x.a(1);
            }
            this.w = this.w.f(j1Var);
        }
        float f3 = j1Var.f17874a;
        a1 a1Var = this.r.f17115h;
        while (true) {
            i2 = 0;
            if (a1Var == null) {
                break;
            }
            com.google.android.exoplayer2.trackselection.p[] pVarArr = a1Var.n.f19315c;
            int length = pVarArr.length;
            while (i2 < length) {
                com.google.android.exoplayer2.trackselection.p pVar = pVarArr[i2];
                if (pVar != null) {
                    pVar.g(f3);
                }
                i2++;
            }
            a1Var = a1Var.f16856l;
        }
        e[] eVarArr = this.f17883a;
        int length2 = eVarArr.length;
        while (i2 < length2) {
            e eVar = eVarArr[i2];
            if (eVar != null) {
                eVar.w(f2, j1Var.f17874a);
            }
            i2++;
        }
    }

    public final i1 p(com.google.android.exoplayer2.source.h0 h0Var, long j2, long j3, long j4, boolean z, int i2) {
        this.M = (!this.M && j2 == this.w.s && h0Var.equals(this.w.b)) ? false : true;
        C();
        i1 i1Var = this.w;
        com.google.android.exoplayer2.source.m1 m1Var = i1Var.f17854h;
        com.google.android.exoplayer2.trackselection.x xVar = i1Var.f17855i;
        List listM = i1Var.f17856j;
        if (this.s.f1372a) {
            a1 a1Var = this.r.f17115h;
            m1Var = a1Var == null ? com.google.android.exoplayer2.source.m1.f18638d : a1Var.f16857m;
            xVar = a1Var == null ? this.f17886e : a1Var.n;
            com.google.android.exoplayer2.trackselection.p[] pVarArr = xVar.f19315c;
            com.google.common.collect.l0 l0Var = new com.google.common.collect.l0();
            boolean z2 = false;
            for (com.google.android.exoplayer2.trackselection.p pVar : pVarArr) {
                if (pVar != null) {
                    Metadata metadata = pVar.e(0).f18087j;
                    if (metadata == null) {
                        l0Var.I(new Metadata(new Metadata.Entry[0]));
                    } else {
                        l0Var.I(metadata);
                        z2 = true;
                    }
                }
            }
            listM = z2 ? l0Var.K() : ImmutableList.m();
            if (a1Var != null) {
                b1 b1Var = a1Var.f16850f;
                if (b1Var.f17086c != j3) {
                    a1Var.f16850f = b1Var.a(j3);
                }
            }
        } else if (!h0Var.equals(i1Var.b)) {
            m1Var = com.google.android.exoplayer2.source.m1.f18638d;
            xVar = this.f17886e;
            listM = ImmutableList.m();
        }
        com.google.android.exoplayer2.trackselection.x xVar2 = xVar;
        List list = listM;
        com.google.android.exoplayer2.source.m1 m1Var2 = m1Var;
        if (z) {
            i0 i0Var = this.x;
            if (!i0Var.f17844d || i0Var.f17843c == 5) {
                i0Var.f17842a = true;
                i0Var.f17844d = true;
                i0Var.f17843c = i2;
            } else {
                com.google.android.exoplayer2.util.c.e(i2 == 5);
            }
        }
        i1 i1Var2 = this.w;
        long j5 = i1Var2.q;
        a1 a1Var2 = this.r.f17117j;
        return i1Var2.b(h0Var, j2, j3, j4, a1Var2 == null ? 0L : Math.max(0L, j5 - (this.K - a1Var2.o)), m1Var2, xVar2, list);
    }

    public final boolean q() {
        a1 a1Var = this.r.f17117j;
        if (a1Var == null) {
            return false;
        }
        return (!a1Var.f16848d ? 0L : a1Var.f16846a.c()) != Long.MIN_VALUE;
    }

    public final boolean s() {
        a1 a1Var = this.r.f17115h;
        long j2 = a1Var.f16850f.f17088e;
        if (a1Var.f16848d) {
            return j2 == -9223372036854775807L || this.w.s < j2 || !a0();
        }
        return false;
    }

    public final void t() {
        int i2;
        boolean z;
        c1 c1Var = this.r;
        if (q()) {
            a1 a1Var = c1Var.f17117j;
            long jC = !a1Var.f16848d ? 0L : a1Var.f16846a.c();
            a1 a1Var2 = this.r.f17117j;
            long jMax = a1Var2 != null ? Math.max(0L, jC - (this.K - a1Var2.o)) : 0L;
            j jVar = this.f17887f;
            float f2 = this.n.a().f17874a;
            long j2 = jVar.f17861c;
            com.google.android.exoplayer2.upstream.n nVar = jVar.f17860a;
            synchronized (nVar) {
                i2 = nVar.f19624d * nVar.b;
            }
            boolean z2 = i2 >= jVar.f17866h;
            long jMin = jVar.b;
            if (f2 > 1.0f) {
                jMin = Math.min(com.google.android.exoplayer2.util.x.r(jMin, f2), j2);
            }
            if (jMax < Math.max(jMin, 500000L)) {
                jVar.f17867i = !z2;
                if (z2 && jMax < 500000) {
                    LogInstrumentation.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                }
            } else if (jMax >= j2 || z2) {
                jVar.f17867i = false;
            }
            z = jVar.f17867i;
        } else {
            z = false;
        }
        this.C = z;
        if (z) {
            a1 a1Var3 = c1Var.f17117j;
            long j3 = this.K;
            com.google.android.exoplayer2.util.c.i(a1Var3.f16856l == null);
            a1Var3.f16846a.p(j3 - a1Var3.o);
        }
        f0();
    }

    public final void u() {
        i0 i0Var = this.x;
        i1 i1Var = this.w;
        boolean z = i0Var.f17842a | (((i1) i0Var.f17847g) != i1Var);
        i0Var.f17842a = z;
        i0Var.f17847g = i1Var;
        if (z) {
            e0 e0Var = this.q.f18974a;
            e0Var.f17196i.f19755a.post(new androidx.work.impl.utils.c(10, e0Var, i0Var));
            this.x = new i0(this.w);
        }
    }

    public final void v() throws Throwable {
        m(this.s.b(), true);
    }

    public final void w() {
        this.x.a(1);
        throw null;
    }

    public final void x() {
        this.x.a(1);
        B(false, false, false, true);
        this.f17887f.b(false);
        Z(this.w.f17848a.p() ? 4 : 2);
        com.google.android.exoplayer2.upstream.q qVar = this.f17888g;
        qVar.getClass();
        androidx.camera.core.imagecapture.n nVar = this.s;
        ArrayList arrayList = (ArrayList) nVar.f1373c;
        com.google.android.exoplayer2.util.c.i(!nVar.f1372a);
        nVar.f1382l = qVar;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            g1 g1Var = (g1) arrayList.get(i2);
            nVar.e(g1Var);
            ((HashSet) nVar.f1380j).add(g1Var);
        }
        nVar.f1372a = true;
        this.f17889h.c(2);
    }

    public final void y() {
        B(true, false, true, false);
        this.f17887f.b(true);
        Z(1);
        this.f17890i.quit();
        synchronized (this) {
            this.y = true;
            notifyAll();
        }
    }

    public final void z(int i2, int i3, com.google.android.exoplayer2.source.j1 j1Var) throws Throwable {
        this.x.a(1);
        androidx.camera.core.imagecapture.n nVar = this.s;
        nVar.getClass();
        com.google.android.exoplayer2.util.c.e(i2 >= 0 && i2 <= i3 && i3 <= ((ArrayList) nVar.f1373c).size());
        nVar.f1381k = j1Var;
        nVar.i(i2, i3);
        m(nVar.b(), false);
    }
}

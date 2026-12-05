package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.exoplayer2.analytics.x;
import com.google.android.exoplayer2.m0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.e0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.i0;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.o0;
import com.google.android.exoplayer2.upstream.q;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.mvvm.home.e1;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.google.android.exoplayer2.source.a {
    public h0 A;
    public q B;
    public DashManifestStaleException C;
    public Handler D;
    public u0 E;
    public Uri F;
    public final Uri G;
    public com.google.android.exoplayer2.source.dash.manifest.c H;
    public boolean I;
    public long J;
    public long K;
    public long L;
    public int M;
    public long N;
    public int O;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x0 f18288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.i f18290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h f18291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f18292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18293m;
    public final w n;
    public final androidx.appcompat.view.f o;
    public final long p;
    public final com.android.volley.toolbox.d q;
    public final j0 r;
    public final com.google.android.gms.auth.api.signin.internal.h s;
    public final Object t;
    public final SparseArray u;
    public final c v;
    public final c w;
    public final com.airbnb.lottie.network.d x;
    public final i0 y;
    public com.google.android.exoplayer2.upstream.j z;

    static {
        m0.a("goog.exo.dash");
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [com.google.android.exoplayer2.source.dash.c] */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.google.android.exoplayer2.source.dash.c] */
    public f(x0 x0Var, com.google.android.exoplayer2.upstream.i iVar, j0 j0Var, h hVar, com.moengage.core.internal.utils.a aVar, com.google.android.exoplayer2.drm.g gVar, w wVar, long j2) {
        this.f18288h = x0Var;
        this.E = x0Var.f19914c;
        v0 v0Var = x0Var.b;
        v0Var.getClass();
        Uri uri = v0Var.f19772a;
        this.F = uri;
        this.G = uri;
        this.H = null;
        this.f18290j = iVar;
        this.r = j0Var;
        this.f18291k = hVar;
        this.f18293m = gVar;
        this.n = wVar;
        this.p = j2;
        this.f18292l = aVar;
        this.o = new androidx.appcompat.view.f(15);
        final int i2 = 0;
        this.f18289i = false;
        this.q = g(null);
        this.t = new Object();
        this.u = new SparseArray();
        this.x = new com.airbnb.lottie.network.d(this, 23);
        this.N = -9223372036854775807L;
        this.L = -9223372036854775807L;
        this.s = new com.google.android.gms.auth.api.signin.internal.h(this, 28);
        this.y = new f.b(this);
        this.v = new Runnable(this) { // from class: com.google.android.exoplayer2.source.dash.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        fVar.z();
                        break;
                    default:
                        fVar.y(false);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.w = new Runnable(this) { // from class: com.google.android.exoplayer2.source.dash.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        fVar.z();
                        break;
                    default:
                        fVar.y(false);
                        break;
                }
            }
        };
    }

    public static boolean v(com.google.android.exoplayer2.source.dash.manifest.h hVar) {
        List list = hVar.f18360c;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int i3 = ((com.google.android.exoplayer2.source.dash.manifest.a) list.get(i2)).b;
            if (i3 == 1 || i3 == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final x0 a() {
        return this.f18288h;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void b(e0 e0Var) {
        b bVar = (b) e0Var;
        o oVar = bVar.f18276m;
        oVar.f18404i = true;
        oVar.f18399d.removeCallbacksAndMessages(null);
        for (com.google.android.exoplayer2.source.chunk.g gVar : bVar.r) {
            gVar.A(bVar);
        }
        bVar.q = null;
        this.u.remove(bVar.f18265a);
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final e0 c(com.google.android.exoplayer2.source.h0 h0Var, com.google.android.exoplayer2.upstream.n nVar, long j2) {
        int iIntValue = ((Integer) h0Var.f18409a).intValue() - this.O;
        com.android.volley.toolbox.d dVar = new com.android.volley.toolbox.d((CopyOnWriteArrayList) this.f18147c.f14935d, 0, h0Var, this.H.b(iIntValue).b);
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j((CopyOnWriteArrayList) this.f18148d.f4174c, 0, h0Var);
        int i2 = this.O + iIntValue;
        com.google.android.exoplayer2.source.dash.manifest.c cVar = this.H;
        q qVar = this.B;
        long j3 = this.L;
        x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        b bVar = new b(i2, cVar, this.o, iIntValue, this.f18291k, qVar, this.f18293m, jVar, this.n, dVar, j3, this.y, nVar, this.f18292l, this.x, xVar);
        this.u.put(i2, bVar);
        return bVar;
    }

    @Override // com.google.android.exoplayer2.source.j0
    public final void d() {
        this.y.a();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void o(q qVar) {
        this.B = qVar;
        com.google.android.exoplayer2.drm.g gVar = this.f18293m;
        gVar.b();
        Looper looperMyLooper = Looper.myLooper();
        x xVar = this.f18151g;
        com.google.android.exoplayer2.util.c.j(xVar);
        gVar.c(looperMyLooper, xVar);
        if (this.f18289i) {
            y(false);
            return;
        }
        this.z = this.f18290j.createDataSource();
        this.A = new h0("DashMediaSource");
        this.D = com.google.android.exoplayer2.util.x.l(null);
        z();
    }

    @Override // com.google.android.exoplayer2.source.a
    public final void r() {
        this.I = false;
        this.z = null;
        h0 h0Var = this.A;
        if (h0Var != null) {
            h0Var.e(null);
            this.A = null;
        }
        this.J = 0L;
        this.K = 0L;
        this.H = this.f18289i ? this.H : null;
        this.F = this.G;
        this.C = null;
        Handler handler = this.D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.D = null;
        }
        this.L = -9223372036854775807L;
        this.M = 0;
        this.N = -9223372036854775807L;
        this.O = 0;
        this.u.clear();
        androidx.appcompat.view.f fVar = this.o;
        ((HashMap) fVar.b).clear();
        ((HashMap) fVar.f369c).clear();
        ((HashMap) fVar.f370d).clear();
        this.f18293m.release();
    }

    public final void w() {
        boolean z;
        h0 h0Var = this.A;
        e1 e1Var = new e1(this);
        synchronized (com.google.android.exoplayer2.util.b.f19699f) {
            z = com.google.android.exoplayer2.util.b.f19700g;
        }
        if (z) {
            e1Var.A();
            return;
        }
        if (h0Var == null) {
            h0Var = new h0("SntpClient");
        }
        h0Var.f(new in.swiggy.android.commonsui.ui.fragment.e(29), new e1(e1Var), 1);
    }

    public final void x(k0 k0Var, long j2) {
        long j3 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j2);
        this.n.getClass();
        this.q.h(uVar, k0Var.f19593c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0284  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:152:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:186:0x0388  */
    /* JADX WARN: Code duplicated, block: B:188:0x038d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0492  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [int] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r5v29, types: [com.google.android.exoplayer2.trackselection.p] */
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
    public final void y(boolean z) {
        long j2;
        long jMax;
        long j3;
        boolean z2;
        long j4;
        long j5;
        long j6;
        g gVarC;
        long jMin;
        long j7;
        float f2;
        float f3;
        long jD;
        long jMin2;
        long j8;
        boolean z3;
        boolean z4 = false;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.u;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            if (iKeyAt >= this.O) {
                b bVar = (b) sparseArray.valueAt(i2);
                com.google.android.exoplayer2.source.dash.manifest.c cVar = this.H;
                int i3 = iKeyAt - this.O;
                bVar.u = cVar;
                bVar.v = i3;
                o oVar = bVar.f18276m;
                oVar.f18403h = z4;
                oVar.f18401f = cVar;
                Iterator it = oVar.f18400e.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < oVar.f18401f.f18337h) {
                        it.remove();
                    }
                }
                com.google.android.exoplayer2.source.chunk.g[] gVarArr = bVar.r;
                if (gVarArr != null) {
                    int length = gVarArr.length;
                    for (?? r10 = z4; r10 < length; r10++) {
                        k kVar = (k) gVarArr[r10].f18224e;
                        i[] iVarArr = kVar.f18309h;
                        try {
                            kVar.f18311j = cVar;
                            kVar.f18312k = i3;
                            long jD2 = cVar.d(i3);
                            ArrayList arrayListH = kVar.h();
                            for (?? r15 = z4; r15 < iVarArr.length; r15++) {
                                try {
                                    iVarArr[r15] = iVarArr[r15].a(jD2, (com.google.android.exoplayer2.source.dash.manifest.m) arrayListH.get(kVar.f18310i.f(r15)));
                                } catch (BehindLiveWindowException e2) {
                                    e = e2;
                                    kVar.f18313l = e;
                                }
                            }
                        } catch (BehindLiveWindowException e3) {
                            e = e3;
                        }
                        z4 = false;
                    }
                    z3 = true;
                    bVar.q.j(bVar);
                } else {
                    z3 = true;
                }
                bVar.w = cVar.b(i3).f18361d;
                for (l lVar : bVar.s) {
                    for (com.google.android.exoplayer2.source.dash.manifest.g gVar : bVar.w) {
                        if (gVar.a().equals(lVar.f18318e.a())) {
                            lVar.b(gVar, (cVar.f18333d && i3 == cVar.f18342m.size() + (-1)) ? z3 : false);
                            break;
                        }
                    }
                }
            }
            i2++;
            z4 = false;
        }
        com.google.android.exoplayer2.source.dash.manifest.h hVarB = this.H.b(0);
        int size = this.H.f18342m.size() - 1;
        com.google.android.exoplayer2.source.dash.manifest.h hVarB2 = this.H.b(size);
        long jD3 = this.H.d(size);
        long jD4 = com.google.android.exoplayer2.util.x.D(com.google.android.exoplayer2.util.x.s(this.L));
        long jD5 = this.H.d(0);
        long j9 = hVarB.b;
        List list = hVarB.f18360c;
        long jD6 = com.google.android.exoplayer2.util.x.D(j9);
        boolean zV = v(hVarB);
        long jMax2 = jD6;
        int i4 = 0;
        while (true) {
            long j10 = jD6;
            if (i4 >= list.size()) {
                j2 = 0;
                jMax = jMax2;
                break;
            }
            com.google.android.exoplayer2.source.dash.manifest.a aVar = (com.google.android.exoplayer2.source.dash.manifest.a) list.get(i4);
            j2 = 0;
            List list2 = aVar.f18324c;
            if ((!zV || aVar.b != 3) && !list2.isEmpty()) {
                g gVarC2 = ((com.google.android.exoplayer2.source.dash.manifest.m) list2.get(0)).c();
                if (gVarC2 == null || gVarC2.B(jD5, jD4) == 0) {
                    jMax = j10;
                    break;
                }
                jMax2 = Math.max(jMax2, gVarC2.b(gVarC2.f(jD5, jD4)) + j10);
            }
            i4++;
            jD6 = j10;
        }
        long j11 = hVarB2.b;
        List list3 = hVarB2.f18360c;
        long jD7 = com.google.android.exoplayer2.util.x.D(j11);
        boolean zV2 = v(hVarB2);
        long jMin3 = Long.MAX_VALUE;
        int i5 = 0;
        while (true) {
            if (i5 >= list3.size()) {
                j3 = jMin3;
                break;
            }
            com.google.android.exoplayer2.source.dash.manifest.a aVar2 = (com.google.android.exoplayer2.source.dash.manifest.a) list3.get(i5);
            boolean z5 = zV2;
            List list4 = aVar2.f18324c;
            if (z5) {
                j8 = jD7;
                if (aVar2.b == 3) {
                    continue;
                }
                i5++;
                zV2 = z5;
                jD7 = j8;
            } else {
                j8 = jD7;
            }
            if (list4.isEmpty()) {
                continue;
            } else {
                g gVarC3 = ((com.google.android.exoplayer2.source.dash.manifest.m) list4.get(0)).c();
                if (gVarC3 == null) {
                    j3 = j8 + jD3;
                    break;
                }
                long jB = gVarC3.B(jD3, jD4);
                if (jB == j2) {
                    j3 = j8;
                    break;
                } else {
                    long jF = (gVarC3.f(jD3, jD4) + jB) - 1;
                    jMin3 = Math.min(jMin3, gVarC3.e(jF, jD3) + gVarC3.b(jF) + j8);
                }
            }
            i5++;
            zV2 = z5;
            jD7 = j8;
        }
        if (!this.H.f18333d) {
            z2 = false;
            break;
        }
        int i6 = 0;
        while (true) {
            if (i6 >= list3.size()) {
                z2 = true;
                break;
            }
            g gVarC4 = ((com.google.android.exoplayer2.source.dash.manifest.m) ((com.google.android.exoplayer2.source.dash.manifest.a) list3.get(i6)).f18324c.get(0)).c();
            if (gVarC4 == null || gVarC4.z()) {
                z2 = false;
                break;
            }
            i6++;
        }
        if (z2) {
            long j12 = this.H.f18335f;
            if (j12 != -9223372036854775807L) {
                jMax = Math.max(jMax, j3 - com.google.android.exoplayer2.util.x.D(j12));
            }
        }
        long j13 = j3 - jMax;
        com.google.android.exoplayer2.source.dash.manifest.c cVar2 = this.H;
        if (cVar2.f18333d) {
            com.google.android.exoplayer2.util.c.i(cVar2.f18331a != -9223372036854775807L);
            long jD8 = (jD4 - com.google.android.exoplayer2.util.x.D(this.H.f18331a)) - jMax;
            long jO = com.google.android.exoplayer2.util.x.O(jD8);
            u0 u0Var = this.f18288h.f19914c;
            long j14 = u0Var.f19321c;
            if (j14 != -9223372036854775807L) {
                jMin = Math.min(jO, j14);
            } else {
                t0 t0Var = this.H.f18339j;
                if (t0Var != null) {
                    long j15 = t0Var.f18976c;
                    if (j15 != -9223372036854775807L) {
                        jMin = Math.min(jO, j15);
                    } else {
                        jMin = jO;
                    }
                } else {
                    jMin = jO;
                }
            }
            long jO2 = com.google.android.exoplayer2.util.x.O(jD8 - j13);
            if (jO2 < j2 && jMin > j2) {
                jO2 = j2;
            }
            j4 = -9223372036854775807L;
            long j16 = this.H.f18332c;
            if (j16 != -9223372036854775807L) {
                jO2 = Math.min(jO2 + j16, jO);
            }
            long j17 = jO2;
            long j18 = u0Var.b;
            if (j18 != -9223372036854775807L) {
                j17 = com.google.android.exoplayer2.util.x.j(j18, j17, jO);
            } else {
                t0 t0Var2 = this.H.f18339j;
                if (t0Var2 != null) {
                    long j19 = t0Var2.b;
                    if (j19 != -9223372036854775807L) {
                        j17 = com.google.android.exoplayer2.util.x.j(j19, j17, jO);
                    }
                }
            }
            long j20 = j17;
            long j21 = j20 > jMin ? j20 : jMin;
            long j22 = this.E.f19320a;
            if (j22 == -9223372036854775807L) {
                com.google.android.exoplayer2.source.dash.manifest.c cVar3 = this.H;
                t0 t0Var3 = cVar3.f18339j;
                if (t0Var3 != null) {
                    long j23 = t0Var3.f18975a;
                    if (j23 != -9223372036854775807L) {
                        j22 = j23;
                    } else {
                        j22 = cVar3.f18336g;
                        if (j22 == -9223372036854775807L) {
                            j22 = this.p;
                        }
                    }
                } else {
                    j22 = cVar3.f18336g;
                    if (j22 == -9223372036854775807L) {
                        j22 = this.p;
                    }
                }
            }
            if (j22 < j20) {
                j22 = j20;
            }
            if (j22 > j21) {
                j22 = com.google.android.exoplayer2.util.x.j(com.google.android.exoplayer2.util.x.O(jD8 - Math.min(5000000L, j13 / 2)), j20, j21);
            }
            long j24 = j22;
            float f4 = u0Var.f19322d;
            if (f4 == -3.4028235E38f) {
                t0 t0Var4 = this.H.f18339j;
                f4 = t0Var4 != null ? t0Var4.f18977d : -3.4028235E38f;
            }
            float f5 = u0Var.f19323e;
            if (f5 == -3.4028235E38f) {
                t0 t0Var5 = this.H.f18339j;
                f5 = t0Var5 != null ? t0Var5.f18978e : -3.4028235E38f;
            }
            if (f4 == -3.4028235E38f && f5 == -3.4028235E38f) {
                t0 t0Var6 = this.H.f18339j;
                j7 = 2;
                if (t0Var6 == null || t0Var6.f18975a == -9223372036854775807L) {
                    f3 = 1.0f;
                    f2 = 1.0f;
                }
                this.E = new u0(j24, j20, j21, f3, f2);
                long jO3 = com.google.android.exoplayer2.util.x.O(jMax) + this.H.f18331a;
                jD = jD8 - com.google.android.exoplayer2.util.x.D(this.E.f19320a);
                jMin2 = Math.min(5000000L, j13 / j7);
                if (jD < jMin2) {
                    j6 = jMin2;
                } else {
                    j6 = jD;
                }
                j5 = jO3;
            } else {
                j7 = 2;
            }
            f3 = f4;
            f2 = f5;
            this.E = new u0(j24, j20, j21, f3, f2);
            long jO4 = com.google.android.exoplayer2.util.x.O(jMax) + this.H.f18331a;
            jD = jD8 - com.google.android.exoplayer2.util.x.D(this.E.f19320a);
            jMin2 = Math.min(5000000L, j13 / j7);
            if (jD < jMin2) {
                j6 = jMin2;
            } else {
                j6 = jD;
            }
            j5 = jO4;
        } else {
            j4 = -9223372036854775807L;
            j5 = -9223372036854775807L;
            j6 = j2;
        }
        long jD9 = jMax - com.google.android.exoplayer2.util.x.D(hVarB.b);
        com.google.android.exoplayer2.source.dash.manifest.c cVar4 = this.H;
        p(new d(cVar4.f18331a, j5, this.L, this.O, jD9, j13, j6, cVar4, this.f18288h, cVar4.f18333d ? this.E : null));
        if (this.f18289i) {
            return;
        }
        Handler handler = this.D;
        c cVar5 = this.w;
        handler.removeCallbacks(cVar5);
        if (z2) {
            Handler handler2 = this.D;
            com.google.android.exoplayer2.source.dash.manifest.c cVar6 = this.H;
            long jS = com.google.android.exoplayer2.util.x.s(this.L);
            int size2 = cVar6.f18342m.size() - 1;
            com.google.android.exoplayer2.source.dash.manifest.h hVarB3 = cVar6.b(size2);
            long j25 = hVarB3.b;
            List list5 = hVarB3.f18360c;
            long jD10 = com.google.android.exoplayer2.util.x.D(j25);
            long jD11 = cVar6.d(size2);
            long jD12 = com.google.android.exoplayer2.util.x.D(jS);
            long jD13 = com.google.android.exoplayer2.util.x.D(cVar6.f18331a);
            long jD14 = com.google.android.exoplayer2.util.x.D(5000L);
            for (int i7 = 0; i7 < list5.size(); i7++) {
                List list6 = ((com.google.android.exoplayer2.source.dash.manifest.a) list5.get(i7)).f18324c;
                if (!list6.isEmpty() && (gVarC = ((com.google.android.exoplayer2.source.dash.manifest.m) list6.get(0)).c()) != null) {
                    long jG = (gVarC.g(jD11, jD12) + (jD13 + jD10)) - jD12;
                    if (jG < jD14 - 100000 || (jG > jD14 && jG < jD14 + 100000)) {
                        jD14 = jG;
                    }
                }
            }
            RoundingMode roundingMode = RoundingMode.CEILING;
            roundingMode.getClass();
            long j26 = jD14 / 1000;
            long j27 = jD14 - (1000 * j26);
            if (j27 != j2) {
                int i8 = ((int) ((jD14 ^ 1000) >> 63)) | 1;
                switch (com.google.common.math.c.f23111a[roundingMode.ordinal()]) {
                    case 1:
                        if (j27 != j2) {
                            kotlinx.io.a.C("mode was UNNECESSARY, but rounding was necessary");
                        }
                        break;
                    case 2:
                        break;
                    case 3:
                        if (i8 < 0) {
                            j26 += (long) i8;
                        }
                        break;
                    case 4:
                        j26 += (long) i8;
                        break;
                    case 5:
                        if (i8 > 0) {
                            j26 += (long) i8;
                        }
                        break;
                    case 6:
                    case 7:
                    case 8:
                        long jAbs = Math.abs(j27);
                        long jAbs2 = jAbs - (Math.abs(1000L) - jAbs);
                        if (jAbs2 == j2) {
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                        } else if (jAbs2 > j2) {
                            j26 += (long) i8;
                        }
                        break;
                    default:
                        kotlinx.io.a.a();
                        break;
                }
                return;
            }
            handler2.postDelayed(cVar5, j26);
        }
        if (this.I) {
            z();
            return;
        }
        if (z) {
            com.google.android.exoplayer2.source.dash.manifest.c cVar7 = this.H;
            if (cVar7.f18333d) {
                long j28 = cVar7.f18334e;
                if (j28 != j4) {
                    this.D.postDelayed(this.v, Math.max(j2, (this.J + (j28 == j2 ? 5000L : j28)) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    public final void z() {
        Uri uri;
        this.D.removeCallbacks(this.v);
        if (this.A.c()) {
            return;
        }
        if (this.A.d()) {
            this.I = true;
            return;
        }
        synchronized (this.t) {
            uri = this.F;
        }
        this.I = false;
        k0 k0Var = new k0(this.z, uri, 4, this.r);
        com.google.android.gms.auth.api.signin.internal.h hVar = this.s;
        this.n.getClass();
        this.A.f(k0Var, hVar, 3);
        this.q.p(new u(k0Var.b), k0Var.f19593c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}

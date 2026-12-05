package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.ImmutableList;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements r, o1 {
    public final d A;
    public final x1 B;
    public final in.swiggy.android.commonsui.ui.fragment.e C;
    public final in.swiggy.android.discovery.sheets.a D;
    public final long E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public boolean J;
    public int K;
    public boolean L;
    public final v1 M;
    public com.google.android.exoplayer2.source.j1 N;
    public k1 O;
    public z0 P;
    public AudioTrack Q;
    public Object R;
    public Surface S;
    public SurfaceHolder T;
    public com.google.android.exoplayer2.video.spherical.k U;
    public boolean V;
    public TextureView W;
    public int X;
    public int Y;
    public int Z;
    public final int a0;
    public final com.google.android.exoplayer2.trackselection.x b;
    public com.google.android.exoplayer2.audio.g b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k1 f17190c;
    public float c0;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17192e;
    public List e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f17193f;
    public final boolean f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e[] f17194g;
    public boolean g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.trackselection.n f17195h;
    public boolean h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.v f17196i;
    public l i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f17197j;
    public com.google.android.exoplayer2.video.u j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l0 f17198k;
    public z0 k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.k f17199l;
    public i1 l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet f17200m;
    public int m0;
    public final a2 n;
    public long n0;
    public final ArrayList o;
    public final boolean p;
    public final com.google.android.exoplayer2.source.g0 q;
    public final com.google.android.exoplayer2.analytics.v r;
    public final Looper s;
    public final com.google.android.exoplayer2.upstream.q t;
    public final long u;
    public final long v;
    public final com.google.android.exoplayer2.util.t w;
    public final b0 x;
    public final c0 y;
    public final androidx.camera.camera2.internal.u1 z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f17189a = new b2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f17191d = new androidx.camera.camera2.internal.compat.workaround.f();

    static {
        m0.a("goog.exo.exoplayer");
    }

    public e0(q qVar) {
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = com.google.android.exoplayer2.util.x.f19762e;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
            sb.append("Init ");
            sb.append(hexString);
            sb.append(" [ExoPlayerLib/2.17.0] [");
            sb.append(str);
            sb.append("]");
            LogInstrumentation.i("ExoPlayerImpl", sb.toString());
            Context context = qVar.f18102a;
            com.google.android.exoplayer2.util.t tVar = qVar.b;
            this.f17192e = context.getApplicationContext();
            qVar.f18108h.getClass();
            this.r = new com.google.android.exoplayer2.analytics.v(tVar);
            this.b0 = qVar.f18110j;
            this.X = qVar.f18111k;
            this.d0 = false;
            this.E = qVar.r;
            b0 b0Var = new b0(this);
            this.x = b0Var;
            this.y = new c0();
            Handler handler = new Handler(qVar.f18109i);
            e[] eVarArrE = ((k) qVar.f18103c.get()).e(handler, b0Var, b0Var, b0Var, b0Var);
            this.f17194g = eVarArrE;
            com.google.android.exoplayer2.util.c.i(eVarArrE.length > 0);
            this.f17195h = (com.google.android.exoplayer2.trackselection.n) qVar.f18105e.get();
            this.q = (com.google.android.exoplayer2.source.g0) qVar.f18104d.get();
            this.t = (com.google.android.exoplayer2.upstream.q) qVar.f18107g.get();
            this.p = qVar.f18112l;
            this.M = qVar.f18113m;
            this.u = qVar.n;
            this.v = qVar.o;
            Looper looper = qVar.f18109i;
            this.s = looper;
            this.w = tVar;
            this.f17193f = this;
            this.f17199l = new com.google.android.exoplayer2.util.k(looper, tVar, new t(this));
            this.f17200m = new CopyOnWriteArraySet();
            this.o = new ArrayList();
            this.N = new com.google.android.exoplayer2.source.h1();
            this.b = new com.google.android.exoplayer2.trackselection.x(new u1[eVarArrE.length], new com.google.android.exoplayer2.trackselection.p[eVarArrE.length], e2.b, null);
            this.n = new a2();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            for (int i2 = 0; i2 < 20; i2++) {
                int i3 = iArr[i2];
                com.google.android.exoplayer2.util.c.i(!false);
                sparseBooleanArray.append(i3, true);
            }
            this.f17195h.getClass();
            com.google.android.exoplayer2.util.c.i(!false);
            sparseBooleanArray.append(29, true);
            com.google.android.exoplayer2.util.c.i(!false);
            com.google.android.exoplayer2.util.g gVar = new com.google.android.exoplayer2.util.g(sparseBooleanArray);
            this.f17190c = new k1(gVar);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i4 = 0; i4 < gVar.f19712a.size(); i4++) {
                int iA = gVar.a(i4);
                com.google.android.exoplayer2.util.c.i(!false);
                sparseBooleanArray2.append(iA, true);
            }
            com.google.android.exoplayer2.util.c.i(!false);
            sparseBooleanArray2.append(4, true);
            com.google.android.exoplayer2.util.c.i(!false);
            sparseBooleanArray2.append(10, true);
            com.google.android.exoplayer2.util.c.i(!false);
            this.O = new k1(new com.google.android.exoplayer2.util.g(sparseBooleanArray2));
            this.f17196i = this.w.a(this.s, null);
            t tVar2 = new t(this);
            this.f17197j = tVar2;
            this.l0 = i1.i(this.b);
            this.r.j(this.f17193f, this.s);
            int i5 = com.google.android.exoplayer2.util.x.f19759a;
            this.f17198k = new l0(this.f17194g, this.f17195h, this.b, (j) qVar.f18106f.get(), this.t, this.F, this.G, this.r, this.M, qVar.p, qVar.q, this.s, this.w, tVar2, i5 < 31 ? new com.google.android.exoplayer2.analytics.x() : z.a());
            this.c0 = 1.0f;
            this.F = 0;
            z0 z0Var = z0.H;
            this.P = z0Var;
            this.k0 = z0Var;
            int iGenerateAudioSessionId = -1;
            this.m0 = -1;
            if (i5 < 21) {
                AudioTrack audioTrack = this.Q;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.Q.release();
                    this.Q = null;
                }
                if (this.Q == null) {
                    this.Q = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.a0 = this.Q.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) this.f17192e.getSystemService("audio");
                if (audioManager != null) {
                    iGenerateAudioSessionId = audioManager.generateAudioSessionId();
                }
                this.a0 = iGenerateAudioSessionId;
            }
            this.e0 = ImmutableList.m();
            this.f0 = true;
            W(this.r);
            com.google.android.exoplayer2.upstream.q qVar2 = this.t;
            Handler handler2 = new Handler(this.s);
            com.google.android.exoplayer2.analytics.v vVar = this.r;
            qVar2.getClass();
            vVar.getClass();
            com.google.android.exoplayer2.text.pgs.c cVar = qVar2.b;
            cVar.getClass();
            CopyOnWriteArrayList<com.google.android.exoplayer2.upstream.c> copyOnWriteArrayList = (CopyOnWriteArrayList) cVar.b;
            for (com.google.android.exoplayer2.upstream.c cVar2 : copyOnWriteArrayList) {
                if (cVar2.b == vVar) {
                    cVar2.f19493c = true;
                    copyOnWriteArrayList.remove(cVar2);
                }
            }
            copyOnWriteArrayList.add(new com.google.android.exoplayer2.upstream.c(handler2, vVar));
            this.f17200m.add(this.x);
            androidx.camera.camera2.internal.u1 u1Var = new androidx.camera.camera2.internal.u1(context, handler, this.x);
            this.z = u1Var;
            u1Var.x();
            d dVar = new d(context, handler, this.x);
            this.A = dVar;
            dVar.b(null);
            x1 x1Var = new x1(context, handler, this.x);
            this.B = x1Var;
            x1Var.c(com.google.android.exoplayer2.util.x.w(this.b0.f16974c));
            int i6 = 23;
            in.swiggy.android.commonsui.ui.fragment.e eVar = new in.swiggy.android.commonsui.ui.fragment.e(i6);
            this.C = eVar;
            in.swiggy.android.discovery.sheets.a aVar = new in.swiggy.android.discovery.sheets.a(i6);
            this.D = aVar;
            this.i0 = new l(0, x1Var.a(), x1Var.f19919d.getStreamMaxVolume(x1Var.f19921f));
            this.j0 = com.google.android.exoplayer2.video.u.f19905e;
            O0(1, 10, Integer.valueOf(this.a0));
            O0(2, 10, Integer.valueOf(this.a0));
            O0(1, 3, this.b0);
            O0(2, 4, Integer.valueOf(this.X));
            O0(2, 5, 0);
            O0(1, 9, Boolean.valueOf(this.d0));
            O0(2, 7, this.y);
            O0(6, 8, this.y);
        } finally {
            this.f17191d.k();
        }
    }

    public static long B0(i1 i1Var) {
        b2 b2Var = new b2();
        a2 a2Var = new a2();
        i1Var.f17848a.g(i1Var.b.f18409a, a2Var);
        long j2 = i1Var.f17849c;
        return j2 == -9223372036854775807L ? i1Var.f17848a.m(a2Var.f16859c, b2Var, 0L).f17104m : a2Var.f16861e + j2;
    }

    public static boolean H0(i1 i1Var) {
        return i1Var.f17851e == 3 && i1Var.f17858l && i1Var.f17859m == 0;
    }

    @Override // com.google.android.exoplayer2.o1
    public final c2 A() {
        Y0();
        return this.l0.f17848a;
    }

    public final int A0() {
        c2 c2VarA = A();
        if (c2VarA.p()) {
            return -1;
        }
        int iE0 = e0();
        Y0();
        int i2 = this.F;
        if (i2 == 1) {
            i2 = 0;
        }
        Y0();
        return c2VarA.k(iE0, i2, this.G);
    }

    @Override // com.google.android.exoplayer2.o1
    public final Looper B() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.o1
    public final com.google.android.exoplayer2.trackselection.w C() {
        Y0();
        return (com.google.android.exoplayer2.trackselection.g) this.f17195h.f19281d.get();
    }

    public final boolean C0() {
        return y0() != -1;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void D() {
        if (A().p() || e()) {
            return;
        }
        if (C0()) {
            int iY0 = y0();
            if (iY0 != -1) {
                F(iY0, -9223372036854775807L);
                return;
            }
            return;
        }
        if (F0() && E0()) {
            m();
        }
    }

    public final boolean D0() {
        return A0() != -1;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void E(TextureView textureView) {
        Y0();
        if (textureView == null) {
            S();
            return;
        }
        N0();
        this.W = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            LogInstrumentation.w("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            S0(null);
            K0(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            S0(surface);
            this.S = surface;
            K0(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final boolean E0() {
        c2 c2VarA = A();
        return !c2VarA.p() && c2VarA.m(e0(), this.f17189a, 0L).f17100i;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void F(int i2, long j2) {
        Y0();
        com.google.android.exoplayer2.analytics.v vVar = this.r;
        if (!vVar.f16925i) {
            com.google.android.exoplayer2.analytics.a aVarA = vVar.a();
            vVar.f16925i = true;
            vVar.i(aVarA, -1, new com.google.android.exoplayer2.analytics.d(aVarA, 1));
        }
        c2 c2Var = this.l0.f17848a;
        if (i2 < 0 || (!c2Var.p() && i2 >= c2Var.o())) {
            throw new IllegalSeekPositionException();
        }
        this.H++;
        if (!e()) {
            int i3 = Z() != 1 ? 2 : 1;
            int iE0 = e0();
            i1 i1VarI0 = I0(this.l0.g(i3), c2Var, J0(c2Var, i2, j2));
            this.f17198k.f17889h.a(3, new k0(c2Var, i2, com.google.android.exoplayer2.util.x.D(j2))).b();
            W0(i1VarI0, 0, 1, true, true, 1, w0(i1VarI0), iE0);
            return;
        }
        LogInstrumentation.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
        i0 i0Var = new i0(this.l0);
        i0Var.a(1);
        e0 e0Var = this.f17197j.f18974a;
        e0Var.f17196i.f19755a.post(new androidx.work.impl.utils.c(10, e0Var, i0Var));
    }

    public final boolean F0() {
        c2 c2VarA = A();
        return !c2VarA.p() && c2VarA.m(e0(), this.f17189a, 0L).a();
    }

    @Override // com.google.android.exoplayer2.o1
    public final void G(x0 x0Var) {
        List listSingletonList = Collections.singletonList(x0Var);
        Y0();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < listSingletonList.size(); i2++) {
            arrayList.add(this.q.a((x0) listSingletonList.get(i2)));
        }
        Q0(arrayList, true);
    }

    public final boolean G0() {
        c2 c2VarA = A();
        return !c2VarA.p() && c2VarA.m(e0(), this.f17189a, 0L).f17099h;
    }

    @Override // com.google.android.exoplayer2.o1
    public final boolean H() {
        Y0();
        return this.l0.f17858l;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void I(boolean z) {
        Y0();
        if (this.G != z) {
            this.G = z;
            com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
            vVar.getClass();
            com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
            uVarB.f19754a = vVar.f19755a.obtainMessage(12, z ? 1 : 0, 0);
            uVarB.b();
            x xVar = new x(z, 0);
            com.google.android.exoplayer2.util.k kVar = this.f17199l;
            kVar.c(9, xVar);
            U0();
            kVar.b();
        }
    }

    public final i1 I0(i1 i1Var, c2 c2Var, Pair pair) {
        com.google.android.exoplayer2.util.c.e(c2Var.p() || pair != null);
        c2 c2Var2 = i1Var.f17848a;
        i1 i1VarH = i1Var.h(c2Var);
        if (c2Var.p()) {
            com.google.android.exoplayer2.source.h0 h0Var = i1.t;
            long jD = com.google.android.exoplayer2.util.x.D(this.n0);
            i1 i1VarA = i1VarH.b(h0Var, jD, jD, jD, 0L, com.google.android.exoplayer2.source.m1.f18638d, this.b, ImmutableList.m()).a(h0Var);
            i1VarA.q = i1VarA.s;
            return i1VarA;
        }
        Object obj = i1VarH.b.f18409a;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        boolean zEquals = obj.equals(pair.first);
        com.google.android.exoplayer2.source.h0 h0Var2 = !zEquals ? new com.google.android.exoplayer2.source.h0(pair.first) : i1VarH.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jD2 = com.google.android.exoplayer2.util.x.D(V());
        if (!c2Var2.p()) {
            jD2 -= c2Var2.g(obj, this.n).f16861e;
        }
        if (!zEquals || jLongValue < jD2) {
            com.google.android.exoplayer2.source.h0 h0Var3 = h0Var2;
            com.google.android.exoplayer2.util.c.i(!h0Var3.a());
            i1 i1VarA2 = i1VarH.b(h0Var3, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? com.google.android.exoplayer2.source.m1.f18638d : i1VarH.f17854h, !zEquals ? this.b : i1VarH.f17855i, !zEquals ? ImmutableList.m() : i1VarH.f17856j).a(h0Var3);
            i1VarA2.q = jLongValue;
            return i1VarA2;
        }
        if (jLongValue != jD2) {
            com.google.android.exoplayer2.source.h0 h0Var4 = h0Var2;
            com.google.android.exoplayer2.util.c.i(!h0Var4.a());
            long jMax = Math.max(0L, i1VarH.r - (jLongValue - jD2));
            long j2 = i1VarH.q;
            if (i1VarH.f17857k.equals(i1VarH.b)) {
                j2 = jLongValue + jMax;
            }
            i1 i1VarB = i1VarH.b(h0Var4, jLongValue, jLongValue, jLongValue, jMax, i1VarH.f17854h, i1VarH.f17855i, i1VarH.f17856j);
            i1VarB.q = j2;
            return i1VarB;
        }
        int iB = c2Var.b(i1VarH.f17857k.f18409a);
        if (iB != -1 && c2Var.f(iB, this.n, false).f16859c == c2Var.g(h0Var2.f18409a, this.n).f16859c) {
            return i1VarH;
        }
        c2Var.g(h0Var2.f18409a, this.n);
        boolean zA = h0Var2.a();
        a2 a2Var = this.n;
        long jA = zA ? a2Var.a(h0Var2.b, h0Var2.f18410c) : a2Var.f16860d;
        com.google.android.exoplayer2.source.h0 h0Var5 = h0Var2;
        i1 i1VarA3 = i1VarH.b(h0Var5, i1VarH.s, i1VarH.s, i1VarH.f17850d, jA - i1VarH.s, i1VarH.f17854h, i1VarH.f17855i, i1VarH.f17856j).a(h0Var5);
        i1VarA3.q = jA;
        return i1VarA3;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void J(boolean z) {
        Y0();
        this.A.d(1, H());
        T0(z, null);
        this.e0 = ImmutableList.m();
    }

    public final Pair J0(c2 c2Var, int i2, long j2) {
        if (c2Var.p()) {
            this.m0 = i2;
            if (j2 == -9223372036854775807L) {
                j2 = 0;
            }
            this.n0 = j2;
            return null;
        }
        if (i2 == -1 || i2 >= c2Var.o()) {
            i2 = c2Var.a(this.G);
            j2 = com.google.android.exoplayer2.util.x.O(c2Var.m(i2, this.f17189a, 0L).f17104m);
        }
        return c2Var.i(this.f17189a, this.n, i2, com.google.android.exoplayer2.util.x.D(j2));
    }

    @Override // com.google.android.exoplayer2.o1
    public final x0 K(int i2) {
        return A().m(i2, this.f17189a, 0L).f17094c;
    }

    public final void K0(final int i2, final int i3) {
        if (i2 == this.Y && i3 == this.Z) {
            return;
        }
        this.Y = i2;
        this.Z = i3;
        this.f17199l.f(24, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.w
            @Override // com.google.android.exoplayer2.util.h
            public final void invoke(Object obj) {
                ((m1) obj).onSurfaceSizeChanged(i2, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.o1
    public final int L() {
        Y0();
        if (this.l0.f17848a.p()) {
            return 0;
        }
        i1 i1Var = this.l0;
        return i1Var.f17848a.b(i1Var.b.f18409a);
    }

    public final void L0(int i2, int i3) {
        Y0();
        i1 i1VarM0 = M0(i2, Math.min(i3, this.o.size()));
        W0(i1VarM0, 0, 1, false, !i1VarM0.b.f18409a.equals(this.l0.b.f18409a), 4, w0(i1VarM0), -1);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void M(TextureView textureView) {
        Y0();
        if (textureView == null || textureView != this.W) {
            return;
        }
        S();
    }

    public final i1 M0(int i2, int i3) {
        ArrayList arrayList = this.o;
        com.google.android.exoplayer2.util.c.e(i2 >= 0 && i3 >= i2 && i3 <= arrayList.size());
        int iE0 = e0();
        c2 c2VarA = A();
        int size = arrayList.size();
        this.H++;
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            arrayList.remove(i4);
        }
        com.google.android.exoplayer2.source.j1 j1VarA = this.N.a(i2, i3);
        this.N = j1VarA;
        s1 s1Var = new s1(arrayList, j1VarA);
        i1 i1VarI0 = I0(this.l0, s1Var, z0(c2VarA, s1Var));
        int i5 = i1VarI0.f17851e;
        if (i5 != 1 && i5 != 4 && i2 < i3 && i3 == size && iE0 >= i1VarI0.f17848a.o()) {
            i1VarI0 = i1VarI0.g(4);
        }
        com.google.android.exoplayer2.source.j1 j1Var = this.N;
        com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
        vVar.getClass();
        com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
        uVarB.f19754a = vVar.f19755a.obtainMessage(20, i2, i3, j1Var);
        uVarB.b();
        return i1VarI0;
    }

    @Override // com.google.android.exoplayer2.o1
    public final com.google.android.exoplayer2.video.u N() {
        Y0();
        return this.j0;
    }

    public final void N0() {
        com.google.android.exoplayer2.video.spherical.k kVar = this.U;
        b0 b0Var = this.x;
        if (kVar != null) {
            r1 r1VarV0 = v0(this.y);
            com.google.android.exoplayer2.util.c.i(!r1VarV0.f18131j);
            r1VarV0.f18126e = 10000;
            com.google.android.exoplayer2.util.c.i(!r1VarV0.f18131j);
            r1VarV0.f18127f = null;
            r1VarV0.c();
            this.U.f19888a.remove(b0Var);
            this.U = null;
        }
        TextureView textureView = this.W;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != b0Var) {
                LogInstrumentation.w("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.W.setSurfaceTextureListener(null);
            }
            this.W = null;
        }
        SurfaceHolder surfaceHolder = this.T;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(b0Var);
            this.T = null;
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final float O() {
        Y0();
        return this.c0;
    }

    public final void O0(int i2, int i3, Object obj) {
        for (e eVar : this.f17194g) {
            if (eVar.f17178a == i2) {
                r1 r1VarV0 = v0(eVar);
                com.google.android.exoplayer2.util.c.i(!r1VarV0.f18131j);
                r1VarV0.f18126e = i3;
                com.google.android.exoplayer2.util.c.i(!r1VarV0.f18131j);
                r1VarV0.f18127f = obj;
                r1VarV0.c();
            }
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final int P() {
        Y0();
        if (e()) {
            return this.l0.b.f18410c;
        }
        return -1;
    }

    public final void P0(List list) {
        Y0();
        Q0(list, true);
    }

    @Override // com.google.android.exoplayer2.r
    public final void Q(com.google.android.exoplayer2.analytics.c cVar) {
        this.r.f16922f.d(cVar);
    }

    public final void Q0(List list, boolean z) {
        Y0();
        int iX0 = x0();
        long jQ0 = q0();
        this.H++;
        ArrayList arrayList = this.o;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i2 = size - 1; i2 >= 0; i2--) {
                arrayList.remove(i2);
            }
            this.N = this.N.a(0, size);
        }
        ArrayList arrayListS0 = s0(0, list);
        s1 s1Var = new s1(arrayList, this.N);
        boolean zP = s1Var.p();
        int i3 = s1Var.f18137d;
        if (!zP && -1 >= i3) {
            throw new IllegalSeekPositionException();
        }
        if (z) {
            iX0 = s1Var.a(this.G);
            jQ0 = -9223372036854775807L;
        }
        int i4 = iX0;
        i1 i1VarI0 = I0(this.l0, s1Var, J0(s1Var, i4, jQ0));
        int i5 = i1VarI0.f17851e;
        if (i4 != -1 && i5 != 1) {
            i5 = (s1Var.p() || i4 >= i3) ? 4 : 2;
        }
        i1 i1VarG = i1VarI0.g(i5);
        this.f17198k.f17889h.a(17, new g0(arrayListS0, this.N, i4, com.google.android.exoplayer2.util.x.D(jQ0))).b();
        W0(i1VarG, 0, 1, false, (this.l0.b.f18409a.equals(i1VarG.b.f18409a) || this.l0.f17848a.p()) ? false : true, 4, w0(i1VarG), -1);
    }

    @Override // com.google.android.exoplayer2.r
    public final void R(boolean z) {
        Y0();
        if (this.h0) {
            return;
        }
        com.google.android.exoplayer2.audio.g gVar = this.b0;
        com.google.android.exoplayer2.audio.g gVar2 = com.google.android.exoplayer2.audio.g.f16972g;
        boolean zA = com.google.android.exoplayer2.util.x.a(gVar, gVar2);
        int i2 = 1;
        com.google.android.exoplayer2.util.k kVar = this.f17199l;
        if (!zA) {
            this.b0 = gVar2;
            O0(1, 3, gVar2);
            this.B.c(com.google.android.exoplayer2.util.x.w(1));
            kVar.c(20, new coil.request.f(11));
        }
        if (!z) {
            gVar2 = null;
        }
        d dVar = this.A;
        dVar.b(gVar2);
        boolean zH = H();
        int iD = dVar.d(Z(), zH);
        if (zH && iD != 1) {
            i2 = 2;
        }
        V0(iD, i2, zH);
        kVar.b();
    }

    public final void R0(SurfaceHolder surfaceHolder) {
        this.V = false;
        this.T = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.T.getSurface();
        if (surface == null || !surface.isValid()) {
            K0(0, 0);
        } else {
            Rect surfaceFrame = this.T.getSurfaceFrame();
            K0(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final void S() {
        Y0();
        N0();
        S0(null);
        K0(0, 0);
    }

    public final void S0(Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        e[] eVarArr = this.f17194g;
        int length = eVarArr.length;
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= length) {
                break;
            }
            e eVar = eVarArr[i2];
            if (eVar.f17178a == 2) {
                r1 r1VarV0 = v0(eVar);
                com.google.android.exoplayer2.util.c.i(!r1VarV0.f18131j);
                r1VarV0.f18126e = 1;
                com.google.android.exoplayer2.util.c.i(true ^ r1VarV0.f18131j);
                r1VarV0.f18127f = obj;
                r1VarV0.c();
                arrayList.add(r1VarV0);
            }
            i2++;
        }
        Object obj2 = this.R;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((r1) it.next()).a(this.E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z = false;
            Object obj3 = this.R;
            Surface surface = this.S;
            if (obj3 == surface) {
                surface.release();
                this.S = null;
            }
        }
        this.R = obj;
        if (z) {
            T0(false, new ExoPlaybackException(2, new ExoTimeoutException("Detaching surface timed out."), 1003));
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final void T(float f2) {
        Y0();
        final float fH = com.google.android.exoplayer2.util.x.h(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        if (this.c0 == fH) {
            return;
        }
        this.c0 = fH;
        O0(1, 2, Float.valueOf(this.A.f17127g * fH));
        this.f17199l.f(22, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.u
            @Override // com.google.android.exoplayer2.util.h
            public final void invoke(Object obj) {
                ((m1) obj).onVolumeChanged(fH);
            }
        });
    }

    public final void T0(boolean z, ExoPlaybackException exoPlaybackException) {
        i1 i1VarA;
        if (z) {
            i1VarA = M0(0, this.o.size()).e(null);
        } else {
            i1 i1Var = this.l0;
            i1VarA = i1Var.a(i1Var.b);
            i1VarA.q = i1VarA.s;
            i1VarA.r = 0L;
        }
        i1 i1VarG = i1VarA.g(1);
        if (exoPlaybackException != null) {
            i1VarG = i1VarG.e(exoPlaybackException);
        }
        i1 i1Var2 = i1VarG;
        this.H++;
        com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
        vVar.getClass();
        com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
        uVarB.f19754a = vVar.f19755a.obtainMessage(6);
        uVarB.b();
        W0(i1Var2, 0, 1, false, i1Var2.f17848a.p() && !this.l0.f17848a.p(), 4, w0(i1Var2), -1);
    }

    @Override // com.google.android.exoplayer2.o1
    public final long U() {
        Y0();
        return this.v;
    }

    public final void U0() {
        k1 k1Var = this.O;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        e0 e0Var = this.f17193f;
        boolean zE = e0Var.e();
        boolean zG0 = e0Var.G0();
        boolean zD0 = e0Var.D0();
        boolean zC0 = e0Var.C0();
        boolean zF0 = e0Var.F0();
        boolean zE0 = e0Var.E0();
        boolean zP = e0Var.A().p();
        in.swiggy.android.mvvm.home.e1 e1Var = new in.swiggy.android.mvvm.home.e1(21);
        androidx.appcompat.app.t0 t0Var = (androidx.appcompat.app.t0) e1Var.f57568a;
        com.google.android.exoplayer2.util.g gVar = this.f17190c.f17880a;
        t0Var.getClass();
        boolean z = false;
        for (int i3 = 0; i3 < gVar.f19712a.size(); i3++) {
            t0Var.a(gVar.a(i3));
        }
        boolean z2 = !zE;
        e1Var.p(4, z2);
        e1Var.p(5, zG0 && !zE);
        e1Var.p(6, zD0 && !zE);
        e1Var.p(7, !zP && (zD0 || !zF0 || zG0) && !zE);
        e1Var.p(8, zC0 && !zE);
        e1Var.p(9, !zP && (zC0 || (zF0 && zE0)) && !zE);
        e1Var.p(10, z2);
        e1Var.p(11, zG0 && !zE);
        if (zG0 && !zE) {
            z = true;
        }
        e1Var.p(12, z);
        k1 k1Var2 = new k1(t0Var.c());
        this.O = k1Var2;
        if (k1Var2.equals(k1Var)) {
            return;
        }
        this.f17199l.c(13, new t(this));
    }

    @Override // com.google.android.exoplayer2.o1
    public final long V() {
        Y0();
        if (!e()) {
            return q0();
        }
        i1 i1Var = this.l0;
        c2 c2Var = i1Var.f17848a;
        Object obj = i1Var.b.f18409a;
        a2 a2Var = this.n;
        c2Var.g(obj, a2Var);
        i1 i1Var2 = this.l0;
        if (i1Var2.f17849c == -9223372036854775807L) {
            return com.google.android.exoplayer2.util.x.O(i1Var2.f17848a.m(e0(), this.f17189a, 0L).f17104m);
        }
        return com.google.android.exoplayer2.util.x.O(this.l0.f17849c) + com.google.android.exoplayer2.util.x.O(a2Var.f16861e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void V0(int i2, int i3, boolean z) {
        int i4 = 0;
        ?? r4 = (!z || i2 == -1) ? 0 : 1;
        if (r4 != 0 && i2 != 1) {
            i4 = 1;
        }
        i1 i1Var = this.l0;
        if (i1Var.f17858l == r4 && i1Var.f17859m == i4) {
            return;
        }
        this.H++;
        i1 i1VarD = i1Var.d(i4, r4);
        com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
        vVar.getClass();
        com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
        uVarB.f19754a = vVar.f19755a.obtainMessage(1, r4, i4);
        uVarB.b();
        W0(i1VarD, 0, i3, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void W(m1 m1Var) {
        m1Var.getClass();
        this.f17199l.a(m1Var);
    }

    public final void W0(final i1 i1Var, final int i2, final int i3, boolean z, boolean z2, int i4, long j2, int i5) {
        int i6;
        Pair pair;
        int i7;
        x0 x0Var;
        int i8;
        Object obj;
        x0 x0Var2;
        Object obj2;
        int i9;
        long j3;
        long j4;
        long jB0;
        long jB1;
        Object obj3;
        x0 x0Var3;
        Object obj4;
        int i10;
        i1 i1Var2 = this.l0;
        this.l0 = i1Var;
        boolean zEquals = i1Var2.f17848a.equals(i1Var.f17848a);
        b2 b2Var = this.f17189a;
        a2 a2Var = this.n;
        c2 c2Var = i1Var2.f17848a;
        com.google.android.exoplayer2.source.h0 h0Var = i1Var2.b;
        c2 c2Var2 = i1Var.f17848a;
        com.google.android.exoplayer2.source.h0 h0Var2 = i1Var.b;
        final int i11 = 0;
        if (c2Var2.p() && c2Var.p()) {
            pair = new Pair(Boolean.FALSE, -1);
            i6 = 3;
        } else {
            i6 = 3;
            if (c2Var2.p() != c2Var.p()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (c2Var.m(c2Var.g(h0Var.f18409a, a2Var).f16859c, b2Var, 0L).f17093a.equals(c2Var2.m(c2Var2.g(h0Var2.f18409a, a2Var).f16859c, b2Var, 0L).f17093a)) {
                pair = (z2 && i4 == 0 && h0Var.f18411d < h0Var2.f18411d) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, -1);
            } else {
                if (z2 && i4 == 0) {
                    i7 = 1;
                } else if (z2 && i4 == 1) {
                    i7 = 2;
                } else {
                    if (zEquals) {
                        kotlinx.io.a.z();
                        return;
                    }
                    i7 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        z0 z0VarU0 = this.P;
        if (zBooleanValue) {
            x0Var = i1Var.f17848a.p() ? null : i1Var.f17848a.m(i1Var.f17848a.g(i1Var.b.f18409a, this.n).f16859c, this.f17189a, 0L).f17094c;
            this.k0 = z0.H;
        } else {
            x0Var = null;
        }
        if (zBooleanValue || !i1Var2.f17856j.equals(i1Var.f17856j)) {
            y0 y0VarA = this.k0.a();
            List list = i1Var.f17856j;
            for (int i12 = 0; i12 < list.size(); i12++) {
                Metadata metadata = (Metadata) list.get(i12);
                int i13 = 0;
                while (true) {
                    Metadata.Entry[] entryArr = metadata.f17953a;
                    if (i13 < entryArr.length) {
                        entryArr[i13].k0(y0VarA);
                        i13++;
                    }
                }
            }
            this.k0 = new z0(y0VarA);
            z0VarU0 = u0();
        }
        boolean zEquals2 = z0VarU0.equals(this.P);
        this.P = z0VarU0;
        boolean z3 = i1Var2.f17858l != i1Var.f17858l;
        boolean z4 = i1Var2.f17851e != i1Var.f17851e;
        if (z4 || z3) {
            X0();
        }
        boolean z5 = i1Var2.f17853g != i1Var.f17853g;
        if (!i1Var2.f17848a.equals(i1Var.f17848a)) {
            this.f17199l.c(0, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.y
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj5) {
                    m1 m1Var = (m1) obj5;
                    switch (i11) {
                        case 0:
                            m1Var.onTimelineChanged(i1Var.f17848a, i2);
                            break;
                        default:
                            m1Var.onPlayWhenReadyChanged(i1Var.f17858l, i2);
                            break;
                    }
                }
            });
        }
        if (z2) {
            a2 a2Var2 = new a2();
            if (i1Var2.f17848a.p()) {
                i8 = i5;
                obj = null;
                x0Var2 = null;
                obj2 = null;
                i9 = -1;
            } else {
                Object obj5 = i1Var2.b.f18409a;
                i1Var2.f17848a.g(obj5, a2Var2);
                int i14 = a2Var2.f16859c;
                int iB = i1Var2.f17848a.b(obj5);
                obj = i1Var2.f17848a.m(i14, this.f17189a, 0L).f17093a;
                x0Var2 = this.f17189a.f17094c;
                obj2 = obj5;
                i8 = i14;
                i9 = iB;
            }
            com.google.android.exoplayer2.source.h0 h0Var3 = i1Var2.b;
            if (i4 == 0) {
                boolean zA = h0Var3.a();
                com.google.android.exoplayer2.source.h0 h0Var4 = i1Var2.b;
                if (zA) {
                    jB0 = a2Var2.a(h0Var4.b, h0Var4.f18410c);
                    jB1 = B0(i1Var2);
                } else {
                    if (h0Var4.f18412e != -1) {
                        jB0 = B0(this.l0);
                    } else {
                        j3 = a2Var2.f16861e;
                        j4 = a2Var2.f16860d;
                        jB0 = j3 + j4;
                    }
                    jB1 = jB0;
                }
            } else if (h0Var3.a()) {
                jB0 = i1Var2.s;
                jB1 = B0(i1Var2);
            } else {
                j3 = a2Var2.f16861e;
                j4 = i1Var2.s;
                jB0 = j3 + j4;
                jB1 = jB0;
            }
            long jO = com.google.android.exoplayer2.util.x.O(jB0);
            long jO2 = com.google.android.exoplayer2.util.x.O(jB1);
            com.google.android.exoplayer2.source.h0 h0Var5 = i1Var2.b;
            n1 n1Var = new n1(obj, i8, x0Var2, obj2, i9, jO, jO2, h0Var5.b, h0Var5.f18410c);
            b2 b2Var2 = this.f17189a;
            int iE0 = e0();
            if (this.l0.f17848a.p()) {
                obj3 = null;
                x0Var3 = null;
                obj4 = null;
                i10 = -1;
            } else {
                i1 i1Var3 = this.l0;
                Object obj6 = i1Var3.b.f18409a;
                i1Var3.f17848a.g(obj6, this.n);
                int iB2 = this.l0.f17848a.b(obj6);
                Object obj7 = this.l0.f17848a.m(iE0, b2Var2, 0L).f17093a;
                x0Var3 = b2Var2.f17094c;
                i10 = iB2;
                obj4 = obj6;
                obj3 = obj7;
            }
            long jO3 = com.google.android.exoplayer2.util.x.O(j2);
            long jO4 = this.l0.b.a() ? com.google.android.exoplayer2.util.x.O(B0(this.l0)) : jO3;
            com.google.android.exoplayer2.source.h0 h0Var6 = this.l0.b;
            this.f17199l.c(11, new androidx.camera.camera2.internal.r0(n1Var, new n1(obj3, iE0, x0Var3, obj4, i10, jO3, jO4, h0Var6.b, h0Var6.f18410c), i4));
        } else {
            zBooleanValue = zBooleanValue;
            z3 = z3;
            zEquals2 = zEquals2;
        }
        if (zBooleanValue) {
            this.f17199l.c(1, new androidx.camera.camera2.internal.s0(x0Var, iIntValue, 1));
        }
        if (i1Var2.f17852f != i1Var.f17852f) {
            final int i15 = 0;
            this.f17199l.c(10, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj8) {
                    int i16 = i15;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj8;
                    switch (i16) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
            if (i1Var.f17852f != null) {
                final int i16 = 1;
                this.f17199l.c(10, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj8) {
                        int i17 = i16;
                        i1 i1Var4 = i1Var;
                        m1 m1Var = (m1) obj8;
                        switch (i17) {
                            case 0:
                                m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                                break;
                            case 1:
                                m1Var.onPlayerError(i1Var4.f17852f);
                                break;
                            case 2:
                                m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                                break;
                            case 3:
                                m1Var.onLoadingChanged(i1Var4.f17853g);
                                m1Var.onIsLoadingChanged(i1Var4.f17853g);
                                break;
                            case 4:
                                m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                                break;
                            case 5:
                                m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                                break;
                            case 6:
                                m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                                break;
                            case 7:
                                m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                                break;
                            default:
                                m1Var.onPlaybackParametersChanged(i1Var4.n);
                                break;
                        }
                    }
                });
            }
        }
        com.google.android.exoplayer2.trackselection.x xVar = i1Var2.f17855i;
        com.google.android.exoplayer2.trackselection.x xVar2 = i1Var.f17855i;
        if (xVar != xVar2) {
            com.google.android.exoplayer2.trackselection.n nVar = this.f17195h;
            Object obj8 = xVar2.f19317e;
            nVar.getClass();
            com.google.android.exoplayer2.trackselection.s sVar = new com.google.android.exoplayer2.trackselection.s(i1Var.f17855i.f19315c);
            com.google.android.exoplayer2.util.k kVar = this.f17199l;
            androidx.camera.camera2.interop.d dVar = new androidx.camera.camera2.interop.d(15, i1Var, sVar);
            final int i17 = 2;
            kVar.c(2, dVar);
            this.f17199l.c(2, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i18 = i17;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i18) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.f17199l.c(14, new androidx.camera.core.b0(this.P, 16));
        }
        if (z5) {
            final int i18 = i6;
            this.f17199l.c(i18, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i19 = i18;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i19) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        final int i19 = 4;
        if (z4 || z3) {
            this.f17199l.c(-1, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i110 = i19;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i110) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        final int i20 = 5;
        if (z4) {
            this.f17199l.c(4, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i110 = i20;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i110) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        if (z3) {
            final int i21 = 1;
            this.f17199l.c(5, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.y
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    m1 m1Var = (m1) obj9;
                    switch (i21) {
                        case 0:
                            m1Var.onTimelineChanged(i1Var.f17848a, i3);
                            break;
                        default:
                            m1Var.onPlayWhenReadyChanged(i1Var.f17858l, i3);
                            break;
                    }
                }
            });
        }
        if (i1Var2.f17859m != i1Var.f17859m) {
            final int i22 = 6;
            this.f17199l.c(6, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i110 = i22;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i110) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        if (H0(i1Var2) != H0(i1Var)) {
            final int i23 = 7;
            this.f17199l.c(7, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i110 = i23;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i110) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        int i24 = 12;
        if (!i1Var2.n.equals(i1Var.n)) {
            final int i25 = 8;
            this.f17199l.c(12, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.h
                public final void invoke(Object obj9) {
                    int i110 = i25;
                    i1 i1Var4 = i1Var;
                    m1 m1Var = (m1) obj9;
                    switch (i110) {
                        case 0:
                            m1Var.onPlayerErrorChanged(i1Var4.f17852f);
                            break;
                        case 1:
                            m1Var.onPlayerError(i1Var4.f17852f);
                            break;
                        case 2:
                            m1Var.onTracksInfoChanged(i1Var4.f17855i.f19316d);
                            break;
                        case 3:
                            m1Var.onLoadingChanged(i1Var4.f17853g);
                            m1Var.onIsLoadingChanged(i1Var4.f17853g);
                            break;
                        case 4:
                            m1Var.onPlayerStateChanged(i1Var4.f17858l, i1Var4.f17851e);
                            break;
                        case 5:
                            m1Var.onPlaybackStateChanged(i1Var4.f17851e);
                            break;
                        case 6:
                            m1Var.onPlaybackSuppressionReasonChanged(i1Var4.f17859m);
                            break;
                        case 7:
                            m1Var.onIsPlayingChanged(e0.H0(i1Var4));
                            break;
                        default:
                            m1Var.onPlaybackParametersChanged(i1Var4.n);
                            break;
                    }
                }
            });
        }
        if (z) {
            this.f17199l.c(-1, new coil.request.f(i24));
        }
        U0();
        this.f17199l.b();
        if (i1Var2.o != i1Var.o) {
            Iterator it = this.f17200m.iterator();
            while (it.hasNext()) {
                ((b0) it.next()).getClass();
            }
        }
        if (i1Var2.p != i1Var.p) {
            Iterator it2 = this.f17200m.iterator();
            while (it2.hasNext()) {
                ((b0) it2.next()).f17084a.X0();
            }
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final long X() {
        Y0();
        if (!e()) {
            return l0();
        }
        i1 i1Var = this.l0;
        return i1Var.f17857k.equals(i1Var.b) ? com.google.android.exoplayer2.util.x.O(this.l0.q) : getDuration();
    }

    public final void X0() {
        int iZ = Z();
        in.swiggy.android.discovery.sheets.a aVar = this.D;
        in.swiggy.android.commonsui.ui.fragment.e eVar = this.C;
        if (iZ != 1) {
            if (iZ == 2 || iZ == 3) {
                Y0();
                boolean z = this.l0.p;
                H();
                eVar.getClass();
                H();
                aVar.getClass();
                return;
            }
            if (iZ != 4) {
                kotlinx.io.a.z();
                return;
            }
        }
        eVar.getClass();
        aVar.getClass();
    }

    @Override // com.google.android.exoplayer2.o1
    public final void Y(com.google.android.exoplayer2.trackselection.w wVar) {
        Y0();
        com.google.android.exoplayer2.trackselection.n nVar = this.f17195h;
        nVar.getClass();
        AtomicReference atomicReference = nVar.f19281d;
        if (wVar.equals((com.google.android.exoplayer2.trackselection.g) atomicReference.get())) {
            return;
        }
        if (wVar instanceof com.google.android.exoplayer2.trackselection.g) {
            nVar.f((com.google.android.exoplayer2.trackselection.g) wVar);
        }
        com.google.android.exoplayer2.trackselection.h hVar = new com.google.android.exoplayer2.trackselection.h((com.google.android.exoplayer2.trackselection.g) atomicReference.get());
        hVar.b(wVar);
        nVar.f(new com.google.android.exoplayer2.trackselection.g(hVar));
        this.f17199l.f(19, new androidx.camera.core.b0(wVar, 17));
    }

    public final void Y0() {
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f17191d;
        synchronized (fVar) {
            boolean z = false;
            while (!fVar.f1037a) {
                try {
                    fVar.wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.s.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.s.getThread().getName();
            int i2 = com.google.android.exoplayer2.util.x.f19759a;
            Locale locale = Locale.US;
            String strQ = androidx.camera.camera2.internal.l.q("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            if (this.f0) {
                defpackage.e.f(strQ);
            } else {
                com.google.android.exoplayer2.util.b.r("ExoPlayerImpl", strQ, this.g0 ? null : new IllegalStateException());
                this.g0 = true;
            }
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final int Z() {
        Y0();
        return this.l0.f17851e;
    }

    @Override // com.google.android.exoplayer2.o1
    public final j1 a() {
        Y0();
        return this.l0.n;
    }

    @Override // com.google.android.exoplayer2.o1
    public final boolean a0() {
        if (Z() != 3 || !H()) {
            return false;
        }
        Y0();
        return this.l0.f17859m == 0;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void b() {
        Y0();
        boolean zH = H();
        int iD = this.A.d(2, zH);
        V0(iD, (!zH || iD == 1) ? 1 : 2, zH);
        i1 i1Var = this.l0;
        if (i1Var.f17851e != 1) {
            return;
        }
        i1 i1VarE = i1Var.e(null);
        i1 i1VarG = i1VarE.g(i1VarE.f17848a.p() ? 4 : 2);
        this.H++;
        com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
        vVar.getClass();
        com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
        uVarB.f19754a = vVar.f19755a.obtainMessage(0);
        uVarB.b();
        W0(i1VarG, 1, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.r
    public final void b0() {
        Y0();
        if (!this.L) {
            this.L = true;
            l0 l0Var = this.f17198k;
            synchronized (l0Var) {
                if (!l0Var.y && l0Var.f17890i.isAlive()) {
                    com.google.android.exoplayer2.util.v vVar = l0Var.f17889h;
                    vVar.getClass();
                    com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
                    uVarB.f19754a = vVar.f19755a.obtainMessage(13, 1, 0);
                    uVarB.b();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final void c(j1 j1Var) {
        Y0();
        if (this.l0.n.equals(j1Var)) {
            return;
        }
        i1 i1VarF = this.l0.f(j1Var);
        this.H++;
        this.f17198k.f17889h.a(4, j1Var).b();
        W0(i1VarF, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void d(Surface surface) {
        Y0();
        N0();
        S0(surface);
        int i2 = surface == null ? 0 : -1;
        K0(i2, i2);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void d0() {
        v(true);
    }

    @Override // com.google.android.exoplayer2.o1
    public final boolean e() {
        Y0();
        return this.l0.b.a();
    }

    @Override // com.google.android.exoplayer2.o1
    public final int e0() {
        Y0();
        int iX0 = x0();
        if (iX0 == -1) {
            return 0;
        }
        return iX0;
    }

    @Override // com.google.android.exoplayer2.o1
    public final long f() {
        Y0();
        return com.google.android.exoplayer2.util.x.O(this.l0.r);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void f0(int i2) {
        Y0();
        if (this.F != i2) {
            this.F = i2;
            com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
            vVar.getClass();
            com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
            uVarB.f19754a = vVar.f19755a.obtainMessage(11, i2, 0);
            uVarB.b();
            v vVar2 = new v(i2, 0);
            com.google.android.exoplayer2.util.k kVar = this.f17199l;
            kVar.c(8, vVar2);
            U0();
            kVar.b();
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final void g() {
        L0(0, Integer.MAX_VALUE);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void g0(SurfaceView surfaceView) {
        Y0();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        Y0();
        if (holder == null || holder != this.T) {
            return;
        }
        S();
    }

    @Override // com.google.android.exoplayer2.o1
    public final long getDuration() {
        Y0();
        if (!e()) {
            c2 c2VarA = A();
            if (c2VarA.p()) {
                return -9223372036854775807L;
            }
            return com.google.android.exoplayer2.util.x.O(c2VarA.m(e0(), this.f17189a, 0L).n);
        }
        i1 i1Var = this.l0;
        com.google.android.exoplayer2.source.h0 h0Var = i1Var.b;
        c2 c2Var = i1Var.f17848a;
        Object obj = h0Var.f18409a;
        a2 a2Var = this.n;
        c2Var.g(obj, a2Var);
        return com.google.android.exoplayer2.util.x.O(a2Var.a(h0Var.b, h0Var.f18410c));
    }

    @Override // com.google.android.exoplayer2.o1
    public final void h(Surface surface) {
        Y0();
        if (surface == null || surface != this.R) {
            return;
        }
        S();
    }

    @Override // com.google.android.exoplayer2.o1
    public final int h0() {
        Y0();
        return this.F;
    }

    @Override // com.google.android.exoplayer2.o1
    public final x0 i() {
        c2 c2VarA = A();
        if (c2VarA.p()) {
            return null;
        }
        return c2VarA.m(e0(), this.f17189a, 0L).f17094c;
    }

    @Override // com.google.android.exoplayer2.r
    public final r1 i0(q1 q1Var) {
        Y0();
        return v0(q1Var);
    }

    @Override // com.google.android.exoplayer2.r
    public final void j() {
        Y0();
        this.X = 2;
        O0(2, 4, 2);
    }

    @Override // com.google.android.exoplayer2.o1
    public final boolean j0() {
        Y0();
        return this.G;
    }

    @Override // com.google.android.exoplayer2.r
    public final void k(com.google.android.exoplayer2.source.j0 j0Var) {
        Y0();
        P0(Collections.singletonList(j0Var));
    }

    @Override // com.google.android.exoplayer2.r
    public final void k0(com.google.android.exoplayer2.analytics.c cVar) {
        cVar.getClass();
        com.google.android.exoplayer2.analytics.v vVar = this.r;
        vVar.getClass();
        vVar.f16922f.a(cVar);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void l(m1 m1Var) {
        m1Var.getClass();
        this.f17199l.d(m1Var);
    }

    @Override // com.google.android.exoplayer2.o1
    public final long l0() {
        Y0();
        if (this.l0.f17848a.p()) {
            return this.n0;
        }
        i1 i1Var = this.l0;
        if (i1Var.f17857k.f18411d != i1Var.b.f18411d) {
            return com.google.android.exoplayer2.util.x.O(i1Var.f17848a.m(e0(), this.f17189a, 0L).n);
        }
        long j2 = i1Var.q;
        if (this.l0.f17857k.a()) {
            i1 i1Var2 = this.l0;
            a2 a2VarG = i1Var2.f17848a.g(i1Var2.f17857k.f18409a, this.n);
            long jD = a2VarG.d(this.l0.f17857k.b);
            j2 = jD == Long.MIN_VALUE ? a2VarG.f16860d : jD;
        }
        i1 i1Var3 = this.l0;
        c2 c2Var = i1Var3.f17848a;
        Object obj = i1Var3.f17857k.f18409a;
        a2 a2Var = this.n;
        c2Var.g(obj, a2Var);
        return com.google.android.exoplayer2.util.x.O(j2 + a2Var.f16861e);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void m() {
        F(e0(), -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void m0() {
        Y0();
        long jQ0 = q0() + this.v;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jQ0 = Math.min(jQ0, duration);
        }
        seekTo(Math.max(jQ0, 0L));
    }

    @Override // com.google.android.exoplayer2.o1
    public final void n(SurfaceView surfaceView) {
        Y0();
        if (surfaceView instanceof com.google.android.exoplayer2.video.k) {
            N0();
            S0(surfaceView);
            R0(surfaceView.getHolder());
            return;
        }
        boolean z = surfaceView instanceof com.google.android.exoplayer2.video.spherical.k;
        b0 b0Var = this.x;
        if (z) {
            N0();
            this.U = (com.google.android.exoplayer2.video.spherical.k) surfaceView;
            r1 r1VarV0 = v0(this.y);
            com.google.android.exoplayer2.util.c.i(!r1VarV0.f18131j);
            r1VarV0.f18126e = 10000;
            com.google.android.exoplayer2.video.spherical.k kVar = this.U;
            com.google.android.exoplayer2.util.c.i(true ^ r1VarV0.f18131j);
            r1VarV0.f18127f = kVar;
            r1VarV0.c();
            this.U.f19888a.add(b0Var);
            S0(this.U.getVideoSurface());
            R0(surfaceView.getHolder());
            return;
        }
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        Y0();
        if (holder == null) {
            S();
            return;
        }
        N0();
        this.V = true;
        this.T = holder;
        holder.addCallback(b0Var);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            S0(null);
            K0(0, 0);
        } else {
            S0(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            K0(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // com.google.android.exoplayer2.o1
    public final void n0() {
        Y0();
        long jQ0 = q0() + (-this.u);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jQ0 = Math.min(jQ0, duration);
        }
        seekTo(Math.max(jQ0, 0L));
    }

    @Override // com.google.android.exoplayer2.r
    public final void o(int i2, com.google.android.exoplayer2.source.j0 j0Var) {
        Y0();
        t0(i2, Collections.singletonList(j0Var));
    }

    @Override // com.google.android.exoplayer2.r
    public final void o0(com.google.android.exoplayer2.source.j0 j0Var, boolean z) {
        Y0();
        Q0(Collections.singletonList(j0Var), z);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void p(int i2) {
        L0(i2, i2 + 1);
    }

    @Override // com.google.android.exoplayer2.o1
    public final z0 p0() {
        Y0();
        return this.P;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void pause() {
        v(false);
    }

    @Override // com.google.android.exoplayer2.o1
    public final int q() {
        return A().o();
    }

    @Override // com.google.android.exoplayer2.o1
    public final long q0() {
        Y0();
        return com.google.android.exoplayer2.util.x.O(w0(this.l0));
    }

    @Override // com.google.android.exoplayer2.r
    public final void r(com.google.android.exoplayer2.source.a aVar) {
        Y0();
        List listSingletonList = Collections.singletonList(aVar);
        Y0();
        t0(this.o.size(), listSingletonList);
    }

    @Override // com.google.android.exoplayer2.o1
    public final long r0() {
        Y0();
        return this.u;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void release() {
        String str;
        boolean z;
        AudioTrack audioTrack;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = com.google.android.exoplayer2.util.x.f19762e;
        HashSet hashSet = m0.f17897a;
        synchronized (m0.class) {
            str = m0.b;
        }
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(com.appsflyer.internal.k.b(36, hexString), str2), str));
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [ExoPlayerLib/2.17.0] [");
        sb.append(str2);
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        LogInstrumentation.i("ExoPlayerImpl", sb.toString());
        Y0();
        if (com.google.android.exoplayer2.util.x.f19759a < 21 && (audioTrack = this.Q) != null) {
            audioTrack.release();
            this.Q = null;
        }
        this.z.x();
        x1 x1Var = this.B;
        androidx.appcompat.app.i0 i0Var = x1Var.f19920e;
        if (i0Var != null) {
            try {
                x1Var.f19917a.unregisterReceiver(i0Var);
            } catch (RuntimeException e2) {
                com.google.android.exoplayer2.util.b.r("StreamVolumeManager", "Error unregistering stream volume receiver", e2);
            }
            x1Var.f19920e = null;
        }
        this.C.getClass();
        this.D.getClass();
        d dVar = this.A;
        dVar.f17123c = null;
        dVar.a();
        l0 l0Var = this.f17198k;
        synchronized (l0Var) {
            if (l0Var.y || !l0Var.f17890i.isAlive()) {
                z = true;
            } else {
                l0Var.f17889h.c(7);
                l0Var.j0(new m(l0Var, 3), l0Var.u);
                z = l0Var.y;
            }
        }
        if (!z) {
            this.f17199l.f(10, new coil.request.f(10));
        }
        com.google.android.exoplayer2.util.k kVar = this.f17199l;
        CopyOnWriteArraySet<com.google.android.exoplayer2.util.j> copyOnWriteArraySet = (CopyOnWriteArraySet) kVar.f19719e;
        for (com.google.android.exoplayer2.util.j jVar : copyOnWriteArraySet) {
            com.google.android.exoplayer2.util.i iVar = (com.google.android.exoplayer2.util.i) kVar.f19718d;
            jVar.f19715d = true;
            if (jVar.f19714c) {
                iVar.f(jVar.f19713a, jVar.b.c());
            }
        }
        copyOnWriteArraySet.clear();
        kVar.f19716a = true;
        this.f17196i.f19755a.removeCallbacksAndMessages(null);
        com.google.android.exoplayer2.upstream.q qVar = this.t;
        com.google.android.exoplayer2.analytics.v vVar = this.r;
        CopyOnWriteArrayList<com.google.android.exoplayer2.upstream.c> copyOnWriteArrayList = (CopyOnWriteArrayList) qVar.b.b;
        for (com.google.android.exoplayer2.upstream.c cVar : copyOnWriteArrayList) {
            if (cVar.b == vVar) {
                cVar.f19493c = true;
                copyOnWriteArrayList.remove(cVar);
            }
        }
        i1 i1VarG = this.l0.g(1);
        this.l0 = i1VarG;
        i1 i1VarA = i1VarG.a(i1VarG.b);
        this.l0 = i1VarA;
        i1VarA.q = i1VarA.s;
        this.l0.r = 0L;
        com.google.android.exoplayer2.analytics.v vVar2 = this.r;
        com.google.android.exoplayer2.util.v vVar3 = vVar2.f16924h;
        com.google.android.exoplayer2.util.c.j(vVar3);
        vVar3.f19755a.post(new com.appsflyer.internal.i(vVar2, 5));
        N0();
        Surface surface = this.S;
        if (surface != null) {
            surface.release();
            this.S = null;
        }
        this.e0 = ImmutableList.m();
        this.h0 = true;
    }

    @Override // com.google.android.exoplayer2.o1
    public final int s() {
        return e0();
    }

    public final ArrayList s0(int i2, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            g1 g1Var = new g1((com.google.android.exoplayer2.source.j0) list.get(i3), this.p);
            arrayList.add(g1Var);
            d0 d0Var = new d0(g1Var.b, g1Var.f17819a.o);
            this.o.add(i3 + i2, d0Var);
        }
        this.N = this.N.g(i2, arrayList.size());
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.o1
    public final void seekTo(long j2) {
        F(e0(), j2);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void stop() {
        Y0();
        J(false);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void t() {
        int iA0;
        if (A().p() || e()) {
            return;
        }
        boolean zD0 = D0();
        if (F0() && !G0()) {
            if (!zD0 || (iA0 = A0()) == -1) {
                return;
            }
            F(iA0, -9223372036854775807L);
            return;
        }
        if (zD0) {
            long jQ0 = q0();
            Y0();
            if (jQ0 <= 3000) {
                int iA1 = A0();
                if (iA1 != -1) {
                    F(iA1, -9223372036854775807L);
                    return;
                }
                return;
            }
        }
        seekTo(0L);
    }

    public final void t0(int i2, List list) {
        Y0();
        com.google.android.exoplayer2.util.c.e(i2 >= 0);
        c2 c2VarA = A();
        this.H++;
        ArrayList arrayListS0 = s0(i2, list);
        s1 s1Var = new s1(this.o, this.N);
        i1 i1VarI0 = I0(this.l0, s1Var, z0(c2VarA, s1Var));
        com.google.android.exoplayer2.source.j1 j1Var = this.N;
        com.google.android.exoplayer2.util.v vVar = this.f17198k.f17889h;
        g0 g0Var = new g0(arrayListS0, j1Var, -1, -9223372036854775807L);
        vVar.getClass();
        com.google.android.exoplayer2.util.u uVarB = com.google.android.exoplayer2.util.v.b();
        uVarB.f19754a = vVar.f19755a.obtainMessage(18, i2, 0, g0Var);
        uVarB.b();
        W0(i1VarI0, 0, 1, false, false, 5, -9223372036854775807L, -1);
    }

    @Override // com.google.android.exoplayer2.o1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final ExoPlaybackException c0() {
        Y0();
        return this.l0.f17852f;
    }

    public final z0 u0() {
        c2 c2VarA = A();
        if (c2VarA.p()) {
            return this.k0;
        }
        x0 x0Var = c2VarA.m(e0(), this.f17189a, 0L).f17094c;
        y0 y0VarA = this.k0.a();
        z0 z0Var = x0Var.f19915d;
        if (z0Var != null) {
            CharSequence charSequence = z0Var.f19939a;
            if (charSequence != null) {
                y0VarA.f19926a = charSequence;
            }
            CharSequence charSequence2 = z0Var.b;
            if (charSequence2 != null) {
                y0VarA.b = charSequence2;
            }
            CharSequence charSequence3 = z0Var.f19940c;
            if (charSequence3 != null) {
                y0VarA.f19927c = charSequence3;
            }
            CharSequence charSequence4 = z0Var.f19941d;
            if (charSequence4 != null) {
                y0VarA.f19928d = charSequence4;
            }
            CharSequence charSequence5 = z0Var.f19942e;
            if (charSequence5 != null) {
                y0VarA.f19929e = charSequence5;
            }
            CharSequence charSequence6 = z0Var.f19943f;
            if (charSequence6 != null) {
                y0VarA.f19930f = charSequence6;
            }
            CharSequence charSequence7 = z0Var.f19944g;
            if (charSequence7 != null) {
                y0VarA.f19931g = charSequence7;
            }
            Uri uri = z0Var.f19945h;
            if (uri != null) {
                y0VarA.f19932h = uri;
            }
            t1 t1Var = z0Var.f19946i;
            if (t1Var != null) {
                y0VarA.f19933i = t1Var;
            }
            t1 t1Var2 = z0Var.f19947j;
            if (t1Var2 != null) {
                y0VarA.f19934j = t1Var2;
            }
            byte[] bArr = z0Var.f19948k;
            if (bArr != null) {
                Integer num = z0Var.f19949l;
                y0VarA.f19935k = (byte[]) bArr.clone();
                y0VarA.f19936l = num;
            }
            Uri uri2 = z0Var.f19950m;
            if (uri2 != null) {
                y0VarA.f19937m = uri2;
            }
            Integer num2 = z0Var.n;
            if (num2 != null) {
                y0VarA.n = num2;
            }
            Integer num3 = z0Var.o;
            if (num3 != null) {
                y0VarA.o = num3;
            }
            Integer num4 = z0Var.p;
            if (num4 != null) {
                y0VarA.p = num4;
            }
            Boolean bool = z0Var.q;
            if (bool != null) {
                y0VarA.q = bool;
            }
            Integer num5 = z0Var.r;
            if (num5 != null) {
                y0VarA.r = num5;
            }
            Integer num6 = z0Var.s;
            if (num6 != null) {
                y0VarA.r = num6;
            }
            Integer num7 = z0Var.t;
            if (num7 != null) {
                y0VarA.s = num7;
            }
            Integer num8 = z0Var.u;
            if (num8 != null) {
                y0VarA.t = num8;
            }
            Integer num9 = z0Var.v;
            if (num9 != null) {
                y0VarA.u = num9;
            }
            Integer num10 = z0Var.w;
            if (num10 != null) {
                y0VarA.v = num10;
            }
            Integer num11 = z0Var.x;
            if (num11 != null) {
                y0VarA.w = num11;
            }
            CharSequence charSequence8 = z0Var.y;
            if (charSequence8 != null) {
                y0VarA.x = charSequence8;
            }
            CharSequence charSequence9 = z0Var.z;
            if (charSequence9 != null) {
                y0VarA.y = charSequence9;
            }
            CharSequence charSequence10 = z0Var.A;
            if (charSequence10 != null) {
                y0VarA.z = charSequence10;
            }
            Integer num12 = z0Var.B;
            if (num12 != null) {
                y0VarA.A = num12;
            }
            Integer num13 = z0Var.C;
            if (num13 != null) {
                y0VarA.B = num13;
            }
            CharSequence charSequence11 = z0Var.D;
            if (charSequence11 != null) {
                y0VarA.C = charSequence11;
            }
            CharSequence charSequence12 = z0Var.E;
            if (charSequence12 != null) {
                y0VarA.D = charSequence12;
            }
            CharSequence charSequence13 = z0Var.F;
            if (charSequence13 != null) {
                y0VarA.E = charSequence13;
            }
            Bundle bundle = z0Var.G;
            if (bundle != null) {
                y0VarA.F = bundle;
            }
        }
        return new z0(y0VarA);
    }

    @Override // com.google.android.exoplayer2.o1
    public final void v(boolean z) {
        Y0();
        int iD = this.A.d(Z(), z);
        int i2 = 1;
        if (z && iD != 1) {
            i2 = 2;
        }
        V0(iD, i2, z);
    }

    public final r1 v0(q1 q1Var) {
        int iX0 = x0();
        c2 c2Var = this.l0.f17848a;
        if (iX0 == -1) {
            iX0 = 0;
        }
        com.google.android.exoplayer2.util.t tVar = this.w;
        l0 l0Var = this.f17198k;
        return new r1(l0Var, q1Var, c2Var, iX0, tVar, l0Var.f17891j);
    }

    @Override // com.google.android.exoplayer2.o1
    public final List w() {
        Y0();
        return this.e0;
    }

    public final long w0(i1 i1Var) {
        if (i1Var.f17848a.p()) {
            return com.google.android.exoplayer2.util.x.D(this.n0);
        }
        if (i1Var.b.a()) {
            return i1Var.s;
        }
        c2 c2Var = i1Var.f17848a;
        com.google.android.exoplayer2.source.h0 h0Var = i1Var.b;
        long j2 = i1Var.s;
        Object obj = h0Var.f18409a;
        a2 a2Var = this.n;
        c2Var.g(obj, a2Var);
        return j2 + a2Var.f16861e;
    }

    @Override // com.google.android.exoplayer2.o1
    public final int x() {
        Y0();
        if (e()) {
            return this.l0.b.b;
        }
        return -1;
    }

    public final int x0() {
        if (this.l0.f17848a.p()) {
            return this.m0;
        }
        i1 i1Var = this.l0;
        return i1Var.f17848a.g(i1Var.b.f18409a, this.n).f16859c;
    }

    @Override // com.google.android.exoplayer2.o1
    public final boolean y(int i2) {
        Y0();
        return this.O.f17880a.f19712a.get(i2);
    }

    public final int y0() {
        c2 c2VarA = A();
        if (c2VarA.p()) {
            return -1;
        }
        int iE0 = e0();
        Y0();
        int i2 = this.F;
        if (i2 == 1) {
            i2 = 0;
        }
        Y0();
        return c2VarA.e(iE0, i2, this.G);
    }

    @Override // com.google.android.exoplayer2.o1
    public final e2 z() {
        Y0();
        return this.l0.f17855i.f19316d;
    }

    public final Pair z0(c2 c2Var, s1 s1Var) {
        long jV = V();
        if (c2Var.p() || s1Var.p()) {
            boolean z = !c2Var.p() && s1Var.p();
            int iX0 = z ? -1 : x0();
            if (z) {
                jV = -9223372036854775807L;
            }
            return J0(s1Var, iX0, jV);
        }
        Pair pairI = c2Var.i(this.f17189a, this.n, e0(), com.google.android.exoplayer2.util.x.D(jV));
        Object obj = pairI.first;
        if (s1Var.b(obj) != -1) {
            return pairI;
        }
        Object objI = l0.I(this.f17189a, this.n, this.F, this.G, obj, c2Var, s1Var);
        if (objI == null) {
            return J0(s1Var, -1, -9223372036854775807L);
        }
        a2 a2Var = this.n;
        s1Var.g(objI, a2Var);
        int i2 = a2Var.f16859c;
        b2 b2Var = this.f17189a;
        s1Var.m(i2, b2Var, 0L);
        return J0(s1Var, i2, com.google.android.exoplayer2.util.x.O(b2Var.f17104m));
    }
}

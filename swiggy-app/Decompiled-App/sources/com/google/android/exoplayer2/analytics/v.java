package com.google.android.exoplayer2.analytics;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.camera2.internal.f2;
import androidx.camera.camera2.internal.r0;
import androidx.camera.core.impl.i0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.k1;
import com.google.android.exoplayer2.l1;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.f0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.n0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class v implements m1, n0, com.google.android.exoplayer2.drm.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.util.t f16918a;
    public final a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f16919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2 f16920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f16921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.exoplayer2.util.k f16922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1 f16923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.exoplayer2.util.v f16924h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16925i;

    public v(com.google.android.exoplayer2.util.t tVar) {
        tVar.getClass();
        this.f16918a = tVar;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        Looper looperMyLooper = Looper.myLooper();
        this.f16922f = new com.google.android.exoplayer2.util.k(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, tVar, new coil.request.f(28));
        a2 a2Var = new a2();
        this.b = a2Var;
        this.f16919c = new b2();
        f2 f2Var = new f2();
        f2Var.f1067a = a2Var;
        f2Var.b = ImmutableList.m();
        f2Var.f1068c = ImmutableMap.k();
        this.f16920d = f2Var;
        this.f16921e = new SparseArray();
    }

    public final a a() {
        return e((h0) this.f16920d.f1069d);
    }

    public final a b(c2 c2Var, int i2, h0 h0Var) {
        h0 h0Var2 = c2Var.p() ? null : h0Var;
        this.f16918a.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = c2Var.equals(this.f16923g.A()) && i2 == this.f16923g.e0();
        long jO = 0;
        if (h0Var2 == null || !h0Var2.a()) {
            if (z) {
                jO = this.f16923g.V();
            } else if (!c2Var.p()) {
                jO = com.google.android.exoplayer2.util.x.O(c2Var.m(i2, this.f16919c, 0L).f17104m);
            }
        } else if (z && this.f16923g.x() == h0Var2.b && this.f16923g.P() == h0Var2.f18410c) {
            jO = this.f16923g.q0();
        }
        return new a(jElapsedRealtime, c2Var, i2, h0Var2, jO, this.f16923g.A(), this.f16923g.e0(), (h0) this.f16920d.f1069d, this.f16923g.q0(), this.f16923g.f());
    }

    @Override // com.google.android.exoplayer2.source.n0
    public final void c(int i2, h0 h0Var, c0 c0Var) {
        a aVarF = f(i2, h0Var);
        i(aVarF, RibbonData.CONTENT_MODE_TEXT, new j(aVarF, c0Var, 0));
    }

    @Override // com.google.android.exoplayer2.source.n0
    public final void d(int i2, h0 h0Var, com.google.android.exoplayer2.source.u uVar, c0 c0Var) {
        a aVarF = f(i2, h0Var);
        i(aVarF, 1002, new t(aVarF, uVar, c0Var, 0));
    }

    public final a e(h0 h0Var) {
        this.f16923g.getClass();
        c2 c2Var = h0Var == null ? null : (c2) ((ImmutableMap) this.f16920d.f1068c).get(h0Var);
        if (h0Var != null && c2Var != null) {
            return b(c2Var, c2Var.g(h0Var.f18409a, this.b).f16859c, h0Var);
        }
        int iE0 = this.f16923g.e0();
        c2 c2VarA = this.f16923g.A();
        if (iE0 >= c2VarA.o()) {
            c2VarA = c2.f17121a;
        }
        return b(c2VarA, iE0, null);
    }

    public final a f(int i2, h0 h0Var) {
        this.f16923g.getClass();
        c2 c2Var = c2.f17121a;
        if (h0Var != null) {
            return ((c2) ((ImmutableMap) this.f16920d.f1068c).get(h0Var)) != null ? e(h0Var) : b(c2Var, i2, h0Var);
        }
        c2 c2VarA = this.f16923g.A();
        if (i2 < c2VarA.o()) {
            c2Var = c2VarA;
        }
        return b(c2Var, i2, null);
    }

    public final a g() {
        return e((h0) this.f16920d.f1071f);
    }

    @Override // com.google.android.exoplayer2.source.n0
    public final void h(int i2, h0 h0Var, com.google.android.exoplayer2.source.u uVar, c0 c0Var) {
        a aVarF = f(i2, h0Var);
        i(aVarF, 1000, new t(aVarF, uVar, c0Var, 2));
    }

    public final void i(a aVar, int i2, com.google.android.exoplayer2.util.h hVar) {
        this.f16921e.put(i2, aVar);
        this.f16922f.f(i2, hVar);
    }

    public final void j(e0 e0Var, Looper looper) {
        com.google.android.exoplayer2.util.c.i(this.f16923g == null || ((ImmutableList) this.f16920d.b).isEmpty());
        e0Var.getClass();
        this.f16923g = e0Var;
        this.f16924h = this.f16918a.a(looper, null);
        com.google.android.exoplayer2.util.k kVar = this.f16922f;
        this.f16922f = new com.google.android.exoplayer2.util.k((CopyOnWriteArraySet) kVar.f19719e, looper, (com.google.android.exoplayer2.util.t) kVar.b, new androidx.camera.camera2.interop.d(18, this, e0Var));
    }

    @Override // com.google.android.exoplayer2.source.n0
    public final void m(int i2, h0 h0Var, c0 c0Var) {
        a aVarF = f(i2, h0Var);
        i(aVarF, RibbonData.CONTENT_MODE_IMAGE, new j(aVarF, c0Var, 1));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onAudioAttributesChanged(com.google.android.exoplayer2.audio.g gVar) {
        a aVarG = g();
        i(aVarG, 20, new d(aVarG, 0));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onAvailableCommandsChanged(k1 k1Var) {
        a aVarA = a();
        i(aVarA, 13, new androidx.camera.camera2.interop.d(20, aVarA, k1Var));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onCues(List list) {
        a aVarA = a();
        i(aVarA, 27, new androidx.camera.camera2.interop.d(21, aVarA, list));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onDeviceInfoChanged(com.google.android.exoplayer2.l lVar) {
        a aVarA = a();
        i(aVarA, 29, new androidx.camera.camera2.interop.d(22, aVarA, lVar));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onDeviceVolumeChanged(int i2, boolean z) {
        a aVarA = a();
        i(aVarA, 30, new h(aVarA, i2, z));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onEvents(o1 o1Var, l1 l1Var) {
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onIsLoadingChanged(boolean z) {
        a aVarA = a();
        i(aVarA, 3, new e(aVarA, 2, z));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onIsPlayingChanged(boolean z) {
        a aVarA = a();
        i(aVarA, 7, new e(aVarA, 3, z));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onMediaItemTransition(x0 x0Var, int i2) {
        a aVarA = a();
        i(aVarA, 1, new r0(aVarA, x0Var, i2, 3));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onMediaMetadataChanged(z0 z0Var) {
        a aVarA = a();
        i(aVarA, 14, new androidx.camera.camera2.interop.d(16, aVarA, z0Var));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onMetadata(Metadata metadata) {
        a aVarA = a();
        i(aVarA, 28, new androidx.camera.camera2.interop.d(23, aVarA, metadata));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayWhenReadyChanged(boolean z, int i2) {
        a aVarA = a();
        i(aVarA, 5, new h(aVarA, z, i2, 1));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackParametersChanged(j1 j1Var) {
        a aVarA = a();
        i(aVarA, 12, new androidx.camera.camera2.interop.d(17, aVarA, j1Var));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        a aVarA = a();
        i(aVarA, 4, new n(aVarA, i2, 0));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackSuppressionReasonChanged(int i2) {
        a aVarA = a();
        i(aVarA, 6, new n(aVarA, i2, 2));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        f0 f0Var;
        a aVarA = (!(playbackException instanceof ExoPlaybackException) || (f0Var = ((ExoPlaybackException) playbackException).f16840h) == null) ? a() : e(new h0(f0Var));
        i(aVarA, 10, new l(aVarA, playbackException, 0));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerErrorChanged(PlaybackException playbackException) {
        f0 f0Var;
        a aVarA = (!(playbackException instanceof ExoPlaybackException) || (f0Var = ((ExoPlaybackException) playbackException).f16840h) == null) ? a() : e(new h0(f0Var));
        i(aVarA, 10, new l(aVarA, playbackException, 1));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerStateChanged(boolean z, int i2) {
        a aVarA = a();
        i(aVarA, -1, new h(aVarA, z, i2, 0));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPositionDiscontinuity(final n1 n1Var, final n1 n1Var2, final int i2) {
        if (i2 == 1) {
            this.f16925i = false;
        }
        o1 o1Var = this.f16923g;
        o1Var.getClass();
        f2 f2Var = this.f16920d;
        f2Var.f1069d = f2.J(o1Var, (ImmutableList) f2Var.b, (h0) f2Var.f1070e, (a2) f2Var.f1067a);
        final a aVarA = a();
        i(aVarA, 11, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.r
            @Override // com.google.android.exoplayer2.util.h
            public final void invoke(Object obj) {
                c cVar = (c) obj;
                a aVar = aVarA;
                int i3 = i2;
                cVar.onPositionDiscontinuity(aVar, i3);
                cVar.onPositionDiscontinuity(aVar, n1Var, n1Var2, i3);
            }
        });
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRepeatModeChanged(int i2) {
        a aVarA = a();
        i(aVarA, 8, new n(aVarA, i2, 1));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onSeekProcessed() {
        a aVarA = a();
        i(aVarA, -1, new d(aVarA, 2));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onShuffleModeEnabledChanged(boolean z) {
        a aVarA = a();
        i(aVarA, 9, new e(aVarA, 0, z));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onSkipSilenceEnabledChanged(boolean z) {
        a aVarG = g();
        i(aVarG, 23, new e(aVarG, 1, z));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onSurfaceSizeChanged(int i2, int i3) {
        a aVarG = g();
        i(aVarG, 24, new k(aVarG, i2, i3));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onTimelineChanged(c2 c2Var, int i2) {
        o1 o1Var = this.f16923g;
        o1Var.getClass();
        f2 f2Var = this.f16920d;
        f2Var.f1069d = f2.J(o1Var, (ImmutableList) f2Var.b, (h0) f2Var.f1070e, (a2) f2Var.f1067a);
        f2Var.n0(o1Var.A());
        a aVarA = a();
        i(aVarA, 0, new n(aVarA, i2, 3));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onTrackSelectionParametersChanged(com.google.android.exoplayer2.trackselection.w wVar) {
        a aVarA = a();
        i(aVarA, 19, new androidx.camera.camera2.interop.d(25, aVarA, wVar));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onTracksChanged(com.google.android.exoplayer2.source.m1 m1Var, com.google.android.exoplayer2.trackselection.s sVar) {
        a aVarA = a();
        i(aVarA, 2, new i0(6, aVarA, m1Var, sVar));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onTracksInfoChanged(e2 e2Var) {
        a aVarA = a();
        i(aVarA, 2, new androidx.camera.camera2.interop.d(19, aVarA, e2Var));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onVideoSizeChanged(com.google.android.exoplayer2.video.u uVar) {
        a aVarG = g();
        i(aVarG, 25, new androidx.camera.camera2.interop.d(24, aVarG, uVar));
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onVolumeChanged(final float f2) {
        final a aVarG = g();
        i(aVarG, 22, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.s
            @Override // com.google.android.exoplayer2.util.h
            public final void invoke(Object obj) {
                ((c) obj).onVolumeChanged(aVarG, f2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.n0
    public final void q(int i2, h0 h0Var, com.google.android.exoplayer2.source.u uVar, c0 c0Var) {
        a aVarF = f(i2, h0Var);
        i(aVarF, 1001, new t(aVarF, uVar, c0Var, 1));
    }

    @Override // com.google.android.exoplayer2.source.n0
    public final void r(int i2, h0 h0Var, final com.google.android.exoplayer2.source.u uVar, final c0 c0Var, final IOException iOException, final boolean z) {
        final a aVarF = f(i2, h0Var);
        i(aVarF, 1003, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.u
            @Override // com.google.android.exoplayer2.util.h
            public final void invoke(Object obj) {
                ((c) obj).onLoadError(aVarF, uVar, c0Var, iOException, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPositionDiscontinuity(int i2) {
    }
}

package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface o1 {
    c2 A();

    Looper B();

    com.google.android.exoplayer2.trackselection.w C();

    void D();

    void E(TextureView textureView);

    void F(int i2, long j2);

    void G(x0 x0Var);

    boolean H();

    void I(boolean z);

    void J(boolean z);

    x0 K(int i2);

    int L();

    void M(TextureView textureView);

    com.google.android.exoplayer2.video.u N();

    float O();

    int P();

    void S();

    void T(float f2);

    long U();

    long V();

    void W(m1 m1Var);

    long X();

    void Y(com.google.android.exoplayer2.trackselection.w wVar);

    int Z();

    j1 a();

    boolean a0();

    void b();

    void c(j1 j1Var);

    ExoPlaybackException c0();

    void d(Surface surface);

    void d0();

    boolean e();

    int e0();

    long f();

    void f0(int i2);

    void g();

    void g0(SurfaceView surfaceView);

    long getDuration();

    void h(Surface surface);

    int h0();

    x0 i();

    boolean j0();

    void l(m1 m1Var);

    long l0();

    void m();

    void m0();

    void n(SurfaceView surfaceView);

    void n0();

    void p(int i2);

    z0 p0();

    void pause();

    int q();

    long q0();

    long r0();

    void release();

    int s();

    void seekTo(long j2);

    void stop();

    void t();

    void v(boolean z);

    List w();

    int x();

    boolean y(int i2);

    e2 z();
}

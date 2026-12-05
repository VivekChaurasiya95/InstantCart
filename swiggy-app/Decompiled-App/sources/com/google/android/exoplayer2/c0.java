package com.google.android.exoplayer2;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements com.google.android.exoplayer2.video.l, com.google.android.exoplayer2.video.spherical.a, q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.exoplayer2.video.l f17106a;
    public com.google.android.exoplayer2.video.spherical.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.exoplayer2.video.l f17107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.video.spherical.a f17108d;

    @Override // com.google.android.exoplayer2.video.l
    public final void a(long j2, long j3, o0 o0Var, MediaFormat mediaFormat) {
        com.google.android.exoplayer2.video.l lVar = this.f17107c;
        if (lVar != null) {
            lVar.a(j2, j3, o0Var, mediaFormat);
        }
        com.google.android.exoplayer2.video.l lVar2 = this.f17106a;
        if (lVar2 != null) {
            lVar2.a(j2, j3, o0Var, mediaFormat);
        }
    }

    @Override // com.google.android.exoplayer2.q1
    public final void b(int i2, Object obj) {
        if (i2 == 7) {
            this.f17106a = (com.google.android.exoplayer2.video.l) obj;
            return;
        }
        if (i2 == 8) {
            this.b = (com.google.android.exoplayer2.video.spherical.a) obj;
            return;
        }
        if (i2 != 10000) {
            return;
        }
        com.google.android.exoplayer2.video.spherical.k kVar = (com.google.android.exoplayer2.video.spherical.k) obj;
        if (kVar == null) {
            this.f17107c = null;
            this.f17108d = null;
        } else {
            this.f17107c = kVar.getVideoFrameMetadataListener();
            this.f17108d = kVar.getCameraMotionListener();
        }
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public final void c(long j2, float[] fArr) {
        com.google.android.exoplayer2.video.spherical.a aVar = this.f17108d;
        if (aVar != null) {
            aVar.c(j2, fArr);
        }
        com.google.android.exoplayer2.video.spherical.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.c(j2, fArr);
        }
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public final void d() {
        com.google.android.exoplayer2.video.spherical.a aVar = this.f17108d;
        if (aVar != null) {
            aVar.d();
        }
        com.google.android.exoplayer2.video.spherical.a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.d();
        }
    }
}

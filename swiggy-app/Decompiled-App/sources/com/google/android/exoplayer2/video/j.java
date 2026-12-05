package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLSurfaceView;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends GLSurfaceView implements k {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f19819a;

    public j(Context context) {
        super(context, null);
        i iVar = new i(this);
        this.f19819a = iVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(iVar);
        setRenderMode(0);
    }

    @Deprecated
    public k getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(com.google.android.exoplayer2.decoder.i iVar) {
        i iVar2 = this.f19819a;
        if (iVar2.f19817f.getAndSet(iVar) == null) {
            iVar2.f19813a.requestRender();
        } else {
            defpackage.e.c();
        }
    }
}

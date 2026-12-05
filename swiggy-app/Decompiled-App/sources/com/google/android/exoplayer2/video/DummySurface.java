package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final class DummySurface extends Surface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f19779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f19780e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19781a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19782c;

    public DummySurface(c cVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = cVar;
        this.f19781a = z;
    }

    public static int a(Context context) {
        String strEglQueryString;
        String strEglQueryString2;
        int i2 = x.f19759a;
        if (i2 >= 24 && ((i2 >= 26 || !("samsung".equals(x.f19760c) || "XT1650".equals(x.f19761d))) && ((i2 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
            return (i2 >= 17 && (strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f19780e) {
                f19779d = a(context);
                f19780e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f19779d != 0;
    }

    public static DummySurface c(Context context, boolean z) {
        boolean z2 = false;
        com.google.android.exoplayer2.util.c.i(!z || b(context));
        c cVar = new c("ExoPlayer:DummySurface");
        int i2 = z ? f19779d : 0;
        cVar.start();
        Handler handler = new Handler(cVar.getLooper(), cVar);
        cVar.b = handler;
        cVar.f19792a = new com.google.android.exoplayer2.util.e(handler);
        synchronized (cVar) {
            cVar.b.obtainMessage(1, i2, 0).sendToTarget();
            while (cVar.f19795e == null && cVar.f19794d == null && cVar.f19793c == null) {
                try {
                    cVar.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = cVar.f19794d;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = cVar.f19793c;
        if (error != null) {
            throw error;
        }
        DummySurface dummySurface = cVar.f19795e;
        dummySurface.getClass();
        return dummySurface;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.f19782c) {
                    c cVar = this.b;
                    cVar.b.getClass();
                    cVar.b.sendEmptyMessage(2);
                    this.f19782c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

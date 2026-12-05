package com.google.android.exoplayer2.video;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.google.android.exoplayer2.util.EGLSurfaceTexture$GlException;
import com.google.android.exoplayer2.util.x;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.exoplayer2.util.e f19792a;
    public Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Error f19793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RuntimeException f19794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DummySurface f19795e;

    public final void a(int i2) {
        EGLConfig eGLConfig;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.f19792a.getClass();
        com.google.android.exoplayer2.util.e eVar = this.f19792a;
        int[] iArr = eVar.b;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new EGLSurfaceTexture$GlException("eglGetDisplay failed");
        }
        int[] iArr2 = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1)) {
            throw new EGLSurfaceTexture$GlException("eglInitialize failed");
        }
        eVar.f19708c = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, com.google.android.exoplayer2.util.e.f19706g, 0, eGLConfigArr, 0, 1, iArr3, 0);
        if (!zEglChooseConfig || iArr3[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
            int i3 = x.f19759a;
            throw new EGLSurfaceTexture$GlException(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr));
        }
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eVar.f19708c, eGLConfig, EGL14.EGL_NO_CONTEXT, i2 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext == null) {
            throw new EGLSurfaceTexture$GlException("eglCreateContext failed");
        }
        eVar.f19709d = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = eVar.f19708c;
        if (i2 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i2 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new EGLSurfaceTexture$GlException("eglCreatePbufferSurface failed");
            }
        }
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
            throw new EGLSurfaceTexture$GlException("eglMakeCurrent failed");
        }
        eVar.f19710e = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        com.google.android.exoplayer2.util.c.g();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        eVar.f19711f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(eVar);
        SurfaceTexture surfaceTexture2 = this.f19792a.f19711f;
        surfaceTexture2.getClass();
        this.f19795e = new DummySurface(this, surfaceTexture2, i2 != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.f19792a.getClass();
        com.google.android.exoplayer2.util.e eVar = this.f19792a;
        eVar.f19707a.removeCallbacks(eVar);
        try {
            SurfaceTexture surfaceTexture = eVar.f19711f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, eVar.b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = eVar.f19708c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = eVar.f19708c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = eVar.f19710e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(eVar.f19708c, eVar.f19710e);
            }
            EGLContext eGLContext = eVar.f19709d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eVar.f19708c, eGLContext);
            }
            if (x.f19759a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = eVar.f19708c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(eVar.f19708c);
            }
            eVar.f19708c = null;
            eVar.f19709d = null;
            eVar.f19710e = null;
            eVar.f19711f = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        try {
            if (i2 == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e2) {
                    com.google.android.exoplayer2.util.b.d("DummySurface", "Failed to initialize dummy surface", e2);
                    this.f19793c = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e3) {
                    com.google.android.exoplayer2.util.b.d("DummySurface", "Failed to initialize dummy surface", e3);
                    this.f19794d = e3;
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i2 == 2) {
                try {
                    b();
                    quit();
                    return true;
                } catch (Throwable th) {
                    try {
                        com.google.android.exoplayer2.util.b.d("DummySurface", "Failed to release dummy surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}

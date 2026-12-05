package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.bureau.devicefingerprint.models.devicedataholder.GPUInfo;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EGLDisplay f91128a;
    public EGLContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EGLSurface f91129c;

    public static final void b(v0 v0Var) {
        EGL14.eglGetCurrentDisplay();
        EGLDisplay eGLDisplay = v0Var.f91128a;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        if (!Intrinsics.e(v0Var.b, EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(v0Var.f91128a, v0Var.b);
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            eGLContext.getClass();
            v0Var.b = eGLContext;
        }
        if (!Intrinsics.e(v0Var.f91129c, EGL14.EGL_NO_SURFACE)) {
            EGL14.eglDestroySurface(v0Var.f91128a, v0Var.f91129c);
            EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
            eGLSurface2.getClass();
            v0Var.f91129c = eGLSurface2;
        }
        if (Intrinsics.e(v0Var.f91128a, EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGL14.eglTerminate(v0Var.f91128a);
        EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
        eGLDisplay2.getClass();
        v0Var.f91128a = eGLDisplay2;
    }

    public static final boolean c(v0 v0Var) {
        EGLConfig eGLConfig;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        eGLDisplayEglGetDisplay.getClass();
        v0Var.f91128a = eGLDisplayEglGetDisplay;
        if (!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            int[] iArr = new int[2];
            if (EGL14.eglInitialize(v0Var.f91128a, iArr, 0, iArr, 1)) {
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr2 = new int[1];
                if (EGL14.eglChooseConfig(v0Var.f91128a, new int[]{12352, 4, 12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12344}, 0, eGLConfigArr, 0, 1, iArr2, 0) && iArr2[0] != 0 && (eGLConfig = eGLConfigArr[0]) != null) {
                    EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(v0Var.f91128a, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
                    eGLContextEglCreateContext.getClass();
                    v0Var.b = eGLContextEglCreateContext;
                    if (!eGLContextEglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
                        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(v0Var.f91128a, eGLConfigArr[0], new int[]{12375, 1, 12374, 1, 12344}, 0);
                        eGLSurfaceEglCreatePbufferSurface.getClass();
                        v0Var.f91129c = eGLSurfaceEglCreatePbufferSurface;
                        if (!eGLSurfaceEglCreatePbufferSurface.equals(EGL14.EGL_NO_SURFACE)) {
                            EGLDisplay eGLDisplay = v0Var.f91128a;
                            EGLSurface eGLSurface = v0Var.f91129c;
                            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, v0Var.b)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final GPUInfo a() {
        String str = "";
        GPUInfo gPUInfo = new GPUInfo("", "", "", "");
        try {
            if (!c(this)) {
                return new GPUInfo("", "", "", "");
            }
            try {
                String strGlGetString = GLES20.glGetString(7936);
                if (strGlGetString == null) {
                    strGlGetString = "";
                }
                String strGlGetString2 = GLES20.glGetString(7937);
                if (strGlGetString2 == null) {
                    strGlGetString2 = "";
                }
                String strGlGetString3 = GLES20.glGetString(7938);
                if (strGlGetString3 == null) {
                    strGlGetString3 = "";
                }
                String strGlGetString4 = GLES20.glGetString(7939);
                if (strGlGetString4 != null) {
                    str = strGlGetString4;
                }
                return new GPUInfo(strGlGetString, strGlGetString2, strGlGetString3, str);
            } finally {
                b(this);
            }
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return gPUInfo;
        }
    }
}

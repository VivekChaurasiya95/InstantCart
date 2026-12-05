package androidx.camera.core.processing;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.processing.util.GLUtils$InputFormat;
import androidx.camera.core.w;
import androidx.core.view.d2;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread f1780c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EGLConfig f1784g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Surface f1786i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1779a = new AtomicBoolean(false);
    public final HashMap b = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EGLDisplay f1781d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EGLContext f1782e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f1783f = androidx.camera.core.processing.util.h.f1842a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public EGLSurface f1785h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f1787j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.camera.core.processing.util.f f1788k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public GLUtils$InputFormat f1789l = GLUtils$InputFormat.UNKNOWN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1790m = -1;

    public final void a(w wVar, androidx.appcompat.view.f fVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f1781d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            defpackage.e.f("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f1781d, iArr, 0, iArr, 1)) {
            this.f1781d = EGL14.EGL_NO_DISPLAY;
            defpackage.e.f("Unable to initialize EGL14");
            return;
        }
        if (fVar != null) {
            fVar.f369c = iArr[0] + CLConstants.DOT_SALT_DELIMETER + iArr[1];
        }
        int i2 = wVar.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f1781d, new int[]{12324, i2, 12323, i2, 12322, i2, 12321, wVar.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, wVar.a() ? 64 : 4, 12610, wVar.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            defpackage.e.f("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f1781d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, wVar.a() ? 3 : 2, 12344}, 0);
        androidx.camera.core.processing.util.h.a("eglCreateContext");
        this.f1784g = eGLConfig;
        this.f1782e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f1781d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public final androidx.camera.core.processing.util.c b(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f1781d;
            EGLConfig eGLConfig = this.f1784g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceI = androidx.camera.core.processing.util.h.i(eGLDisplay, eGLConfig, surface, this.f1783f);
            EGLDisplay eGLDisplay2 = this.f1781d;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
            int i2 = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
            Size size = new Size(i2, iArr2[0]);
            return new androidx.camera.core.processing.util.c(eGLSurfaceI, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e2) {
            in.swiggy.android.instamart_widgets.di.b.i0("OpenGlRenderer", "Failed to create EGL surface: " + e2.getMessage(), e2);
            return null;
        }
    }

    public final void c() {
        EGLDisplay eGLDisplay = this.f1781d;
        EGLConfig eGLConfig = this.f1784g;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = androidx.camera.core.processing.util.h.f1842a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        androidx.camera.core.processing.util.h.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            this.f1785h = eGLSurfaceEglCreatePbufferSurface;
        } else {
            defpackage.e.f("surface was null");
        }
    }

    public final androidx.core.util.b d(w wVar) {
        androidx.camera.core.processing.util.h.d(this.f1779a, false);
        try {
            a(wVar, null);
            c();
            f(this.f1785h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f1781d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new androidx.core.util.b(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e2) {
            in.swiggy.android.instamart_widgets.di.b.i0("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e2.getMessage(), e2);
            return new androidx.core.util.b("", "");
        } finally {
            h();
        }
    }

    public androidx.camera.core.processing.util.a e(w wVar) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = this.f1779a;
        androidx.camera.core.processing.util.h.d(atomicBoolean, false);
        androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(2, false);
        fVar.b = IdManager.DEFAULT_VERSION_NAME;
        fVar.f369c = IdManager.DEFAULT_VERSION_NAME;
        fVar.f370d = "";
        fVar.f371e = "";
        try {
            if (wVar.a()) {
                androidx.core.util.b bVarD = d(wVar);
                String str = (String) bVarD.f9858a;
                str.getClass();
                String str2 = (String) bVarD.b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    in.swiggy.android.instamart_widgets.di.b.h0("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    wVar = w.f1945d;
                }
                this.f1783f = androidx.camera.core.processing.util.h.f(str2, wVar);
                fVar.f370d = str;
                fVar.f371e = str2;
            }
            a(wVar, fVar);
            c();
            f(this.f1785h);
            fVar.b = androidx.camera.core.processing.util.h.j();
            this.f1787j = androidx.camera.core.processing.util.h.g(wVar);
            int iH = androidx.camera.core.processing.util.h.h();
            this.f1790m = iH;
            k(iH);
            this.f1780c = Thread.currentThread();
            atomicBoolean.set(true);
            String strConcat = ((String) fVar.f370d) == null ? "".concat(" glExtensions") : "";
            if (((String) fVar.f371e) == null) {
                strConcat = strConcat.concat(" eglExtensions");
            }
            if (strConcat.isEmpty()) {
                return new androidx.camera.core.processing.util.a((String) fVar.b, (String) fVar.f369c, (String) fVar.f370d, (String) fVar.f371e);
            }
            defpackage.e.f("Missing required properties:".concat(strConcat));
            return null;
        } catch (IllegalArgumentException e2) {
            e = e2;
            h();
            throw e;
        } catch (IllegalStateException e3) {
            e = e3;
            h();
            throw e;
        }
    }

    public final void f(EGLSurface eGLSurface) {
        this.f1781d.getClass();
        this.f1782e.getClass();
        if (EGL14.eglMakeCurrent(this.f1781d, eGLSurface, eGLSurface, this.f1782e)) {
            return;
        }
        defpackage.e.f("eglMakeCurrent failed");
    }

    public final void g(Surface surface) {
        androidx.camera.core.processing.util.h.d(this.f1779a, true);
        androidx.camera.core.processing.util.h.c(this.f1780c);
        HashMap map = this.b;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, androidx.camera.core.processing.util.h.f1850j);
    }

    public final void h() {
        Iterator it = this.f1787j.values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((androidx.camera.core.processing.util.f) it.next()).f1836a);
        }
        this.f1787j = Collections.EMPTY_MAP;
        this.f1788k = null;
        if (!Objects.equals(this.f1781d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f1781d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap map = this.b;
            for (androidx.camera.core.processing.util.c cVar : map.values()) {
                if (!Objects.equals(cVar.f1833a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f1781d, cVar.f1833a)) {
                    try {
                        androidx.camera.core.processing.util.h.a("eglDestroySurface");
                    } catch (IllegalStateException e2) {
                        in.swiggy.android.instamart_widgets.di.b.v("GLUtils", e2.toString(), e2);
                    }
                }
            }
            map.clear();
            if (!Objects.equals(this.f1785h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f1781d, this.f1785h);
                this.f1785h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f1782e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f1781d, this.f1782e);
                this.f1782e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f1781d);
            this.f1781d = EGL14.EGL_NO_DISPLAY;
        }
        this.f1784g = null;
        this.f1790m = -1;
        this.f1789l = GLUtils$InputFormat.UNKNOWN;
        this.f1786i = null;
        this.f1780c = null;
    }

    public final void i(Surface surface, boolean z) {
        if (this.f1786i == surface) {
            this.f1786i = null;
            f(this.f1785h);
        }
        HashMap map = this.b;
        androidx.camera.core.processing.util.c cVar = z ? (androidx.camera.core.processing.util.c) map.remove(surface) : (androidx.camera.core.processing.util.c) map.put(surface, androidx.camera.core.processing.util.h.f1850j);
        if (cVar == null || cVar == androidx.camera.core.processing.util.h.f1850j) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f1781d, cVar.f1833a);
        } catch (RuntimeException e2) {
            in.swiggy.android.instamart_widgets.di.b.i0("OpenGlRenderer", "Failed to destroy EGL surface: " + e2.getMessage(), e2);
        }
    }

    public final void j(long j2, float[] fArr, Surface surface) {
        androidx.camera.core.processing.util.h.d(this.f1779a, true);
        androidx.camera.core.processing.util.h.c(this.f1780c);
        HashMap map = this.b;
        in.swiggy.android.feature.logout.a.o(map.containsKey(surface), "The surface is not registered.");
        androidx.camera.core.processing.util.c cVarB = (androidx.camera.core.processing.util.c) map.get(surface);
        Objects.requireNonNull(cVarB);
        if (cVarB == androidx.camera.core.processing.util.h.f1850j) {
            cVarB = b(surface);
            if (cVarB == null) {
                return;
            } else {
                map.put(surface, cVarB);
            }
        }
        int i2 = cVarB.f1834c;
        int i3 = cVarB.b;
        EGLSurface eGLSurface = cVarB.f1833a;
        if (surface != this.f1786i) {
            f(eGLSurface);
            this.f1786i = surface;
            GLES20.glViewport(0, 0, i3, i2);
            GLES20.glScissor(0, 0, i3, i2);
        }
        androidx.camera.core.processing.util.f fVar = this.f1788k;
        fVar.getClass();
        if (fVar instanceof androidx.camera.core.processing.util.g) {
            GLES20.glUniformMatrix4fv(((androidx.camera.core.processing.util.g) fVar).f1840f, 1, false, fArr, 0);
            androidx.camera.core.processing.util.h.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        androidx.camera.core.processing.util.h.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f1781d, eGLSurface, j2);
        if (EGL14.eglSwapBuffers(this.f1781d, eGLSurface)) {
            return;
        }
        in.swiggy.android.instamart_widgets.di.b.h0("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        i(surface, false);
    }

    public final void k(int i2) {
        androidx.camera.core.processing.util.f fVar = (androidx.camera.core.processing.util.f) this.f1787j.get(this.f1789l);
        if (fVar == null) {
            d2.n(this.f1789l, "Unable to configure program for input format: ");
            return;
        }
        if (this.f1788k != fVar) {
            this.f1788k = fVar;
            fVar.b();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f1789l + ComposeSessionReplayConstants.Formats.COLON_SPACE + this.f1788k);
        }
        GLES20.glActiveTexture(33984);
        androidx.camera.core.processing.util.h.b("glActiveTexture");
        GLES20.glBindTexture(36197, i2);
        androidx.camera.core.processing.util.h.b("glBindTexture");
    }
}

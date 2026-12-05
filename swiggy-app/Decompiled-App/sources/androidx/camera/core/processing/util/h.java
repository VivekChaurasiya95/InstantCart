package androidx.camera.core.processing.util;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.internal.l;
import androidx.core.view.d2;
import com.google.firebase.crashlytics.internal.common.IdManager;
import defpackage.w;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1842a = {12344};
    public static final int[] b = {12445, 13632, 12344};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f1843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f1844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f1845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f1846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f1847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FloatBuffer f1848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FloatBuffer f1849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f1850j;

    static {
        Locale locale = Locale.US;
        f1843c = "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f1844d = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f1845e = new d(0);
        f1846f = new d(1);
        f1847g = new d(2);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        f1848h = floatBufferAsFloatBuffer;
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f, 1.0f};
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(fArr);
        floatBufferAsFloatBuffer2.position(0);
        f1849i = floatBufferAsFloatBuffer2;
        f1850j = new c(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static void a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        d2.l(l.z(str, ": EGL error: 0x"), Integer.toHexString(iEglGetError));
    }

    public static void b(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        d2.l(l.z(str, ": GL error 0x"), Integer.toHexString(iGlGetError));
    }

    public static void c(Thread thread) {
        in.swiggy.android.feature.logout.a.o(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    public static void d(AtomicBoolean atomicBoolean, boolean z) {
        in.swiggy.android.feature.logout.a.o(z == atomicBoolean.get(), z ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    public static void e(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        defpackage.e.f(w.D("Unable to locate '", str, "' in program"));
    }

    public static int[] f(String str, androidx.camera.core.w wVar) {
        int i2 = wVar.f1951a;
        int[] iArr = f1842a;
        if (i2 == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return b;
            }
            in.swiggy.android.instamart_widgets.di.b.h0("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    public static HashMap g(androidx.camera.core.w wVar) {
        Object gVar;
        GLUtils$InputFormat gLUtils$InputFormat;
        Map map = Collections.EMPTY_MAP;
        HashMap map2 = new HashMap();
        GLUtils$InputFormat[] gLUtils$InputFormatArrValues = GLUtils$InputFormat.values();
        int length = gLUtils$InputFormatArrValues.length;
        for (int i2 = 0; i2 < length; i2++) {
            GLUtils$InputFormat gLUtils$InputFormat2 = gLUtils$InputFormatArrValues[i2];
            d dVar = (d) map.get(gLUtils$InputFormat2);
            if (dVar != null) {
                gVar = new g(wVar, dVar);
            } else if (gLUtils$InputFormat2 == GLUtils$InputFormat.YUV || gLUtils$InputFormat2 == (gLUtils$InputFormat = GLUtils$InputFormat.DEFAULT)) {
                gVar = new g(wVar, gLUtils$InputFormat2);
            } else {
                in.swiggy.android.feature.logout.a.o(gLUtils$InputFormat2 == GLUtils$InputFormat.UNKNOWN, "Unhandled input format: " + gLUtils$InputFormat2);
                if (wVar.a()) {
                    gVar = new e("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
                } else {
                    d dVar2 = (d) map.get(gLUtils$InputFormat);
                    gVar = dVar2 != null ? new g(wVar, dVar2) : new g(wVar, gLUtils$InputFormat);
                }
            }
            Log.d("GLUtils", "Shader program for input format " + gLUtils$InputFormat2 + " created: " + gVar);
            map2.put(gLUtils$InputFormat2, gVar);
        }
        return map2;
    }

    public static int h() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i2 = iArr[0];
        GLES20.glBindTexture(36197, i2);
        b("glBindTexture " + i2);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        return i2;
    }

    public static EGLSurface i(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        defpackage.e.f("surface was null");
        return null;
    }

    public static String j() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return IdManager.DEFAULT_VERSION_NAME;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        return w.m(strGroup, CLConstants.DOT_SALT_DELIMETER, strGroup2);
    }

    public static int k(int i2, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        b("glCreateShader type=" + i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        in.swiggy.android.instamart_widgets.di.b.h0("GLUtils", "Could not compile shader: " + str);
        GLES20.glDeleteShader(iGlCreateShader);
        d2.l(w.r(i2, "Could not compile shader type ", ":"), GLES20.glGetShaderInfoLog(iGlCreateShader));
        return 0;
    }
}

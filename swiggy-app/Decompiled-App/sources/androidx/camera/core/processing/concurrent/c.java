package androidx.camera.core.processing.concurrent;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.processing.n;
import androidx.camera.core.processing.util.g;
import androidx.camera.core.processing.util.h;
import androidx.camera.core.w;
import androidx.camera.core.z0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends androidx.camera.core.processing.f {
    public int n = -1;
    public int o = -1;
    public final z0 p;
    public final z0 q;

    public c(z0 z0Var, z0 z0Var2) {
        this.p = z0Var;
        this.q = z0Var2;
    }

    @Override // androidx.camera.core.processing.f
    public final androidx.camera.core.processing.util.a e(w wVar) {
        Map map = Collections.EMPTY_MAP;
        androidx.camera.core.processing.util.a aVarE = super.e(wVar);
        this.n = h.h();
        this.o = h.h();
        return aVarE;
    }

    public final void l(long j2, Surface surface, n nVar, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        h.d(this.f1779a, true);
        h.c(this.f1780c);
        HashMap map = this.b;
        in.swiggy.android.feature.logout.a.o(map.containsKey(surface), "The surface is not registered.");
        androidx.camera.core.processing.util.c cVarB = (androidx.camera.core.processing.util.c) map.get(surface);
        Objects.requireNonNull(cVarB);
        if (cVarB == h.f1850j) {
            cVarB = b(surface);
            if (cVarB == null) {
                return;
            } else {
                map.put(surface, cVarB);
            }
        }
        androidx.camera.core.processing.util.c cVar = cVarB;
        EGLSurface eGLSurface = cVar.f1833a;
        if (surface != this.f1786i) {
            f(eGLSurface);
            this.f1786i = surface;
        }
        GLES20.glClearColor(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        GLES20.glClear(16384);
        m(cVar, nVar, surfaceTexture, this.p, this.n);
        m(cVar, nVar, surfaceTexture2, this.q, this.o);
        EGLExt.eglPresentationTimeANDROID(this.f1781d, eGLSurface, j2);
        if (EGL14.eglSwapBuffers(this.f1781d, eGLSurface)) {
            return;
        }
        in.swiggy.android.instamart_widgets.di.b.h0("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        i(surface, false);
    }

    public final void m(androidx.camera.core.processing.util.c cVar, n nVar, SurfaceTexture surfaceTexture, z0 z0Var, int i2) {
        k(i2);
        int i3 = cVar.b;
        int i4 = cVar.f1834c;
        GLES20.glViewport(0, 0, i3, i4);
        GLES20.glScissor(0, 0, i3, i4);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, nVar.f1816e, 0);
        androidx.camera.core.processing.util.f fVar = this.f1788k;
        fVar.getClass();
        if (fVar instanceof g) {
            GLES20.glUniformMatrix4fv(((g) fVar).f1840f, 1, false, fArr2, 0);
            h.b("glUniformMatrix4fv");
        }
        z0Var.getClass();
        Size size = new Size((int) (i3 * 1.0f), (int) (i4 * 1.0f));
        Size size2 = new Size(i3, i4);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArr4, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(fVar.b, 1, false, fArr5, 0);
        h.b("glUniformMatrix4fv");
        GLES20.glUniform1f(fVar.f1837c, 1.0f);
        h.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        h.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}

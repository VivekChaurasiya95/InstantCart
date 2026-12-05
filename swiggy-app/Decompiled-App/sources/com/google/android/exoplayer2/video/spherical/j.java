package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import androidx.compose.foundation.lazy.layout.r1;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements GLSurfaceView.Renderer, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f19877a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f19879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f19880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f19881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f19882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19883h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f19886k;
    public final float[] b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f19878c = new float[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f19884i = new float[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f19885j = new float[16];

    public j(k kVar, i iVar) {
        this.f19886k = kVar;
        float[] fArr = new float[16];
        this.f19879d = fArr;
        float[] fArr2 = new float[16];
        this.f19880e = fArr2;
        float[] fArr3 = new float[16];
        this.f19881f = fArr3;
        this.f19877a = iVar;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.f19883h = 3.1415927f;
    }

    @Override // com.google.android.exoplayer2.video.spherical.c
    public final synchronized void a(float[] fArr, float f2) {
        float[] fArr2 = this.f19879d;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f3 = -f2;
        this.f19883h = f3;
        Matrix.setRotateM(this.f19880e, 0, -this.f19882g, (float) Math.cos(f3), (float) Math.sin(this.f19883h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float[] fArr;
        Object objS;
        Object objS2;
        Object objS3;
        synchronized (this) {
            Matrix.multiplyMM(this.f19885j, 0, this.f19879d, 0, this.f19881f, 0);
            Matrix.multiplyMM(this.f19884i, 0, this.f19880e, 0, this.f19885j, 0);
        }
        Matrix.multiplyMM(this.f19878c, 0, this.b, 0, this.f19884i, 0);
        i iVar = this.f19877a;
        float[] fArr2 = this.f19878c;
        GLES20.glClear(16384);
        com.google.android.exoplayer2.util.c.g();
        if (iVar.f19865a.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = iVar.f19873j;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            com.google.android.exoplayer2.util.c.g();
            if (iVar.b.compareAndSet(true, false)) {
                Matrix.setIdentityM(iVar.f19870g, 0);
            }
            long timestamp = iVar.f19873j.getTimestamp();
            androidx.activity.result.i iVar2 = iVar.f19868e;
            synchronized (iVar2) {
                objS = iVar2.s(timestamp, false);
            }
            Long l2 = (Long) objS;
            if (l2 != null) {
                r1 r1Var = iVar.f19867d;
                float[] fArr3 = iVar.f19870g;
                long jLongValue = l2.longValue();
                androidx.activity.result.i iVar3 = (androidx.activity.result.i) r1Var.f4071e;
                synchronized (iVar3) {
                    objS3 = iVar3.s(jLongValue, true);
                }
                float[] fArr4 = (float[]) objS3;
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) r1Var.f4070d;
                    float f2 = fArr4[0];
                    float f3 = -fArr4[1];
                    float f4 = -fArr4[2];
                    float length = Matrix.length(f2, f3, f4);
                    if (length != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f2 / length, f3 / length, f4 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!r1Var.b) {
                        r1.j((float[]) r1Var.f4069c, (float[]) r1Var.f4070d);
                        r1Var.b = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) r1Var.f4069c, 0, (float[]) r1Var.f4070d, 0);
                }
            }
            androidx.activity.result.i iVar4 = iVar.f19869f;
            synchronized (iVar4) {
                objS2 = iVar4.s(timestamp, true);
            }
            f fVar = (f) objS2;
            if (fVar != null) {
                g gVar = iVar.f19866c;
                gVar.getClass();
                if (g.a(fVar)) {
                    gVar.f19857a = fVar.f19852c;
                    androidx.activity.result.i iVar5 = fVar.f19851a.f19850a[0];
                    androidx.activity.result.i iVar6 = new androidx.activity.result.i();
                    float[] fArr6 = (float[]) iVar5.f215c;
                    iVar6.f214a = fArr6.length / 3;
                    iVar6.f215c = com.google.android.exoplayer2.util.c.l(fArr6);
                    iVar6.f216d = com.google.android.exoplayer2.util.c.l((float[]) iVar5.f216d);
                    int i2 = iVar5.b;
                    if (i2 == 1) {
                        iVar6.b = 5;
                    } else if (i2 != 2) {
                        iVar6.b = 4;
                    } else {
                        iVar6.b = 6;
                    }
                    gVar.b = iVar6;
                    if (!fVar.f19853d) {
                        androidx.activity.result.i iVar7 = fVar.b.f19850a[0];
                        float[] fArr7 = (float[]) iVar7.f215c;
                        int length2 = fArr7.length;
                        com.google.android.exoplayer2.util.c.l(fArr7);
                        com.google.android.exoplayer2.util.c.l((float[]) iVar7.f216d);
                    }
                }
            }
        }
        Matrix.multiplyMM(iVar.f19871h, 0, fArr2, 0, iVar.f19870g, 0);
        g gVar2 = iVar.f19866c;
        int i3 = iVar.f19872i;
        float[] fArr8 = iVar.f19871h;
        androidx.activity.result.i iVar8 = gVar2.b;
        if (iVar8 == null) {
            return;
        }
        int i4 = gVar2.f19857a;
        if (i4 == 1) {
            fArr = g.f19855j;
        } else {
            fArr = i4 == 2 ? g.f19856k : g.f19854i;
        }
        GLES20.glUniformMatrix3fv(gVar2.f19860e, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(gVar2.f19859d, 1, false, fArr8, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i3);
        GLES20.glUniform1i(gVar2.f19863h, 0);
        com.google.android.exoplayer2.util.c.g();
        GLES20.glVertexAttribPointer(gVar2.f19861f, 3, 5126, false, 12, (Buffer) iVar8.f215c);
        com.google.android.exoplayer2.util.c.g();
        GLES20.glVertexAttribPointer(gVar2.f19862g, 2, 5126, false, 8, (Buffer) iVar8.f216d);
        com.google.android.exoplayer2.util.c.g();
        GLES20.glDrawArrays(iVar8.b, 0, iVar8.f214a);
        com.google.android.exoplayer2.util.c.g();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
        float f2 = i2 / i3;
        Matrix.perspectiveM(this.b, 0, f2 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f2))) * 2.0d) : 90.0f, f2, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        k kVar = this.f19886k;
        kVar.f19891e.post(new androidx.work.impl.utils.c(20, kVar, this.f19877a.b()));
    }
}

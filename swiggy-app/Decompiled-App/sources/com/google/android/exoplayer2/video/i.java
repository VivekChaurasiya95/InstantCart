package com.google.android.exoplayer2.video;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f19811h = {"y_tex", "u_tex", "v_tex"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FloatBuffer f19812i = com.google.android.exoplayer2.util.c.l(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19813a;
    public final int[] b = new int[3];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f19814c = new int[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f19815d = new int[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f19816e = new int[3];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f19817f = new AtomicReference();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.camera.camera2.internal.concurrent.a f19818g;

    public i(j jVar) {
        this.f19813a = jVar;
        for (int i2 = 0; i2 < 3; i2++) {
            int[] iArr = this.f19815d;
            this.f19816e[i2] = -1;
            iArr[i2] = -1;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        if (this.f19817f.getAndSet(null) == null) {
            return;
        }
        defpackage.e.c();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i2, int i3) {
        GLES20.glViewport(0, 0, i2, i3);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        androidx.camera.camera2.internal.concurrent.a aVar = new androidx.camera.camera2.internal.concurrent.a("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
        this.f19818g = aVar;
        GLES20.glVertexAttribPointer(aVar.e("in_pos"), 2, 5126, false, 0, (Buffer) f19812i);
        int iE = this.f19818g.e("in_tc_y");
        int[] iArr = this.f19814c;
        iArr[0] = iE;
        iArr[1] = this.f19818g.e("in_tc_u");
        iArr[2] = this.f19818g.e("in_tc_v");
        GLES20.glGetUniformLocation(this.f19818g.b, "mColorConversion");
        com.google.android.exoplayer2.util.c.g();
        int[] iArr2 = this.b;
        GLES20.glGenTextures(3, iArr2, 0);
        for (int i2 = 0; i2 < 3; i2++) {
            androidx.camera.camera2.internal.concurrent.a aVar2 = this.f19818g;
            GLES20.glUniform1i(GLES20.glGetUniformLocation(aVar2.b, f19811h[i2]), i2);
            GLES20.glActiveTexture(33984 + i2);
            GLES20.glBindTexture(3553, iArr2[i2]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
        }
        com.google.android.exoplayer2.util.c.g();
        com.google.android.exoplayer2.util.c.g();
    }
}

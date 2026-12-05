package androidx.camera.core.processing.util;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1836a;
    public int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1837c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1838d = -1;

    /* JADX WARN: Code duplicated, block: B:32:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    public f(String str, String str2) throws Throwable {
        int iK;
        int iK2;
        int iGlCreateProgram;
        try {
            iK = h.k(35633, str);
            try {
                iK2 = h.k(35632, str2);
                try {
                    iGlCreateProgram = GLES20.glCreateProgram();
                    try {
                        h.b("glCreateProgram");
                        GLES20.glAttachShader(iGlCreateProgram, iK);
                        h.b("glAttachShader");
                        GLES20.glAttachShader(iGlCreateProgram, iK2);
                        h.b("glAttachShader");
                        GLES20.glLinkProgram(iGlCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                        if (iArr[0] == 1) {
                            this.f1836a = iGlCreateProgram;
                            a();
                        } else {
                            throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        }
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        if (iK != -1) {
                            GLES20.glDeleteShader(iK);
                        }
                        if (iK2 != -1) {
                            GLES20.glDeleteShader(iK2);
                        }
                        if (iGlCreateProgram != -1) {
                            GLES20.glDeleteProgram(iGlCreateProgram);
                        }
                        throw e;
                    } catch (IllegalStateException e3) {
                        e = e3;
                        if (iK != -1) {
                            GLES20.glDeleteShader(iK);
                        }
                        if (iK2 != -1) {
                            GLES20.glDeleteShader(iK2);
                        }
                        if (iGlCreateProgram != -1) {
                            GLES20.glDeleteProgram(iGlCreateProgram);
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException | IllegalStateException e4) {
                    e = e4;
                    iGlCreateProgram = -1;
                }
            } catch (IllegalArgumentException | IllegalStateException e5) {
                e = e5;
                iK2 = -1;
                iGlCreateProgram = iK2;
                if (iK != -1) {
                    GLES20.glDeleteShader(iK);
                }
                if (iK2 != -1) {
                    GLES20.glDeleteShader(iK2);
                }
                if (iGlCreateProgram != -1) {
                    GLES20.glDeleteProgram(iGlCreateProgram);
                }
                throw e;
            }
        } catch (IllegalArgumentException | IllegalStateException e6) {
            e = e6;
            iK = -1;
            iK2 = -1;
        }
    }

    public final void a() {
        int i2 = this.f1836a;
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i2, "aPosition");
        this.f1838d = iGlGetAttribLocation;
        h.e(iGlGetAttribLocation, "aPosition");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i2, "uTransMatrix");
        this.b = iGlGetUniformLocation;
        h.e(iGlGetUniformLocation, "uTransMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i2, "uAlphaScale");
        this.f1837c = iGlGetUniformLocation2;
        h.e(iGlGetUniformLocation2, "uAlphaScale");
    }

    public void b() {
        GLES20.glUseProgram(this.f1836a);
        h.b("glUseProgram");
        GLES20.glEnableVertexAttribArray(this.f1838d);
        h.b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.f1838d, 2, 5126, false, 0, (Buffer) h.f1848h);
        h.b("glVertexAttribPointer");
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        GLES20.glUniformMatrix4fv(this.b, 1, false, fArr, 0);
        h.b("glUniformMatrix4fv");
        GLES20.glUniform1f(this.f1837c, 1.0f);
        h.b("glUniform1f");
    }
}

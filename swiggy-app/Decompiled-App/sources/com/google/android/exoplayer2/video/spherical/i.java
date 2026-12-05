package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import androidx.compose.foundation.lazy.layout.r1;
import com.google.android.exoplayer2.o0;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.google.android.exoplayer2.video.l, a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SurfaceTexture f19873j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f19876m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f19865a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f19866c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r1 f19867d = new r1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.activity.result.i f19868e = new androidx.activity.result.i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.activity.result.i f19869f = new androidx.activity.result.i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f19870g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f19871h = new float[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile int f19874k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19875l = -1;

    @Override // com.google.android.exoplayer2.video.l
    public final void a(long j2, long j3, o0 o0Var, MediaFormat mediaFormat) {
        int i2;
        ArrayList arrayListJ0;
        this.f19868e.a(j3, Long.valueOf(j2));
        byte[] bArr = o0Var.v;
        int i3 = o0Var.w;
        byte[] bArr2 = this.f19876m;
        int i4 = this.f19875l;
        this.f19876m = bArr;
        if (i3 == -1) {
            i3 = this.f19874k;
        }
        this.f19875l = i3;
        if (i4 == i3 && Arrays.equals(bArr2, this.f19876m)) {
            return;
        }
        byte[] bArr3 = this.f19876m;
        f fVar = null;
        if (bArr3 != null) {
            int i5 = this.f19875l;
            com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(bArr3);
            try {
                aVar.B(4);
                int iD = aVar.d();
                aVar.A(0);
                if (iD == 1886547818) {
                    aVar.B(8);
                    int i6 = aVar.b;
                    int i7 = aVar.f15603c;
                    while (true) {
                        if (i6 < i7) {
                            int iD2 = aVar.d() + i6;
                            if (iD2 > i6 && iD2 <= i7) {
                                int iD3 = aVar.d();
                                if (iD3 != 2037673328 && iD3 != 1836279920) {
                                    aVar.A(iD2);
                                    i6 = iD2;
                                }
                                aVar.z(iD2);
                                arrayListJ0 = in.swiggy.android.feature.egregiouscart.d.j0(aVar);
                            }
                        }
                        arrayListJ0 = null;
                    }
                } else {
                    arrayListJ0 = in.swiggy.android.feature.egregiouscart.d.j0(aVar);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListJ0 != null) {
                int size = arrayListJ0.size();
                if (size == 1) {
                    e eVar = (e) arrayListJ0.get(0);
                    fVar = new f(eVar, eVar, i5);
                } else if (size == 2) {
                    fVar = new f((e) arrayListJ0.get(0), (e) arrayListJ0.get(1), i5);
                }
            }
        }
        if (fVar == null || !g.a(fVar)) {
            int i8 = this.f19875l;
            float radians = (float) Math.toRadians(180.0d);
            float radians2 = (float) Math.toRadians(360.0d);
            float f2 = radians / 36.0f;
            float f3 = radians2 / 72.0f;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < 36; i11 = i2) {
                float f4 = radians / 2.0f;
                float f5 = (i11 * f2) - f4;
                i2 = i11 + 1;
                float f6 = (i2 * f2) - f4;
                int i12 = 0;
                while (i12 < 73) {
                    int i13 = i2;
                    int i14 = 0;
                    int i15 = 2;
                    while (i14 < i15) {
                        float f7 = radians;
                        float f8 = i12 * f3;
                        float f9 = radians2;
                        double d2 = (f8 + 3.1415927f) - (radians2 / 2.0f);
                        double d3 = i14 == 0 ? f5 : f6;
                        fArr[i9] = -((float) (Math.cos(d3) * Math.sin(d2) * 50.0d));
                        fArr[i9 + 1] = (float) (Math.sin(d3) * 50.0d);
                        int i16 = i9 + 3;
                        float f10 = f2;
                        fArr[i9 + 2] = (float) (Math.cos(d3) * Math.cos(d2) * 50.0d);
                        fArr2[i10] = f8 / f9;
                        int i17 = i10 + 2;
                        fArr2[i10 + 1] = ((i11 + i14) * f10) / f7;
                        if ((i12 == 0 && i14 == 0) || (i12 == 72 && i14 == 1)) {
                            System.arraycopy(fArr, i9, fArr, i16, 3);
                            i9 += 6;
                            i15 = 2;
                            System.arraycopy(fArr2, i10, fArr2, i17, 2);
                            i10 += 4;
                        } else {
                            i15 = 2;
                            i9 = i16;
                            i10 = i17;
                        }
                        i14++;
                        radians = f7;
                        f2 = f10;
                        radians2 = f9;
                    }
                    i12++;
                    i2 = i13;
                }
            }
            e eVar2 = new e(new androidx.activity.result.i(0, 1, fArr, fArr2));
            fVar = new f(eVar2, eVar2, i8);
        }
        this.f19869f.a(j3, fVar);
    }

    public final SurfaceTexture b() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        com.google.android.exoplayer2.util.c.g();
        g gVar = this.f19866c;
        gVar.getClass();
        androidx.camera.camera2.internal.concurrent.a aVar = new androidx.camera.camera2.internal.concurrent.a("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        gVar.f19858c = aVar;
        gVar.f19859d = GLES20.glGetUniformLocation(aVar.b, "uMvpMatrix");
        gVar.f19860e = GLES20.glGetUniformLocation(gVar.f19858c.b, "uTexMatrix");
        gVar.f19861f = gVar.f19858c.e("aPosition");
        gVar.f19862g = gVar.f19858c.e("aTexCoords");
        gVar.f19863h = GLES20.glGetUniformLocation(gVar.f19858c.b, "uTexture");
        com.google.android.exoplayer2.util.c.g();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        com.google.android.exoplayer2.util.c.g();
        this.f19872i = iArr[0];
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f19872i);
        this.f19873j = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.google.android.exoplayer2.video.spherical.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f19864a.f19865a.set(true);
            }
        });
        return this.f19873j;
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public final void c(long j2, float[] fArr) {
        ((androidx.activity.result.i) this.f19867d.f4071e).a(j2, fArr);
    }

    @Override // com.google.android.exoplayer2.video.spherical.a
    public final void d() {
        this.f19868e.g();
        r1 r1Var = this.f19867d;
        ((androidx.activity.result.i) r1Var.f4071e).g();
        r1Var.b = false;
        this.b.set(true);
    }
}

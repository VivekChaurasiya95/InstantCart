package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.google.android.exoplayer2.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.exoplayer2.decoder.e f19843m;
    public final com.bumptech.glide.util.a n;
    public long o;
    public a p;
    public long q;

    public b() {
        super(6);
        this.f19843m = new com.google.android.exoplayer2.decoder.e(1);
        this.n = new com.bumptech.glide.util.a();
    }

    @Override // com.google.android.exoplayer2.e, com.google.android.exoplayer2.q1
    public final void b(int i2, Object obj) {
        if (i2 == 8) {
            this.p = (a) obj;
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final String h() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.e
    public final boolean j() {
        return i();
    }

    @Override // com.google.android.exoplayer2.e
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e
    public final void l() {
        a aVar = this.p;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void n(long j2, boolean z) {
        this.q = Long.MIN_VALUE;
        a aVar = this.p;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final void r(o0[] o0VarArr, long j2, long j3) {
        this.o = j3;
    }

    @Override // com.google.android.exoplayer2.e
    public final void t(long j2, long j3) {
        float[] fArr;
        while (!i() && this.q < 100000 + j2) {
            com.google.android.exoplayer2.decoder.e eVar = this.f19843m;
            eVar.e();
            in.swiggy.android.widget.compact.item.compose.factory.j jVar = this.b;
            jVar.i();
            if (s(jVar, eVar, 0) != -4 || eVar.c(4)) {
                return;
            }
            this.q = eVar.f17158f;
            if (this.p != null && !eVar.c(Integer.MIN_VALUE)) {
                eVar.i();
                ByteBuffer byteBuffer = eVar.f17156d;
                int i2 = x.f19759a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    com.bumptech.glide.util.a aVar = this.n;
                    aVar.y(iLimit, bArrArray);
                    aVar.A(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i3 = 0; i3 < 3; i3++) {
                        fArr2[i3] = Float.intBitsToFloat(aVar.f());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.p.c(this.q - this.o, fArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.e
    public final int x(o0 o0Var) {
        return "application/x-camera-motion".equals(o0Var.f18089l) ? com.google.android.exoplayer2.e.e(4, 0, 0) : com.google.android.exoplayer2.e.e(0, 0, 0);
    }
}

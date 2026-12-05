package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements k {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f17016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f17017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f17018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f17019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k0 f17021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f17022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShortBuffer f17023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteBuffer f17024m;
    public long n;
    public long o;
    public boolean p;

    @Override // com.google.android.exoplayer2.audio.k
    public final boolean a() {
        if (this.f17017f.f16989a != -1) {
            return Math.abs(this.f17014c - 1.0f) >= 1.0E-4f || Math.abs(this.f17015d - 1.0f) >= 1.0E-4f || this.f17017f.f16989a != this.f17016e.f16989a;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final ByteBuffer b() {
        k0 k0Var = this.f17021j;
        if (k0Var != null) {
            int i2 = k0Var.b;
            int i3 = k0Var.f17009m * i2 * 2;
            if (i3 > 0) {
                if (this.f17022k.capacity() < i3) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    this.f17022k = byteBufferOrder;
                    this.f17023l = byteBufferOrder.asShortBuffer();
                } else {
                    this.f17022k.clear();
                    this.f17023l.clear();
                }
                ShortBuffer shortBuffer = this.f17023l;
                int iMin = Math.min(shortBuffer.remaining() / i2, k0Var.f17009m);
                int i4 = iMin * i2;
                shortBuffer.put(k0Var.f17008l, 0, i4);
                int i5 = k0Var.f17009m - iMin;
                k0Var.f17009m = i5;
                short[] sArr = k0Var.f17008l;
                System.arraycopy(sArr, i4, sArr, 0, i5 * i2);
                this.o += (long) i3;
                this.f17022k.limit(i3);
                this.f17024m = this.f17022k;
            }
        }
        ByteBuffer byteBuffer = this.f17024m;
        this.f17024m = k.f16997a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            k0 k0Var = this.f17021j;
            k0Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i2 = k0Var.b;
            int i3 = iRemaining2 / i2;
            short[] sArrC = k0Var.c(k0Var.f17006j, k0Var.f17007k, i3);
            k0Var.f17006j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, k0Var.f17007k * i2, ((i3 * i2) * 2) / 2);
            k0Var.f17007k += i3;
            k0Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final j d(j jVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (jVar.f16990c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(jVar);
        }
        int i2 = this.b;
        if (i2 == -1) {
            i2 = jVar.f16989a;
        }
        this.f17016e = jVar;
        j jVar2 = new j(i2, jVar.b, 2);
        this.f17017f = jVar2;
        this.f17020i = true;
        return jVar2;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void e() {
        k0 k0Var = this.f17021j;
        if (k0Var != null) {
            int i2 = k0Var.f17007k;
            float f2 = k0Var.f16999c;
            float f3 = k0Var.f17000d;
            int i3 = k0Var.f17009m + ((int) ((((i2 / (f2 / f3)) + k0Var.o) / (k0Var.f17001e * f3)) + 0.5f));
            short[] sArr = k0Var.f17006j;
            int i4 = k0Var.f17004h * 2;
            k0Var.f17006j = k0Var.c(sArr, i2, i4 + i2);
            int i5 = 0;
            while (true) {
                int i6 = k0Var.b;
                if (i5 >= i4 * i6) {
                    break;
                }
                k0Var.f17006j[(i6 * i2) + i5] = 0;
                i5++;
            }
            k0Var.f17007k = i4 + k0Var.f17007k;
            k0Var.f();
            if (k0Var.f17009m > i3) {
                k0Var.f17009m = i3;
            }
            k0Var.f17007k = 0;
            k0Var.r = 0;
            k0Var.o = 0;
        }
        this.p = true;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final boolean f() {
        if (!this.p) {
            return false;
        }
        k0 k0Var = this.f17021j;
        return k0Var == null || (k0Var.f17009m * k0Var.b) * 2 == 0;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void flush() {
        if (a()) {
            j jVar = this.f17016e;
            this.f17018g = jVar;
            j jVar2 = this.f17017f;
            this.f17019h = jVar2;
            if (this.f17020i) {
                this.f17021j = new k0(jVar.f16989a, jVar.b, jVar2.f16989a, this.f17014c, this.f17015d);
            } else {
                k0 k0Var = this.f17021j;
                if (k0Var != null) {
                    k0Var.f17007k = 0;
                    k0Var.f17009m = 0;
                    k0Var.o = 0;
                    k0Var.p = 0;
                    k0Var.q = 0;
                    k0Var.r = 0;
                    k0Var.s = 0;
                    k0Var.t = 0;
                    k0Var.u = 0;
                    k0Var.v = 0;
                }
            }
        }
        this.f17024m = k.f16997a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void reset() {
        this.f17014c = 1.0f;
        this.f17015d = 1.0f;
        j jVar = j.f16988e;
        this.f17016e = jVar;
        this.f17017f = jVar;
        this.f17018g = jVar;
        this.f17019h = jVar;
        ByteBuffer byteBuffer = k.f16997a;
        this.f17022k = byteBuffer;
        this.f17023l = byteBuffer.asShortBuffer();
        this.f17024m = byteBuffer;
        this.b = -1;
        this.f17020i = false;
        this.f17021j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}

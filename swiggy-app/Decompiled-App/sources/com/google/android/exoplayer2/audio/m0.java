package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f17033m;
    public int n;
    public long o;

    @Override // com.google.android.exoplayer2.audio.u, com.google.android.exoplayer2.audio.k
    public final ByteBuffer b() {
        int i2;
        if (super.f() && (i2 = this.n) > 0) {
            k(i2).put(this.f17033m, 0, this.n).flip();
            this.n = 0;
        }
        return super.b();
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i2 = iLimit - iPosition;
        if (i2 == 0) {
            return;
        }
        int iMin = Math.min(i2, this.f17032l);
        this.o += (long) (iMin / this.b.f16991d);
        this.f17032l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f17032l > 0) {
            return;
        }
        int i3 = i2 - iMin;
        int length = (this.n + i3) - this.f17033m.length;
        ByteBuffer byteBufferK = k(length);
        int i4 = com.google.android.exoplayer2.util.x.i(length, 0, this.n);
        byteBufferK.put(this.f17033m, 0, i4);
        int i5 = com.google.android.exoplayer2.util.x.i(length - i4, 0, i3);
        byteBuffer.limit(byteBuffer.position() + i5);
        byteBufferK.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i6 = i3 - i5;
        int i7 = this.n - i4;
        this.n = i7;
        byte[] bArr = this.f17033m;
        System.arraycopy(bArr, i4, bArr, 0, i7);
        byteBuffer.get(this.f17033m, this.n, i6);
        this.n += i6;
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.u, com.google.android.exoplayer2.audio.k
    public final boolean f() {
        return super.f() && this.n == 0;
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final j g(j jVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (jVar.f16990c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(jVar);
        }
        this.f17031k = true;
        return (this.f17029i == 0 && this.f17030j == 0) ? j.f16988e : jVar;
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void h() {
        if (this.f17031k) {
            this.f17031k = false;
            int i2 = this.f17030j;
            int i3 = this.b.f16991d;
            this.f17033m = new byte[i2 * i3];
            this.f17032l = this.f17029i * i3;
        }
        this.n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void i() {
        if (this.f17031k) {
            int i2 = this.n;
            if (i2 > 0) {
                this.o += (long) (i2 / this.b.f16991d);
            }
            this.n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void j() {
        this.f17033m = com.google.android.exoplayer2.util.x.f19763f;
    }
}

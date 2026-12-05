package com.google.android.exoplayer2.audio;

import com.newrelic.agent.android.util.Constants;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f16992i = 150000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f16993j = 20000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final short f16994k = 1024;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16996m;
    public byte[] n;
    public byte[] o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public long t;

    public j0() {
        byte[] bArr = com.google.android.exoplayer2.util.x.f19763f;
        this.n = bArr;
        this.o = bArr;
    }

    @Override // com.google.android.exoplayer2.audio.u, com.google.android.exoplayer2.audio.k
    public final boolean a() {
        return this.f16996m;
    }

    @Override // com.google.android.exoplayer2.audio.k
    public final void c(ByteBuffer byteBuffer) {
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.f17065g.hasRemaining()) {
            int i2 = this.p;
            if (i2 == 0) {
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.n.length));
                int iLimit2 = byteBuffer.limit() - 2;
                while (true) {
                    if (iLimit2 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    } else {
                        if (Math.abs((int) byteBuffer.getShort(iLimit2)) > this.f16994k) {
                            int i3 = this.f16995l;
                            iPosition = ((iLimit2 / i3) * i3) + i3;
                            break;
                        }
                        iLimit2 -= 2;
                    }
                }
                if (iPosition == byteBuffer.position()) {
                    this.p = 1;
                } else {
                    byteBuffer.limit(iPosition);
                    int iRemaining = byteBuffer.remaining();
                    k(iRemaining).put(byteBuffer).flip();
                    if (iRemaining > 0) {
                        this.s = true;
                    }
                }
                byteBuffer.limit(iLimit);
            } else if (i2 == 1) {
                int iLimit3 = byteBuffer.limit();
                int iL = l(byteBuffer);
                int iPosition2 = iL - byteBuffer.position();
                byte[] bArr = this.n;
                int length = bArr.length;
                int i4 = this.q;
                int i5 = length - i4;
                if (iL >= iLimit3 || iPosition2 >= i5) {
                    int iMin = Math.min(iPosition2, i5);
                    byteBuffer.limit(byteBuffer.position() + iMin);
                    byteBuffer.get(this.n, this.q, iMin);
                    int i6 = this.q + iMin;
                    this.q = i6;
                    byte[] bArr2 = this.n;
                    if (i6 == bArr2.length) {
                        if (this.s) {
                            m(this.r, bArr2);
                            this.t += (long) ((this.q - (this.r * 2)) / this.f16995l);
                        } else {
                            this.t += (long) ((i6 - this.r) / this.f16995l);
                        }
                        n(this.q, this.n, byteBuffer);
                        this.q = 0;
                        this.p = 2;
                    }
                    byteBuffer.limit(iLimit3);
                } else {
                    m(i4, bArr);
                    this.q = 0;
                    this.p = 0;
                }
            } else {
                if (i2 != 2) {
                    kotlinx.io.a.z();
                    return;
                }
                int iLimit4 = byteBuffer.limit();
                int iL2 = l(byteBuffer);
                byteBuffer.limit(iL2);
                this.t += (long) (byteBuffer.remaining() / this.f16995l);
                n(this.r, this.o, byteBuffer);
                if (iL2 < iLimit4) {
                    m(this.r, this.o);
                    this.p = 0;
                    byteBuffer.limit(iLimit4);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final j g(j jVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (jVar.f16990c == 2) {
            return this.f16996m ? jVar : j.f16988e;
        }
        throw new AudioProcessor$UnhandledAudioFormatException(jVar);
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void h() {
        if (this.f16996m) {
            j jVar = this.b;
            int i2 = jVar.f16991d;
            this.f16995l = i2;
            int i3 = jVar.f16989a;
            int i4 = ((int) ((this.f16992i * ((long) i3)) / Constants.Network.MAX_PAYLOAD_SIZE)) * i2;
            if (this.n.length != i4) {
                this.n = new byte[i4];
            }
            int i5 = ((int) ((this.f16993j * ((long) i3)) / Constants.Network.MAX_PAYLOAD_SIZE)) * i2;
            this.r = i5;
            if (this.o.length != i5) {
                this.o = new byte[i5];
            }
        }
        this.p = 0;
        this.t = 0L;
        this.q = 0;
        this.s = false;
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void i() {
        int i2 = this.q;
        if (i2 > 0) {
            m(i2, this.n);
        }
        if (this.s) {
            return;
        }
        this.t += (long) (this.r / this.f16995l);
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void j() {
        this.f16996m = false;
        this.r = 0;
        byte[] bArr = com.google.android.exoplayer2.util.x.f19763f;
        this.n = bArr;
        this.o = bArr;
    }

    public final int l(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f16994k) {
                int i2 = this.f16995l;
                return (iPosition / i2) * i2;
            }
        }
        return byteBuffer.limit();
    }

    public final void m(int i2, byte[] bArr) {
        k(i2).put(bArr, 0, i2).flip();
        if (i2 > 0) {
            this.s = true;
        }
    }

    public final void n(int i2, byte[] bArr, ByteBuffer byteBuffer) {
        int iMin = Math.min(byteBuffer.remaining(), this.r);
        int i3 = this.r - iMin;
        System.arraycopy(bArr, i2 - i3, this.o, 0, i3);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.o, i3, iMin);
    }
}

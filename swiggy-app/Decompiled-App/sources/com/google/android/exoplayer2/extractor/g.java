package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.m0;
import com.newrelic.agent.android.util.Streams;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements k {
    public final com.google.android.exoplayer2.upstream.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17291d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17294g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f17292e = new byte[Streams.DEFAULT_BUFFER_SIZE];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17289a = new byte[4096];

    static {
        m0.a("goog.exo.extractor");
    }

    public g(com.google.android.exoplayer2.upstream.g gVar, long j2, long j3) {
        this.b = gVar;
        this.f17291d = j2;
        this.f17290c = j3;
    }

    public final boolean b(int i2, boolean z) throws EOFException, InterruptedIOException {
        d(i2);
        int iE = this.f17294g - this.f17293f;
        while (iE < i2) {
            g gVar = this;
            int i3 = i2;
            boolean z2 = z;
            iE = gVar.e(this.f17292e, this.f17293f, i3, iE, z2);
            if (iE == -1) {
                return false;
            }
            gVar.f17294g = gVar.f17293f + iE;
            this = gVar;
            i2 = i3;
            z = z2;
        }
        this.f17293f += i2;
        return true;
    }

    public final void d(int i2) {
        int i3 = this.f17293f + i2;
        byte[] bArr = this.f17292e;
        if (i3 > bArr.length) {
            this.f17292e = Arrays.copyOf(this.f17292e, com.google.android.exoplayer2.util.x.i(bArr.length * 2, Streams.DEFAULT_BUFFER_SIZE + i3, i3 + 524288));
        }
    }

    public final int e(byte[] bArr, int i2, int i3, int i4, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i5 = this.b.read(bArr, i2 + i4, i3 - i4);
        if (i5 != -1) {
            return i4 + i5;
        }
        if (i4 == 0 && z) {
            return -1;
        }
        kotlinx.io.a.o();
        return 0;
    }

    public final void f(int i2) {
        int i3 = this.f17294g - i2;
        this.f17294g = i3;
        this.f17293f = 0;
        byte[] bArr = this.f17292e;
        byte[] bArr2 = i3 < bArr.length - 524288 ? new byte[Streams.DEFAULT_BUFFER_SIZE + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.f17292e = bArr2;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final long getLength() {
        return this.f17290c;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final long getPosition() {
        return this.f17291d;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final boolean i(byte[] bArr, int i2, int i3, boolean z) {
        if (!b(i3, z)) {
            return false;
        }
        System.arraycopy(this.f17292e, this.f17293f - i3, bArr, i2, i3);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final void l() {
        this.f17293f = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final boolean m(byte[] bArr, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i4 = this.f17294g;
        if (i4 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i4, i3);
            System.arraycopy(this.f17292e, 0, bArr, i2, iMin);
            f(iMin);
        }
        int iE = iMin;
        while (iE < i3 && iE != -1) {
            iE = e(bArr, i2, i3, iE, z);
        }
        if (iE != -1) {
            this.f17291d += (long) iE;
        }
        return iE != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final void n(int i2, byte[] bArr, int i3) {
        i(bArr, i2, i3, false);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final long p() {
        return this.f17291d + ((long) this.f17293f);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final void r(int i2) throws EOFException, InterruptedIOException {
        b(i2, false);
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        g gVar;
        int i4 = this.f17294g;
        int iE = 0;
        if (i4 != 0) {
            int iMin = Math.min(i4, i3);
            System.arraycopy(this.f17292e, 0, bArr, i2, iMin);
            f(iMin);
            iE = iMin;
        }
        if (iE == 0) {
            gVar = this;
            iE = gVar.e(bArr, i2, i3, 0, true);
        } else {
            gVar = this;
        }
        if (iE != -1) {
            gVar.f17291d += (long) iE;
        }
        return iE;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final void readFully(byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        m(bArr, i2, i3, false);
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final int s(int i2, byte[] bArr, int i3) throws EOFException, InterruptedIOException {
        g gVar;
        int iMin;
        d(i3);
        int i4 = this.f17294g;
        int i5 = this.f17293f;
        int i6 = i4 - i5;
        if (i6 == 0) {
            gVar = this;
            iMin = gVar.e(this.f17292e, i5, i3, 0, true);
            if (iMin == -1) {
                return -1;
            }
            gVar.f17294g += iMin;
        } else {
            gVar = this;
            iMin = Math.min(i3, i6);
        }
        System.arraycopy(gVar.f17292e, gVar.f17293f, bArr, i2, iMin);
        gVar.f17293f += iMin;
        return iMin;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final int t(int i2) throws EOFException, InterruptedIOException {
        g gVar;
        int iMin = Math.min(this.f17294g, i2);
        f(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f17289a;
            gVar = this;
            iMin = gVar.e(bArr, 0, Math.min(i2, bArr.length), 0, true);
        } else {
            gVar = this;
        }
        if (iMin != -1) {
            gVar.f17291d += (long) iMin;
        }
        return iMin;
    }

    @Override // com.google.android.exoplayer2.extractor.k
    public final void w(int i2) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f17294g, i2);
        f(iMin);
        int iE = iMin;
        while (iE < i2 && iE != -1) {
            byte[] bArr = this.f17289a;
            iE = e(bArr, -iE, Math.min(i2, bArr.length + iE), iE, false);
        }
        if (iE != -1) {
            this.f17291d += (long) iE;
        }
    }
}

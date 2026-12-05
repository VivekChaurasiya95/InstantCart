package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f17067i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f17068j;

    @Override // com.google.android.exoplayer2.audio.k
    public final void c(ByteBuffer byteBuffer) {
        int[] iArr = this.f17068j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.b.f16991d) * this.f17061c.f16991d);
        while (iPosition < iLimit) {
            for (int i2 : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i2 * 2) + iPosition));
            }
            iPosition += this.b.f16991d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final j g(j jVar) throws AudioProcessor$UnhandledAudioFormatException {
        int[] iArr = this.f17067i;
        if (iArr == null) {
            return j.f16988e;
        }
        int i2 = jVar.f16990c;
        int i3 = jVar.b;
        if (i2 != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(jVar);
        }
        boolean z = i3 != iArr.length;
        int i4 = 0;
        while (i4 < iArr.length) {
            int i5 = iArr[i4];
            if (i5 >= i3) {
                throw new AudioProcessor$UnhandledAudioFormatException(jVar);
            }
            z |= i5 != i4;
            i4++;
        }
        return z ? new j(jVar.f16989a, iArr.length, 2) : j.f16988e;
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void h() {
        this.f17068j = this.f17067i;
    }

    @Override // com.google.android.exoplayer2.audio.u
    public final void j() {
        this.f17068j = null;
        this.f17067i = null;
    }
}

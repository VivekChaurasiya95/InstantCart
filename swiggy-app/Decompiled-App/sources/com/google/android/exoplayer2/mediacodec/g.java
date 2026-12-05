package com.google.android.exoplayer2.mediacodec;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.google.android.exoplayer2.decoder.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17933k;

    @Override // com.google.android.exoplayer2.decoder.e
    public final void e() {
        super.e();
        this.f17932j = 0;
    }

    public final boolean j(com.google.android.exoplayer2.decoder.e eVar) {
        ByteBuffer byteBuffer;
        com.google.android.exoplayer2.util.c.e(!eVar.c(1073741824));
        com.google.android.exoplayer2.util.c.e(!eVar.c(268435456));
        com.google.android.exoplayer2.util.c.e(!eVar.c(4));
        int i2 = this.f17932j;
        if (i2 > 0) {
            if (i2 >= this.f17933k || eVar.c(Integer.MIN_VALUE) != c(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = eVar.f17156d;
            if (byteBuffer2 != null && (byteBuffer = this.f17156d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i3 = this.f17932j;
        this.f17932j = i3 + 1;
        if (i3 == 0) {
            this.f17158f = eVar.f17158f;
            if (eVar.c(1)) {
                this.b = 1;
            }
        }
        if (eVar.c(Integer.MIN_VALUE)) {
            this.b = Integer.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = eVar.f17156d;
        if (byteBuffer3 != null) {
            h(byteBuffer3.remaining());
            this.f17156d.put(byteBuffer3);
        }
        this.f17931i = eVar.f17158f;
        return true;
    }
}

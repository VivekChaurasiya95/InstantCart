package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.o0;
import java.io.EOFException;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f17296a = new byte[4096];

    @Override // com.google.android.exoplayer2.extractor.v
    public final int a(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z) throws EOFException {
        byte[] bArr = this.f17296a;
        int i3 = gVar.read(bArr, 0, Math.min(bArr.length, i2));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        kotlinx.io.a.o();
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void b(o0 o0Var) {
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void c(int i2, com.bumptech.glide.util.a aVar) {
        aVar.B(i2);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void e(long j2, int i2, int i3, int i4, u uVar) {
    }
}

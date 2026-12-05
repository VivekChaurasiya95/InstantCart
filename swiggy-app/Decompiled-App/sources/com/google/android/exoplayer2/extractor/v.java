package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public interface v {
    int a(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z);

    void b(o0 o0Var);

    void c(int i2, com.bumptech.glide.util.a aVar);

    default int d(com.google.android.exoplayer2.upstream.g gVar, int i2, boolean z) {
        return a(gVar, i2, z);
    }

    void e(long j2, int i2, int i3, int i4, u uVar);
}

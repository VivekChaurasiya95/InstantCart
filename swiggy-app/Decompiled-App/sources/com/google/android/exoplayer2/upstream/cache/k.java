package com.google.android.exoplayer2.upstream.cache;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface k {
    static long a(k kVar) {
        byte[] bArr = (byte[]) ((l) kVar).b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}

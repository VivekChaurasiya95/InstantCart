package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f19689a = new x();

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(m mVar) throws IOException {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(q qVar) {
    }
}

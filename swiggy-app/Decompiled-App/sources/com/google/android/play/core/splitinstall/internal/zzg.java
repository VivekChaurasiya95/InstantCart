package com.google.android.play.core.splitinstall.internal;

import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes4.dex */
final class zzg extends zzh {
    public final byte[] b;

    public zzg(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.b = bArr;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.b;
    }
}

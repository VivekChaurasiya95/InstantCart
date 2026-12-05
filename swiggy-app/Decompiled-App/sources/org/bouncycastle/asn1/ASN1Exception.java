package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class ASN1Exception extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IllegalArgumentException f89255a;

    public ASN1Exception(String str, IllegalArgumentException illegalArgumentException) {
        super(str);
        this.f89255a = illegalArgumentException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f89255a;
    }
}

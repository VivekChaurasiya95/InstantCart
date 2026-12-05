package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes8.dex */
public class ASN1ParsingException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f89256a;

    public ASN1ParsingException(String str, Exception exc) {
        super(str);
        this.f89256a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f89256a;
    }
}

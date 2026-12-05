package org.apache.xml.security.signature;

/* JADX INFO: loaded from: classes8.dex */
public class MissingResourceFailureException extends XMLSignatureException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Reference f89133c;

    public MissingResourceFailureException(String str, Reference reference) {
        super(str);
        this.f89133c = reference;
    }

    public MissingResourceFailureException(String str, Object[] objArr, Exception exc, Reference reference) {
        super(str, objArr, exc);
        this.f89133c = reference;
    }
}

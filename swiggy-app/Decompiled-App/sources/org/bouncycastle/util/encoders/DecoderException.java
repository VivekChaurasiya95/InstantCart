package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes8.dex */
public class DecoderException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f90045a;

    public DecoderException(String str, Exception exc) {
        super(str);
        this.f90045a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f90045a;
    }
}

package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes8.dex */
public class EncoderException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Exception f90046a;

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f90046a;
    }
}

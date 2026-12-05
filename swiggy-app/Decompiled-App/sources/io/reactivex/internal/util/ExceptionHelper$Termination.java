package io.reactivex.internal.util;

/* JADX INFO: loaded from: classes8.dex */
final class ExceptionHelper$Termination extends Throwable {
    private static final long serialVersionUID = -4649703670690200604L;

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}

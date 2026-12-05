package kotlin.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface f extends CoroutineContext.Element {

    @NotNull
    public static final e i1 = e.f87366a;

    d interceptContinuation(d dVar);

    void releaseInterceptedContinuation(d dVar);
}

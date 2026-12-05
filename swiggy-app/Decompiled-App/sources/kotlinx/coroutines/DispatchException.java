package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lkotlinx/coroutines/DispatchException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DispatchException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f87695a;

    public DispatchException(Throwable th, z zVar, CoroutineContext coroutineContext) {
        super("Coroutine dispatcher " + zVar + " threw an exception, context = " + coroutineContext, th);
        this.f87695a = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f87695a;
    }
}

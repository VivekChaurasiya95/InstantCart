package in.swiggy.android.overlay.handler;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.overlay.handler.OverlayUseCaseHandler", f = "OverlayUseCaseHandler.kt", l = {287}, m = "removeLowerOverlaysIfExists", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OverlayUseCaseHandler$removeLowerOverlaysIfExists$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61311a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61312c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayUseCaseHandler$removeLowerOverlaysIfExists$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61311a = obj;
        this.f61312c |= Integer.MIN_VALUE;
        return this.b.f(null, 0, this);
    }
}

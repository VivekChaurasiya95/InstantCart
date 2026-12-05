package in.swiggy.android.imCart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.UrlPreheatingObject", f = "UrlPreheatingObject.kt", l = {251, 195}, m = "internalCleanup", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class UrlPreheatingObject$internalCleanup$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f51992a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f51993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrlPreheatingObject$internalCleanup$1(ContinuationImpl continuationImpl) {
        super(continuationImpl);
        dagger.a aVar = v0.f52491a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f51993c = obj;
        this.f51994d |= Integer.MIN_VALUE;
        return v0.a(this);
    }
}

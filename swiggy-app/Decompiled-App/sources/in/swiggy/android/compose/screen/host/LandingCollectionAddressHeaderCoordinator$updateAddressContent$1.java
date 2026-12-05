package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionAddressHeaderCoordinator", f = "LandingCollectionAddressHeaderCoordinator.kt", l = {119}, m = "updateAddressContent", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LandingCollectionAddressHeaderCoordinator$updateAddressContent$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.dls.icon.compose.b f33970a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e5 f33971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionAddressHeaderCoordinator$updateAddressContent$1(e5 e5Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33971c = e5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f33972d |= Integer.MIN_VALUE;
        return e5.a(this.f33971c, null, this);
    }
}

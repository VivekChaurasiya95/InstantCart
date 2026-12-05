package in.swiggy.android.feature.rating.sampling.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.rating.sampling.viewmodel.RatingSampleHalfCardViewModel", f = "RatingSampleHalfCardViewModel.kt", l = {350}, m = "onSubmitSuccess", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RatingSampleHalfCardViewModel$onSubmitSuccess$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49957a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49958c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingSampleHalfCardViewModel$onSubmitSuccess$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49957a = obj;
        this.f49958c |= Integer.MIN_VALUE;
        return c.R3(this.b, this);
    }
}

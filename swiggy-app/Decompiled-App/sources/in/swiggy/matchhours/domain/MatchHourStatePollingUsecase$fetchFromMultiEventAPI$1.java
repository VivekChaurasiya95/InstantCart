package in.swiggy.matchhours.domain;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.matchhours.domain.MatchHourStatePollingUsecase", f = "MatchHourStatePollingUsecase.kt", l = {130}, m = "fetchFromMultiEventAPI", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f85096a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85097c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchHourStatePollingUsecase$fetchFromMultiEventAPI$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f85096a = obj;
        this.f85097c |= Integer.MIN_VALUE;
        return this.b.b(false, null, this);
    }
}

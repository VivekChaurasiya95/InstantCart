package in.swiggy.android.track.viewmodels.v3.directions;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.track.viewmodels.v3.directions.DirectionsUtils$provideSwiggyApi$1", f = "DirectionsUtils.kt", l = {JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "getDirections", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DirectionsUtils$provideSwiggyApi$1$getDirections$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67853a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67854c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsUtils$provideSwiggyApi$1$getDirections$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f67853a = obj;
        this.f67854c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}

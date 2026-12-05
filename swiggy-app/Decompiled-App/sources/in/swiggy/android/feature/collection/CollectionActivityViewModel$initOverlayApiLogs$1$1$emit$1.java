package in.swiggy.android.feature.collection;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionActivityViewModel$initOverlayApiLogs$1$1", f = "CollectionActivityViewModel.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f47969a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47970c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionActivityViewModel$initOverlayApiLogs$1$1$emit$1(b bVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47969a = obj;
        this.f47970c |= Integer.MIN_VALUE;
        return this.b.b(null, this);
    }
}

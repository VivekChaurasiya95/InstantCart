package in.swiggy.koordinates.compass.directions;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.koordinates.compass.directions.DirectionsRepositoryImpl", f = "DirectionsRepositoryImpl.kt", l = {73}, m = "fetchLocalData", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DirectionsRepositoryImpl$fetchLocalData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.directions.data.a f84873a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f84874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84875d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsRepositoryImpl$fetchLocalData$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f84874c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f84875d |= Integer.MIN_VALUE;
        return this.f84874c.a(null, this);
    }
}

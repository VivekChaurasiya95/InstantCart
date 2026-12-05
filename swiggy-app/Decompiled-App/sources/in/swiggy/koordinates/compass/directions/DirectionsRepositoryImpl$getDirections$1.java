package in.swiggy.koordinates.compass.directions;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.koordinates.compass.directions.DirectionsRepositoryImpl", f = "DirectionsRepositoryImpl.kt", l = {44, SkeinParameters.PARAM_TYPE_MESSAGE}, m = "getDirections", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DirectionsRepositoryImpl$getDirections$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.directions.data.a f84881a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f84882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84883d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsRepositoryImpl$getDirections$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f84882c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f84883d |= Integer.MIN_VALUE;
        return this.f84882c.c(null, this);
    }
}

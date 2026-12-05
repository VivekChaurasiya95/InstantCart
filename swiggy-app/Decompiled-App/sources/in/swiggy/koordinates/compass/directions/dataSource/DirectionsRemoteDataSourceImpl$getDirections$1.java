package in.swiggy.koordinates.compass.directions.dataSource;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.koordinates.compass.directions.dataSource.DirectionsRemoteDataSourceImpl", f = "DirectionsRemoteDataSourceImpl.kt", l = {18}, m = "getDirections", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DirectionsRemoteDataSourceImpl$getDirections$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f84923a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f84924c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsRemoteDataSourceImpl$getDirections$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f84923a = obj;
        this.f84924c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}

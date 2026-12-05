package in.swiggy.koordinates.compass.directions.dataSource;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.koordinates.compass.directions.dataSource.DirectionsRemoteDataSourceImpl", f = "DirectionsRemoteDataSourceImpl.kt", l = {24}, m = "getSwiggyApiResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.directions.api.a f84925a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f84926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f84927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsRemoteDataSourceImpl$getSwiggyApiResponse$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f84926c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f84927d |= Integer.MIN_VALUE;
        return this.f84926c.b(null, this);
    }
}

package in.swiggy.koordinates.compass.directions;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "in.swiggy.koordinates.compass.directions.DirectionsRepositoryImpl", f = "DirectionsRepositoryImpl.kt", l = {95, 112}, m = "fetchRemoteData", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DirectionsRepositoryImpl$fetchRemoteData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.koordinates.compass.directions.data.a f84876a;
    public in.swiggy.koordinates.compass.directions.api.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f84877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f84878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f84879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f84880f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectionsRepositoryImpl$fetchRemoteData$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f84879e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f84878d = obj;
        this.f84880f |= Integer.MIN_VALUE;
        return this.f84879e.b(null, this);
    }
}

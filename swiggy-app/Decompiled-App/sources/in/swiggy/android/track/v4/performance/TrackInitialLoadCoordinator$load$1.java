package in.swiggy.android.track.v4.performance;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.performance.TrackInitialLoadCoordinator", f = "TrackInitialLoadCoordinator.kt", l = {91}, m = "load", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackInitialLoadCoordinator$load$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f66915a;
    public com.wibmo.threeds2.sdk.impl.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f66917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f66918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66919f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackInitialLoadCoordinator$load$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f66918e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f66917d = obj;
        this.f66919f |= Integer.MIN_VALUE;
        return this.f66918e.c(null, false, this);
    }
}

package in.swiggy.android.dagger.location.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.location.impl.LocationHeuristicsLocationResolver", f = "LocationHeuristicsLocationResolver.kt", l = {187, 191}, m = "getCurrentGpsLocation", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LocationHeuristicsLocationResolver$getCurrentGpsLocation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f39925a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f39926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationHeuristicsLocationResolver$getCurrentGpsLocation$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f39926c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f39927d |= Integer.MIN_VALUE;
        return this.f39926c.a(null, this);
    }
}

package in.swiggy.android.dagger.location.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dagger.location.impl.LocationHeuristicsLocationResolver", f = "LocationHeuristicsLocationResolver.kt", l = {298}, m = "getAndCacheResult", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LocationHeuristicsLocationResolver$getAndCacheResult$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f39913a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.dataModels.f f39914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.dataModels.f f39915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.dataModels.f f39916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f39920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f39921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f39922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f39923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f f39924m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationHeuristicsLocationResolver$getAndCacheResult$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f39924m = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f39923l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.f39924m.c(null, false, null, null, null, null, null, false, false, false, false, this);
    }
}

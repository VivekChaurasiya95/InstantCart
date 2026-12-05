package in.swiggy.android.track.v4.service;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.track.v4.service.TrackImmersiveAdsService", f = "TrackImmersiveAdsService.kt", l = {505, 1148, 512, 1151, 516, 1154}, m = "animateBetweenMapAndAds", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TrackImmersiveAdsService$animateBetweenMapAndAds$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f67016a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f67017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f67018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f67019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackImmersiveAdsService$animateBetweenMapAndAds$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f67018d = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f67017c = obj;
        this.f67019e |= Integer.MIN_VALUE;
        return l.a(this.f67018d, null, false, false, this);
    }
}

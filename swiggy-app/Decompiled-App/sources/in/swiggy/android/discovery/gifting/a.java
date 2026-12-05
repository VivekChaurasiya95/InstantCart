package in.swiggy.android.discovery.gifting;

import in.swiggy.android.tejas.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.aggregratedEntity.b f41965a;
    public final in.swiggy.android.tejas.commons.transformers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.c f41966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f41967d;

    public a(in.swiggy.android.tejas.feature.aggregratedEntity.b bVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.e eVar, in.swiggy.android.tejas.api.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        this.f41965a = bVar;
        this.b = cVar;
        this.f41966c = cVar2;
        this.f41967d = cVar3;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, String str2, String str3, Object obj, ContinuationImpl continuationImpl) {
        GiftingDiscoveryRepository$getAggregatedEntity$1 giftingDiscoveryRepository$getAggregatedEntity$1;
        if (continuationImpl instanceof GiftingDiscoveryRepository$getAggregatedEntity$1) {
            giftingDiscoveryRepository$getAggregatedEntity$1 = (GiftingDiscoveryRepository$getAggregatedEntity$1) continuationImpl;
            int i2 = giftingDiscoveryRepository$getAggregatedEntity$1.f41950c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                giftingDiscoveryRepository$getAggregatedEntity$1.f41950c = i2 - Integer.MIN_VALUE;
            } else {
                giftingDiscoveryRepository$getAggregatedEntity$1 = new GiftingDiscoveryRepository$getAggregatedEntity$1(this, continuationImpl);
            }
        } else {
            giftingDiscoveryRepository$getAggregatedEntity$1 = new GiftingDiscoveryRepository$getAggregatedEntity$1(this, continuationImpl);
        }
        GiftingDiscoveryRepository$getAggregatedEntity$1 giftingDiscoveryRepository$getAggregatedEntity$2 = giftingDiscoveryRepository$getAggregatedEntity$1;
        Object objA = giftingDiscoveryRepository$getAggregatedEntity$2.f41949a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = giftingDiscoveryRepository$getAggregatedEntity$2.f41950c;
        try {
            if (i3 == 0) {
                l.b(objA);
                in.swiggy.android.tejas.feature.aggregratedEntity.b bVar = this.f41965a;
                giftingDiscoveryRepository$getAggregatedEntity$2.f41950c = 1;
                objA = bVar.a(str, str2, str3, obj, giftingDiscoveryRepository$getAggregatedEntity$2);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            return r.INSTANCE.b((Response) objA, this.f41966c, this.b, this.f41967d);
        } catch (Exception e2) {
            return new in.swiggy.android.tejas.g(in.swiggy.android.tejas.e.a(e2), null, null, 30);
        }
    }
}

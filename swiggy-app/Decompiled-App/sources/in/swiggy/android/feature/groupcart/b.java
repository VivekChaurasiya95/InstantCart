package in.swiggy.android.feature.groupcart;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.grouporder.m;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48856a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f48856a = i2;
        this.b = cVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        String sharedCartQr;
        String sharedCartDeeplink;
        String hostUserId;
        Map userCartMap;
        in.swiggy.grouporder.data.models.d restaurantDetails;
        int i2 = this.f48856a;
        c cVar = this.b;
        String str = null;
        switch (i2) {
            case 0:
                in.swiggy.android.overlays.groupOrderCrouton.store.c cVar2 = (in.swiggy.android.overlays.groupOrderCrouton.store.c) obj;
                cVar.p = cVar2;
                Object objD = n.D(cVar.f48865j, new GroupCartCroutonViewModel$initGroupCartCrouton$2$1(cVar2, cVar, null), dVar);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
            default:
                f fVar = (f) obj;
                if (!(fVar instanceof g)) {
                    if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c();
                    m mVar = cVar.b;
                    if (aVar.h() && aVar.getData() != null) {
                        in.swiggy.grouporder.data.models.b bVar = (in.swiggy.grouporder.data.models.b) aVar.getData();
                        String userFirstName = "";
                        if (bVar == null || (sharedCartQr = bVar.getSharedCartQr()) == null) {
                            sharedCartQr = "";
                        }
                        mVar.getClass();
                        mVar.o = sharedCartQr;
                        in.swiggy.grouporder.data.models.b bVar2 = (in.swiggy.grouporder.data.models.b) aVar.getData();
                        if (bVar2 == null || (sharedCartDeeplink = bVar2.getSharedCartDeeplink()) == null) {
                            sharedCartDeeplink = "";
                        }
                        mVar.p = sharedCartDeeplink;
                        in.swiggy.grouporder.data.models.b bVar3 = (in.swiggy.grouporder.data.models.b) aVar.getData();
                        if (bVar3 == null || (hostUserId = bVar3.getHostUserId()) == null) {
                            hostUserId = "";
                        }
                        mVar.q = hostUserId;
                        in.swiggy.grouporder.data.models.b bVar4 = (in.swiggy.grouporder.data.models.b) aVar.getData();
                        if (bVar4 != null && (restaurantDetails = bVar4.getRestaurantDetails()) != null) {
                            str = restaurantDetails.getIn.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID java.lang.String();
                        }
                        mVar.s = str;
                        in.swiggy.grouporder.data.models.b bVar5 = (in.swiggy.grouporder.data.models.b) aVar.getData();
                        if (bVar5 != null && (userCartMap = bVar5.getUserCartMap()) != null) {
                            for (Map.Entry entry : userCartMap.entrySet()) {
                                if (Intrinsics.e(((in.swiggy.grouporder.data.models.g) entry.getValue()).getUserDetails().getCom.newrelic.agent.android.analytics.AnalyticsAttribute.USER_ID_ATTRIBUTE java.lang.String(), mVar.q)) {
                                    userFirstName = ((in.swiggy.grouporder.data.models.g) entry.getValue()).getUserDetails().getUserFirstName();
                                }
                            }
                        }
                        mVar.n = userFirstName;
                    }
                }
                return Unit.f87273a;
        }
    }
}

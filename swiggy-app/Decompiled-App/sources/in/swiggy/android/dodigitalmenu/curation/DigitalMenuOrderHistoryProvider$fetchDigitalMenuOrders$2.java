package in.swiggy.android.dodigitalmenu.curation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.DigitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2", f = "DigitalMenuOrderHistoryProvider.kt", l = {24}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lin/swiggy/android/ondevicellm/food/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class DigitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends in.swiggy.android.ondevicellm.food.b>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45845a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f45846c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2(l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f45846c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DigitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2 digitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2 = new DigitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2(this.f45846c, dVar);
        digitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2.b = obj;
        return digitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DigitalMenuOrderHistoryProvider$fetchDigitalMenuOrders$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45845a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                l lVar = this.f45846c;
                String strT = ((in.swiggy.android.repositories.saveablecontexts.f) lVar.b).t();
                if (strT != null) {
                    if (StringsKt.T(strT)) {
                        strT = null;
                    }
                    if (strT != null) {
                        kotlin.k kVar = Result.b;
                        kotlinx.coroutines.flow.g<Response<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.dodigitalmenu.model.network.d>>> gVarA = lVar.f45883a.a(strT);
                        this.b = null;
                        this.f45845a = 1;
                        obj = kotlinx.coroutines.flow.i.k(gVarA, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return EmptyList.f87280a;
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            Response response = (Response) obj;
            in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
            if (response.isSuccessful() && aVar != null && aVar.h()) {
                in.swiggy.android.dodigitalmenu.model.network.d dVar = (in.swiggy.android.dodigitalmenu.model.network.d) aVar.getData();
                List orderedItemsData = dVar != null ? dVar.getOrderedItemsData() : null;
                if (orderedItemsData == null) {
                    orderedItemsData = EmptyList.f87280a;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : orderedItemsData) {
                    if (Intrinsics.e(((in.swiggy.android.dodigitalmenu.model.network.b) obj2).getCom.newrelic.agent.android.analytics.AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE java.lang.String(), "digital_menu_order")) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    f0.u(m.a((in.swiggy.android.dodigitalmenu.model.network.b) it.next()), arrayList2);
                }
                kotlin.k kVar2 = Result.b;
                failure = arrayList2;
                return failure instanceof Result.Failure ? EmptyList.f87280a : failure;
            }
            int iCode = response.code();
            Integer statusCode = aVar != null ? aVar.getStatusCode() : null;
            String statusMessage = aVar != null ? aVar.getStatusMessage() : null;
            if (statusMessage == null) {
                statusMessage = "";
            }
            throw new IllegalStateException(("http=" + iCode + " statusCode=" + statusCode + " message=" + statusMessage).toString());
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
    }
}

package in.swiggy.android.feature.menuv2.viewmodel;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.l;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49586a;
    public final /* synthetic */ in.swiggy.android.base.h b;

    public /* synthetic */ a(in.swiggy.android.base.h hVar, int i2) {
        this.f49586a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ListingCardEntity listingCardEntity;
        Restaurant restaurant;
        String str;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar;
        Double longitude;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2;
        Double latitude;
        int i2 = this.f49586a;
        int iC0 = 0;
        in.swiggy.android.base.h hVar = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) hVar;
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                fVar.getClass();
                if ((fVar instanceof in.swiggy.android.tejas.h) && (listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(((l) ((in.swiggy.android.tejas.h) fVar).c()).i())) != null) {
                    dVar.j4(listingCardEntity);
                }
                break;
            case 1:
                ((d) hVar).J.onNext(Boolean.TRUE);
                break;
            case 2:
                d dVar2 = (d) hVar;
                in.swiggy.android.dish.impl.c cVar = dVar2.v;
                if (!Intrinsics.e(cVar != null ? Boolean.valueOf(cVar.f43728a) : null, Boolean.TRUE) && (restaurant = dVar2.L) != null && restaurant.q()) {
                    in.swiggy.grouporder.a aVar = dVar2.z;
                    ConsumerSingleObserver consumerSingleObserver = dVar2.O;
                    if (consumerSingleObserver != null) {
                        DisposableHelper.dispose(consumerSingleObserver);
                    }
                    in.swiggy.koordinates.core.e eVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) dVar2.X3()).f85010f.getValue()).f84864a;
                    double dDoubleValue = (!aVar.b.b || (eVar2 = aVar.f84375d) == null || (latitude = eVar2.getLatitude()) == null) ? eVar3.f85061a : latitude.doubleValue();
                    double d2 = dDoubleValue;
                    double dDoubleValue2 = (!aVar.b.b || (eVar = aVar.f84375d) == null || (longitude = eVar.getLongitude()) == null) ? eVar3.b : longitude.doubleValue();
                    double d3 = dDoubleValue2;
                    in.swiggy.android.tejas.feature.relevance.b bVar = dVar2.y;
                    Restaurant restaurant2 = dVar2.L;
                    Relevance relevance = restaurant2 != null ? restaurant2.relevance : null;
                    if (restaurant2 == null || (str = restaurant2.mId) == null) {
                        str = "";
                    }
                    io.reactivex.internal.operators.single.d dVarE = new io.reactivex.internal.operators.single.d(bVar.c(relevance, d2, d3, new in.swiggy.android.tejas.feature.relevance.model.k(str, null, null, null, null, null, null, 254)), io.reactivex.android.schedulers.b.a(), 0).e(io.reactivex.schedulers.f.f86927c);
                    ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new b(1, new a(dVar2, iC0)), new b(2, new c(0)));
                    dVarE.c(consumerSingleObserver2);
                    dVar2.O = consumerSingleObserver2;
                    dVar2.w.b(consumerSingleObserver2);
                }
                break;
            default:
                f fVar2 = (f) hVar;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = fVar2.q4().getCart();
                iC0 = cart != null ? cart.c0(fVar2.P) : 0;
                ObservableInt observableInt = fVar2.T;
                int i3 = observableInt.b;
                if (iC0 == 1 && i3 == 0) {
                    fVar2.F.f49576c.dismissAllowingStateLoss();
                } else {
                    observableInt.f(iC0);
                }
                break;
        }
        return Unit.f87273a;
    }
}

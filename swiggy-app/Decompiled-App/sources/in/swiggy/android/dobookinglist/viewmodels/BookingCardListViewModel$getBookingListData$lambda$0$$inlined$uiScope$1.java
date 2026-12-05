package in.swiggy.android.dobookinglist.viewmodels;

import androidx.databinding.ObservableField;
import com.payu.threeDS2.constants.LoggingConstants;
import dagger.b;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.error.m;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.dobookinglist.viewmodels.BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1", f = "BookingCardListViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45358a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f45359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1(d dVar, a aVar, f fVar) {
        super(2, dVar);
        this.b = aVar;
        this.f45359c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1 bookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1 = new BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1(dVar, this.b, this.f45359c);
        bookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1.f45358a = obj;
        return bookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BookingCardListViewModel$getBookingListData$lambda$0$$inlined$uiScope$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        a aVar = this.b;
        aVar.f45366j.f(false);
        f fVar = this.f45359c;
        if (fVar instanceof h) {
            h hVar = (h) fVar;
            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            if (lVar.i().isEmpty()) {
                Integer numB = hVar.b();
                LinkedHashMap linkedHashMapS3 = aVar.S3();
                linkedHashMapS3.put("httpStatusCode", String.valueOf(numB));
                linkedHashMapS3.put("dataCount", String.valueOf(lVar.i().size()));
                new m();
                aVar.U3(aVar.D == BusinessLine.Events ? "do_events_booking_card_list_page_load_error" : "dineout_booking_card_list_page_load_error", linkedHashMapS3);
            } else {
                aVar.f45365i.f(false);
                int i2 = 0;
                for (Object obj2 : lVar.i()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                    if (listingCardEntity instanceof BookingDataEntity) {
                        ObservableField observableField = aVar.f45363g;
                        BookingDataEntity bookingDataEntity = (BookingDataEntity) listingCardEntity;
                        GridHeaderData headerEntity = bookingDataEntity.getHeaderEntity();
                        observableField.f(headerEntity != null ? headerEntity.getTitle() : null);
                        ObservableField observableField2 = aVar.f45362f;
                        GridHeaderData headerEntity2 = bookingDataEntity.getHeaderEntity();
                        observableField2.f(headerEntity2 != null ? headerEntity2.getSubtitle() : null);
                        Deal deal = (Deal) CollectionsKt.firstOrNull(bookingDataEntity.getData().getBookedDeals());
                        if (deal != null) {
                            String restaurantId = deal.getRestaurantInfo().getRestaurantId();
                            if (restaurantId == null) {
                                restaurantId = "";
                            }
                            aVar.q = restaurantId;
                            String restaurantName = deal.getRestaurantInfo().getRestaurantName();
                            aVar.r = restaurantName != null ? restaurantName : "";
                            if (!StringsKt.T(aVar.q)) {
                                HashMap mapE = p0.e(new Pair("rid", aVar.q), new Pair("Rx Name", aVar.r));
                                in.swiggy.android.analytics.impl.a aVar2 = aVar.C;
                                if (aVar2 == null) {
                                    Intrinsics.l("mSwiggyEventLogger");
                                    throw null;
                                }
                                aVar2.k("Dineout_Rx_BookTable_Details_confirm", mapE);
                            }
                        }
                        int i4 = 0;
                        for (Object obj3 : bookingDataEntity.getData().getBookedDeals()) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                a0.p();
                                throw null;
                            }
                            in.swiggy.android.widget_item_booking_card.c cVar = new in.swiggy.android.widget_item_booking_card.c(i4, aVar.D, (Deal) obj3, bookingDataEntity.getHeaderEntity(), aVar.f45360d);
                            b bVar = aVar.t;
                            if (bVar == null) {
                                Intrinsics.l("bookingCardItemViewModelMemberInjector");
                                throw null;
                            }
                            bVar.injectMembers(cVar);
                            aVar.f45364h.add(cVar);
                            i4 = i5;
                        }
                    }
                    i2 = i3;
                }
                aVar.f45367k.f(true);
            }
            str = "success";
        } else {
            if (fVar instanceof g) {
                Integer numC = ((g) fVar).c();
                LinkedHashMap linkedHashMapS4 = aVar.S3();
                linkedHashMapS4.put("httpStatusCode", String.valueOf(numC));
                aVar.U3(aVar.D == BusinessLine.Events ? "do_events_booking_card_list_page_load_error" : "dineout_booking_card_list_page_load_error", linkedHashMapS4);
            }
            str = LoggingConstants.FAILURE;
        }
        String str2 = aVar.f45360d;
        str2.getClass();
        if (!aVar.p) {
            HashMap mapE2 = p0.e(new Pair("status", str));
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(str2, (Map) mapE2, false));
            aVar.p = true;
        }
        return Unit.f87273a;
    }
}

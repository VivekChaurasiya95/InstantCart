package in.swiggy.android.dagger;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.CategoryParentTypeMapper;
import com.swiggy.gandalf.widgets.v2.NBAV2Widgets;
import com.swiggy.gandalf.widgets.v2.NBAWidgetV2;
import com.swiggy.gandalf.widgets.v2.ParentCategoryWithTransition;
import com.swiggy.presentation.dinersone.v1.BillInput;
import com.swiggy.presentation.dinersone.v1.CtaList;
import com.swiggy.presentation.dinersone.v1.DateAndGuestWidget;
import com.swiggy.presentation.dinersone.v1.DealAndOfferInfo;
import com.swiggy.presentation.dinersone.v1.DealNote;
import com.swiggy.presentation.dinersone.v1.DealTimingInfo;
import com.swiggy.presentation.dinersone.v1.DealsInfo;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurant;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurantShortInfo;
import com.swiggy.presentation.dinersone.v1.EntityInfoWithMasthead;
import com.swiggy.presentation.dinersone.v1.EntityTile;
import com.swiggy.presentation.dinersone.v1.GenerateBillWidget;
import com.swiggy.presentation.dinersone.v1.Nudge;
import com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlights;
import com.swiggy.presentation.dinersone.v1.RestaurantInfo;
import com.swiggy.presentation.dinersone.v1.ScanWidget;
import com.swiggy.presentation.dinersone.v1.TicketDetail;
import com.swiggy.presentation.food.v2.Sku;
import in.swiggy.android.compose.screen.host.ComposeHostRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.CombinedInventoryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealAndOfferInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DealNoteEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput.BillInputEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DateAndGuestEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RxShortInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TicketDetailEntity;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.transformer.CategoryParentTypeMapperDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealAndOfferInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealNoteEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.transformer.ParentCategoryWithTransitionTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.CtaListEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.PayBillInputEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.ScanWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.generatebill.GenerateBillWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers.PayBillRestaurantOffersEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant.PayBillRestaurantInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.EntityInfoWithMastheadEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.BookingDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DateAndGuestEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAWidgetV2EntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeListingCardEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.RestaurantHighlightsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.RxShortInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.SkuEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailEntityTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class t2 implements in.swiggy.android.tejas.commons.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f40304a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f40305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f40306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f40307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f40308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f40309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f40310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f40311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f40312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f40313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f40314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f40315m;
    public final Object n;
    public final Object o;
    public final Object p;
    public final Object q;
    public final Object r;
    public final Object s;
    public final Object t;
    public final Object u;
    public final Object v;

    public t2(w1 w1Var, y3 y3Var, InstamartPrintPreviewRoute instamartPrintPreviewRoute, ComposeHostRoute composeHostRoute) {
        this.f40305c = w1Var;
        this.f40304a = composeHostRoute;
        this.b = instamartPrintPreviewRoute;
        int i2 = 18;
        this.f40306d = dagger.internal.b.b(new o0(w1Var, y3Var, this, 3, i2));
        this.f40307e = dagger.internal.f.a(new o0(w1Var, y3Var, this, 4, i2));
        this.f40308f = dagger.internal.f.a(new o0(w1Var, y3Var, this, 5, i2));
        this.f40309g = dagger.internal.f.a(new o0(w1Var, y3Var, this, 6, i2));
        this.f40310h = dagger.internal.f.a(new o0(w1Var, y3Var, this, 7, i2));
        this.f40311i = dagger.internal.f.a(new o0(w1Var, y3Var, this, 8, i2));
        this.f40312j = dagger.internal.b.b(new o0(w1Var, y3Var, this, 2, i2));
        this.f40313k = dagger.internal.b.b(new o0(w1Var, y3Var, this, 1, i2));
        this.f40314l = dagger.internal.b.b(new o0(w1Var, y3Var, this, 10, i2));
        this.f40315m = dagger.internal.b.b(new o0(w1Var, y3Var, this, 9, i2));
        this.n = dagger.internal.b.b(new o0(w1Var, y3Var, this, 11, i2));
        this.o = dagger.internal.b.b(new o0(w1Var, y3Var, this, 12, i2));
        this.p = dagger.internal.b.b(new o0(w1Var, y3Var, this, 13, i2));
        this.q = dagger.internal.b.b(new o0(w1Var, y3Var, this, 14, i2));
        this.u = new o0(w1Var, y3Var, this, 0, i2);
        this.r = dagger.internal.b.b(new o0(w1Var, y3Var, this, 16, i2));
        this.s = dagger.internal.b.b(new o0(w1Var, y3Var, this, 17, i2));
        this.v = new o0(w1Var, y3Var, this, 15, i2);
        this.t = dagger.internal.b.b(new o0(w1Var, y3Var, this, 18, i2));
    }

    public List a(AnyMessage anyMessage) {
        NBAWidgetV2Entity nBAWidgetV2Entity;
        NBAWidgetV2EntityTransformer nBAWidgetV2EntityTransformer = (NBAWidgetV2EntityTransformer) this.v;
        anyMessage.getClass();
        ProtoAdapter<DinersoneRestaurant> protoAdapter = DinersoneRestaurant.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter) != null) {
            DinersoneRestaurantEntity dinersoneRestaurantEntity = (DinersoneRestaurantEntity) ((in.swiggy.android.tejas.commons.transformers.c) this.f40304a).transform(anyMessage.unpack(protoAdapter));
            if (dinersoneRestaurantEntity != null) {
                return kotlin.collections.z.c(dinersoneRestaurantEntity);
            }
            return null;
        }
        ProtoAdapter<DinersoneRestaurantShortInfo> protoAdapter2 = DinersoneRestaurantShortInfo.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter2) != null) {
            RxShortInfoEntity rxShortInfoEntity = (RxShortInfoEntity) ((RxShortInfoEntityTransformer) this.f40305c).transform(anyMessage.unpack(protoAdapter2));
            if (rxShortInfoEntity != null) {
                return kotlin.collections.z.c(rxShortInfoEntity);
            }
            return null;
        }
        ProtoAdapter<TicketDetail> protoAdapter3 = TicketDetail.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter3) != null) {
            TicketDetailEntity ticketDetailEntity = (TicketDetailEntity) ((TicketDetailEntityTransformer) this.f40306d).transform(anyMessage.unpack(protoAdapter3));
            if (ticketDetailEntity != null) {
                return kotlin.collections.z.c(ticketDetailEntity);
            }
            return null;
        }
        ProtoAdapter<DateAndGuestWidget> protoAdapter4 = DateAndGuestWidget.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter4) != null) {
            DateAndGuestEntity dateAndGuestEntityTransform = ((DateAndGuestEntityTransformer) this.q).transform((DateAndGuestWidget) anyMessage.unpack(protoAdapter4));
            if (dateAndGuestEntityTransform != null) {
                return kotlin.collections.z.c(dateAndGuestEntityTransform);
            }
            return null;
        }
        ProtoAdapter<DealTimingInfo> protoAdapter5 = DealTimingInfo.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter5) != null) {
            CombinedInventoryEntity combinedInventoryEntity = (CombinedInventoryEntity) ((CombinedInventoryEntityTransformer) this.f40307e).transform(anyMessage.unpack(protoAdapter5));
            if (combinedInventoryEntity != null) {
                return kotlin.collections.z.c(combinedInventoryEntity);
            }
            return null;
        }
        ProtoAdapter<DealsInfo> protoAdapter6 = DealsInfo.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter6) != null) {
            BookingDataEntity bookingDataEntity = (BookingDataEntity) ((BookingDataTransformer) this.b).transform(anyMessage.unpack(protoAdapter6));
            if (bookingDataEntity != null) {
                return kotlin.collections.z.c(bookingDataEntity);
            }
            return null;
        }
        ProtoAdapter<RestaurantHighlights> protoAdapter7 = RestaurantHighlights.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter7) != null) {
            RestaurantHighlightsEntity restaurantHighlightsEntity = (RestaurantHighlightsEntity) ((RestaurantHighlightsEntityTransformer) this.f40315m).transform(anyMessage.unpack(protoAdapter7));
            if (restaurantHighlightsEntity != null) {
                return kotlin.collections.z.c(restaurantHighlightsEntity);
            }
            return null;
        }
        ProtoAdapter<RestaurantInfo> protoAdapter8 = RestaurantInfo.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter8) != null) {
            RestaurantInfoEntity restaurantInfoEntity = (RestaurantInfoEntity) ((PayBillRestaurantInfoEntityTransformer) this.f40308f).transform(anyMessage.unpack(protoAdapter8));
            if (restaurantInfoEntity != null) {
                return kotlin.collections.z.c(restaurantInfoEntity);
            }
            return null;
        }
        ProtoAdapter<PayAtRestaurantOffers> protoAdapter9 = PayAtRestaurantOffers.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter9) != null) {
            RestaurantOffersInfoEntity restaurantOffersInfoEntity = (RestaurantOffersInfoEntity) ((PayBillRestaurantOffersEntityTransformer) this.f40309g).transform(anyMessage.unpack(protoAdapter9));
            if (restaurantOffersInfoEntity != null) {
                return kotlin.collections.z.c(restaurantOffersInfoEntity);
            }
            return null;
        }
        ProtoAdapter<BillInput> protoAdapter10 = BillInput.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter10) != null) {
            BillInputEntity billInputEntity = (BillInputEntity) ((PayBillInputEntityTransformer) this.f40310h).transform(anyMessage.unpack(protoAdapter10));
            if (billInputEntity != null) {
                return kotlin.collections.z.c(billInputEntity);
            }
            return null;
        }
        ProtoAdapter<GenerateBillWidget> protoAdapter11 = GenerateBillWidget.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter11) != null) {
            GenerateBillWidgetEntity generateBillWidgetEntity = (GenerateBillWidgetEntity) ((GenerateBillWidgetTransformer) this.f40311i).transform(anyMessage.unpack(protoAdapter11));
            if (generateBillWidgetEntity != null) {
                return kotlin.collections.z.c(generateBillWidgetEntity);
            }
            return null;
        }
        ProtoAdapter<ScanWidget> protoAdapter12 = ScanWidget.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter12) != null) {
            ScanWidgetEntity scanWidgetEntity = (ScanWidgetEntity) ((ScanWidgetTransformer) this.p).transform(anyMessage.unpack(protoAdapter12));
            if (scanWidgetEntity != null) {
                return kotlin.collections.z.c(scanWidgetEntity);
            }
            return null;
        }
        ProtoAdapter<CtaList> protoAdapter13 = CtaList.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter13) != null) {
            CtaListEntity ctaListEntity = (CtaListEntity) ((CtaListEntityTransformer) this.f40312j).transform(anyMessage.unpack(protoAdapter13));
            if (ctaListEntity != null) {
                return kotlin.collections.z.c(ctaListEntity);
            }
            return null;
        }
        ProtoAdapter<EntityInfoWithMasthead> protoAdapter14 = EntityInfoWithMasthead.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter14) != null) {
            EntityInfoWithMastheadEntity entityInfoWithMastheadEntity = (EntityInfoWithMastheadEntity) ((EntityInfoWithMastheadEntityTransformer) this.f40314l).transform(anyMessage.unpack(protoAdapter14));
            if (entityInfoWithMastheadEntity != null) {
                return kotlin.collections.z.c(entityInfoWithMastheadEntity);
            }
            return null;
        }
        ProtoAdapter<DealAndOfferInfo> protoAdapter15 = DealAndOfferInfo.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter15) != null) {
            DealAndOfferInfoEntity dealAndOfferInfoEntity = (DealAndOfferInfoEntity) ((DealAndOfferInfoEntityTransformer) this.f40313k).transform(anyMessage.unpack(protoAdapter15));
            if (dealAndOfferInfoEntity != null) {
                return kotlin.collections.z.c(dealAndOfferInfoEntity);
            }
            return null;
        }
        ProtoAdapter<DealNote> protoAdapter16 = DealNote.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter16) != null) {
            DealNoteEntity dealNoteEntity = (DealNoteEntity) ((DealNoteEntityTransformer) this.n).transform(anyMessage.unpack(protoAdapter16));
            if (dealNoteEntity != null) {
                return kotlin.collections.z.c(dealNoteEntity);
            }
            return null;
        }
        ProtoAdapter<EntityTile> protoAdapter17 = EntityTile.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter17) != null) {
            EntityTileListingCardEntity entityTileListingCardEntity = (EntityTileListingCardEntity) ((in.swiggy.android.accounts.order.b) this.o).transform(anyMessage.unpack(protoAdapter17));
            if (entityTileListingCardEntity != null) {
                return kotlin.collections.z.c(entityTileListingCardEntity);
            }
            return null;
        }
        ProtoAdapter<ParentCategoryWithTransition> protoAdapter18 = ParentCategoryWithTransition.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter18) != null) {
            ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity = (ParentCategoryWithTransitionEntity) ((ParentCategoryWithTransitionTransformer) this.r).transform(anyMessage.unpack(protoAdapter18));
            if (parentCategoryWithTransitionEntity != null) {
                return kotlin.collections.z.c(parentCategoryWithTransitionEntity);
            }
            return null;
        }
        ProtoAdapter<CategoryParentTypeMapper> protoAdapter19 = CategoryParentTypeMapper.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter19) != null) {
            CategoryParentTypeMapperEntity categoryParentTypeMapperEntity = (CategoryParentTypeMapperEntity) ((CategoryParentTypeMapperDataTransformer) this.s).transform(anyMessage.unpack(protoAdapter19));
            if (categoryParentTypeMapperEntity != null) {
                return kotlin.collections.z.c(categoryParentTypeMapperEntity);
            }
            return null;
        }
        ProtoAdapter<Sku> protoAdapter20 = Sku.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter20) != null) {
            SkuEntity skuEntity = (SkuEntity) ((SkuEntityTransformer) this.t).transform(anyMessage.unpack(protoAdapter20));
            if (skuEntity != null) {
                return kotlin.collections.z.c(skuEntity);
            }
            return null;
        }
        ProtoAdapter<Nudge> protoAdapter21 = Nudge.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter21) != null) {
            NudgeListingCardEntity nudgeListingCardEntityTransform = ((NudgeListingCardEntityTransformer) this.u).transform((Nudge) anyMessage.unpack(protoAdapter21));
            if (nudgeListingCardEntityTransform != null) {
                return kotlin.collections.z.c(nudgeListingCardEntityTransform);
            }
            return null;
        }
        ProtoAdapter<NBAV2Widgets> protoAdapter22 = NBAV2Widgets.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter22) == null) {
            ProtoAdapter<NBAWidgetV2> protoAdapter23 = NBAWidgetV2.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter23) == null || (nBAWidgetV2Entity = (NBAWidgetV2Entity) nBAWidgetV2EntityTransformer.transform(anyMessage.unpack(protoAdapter23))) == null) {
                return null;
            }
            return kotlin.collections.z.c(nBAWidgetV2Entity);
        }
        List<NBAWidgetV2> nba_list = ((NBAV2Widgets) anyMessage.unpack(protoAdapter22)).getNba_list();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nba_list.iterator();
        while (it.hasNext()) {
            NBAWidgetV2Entity nBAWidgetV2Entity2 = (NBAWidgetV2Entity) nBAWidgetV2EntityTransformer.transform(it.next());
            if (nBAWidgetV2Entity2 != null) {
                arrayList.add(nBAWidgetV2Entity2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public t2(in.swiggy.android.tejas.commons.transformers.c cVar, BookingDataTransformer bookingDataTransformer, RxShortInfoEntityTransformer rxShortInfoEntityTransformer, TicketDetailEntityTransformer ticketDetailEntityTransformer, CombinedInventoryEntityTransformer combinedInventoryEntityTransformer, PayBillRestaurantInfoEntityTransformer payBillRestaurantInfoEntityTransformer, PayBillRestaurantOffersEntityTransformer payBillRestaurantOffersEntityTransformer, PayBillInputEntityTransformer payBillInputEntityTransformer, GenerateBillWidgetTransformer generateBillWidgetTransformer, CtaListEntityTransformer ctaListEntityTransformer, DealAndOfferInfoEntityTransformer dealAndOfferInfoEntityTransformer, EntityInfoWithMastheadEntityTransformer entityInfoWithMastheadEntityTransformer, RestaurantHighlightsEntityTransformer restaurantHighlightsEntityTransformer, DealNoteEntityTransformer dealNoteEntityTransformer, in.swiggy.android.accounts.order.b bVar, ScanWidgetTransformer scanWidgetTransformer, DateAndGuestEntityTransformer dateAndGuestEntityTransformer, ParentCategoryWithTransitionTransformer parentCategoryWithTransitionTransformer, CategoryParentTypeMapperDataTransformer categoryParentTypeMapperDataTransformer, SkuEntityTransformer skuEntityTransformer, NudgeListingCardEntityTransformer nudgeListingCardEntityTransformer, NBAWidgetV2EntityTransformer nBAWidgetV2EntityTransformer) {
        cVar.getClass();
        this.f40304a = cVar;
        this.b = bookingDataTransformer;
        this.f40305c = rxShortInfoEntityTransformer;
        this.f40306d = ticketDetailEntityTransformer;
        this.f40307e = combinedInventoryEntityTransformer;
        this.f40308f = payBillRestaurantInfoEntityTransformer;
        this.f40309g = payBillRestaurantOffersEntityTransformer;
        this.f40310h = payBillInputEntityTransformer;
        this.f40311i = generateBillWidgetTransformer;
        this.f40312j = ctaListEntityTransformer;
        this.f40313k = dealAndOfferInfoEntityTransformer;
        this.f40314l = entityInfoWithMastheadEntityTransformer;
        this.f40315m = restaurantHighlightsEntityTransformer;
        this.n = dealNoteEntityTransformer;
        this.o = bVar;
        this.p = scanWidgetTransformer;
        this.q = dateAndGuestEntityTransformer;
        this.r = parentCategoryWithTransitionTransformer;
        this.s = categoryParentTypeMapperDataTransformer;
        this.t = skuEntityTransformer;
        this.u = nudgeListingCardEntityTransformer;
        this.v = nBAWidgetV2EntityTransformer;
    }
}

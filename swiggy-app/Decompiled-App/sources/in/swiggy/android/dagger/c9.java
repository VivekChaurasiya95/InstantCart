package in.swiggy.android.dagger;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.af;
import in.swiggy.android.compose.screen.host.bf;
import in.swiggy.android.compose.screen.host.ye;
import in.swiggy.android.compose.screen.host.ze;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.b f39427a;
    public final /* synthetic */ in.swiggy.grouporder.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ICartServiceProvider f39428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f39429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MenuRoute f39430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IFeatureFlags f39431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.relevance.b f39432g;

    public c9(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.grouporder.a aVar, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, MenuRoute menuRoute, IFeatureFlags iFeatureFlags, in.swiggy.android.tejas.feature.relevance.b bVar2) {
        this.f39427a = bVar;
        this.b = aVar;
        this.f39428c = iCartServiceProvider;
        this.f39429d = sharedPreferences;
        this.f39430e = menuRoute;
        this.f39431f = iFeatureFlags;
        this.f39432g = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0109  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object a(Restaurant restaurant, NudgeOfferDetails nudgeOfferDetails, ContinuationImpl continuationImpl) {
        MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1 menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1;
        FlowContext flowContext;
        in.swiggy.android.tejas.feature.relevance.model.k kVarL0;
        int i2;
        Object objS;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar;
        Double longitude;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2;
        Double latitude;
        NudgeOfferDetails nudgeOfferDetailsA;
        TextMessage textMessageB;
        TextMessage textMessageA;
        TextMessage textMessageB2;
        TextMessage textMessageA2;
        in.swiggy.android.tejas.feature.listing.l lVar;
        in.swiggy.grouporder.a aVar = this.b;
        ObservableBoolean observableBoolean = aVar.b;
        if (continuationImpl instanceof MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1) {
            menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1 = (MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1) continuationImpl;
            int i3 = menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1.f39294d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1.f39294d = i3 - Integer.MIN_VALUE;
            } else {
                menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1 = new MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1(this, continuationImpl);
            }
        } else {
            menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1 = new MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1(this, continuationImpl);
        }
        MenuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1 menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2 = menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$1;
        Object obj = menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2.f39294d;
        SharedPreferences sharedPreferences = this.f39429d;
        String color = null;
        if (i4 == 0) {
            kotlin.l.b(obj);
            in.swiggy.koordinates.core.e eVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f39427a).f85010f.getValue()).f84864a;
            double dDoubleValue = (!observableBoolean.b || (eVar2 = aVar.f84375d) == null || (latitude = eVar2.getLatitude()) == null) ? eVar3.f85061a : latitude.doubleValue();
            double d2 = dDoubleValue;
            double dDoubleValue2 = (!observableBoolean.b || (eVar = aVar.f84375d) == null || (longitude = eVar.getLongitude()) == null) ? eVar3.b : longitude.doubleValue();
            double d3 = dDoubleValue2;
            String str = restaurant.mId;
            str.getClass();
            ICartService cartService = this.f39428c.getCartService(new CartServiceProviderContext(str, null, 2, null));
            Relevance relevance = restaurant.relevance;
            int i5 = (relevance != null ? relevance.getType() : null) == RelevanceType.MENU_CART_REJECT ? 1 : 0;
            if (i5 != 0) {
                String str2 = restaurant.mId;
                kVarL0 = new in.swiggy.android.tejas.feature.relevance.model.k(str2 == null ? "" : str2, null, null, null, null, null, null, 254);
            } else {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartService.getCart();
                MenuRoute menuRoute = this.f39430e;
                String str3 = menuRoute.y;
                if (str3 == null) {
                    flowContext = null;
                } else {
                    String str4 = !StringsKt.T(str3) ? str3 : null;
                    if (str4 == null) {
                        flowContext = null;
                    } else {
                        Long l2 = menuRoute.C;
                        long jLongValue = l2 != null ? l2.longValue() : 0L;
                        Long l3 = menuRoute.D;
                        flowContext = new FlowContext(str4, jLongValue, l3 != null ? l3.longValue() : 0L, menuRoute.E);
                    }
                }
                kVarL0 = in.swiggy.android.feature.egregiouscart.d.l0(sharedPreferences, cart, restaurant, cartService, flowContext, new in.swiggy.android.commonsui.ui.arch.c(nudgeOfferDetails, 20), com.facebook.appevents.j.O(this.f39431f.getValue("wp_menu_non_discounted_amount_for_nudge"), true));
            }
            menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2.f39292a = i5;
            menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2.f39294d = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2));
            mVar.t();
            i2 = i5;
            io.reactivex.internal.operators.single.d dVarE = this.f39432g.c(restaurant.relevance, d2, d3, kVarL0).e(io.reactivex.schedulers.f.f86927c);
            ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new h9(0, new b9(mVar, 0)), new h9(0, new b9(mVar, 1)));
            dVarE.c(consumerSingleObserver);
            mVar.v(new a9(consumerSingleObserver, 0));
            objS = mVar.s();
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = menuComposeEntryDI$providesMenuProgressNudgeDataSource$1$fetch$2.f39292a;
            kotlin.l.b(obj);
            objS = obj;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objS;
        in.swiggy.android.tejas.h hVar = fVar instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) fVar : null;
        List listI = (hVar == null || (lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c()) == null) ? null : lVar.i();
        if (listI == null) {
            listI = EmptyList.f87280a;
        }
        if (i2 == 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listI) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.egregiouscart.model.b) {
                    arrayList.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.egregiouscart.model.b bVar = (in.swiggy.android.tejas.feature.egregiouscart.model.b) CollectionsKt.firstOrNull(arrayList);
            if (bVar == null) {
                in.swiggy.android.feature.egregiouscart.d.u(sharedPreferences);
            } else {
                sharedPreferences.edit().putString("EGREGIOUS_CART_RESPONSE", kotlin.jvm.internal.m.t().c(bVar.a())).putLong("EGREGIOUS_CART_RESPONSE_TIMESTAMP", System.currentTimeMillis()).apply();
            }
        }
        List list = listI;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list) {
            if (obj3 instanceof in.swiggy.android.tejas.feature.menu.cartreject.model.b) {
                arrayList2.add(obj3);
            }
        }
        in.swiggy.android.tejas.feature.menu.cartreject.model.b bVar2 = (in.swiggy.android.tejas.feature.menu.cartreject.model.b) CollectionsKt.firstOrNull(arrayList2);
        boolean z = i2 != 0 || sharedPreferences.getBoolean("IS_CART_CHANGED_FROM_MENU", true);
        if (i2 == 0) {
            androidx.compose.ui.unit.a.s(sharedPreferences, "IS_CART_CHANGED_FROM_MENU");
        }
        if (bVar2 != null && z) {
            AnalyticsData analyticsData = bVar2.getAnalyticsData();
            Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
            if (extraData == null || extraData.isEmpty()) {
                extraData = null;
            }
            if (extraData == null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = bVar2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = bVar2.getWidgetId();
                aVar2.getClass();
                extraData = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            }
            Map<String, String> map = extraData;
            in.swiggy.android.tejas.feature.menu.cartreject.model.c cVarA = bVar2.a().a();
            String text = (cVarA == null || (textMessageA2 = cVarA.a()) == null) ? null : textMessageA2.getText();
            String str5 = text == null ? "" : text;
            if (!StringsKt.T(str5)) {
                String text2 = (cVarA == null || (textMessageB2 = cVarA.b()) == null) ? null : textMessageB2.getText();
                TextColor textColorG = in.swiggy.android.compose.screen.host.b8.g((cVarA == null || (textMessageA = cVarA.a()) == null) ? null : textMessageA.getColor());
                if (cVarA != null && (textMessageB = cVarA.b()) != null) {
                    color = textMessageB.getColor();
                }
                return new ye(str5, text2, map, textColorG, in.swiggy.android.compose.screen.host.b8.g(color));
            }
        }
        if (i2 == 0) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof NudgeListingCardEntity) {
                    arrayList3.add(obj4);
                }
            }
            NudgeListingCardEntity nudgeListingCardEntity = (NudgeListingCardEntity) CollectionsKt.firstOrNull(arrayList3);
            if (nudgeListingCardEntity != null) {
                return new ze(nudgeListingCardEntity.getData());
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj5 : list) {
                if (obj5 instanceof in.swiggy.android.tejas.feature.menuprogressbar.model.a) {
                    arrayList4.add(obj5);
                }
            }
            in.swiggy.android.tejas.feature.menuprogressbar.model.a aVar3 = (in.swiggy.android.tejas.feature.menuprogressbar.model.a) CollectionsKt.firstOrNull(arrayList4);
            if (aVar3 != null && (nudgeOfferDetailsA = aVar3.a()) != null) {
                return new bf(nudgeOfferDetailsA);
            }
        }
        return af.f34652a;
    }
}

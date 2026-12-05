package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.menucommons.datamodel.a1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55861a;
    public final /* synthetic */ h0 b;

    public /* synthetic */ e0(h0 h0Var, int i2) {
        this.f55861a = i2;
        this.b = h0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String name;
        CharSequence charSequence;
        Map<String, String> extraData;
        int i2 = this.f55861a;
        h0 h0Var = this.b;
        switch (i2) {
            case 0:
                return ((in.swiggy.android.commons.utils.contextservice.b) h0Var.S3()).u().z();
            case 1:
                if (h0Var.c0.b != 1) {
                    h0Var.f55885m = MenuHeaderViewModelV4$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                    in.swiggy.android.listingkit.handlers.a aVar = h0Var.s;
                    if (aVar != null) {
                        aVar.Q0(h0Var.f55877e);
                    }
                } else {
                    in.swiggy.android.menu.impl.a aVarU3 = h0Var.U3();
                    BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                    brandPagesState.getClass();
                    aVarU3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                }
                return Unit.f87273a;
            case 2:
                ObservableBoolean observableBoolean = h0Var.X1;
                Restaurant restaurant = h0Var.f55884l;
                if ((!observableBoolean.b || ((charSequence = (CharSequence) h0Var.U1.b) != null && charSequence.length() != 0)) && restaurant.pocketHeroMenuPopup != null) {
                    try {
                        h0Var.k().d(h0Var.k().q("menu", "click_menu_benefit", restaurant.mId, "0", in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.e(new Pair("category", "POCKETHERO"), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurant.mId)))));
                    } catch (Exception e2) {
                        if (s.class.isAnonymousClass()) {
                            name = s.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = s.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, e2);
                    }
                    h0Var.U3().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.a0(restaurant)));
                    break;
                }
                return Unit.f87273a;
            case 3:
                AnalyticsData analyticsData = h0Var.f55876d;
                RestaurantEntity restaurantEntity = h0Var.f55877e;
                Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
                if (extraData2 != null && !extraData2.isEmpty()) {
                    return (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = restaurantEntity.getWidgetId();
                aVar2.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            case 4:
                Restaurant restaurant2 = h0Var.f55884l;
                AnalyticsData analyticsData2 = h0Var.f55876d;
                t tVar = new t(restaurant2, analyticsData2 != null ? analyticsData2.getExtraData() : null, restaurant2.p(), h0Var.f55881i, false, h0Var.f55883k != null);
                dagger.b bVar = h0Var.w;
                if (bVar == null) {
                    Intrinsics.l("injector");
                    throw null;
                }
                bVar.injectMembers(tVar);
                IMroCartService iMroCartService = h0Var.C;
                if (iMroCartService == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                String str = restaurant2.mId;
                if (str == null) {
                    str = "";
                }
                ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str, null, 2, null));
                cartService.getClass();
                tVar.X1 = cartService;
                tVar.init();
                return tVar;
            case 5:
                Restaurant restaurant3 = h0Var.f55884l;
                AnalyticsData analyticsData3 = h0Var.f55876d;
                p0 p0Var = new p0(restaurant3, analyticsData3 != null ? analyticsData3.getExtraData() : null);
                dagger.b bVar2 = h0Var.z;
                if (bVar2 != null) {
                    bVar2.injectMembers(p0Var);
                    return p0Var;
                }
                Intrinsics.l("menuReviewSummaryViewModelInjector");
                throw null;
            case 6:
                RestaurantEntity restaurantEntity2 = h0Var.f55877e;
                in.swiggy.android.mvvm.services.k kVarX3 = h0Var.X3();
                in.swiggy.android.commons.utils.contextservice.c cVarS3 = h0Var.S3();
                SharedPreferences sharedPreferences = h0Var.q;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                in.swiggy.android.listingkit.handlers.a aVar3 = h0Var.s;
                in.swiggy.android.menu.impl.a aVarU4 = h0Var.U3();
                in.swiggy.android.repositories.interfaces.a aVar4 = h0Var.u;
                if (aVar4 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.b bVar3 = h0Var.p;
                if (bVar3 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                in.swiggy.android.repositories.saveablecontexts.d dVar = h0Var.r;
                if (dVar == null) {
                    Intrinsics.l("restaurantsContext");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVarK = h0Var.k();
                io.reactivex.internal.disposables.a aVar5 = h0Var.f55878f;
                in.swiggy.android.widget.restaurant.commons.services.i iVar = h0Var.x;
                if (iVar == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                in.swiggy.android.apputils.configurablerating.b bVar4 = h0Var.B;
                if (bVar4 != null) {
                    RequestContextMetadata contextMetadata2 = h0Var.f55877e.getContextMetadata();
                    return new a0(restaurantEntity2, kVarX3, cVarS3, sharedPreferences, aVar3, aVarU4, aVar4, bVar3, dVar, aVarK, aVar5, iVar, bVar4, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                }
                Intrinsics.l("configurableRatingUtil");
                throw null;
            case 7:
                Restaurant restaurant4 = h0Var.f55884l;
                in.swiggy.android.commons.utils.contextservice.c cVarS4 = h0Var.S3();
                in.swiggy.android.mvvm.services.k kVarX4 = h0Var.X3();
                SharedPreferences sharedPreferences2 = h0Var.q;
                if (sharedPreferences2 != null) {
                    return new q0(restaurant4, cVarS4, kVarX4, sharedPreferences2, h0Var.k(), (Map) h0Var.y2.getF87262a());
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            case 8:
                RestaurantEntity restaurantEntity3 = h0Var.f55877e;
                WidgetVariant widgetVariant = h0Var.f55879g;
                e0 e0Var = h0Var.w2;
                in.swiggy.android.mvvm.services.k kVarX5 = h0Var.X3();
                in.swiggy.android.commons.utils.contextservice.c cVarS5 = h0Var.S3();
                in.swiggy.android.menu.impl.a aVarU5 = h0Var.U3();
                in.swiggy.android.analytics.interfaces.a aVarK2 = h0Var.k();
                in.swiggy.android.repositories.interfaces.a aVar6 = h0Var.u;
                if (aVar6 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                io.reactivex.internal.disposables.a aVar7 = h0Var.f55878f;
                in.swiggy.android.widget.restaurant.commons.services.i iVar2 = h0Var.x;
                if (iVar2 == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                in.swiggy.android.listingkit.handlers.a aVar8 = h0Var.s;
                in.swiggy.grouporder.m mVar = h0Var.f55880h;
                in.swiggy.grouporder.a aVar9 = h0Var.f55881i;
                in.swiggy.grouporder.analytics.a aVar10 = h0Var.f55882j;
                boolean z = h0Var.y1.b;
                dagger.a aVar11 = h0Var.G;
                if (aVar11 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                d0 d0Var = new d0(restaurantEntity3, widgetVariant, e0Var, kVarX5, cVarS5, aVarU5, aVarK2, aVar6, aVar7, iVar2, aVar8, mVar, aVar9, aVar10, z, false, null, aVar11);
                dagger.b bVar5 = h0Var.y;
                if (bVar5 == null) {
                    Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                    throw null;
                }
                bVar5.injectMembers(d0Var);
                d0Var.init();
                return d0Var;
            case 9:
                h0Var.c1.f(false);
                h0Var.U3().k(true);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.tejas.feature.calendar.model.a aVar12 = new in.swiggy.android.tejas.feature.calendar.model.a(h0Var.f55884l.helpCard);
                in.swiggy.android.mvvm.services.k kVarX6 = h0Var.X3();
                in.swiggy.android.commons.utils.contextservice.c cVarS6 = h0Var.S3();
                in.swiggy.android.analytics.interfaces.a aVarK3 = h0Var.k();
                in.swiggy.android.menucommons.intefaces.a aVar13 = h0Var.E;
                SharedPreferences sharedPreferences3 = h0Var.q;
                if (sharedPreferences3 != null) {
                    return new in.swiggy.android.menucommons.viewmodel.a(aVar12, kVarX6, cVarS6, aVarK3, aVar13, sharedPreferences3);
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            default:
                return new v(h0Var.f55880h, h0Var.f55881i, h0Var.f55882j, h0Var.U3());
        }
    }
}

package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.menucommons.datamodel.a1;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.header.model.ViewType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public class l0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.g {
    public in.swiggy.android.widget.restaurant.commons.services.i A;
    public final ObservableInt A0;
    public final ObservableBoolean A1;
    public dagger.b B;
    public in.swiggy.android.menu.impl.a C;
    public final ObservableBoolean C0;
    public final ObservableInt C1;
    public in.swiggy.android.apputils.configurablerating.b D;
    public IMroCartService E;
    public IFeatureFlags F;
    public dagger.b G;
    public dagger.a H;
    public dagger.a I;
    public final boolean J;
    public final Lazy K;
    public in.swiggy.android.commonsui.utils.dls.i L;
    public dagger.a M;
    public dagger.a N;
    public dagger.a O;
    public dagger.a P;
    public dagger.a Q;
    public dagger.a R;
    public dagger.a S;
    public in.swiggy.android.listingkit.interfaces.k T;
    public final Lazy T1;
    public dagger.a U;
    public final ObservableField U1;
    public final Lazy V;
    public final ObservableBoolean V1;
    public final Lazy W;
    public boolean W1;
    public final Lazy X;
    public final ObservableField X1;
    public final Lazy Y;
    public final Lazy Y1;
    public final Lazy Z;
    public final Lazy Z1;
    public final Lazy a2;
    public final Lazy b2;
    public final ObservableField c0;
    public final ObservableField c1;
    public final Lazy c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f55913d;
    public final Lazy d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RestaurantEntity f55914e;
    public boolean e1;
    public final in.swiggy.android.dls.cardcontainer.a e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f55915f;
    public final j0 f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WidgetVariant f55916g;
    public final boolean g1;
    public final Lazy g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.grouporder.m f55917h;
    public final ObservableBoolean h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.grouporder.a f55918i;
    public final Lazy i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.grouporder.analytics.a f55919j;
    public final Lazy j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.header.model.f f55920k;
    public final ObservableBoolean k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f55921l;
    public final ObservableBoolean l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Restaurant f55922m;
    public final Lazy m2;
    public final List n;
    public final Lazy n2;
    public MenuHeaderViewModelV5$MenuHeaderActions o;
    public final Lazy o2;
    public in.swiggy.android.mvvm.services.k p;
    public final ObservableField p0;
    public final ObservableBoolean p1;
    public final TextStyle p2;
    public in.swiggy.android.analytics.interfaces.a q;
    public final boolean q2;
    public in.swiggy.android.repositories.interfaces.b r;
    public final Lazy r2;
    public SharedPreferences s;
    public final ObservableBoolean s2;
    public in.swiggy.android.repositories.saveablecontexts.d t;
    public final Lazy t2;
    public in.swiggy.android.listingkit.handlers.a u;
    public int u2;
    public h1 v;
    public final k0 v2;
    public in.swiggy.android.repositories.interfaces.a w;
    public final k0 w2;
    public in.swiggy.android.commons.utils.contextservice.c x;
    public final ObservableInt x1;
    public final in.swiggy.android.feature.search.u x2;
    public dagger.b y;
    public final ObservableBoolean y1;
    public dagger.b z;

    /* JADX WARN: Type inference failed for: r12v15, types: [in.swiggy.android.menu.header.j0] */
    /* JADX WARN: Type inference failed for: r12v41, types: [in.swiggy.android.menu.header.k0] */
    /* JADX WARN: Type inference failed for: r12v42, types: [in.swiggy.android.menu.header.k0] */
    public l0(AnalyticsData analyticsData, RestaurantEntity restaurantEntity, io.reactivex.internal.disposables.a aVar, WidgetVariant widgetVariant, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar2, in.swiggy.grouporder.analytics.a aVar3, in.swiggy.android.tejas.feature.menu.header.model.f fVar, boolean z) {
        ObservableBoolean observableBoolean;
        TextMessage message;
        String text;
        restaurantEntity.getClass();
        aVar.getClass();
        widgetVariant.getClass();
        mVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        fVar.getClass();
        this.f55913d = analyticsData;
        this.f55914e = restaurantEntity;
        this.f55915f = aVar;
        this.f55916g = widgetVariant;
        this.f55917h = mVar;
        this.f55918i = aVar2;
        this.f55919j = aVar3;
        this.f55920k = fVar;
        this.f55921l = z;
        Restaurant data = restaurantEntity.getData();
        this.f55922m = data;
        this.n = data.widgetBadges;
        this.o = MenuHeaderViewModelV5$MenuHeaderActions.INVALID;
        final int i2 = 1;
        final int i3 = 0;
        this.J = fVar.a().f() == ViewType.VIEW_TYPE_INVALID;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i4 = i3;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i4) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i4 = 2;
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i5 = i4;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i5) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i5 = 5;
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i6 = i5;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i6) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i6 = 6;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i7 = i6;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i7) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i7 = 7;
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i8 = i7;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i8) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i8 = 8;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i9 = i8;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i9) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.c0 = new ObservableField("");
        this.p0 = new ObservableField("");
        this.A0 = new ObservableInt();
        this.C0 = new ObservableBoolean(false);
        this.c1 = new ObservableField("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie");
        OrderabilityCommunication orderabilityCommunication = data.orderabilityCommunication;
        this.g1 = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null || (text = message.getText()) == null || text.length() <= 0) ? false : true;
        this.p1 = new ObservableBoolean(false);
        this.x1 = new ObservableInt();
        this.y1 = new ObservableBoolean(true);
        this.A1 = new ObservableBoolean(false);
        this.C1 = new ObservableInt();
        final int i9 = 10;
        this.T1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i10 = i9;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i10) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.U1 = new ObservableField();
        this.V1 = new ObservableBoolean(false);
        this.W1 = true;
        ObservableField observableField = new ObservableField();
        this.X1 = observableField;
        final int i10 = 11;
        this.Y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i11 = i10;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i11) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i11 = 12;
        this.Z1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i12 = i11;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i12) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata != null ? contextMetadata.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
                        String requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        RequestContextMetadata contextMetadata = fVar.getContextMetadata();
        if (contextMetadata != null) {
            contextMetadata.getRequestId();
        }
        final int i12 = 13;
        this.a2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i13 = i12;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i13) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i13 = 9;
        this.b2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i14 = i13;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i14) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i14 = 14;
        this.c2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i15 = i14;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i15) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i15 = 15;
        this.d2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i16 = i15;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i16) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.e2 = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.commonsui.ui.g.dimen_20dp), in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48);
        final int i16 = 16;
        this.f2 = new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i17 = i16;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i17) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        };
        final int i17 = 17;
        this.g2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i18 = i17;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i18) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.h2 = new ObservableBoolean(false);
        final int i18 = 18;
        this.i2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i19 = i18;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i19) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i19 = 19;
        this.j2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i110 = i19;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i110) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.k2 = new ObservableBoolean(true);
        this.l2 = new ObservableBoolean(false);
        final int i20 = 20;
        this.m2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i110 = i20;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i110) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        final int i21 = 21;
        this.n2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i110 = i21;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i110) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.o2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i110 = i2;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i110) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.p2 = TextStyle.HEADER4;
        j jVar = (j) observableField.b;
        this.q2 = (jVar == null || (observableBoolean = jVar.G) == null || !observableBoolean.b) ? false : true;
        final int i22 = 3;
        this.r2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i110 = i22;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i110) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.s2 = new ObservableBoolean(false);
        final int i23 = 4;
        this.t2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menu.header.j0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:229:0x0469  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z2;
                Map<String, String> extraData;
                int i110 = i23;
                boolean z3 = false;
                l0 l0Var = this.b;
                switch (i110) {
                    case 0:
                        Restaurant restaurant = l0Var.f55922m;
                        String str = restaurant.mLogo;
                        boolean z4 = (str != null ? str : "").length() > 0;
                        in.swiggy.android.mvvm.services.k kVarA4 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT3 = l0Var.T3();
                        OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                        boolean z5 = l0Var.e1;
                        FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
                        if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                            z2 = true;
                        } else {
                            FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                            if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        o0 o0Var = new o0(kVarA4, cVarT3, orderabilityCommunication2, z5, z4, z2, l0Var.f55918i, l0Var.f55920k.a().f(), 128);
                        o0Var.init();
                        return o0Var;
                    case 1:
                        RestaurantEntity restaurantEntity2 = l0Var.f55914e;
                        in.swiggy.android.mvvm.services.k kVarA5 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = l0Var.T3();
                        SharedPreferences sharedPreferences = l0Var.s;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = l0Var.u;
                        in.swiggy.android.menu.impl.a aVarV3 = l0Var.V3();
                        in.swiggy.android.repositories.interfaces.a aVar5 = l0Var.w;
                        if (aVar5 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar = l0Var.r;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        in.swiggy.android.repositories.saveablecontexts.d dVar = l0Var.t;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVarK = l0Var.k();
                        io.reactivex.internal.disposables.a aVar6 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar = l0Var.A;
                        if (iVar == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.apputils.configurablerating.b bVar2 = l0Var.D;
                        if (bVar2 != null) {
                            RequestContextMetadata contextMetadata2 = l0Var.f55920k.getContextMetadata();
                            return new a0(restaurantEntity2, kVarA5, cVarT4, sharedPreferences, aVar4, aVarV3, aVar5, bVar, dVar, aVarK, aVar6, iVar, bVar2, contextMetadata2 != null ? contextMetadata2.getRequestId() : null);
                        }
                        Intrinsics.l("configurableRatingUtil");
                        throw null;
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.i iVar2 = l0Var.L;
                        if (iVar2 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        dagger.a aVar7 = l0Var.M;
                        if (aVar7 == null) {
                            Intrinsics.l("dwBadgeImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar7.get();
                        obj.getClass();
                        in.swiggy.android.dynamicwidget.common.d dVar2 = (in.swiggy.android.dynamicwidget.common.d) obj;
                        dagger.a aVar8 = l0Var.N;
                        if (aVar8 == null) {
                            Intrinsics.l("dwRelativeImageUrlBuilder");
                            throw null;
                        }
                        Object obj2 = aVar8.get();
                        obj2.getClass();
                        in.swiggy.android.dynamicwidget.common.b bVar3 = (in.swiggy.android.dynamicwidget.common.b) obj2;
                        dagger.a aVar9 = l0Var.O;
                        if (aVar9 == null) {
                            Intrinsics.l("dwVideoUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar9.get();
                        obj3.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar4 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.b) obj3;
                        dagger.a aVar10 = l0Var.P;
                        if (aVar10 == null) {
                            Intrinsics.l("dynamicWidgetRepository");
                            throw null;
                        }
                        Object obj4 = aVar10.get();
                        obj4.getClass();
                        in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar11 = (in.swiggy.android.tejas.feature.dynamicwidget.network.a) obj4;
                        dagger.a aVar12 = l0Var.Q;
                        if (aVar12 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj5 = aVar12.get();
                        obj5.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar5 = (in.swiggy.android.analytics.newrelic.b) obj5;
                        dagger.a aVar13 = l0Var.R;
                        if (aVar13 == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        Object obj6 = aVar13.get();
                        obj6.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.h hVar = (in.swiggy.android.mxn.feature.dynamicwidget.h) obj6;
                        in.swiggy.android.analytics.interfaces.a aVarK2 = l0Var.k();
                        in.swiggy.android.listingkit.interfaces.k kVar = l0Var.T;
                        if (kVar == null) {
                            Intrinsics.l("clickActionsDelegate");
                            throw null;
                        }
                        dagger.a aVar14 = l0Var.S;
                        if (aVar14 == null) {
                            Intrinsics.l("lottiePlaceholderLoader");
                            throw null;
                        }
                        Object obj7 = aVar14.get();
                        obj7.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar = (in.swiggy.android.mxn.feature.dynamicwidget.utils.c) obj7;
                        dagger.a aVar15 = l0Var.U;
                        if (aVar15 == null) {
                            Intrinsics.l("analyticsDelegator");
                            throw null;
                        }
                        Object obj8 = aVar15.get();
                        obj8.getClass();
                        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar16 = (in.swiggy.android.mxn.feature.dynamicwidget.utils.a) obj8;
                        IFeatureFlags iFeatureFlags = l0Var.F;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.mxn.feature.dynamicwidget.g(iVar2, dVar2, bVar3, bVar4, aVar11, bVar5, hVar, aVarK2, kVar, cVar, aVar16, iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 3:
                        if (!((v) l0Var.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(l0Var.X3().f55962h) && com.google.android.play.core.appupdate.b.z0(l0Var.f55922m.rxPersonalisationMarker.getText()) && !l0Var.q2) {
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    case 4:
                        RestaurantEntity restaurantEntity3 = l0Var.f55914e;
                        WidgetVariant widgetVariant2 = l0Var.f55916g;
                        j0 j0Var = l0Var.f2;
                        in.swiggy.android.mvvm.services.k kVarA6 = l0Var.a4();
                        in.swiggy.android.commons.utils.contextservice.c cVarT5 = l0Var.T3();
                        in.swiggy.android.menu.impl.a aVarV4 = l0Var.V3();
                        in.swiggy.android.analytics.interfaces.a aVarK3 = l0Var.k();
                        in.swiggy.android.repositories.interfaces.a aVar17 = l0Var.w;
                        if (aVar17 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        io.reactivex.internal.disposables.a aVar18 = l0Var.f55915f;
                        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = l0Var.A;
                        if (iVar3 == null) {
                            Intrinsics.l("saveRestaurantService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar19 = l0Var.u;
                        in.swiggy.grouporder.m mVar2 = l0Var.f55917h;
                        in.swiggy.grouporder.a aVar20 = l0Var.f55918i;
                        in.swiggy.grouporder.analytics.a aVar21 = l0Var.f55919j;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar2 = l0Var.f55920k;
                        dagger.a aVar22 = l0Var.H;
                        if (aVar22 == null) {
                            Intrinsics.l("userDetailsUseCase");
                            throw null;
                        }
                        d0 d0Var = new d0(restaurantEntity3, widgetVariant2, j0Var, kVarA6, cVarT5, aVarV4, aVarK3, aVar17, aVar18, iVar3, aVar19, mVar2, aVar20, aVar21, true, true, fVar2, aVar22);
                        dagger.b bVar6 = l0Var.B;
                        if (bVar6 == null) {
                            Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                            throw null;
                        }
                        bVar6.injectMembers(d0Var);
                        d0Var.init();
                        return d0Var;
                    case 5:
                        Lazy lazy = l0Var.V;
                        if (((in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a()) == null) {
                            return null;
                        }
                        List list = l0Var.n;
                        list.getClass();
                        return new l(list, (in.swiggy.android.mxn.feature.dynamicwidget.g) lazy.getF87262a());
                    case 6:
                        List list2 = l0Var.n;
                        return Boolean.valueOf(!(list2 == null || list2.isEmpty()));
                    case 7:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_90dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 8:
                        return Integer.valueOf(((Boolean) l0Var.X.getF87262a()).booleanValue() ? l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 9:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarB = l0Var.f55920k.a().b();
                        in.swiggy.android.analytics.interfaces.a aVarK4 = l0Var.k();
                        Map map = (Map) l0Var.g2.getF87262a();
                        String str2 = l0Var.f55922m.mId;
                        str2.getClass();
                        o oVar = new o(aVarB, aVarK4, map, str2);
                        dagger.b bVar7 = l0Var.z;
                        if (bVar7 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar7.injectMembers(oVar);
                        oVar.init();
                        return oVar;
                    case 10:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 11:
                        return ((in.swiggy.android.commons.utils.contextservice.b) l0Var.T3()).u().z();
                    case 12:
                        return (Integer) l0Var.Y1.getF87262a();
                    case 13:
                        return new v(l0Var.f55917h, l0Var.f55918i, l0Var.f55919j, l0Var.V3());
                    case 14:
                        in.swiggy.android.tejas.feature.menu.header.model.a aVarC = l0Var.f55920k.a().c();
                        in.swiggy.android.analytics.interfaces.a aVarK5 = l0Var.k();
                        Map map2 = (Map) l0Var.g2.getF87262a();
                        String str3 = l0Var.f55922m.mId;
                        str3.getClass();
                        o oVar2 = new o(aVarC, aVarK5, map2, str3);
                        dagger.b bVar8 = l0Var.z;
                        if (bVar8 == null) {
                            Intrinsics.l("chinInjector");
                            throw null;
                        }
                        bVar8.injectMembers(oVar2);
                        oVar2.init();
                        return oVar2;
                    case 15:
                        Restaurant restaurant2 = l0Var.f55922m;
                        in.swiggy.android.mvvm.services.k kVarA7 = l0Var.a4();
                        WidgetVariant widgetVariant3 = l0Var.f55916g;
                        in.swiggy.android.analytics.interfaces.a aVarK6 = l0Var.k();
                        in.swiggy.android.menu.impl.a aVarV5 = l0Var.V3();
                        in.swiggy.android.repositories.saveablecontexts.d dVar3 = l0Var.t;
                        if (dVar3 != null) {
                            return new c(restaurant2, kVarA7, widgetVariant3, aVarK6, aVarV5, dVar3, l0Var.j4(), l0Var.X3(), (Map) l0Var.g2.getF87262a());
                        }
                        Intrinsics.l("restaurantsContext");
                        throw null;
                    case 16:
                        if (l0Var.S3().f55844l.b != 1) {
                            l0Var.o = MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED;
                            in.swiggy.android.listingkit.handlers.a aVar23 = l0Var.u;
                            if (aVar23 != null) {
                                aVar23.Q0(l0Var.f55920k);
                            }
                        } else {
                            in.swiggy.android.menu.impl.a aVarV6 = l0Var.V3();
                            BrandPagesState brandPagesState = BrandPagesState.PREVIOUS_STORY;
                            brandPagesState.getClass();
                            aVarV6.f56022a.setValue(new in.swiggy.android.commons.utils.l(new a1(brandPagesState)));
                        }
                        return Unit.f87273a;
                    case 17:
                        AnalyticsData analyticsData2 = l0Var.f55913d;
                        in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = l0Var.f55920k;
                        Map<String, String> extraData2 = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        if (extraData2 != null && !extraData2.isEmpty()) {
                            return (analyticsData2 == null || (extraData = analyticsData2.getExtraData()) == null) ? kotlin.collections.p0.c() : extraData;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar24 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata3 = fVar3.getContextMetadata();
                        String requestId = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                        String widgetId = fVar3.getWidgetId();
                        aVar24.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 18:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return Integer.valueOf(l0Var.a4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 20:
                        in.swiggy.android.mxn.menu.c cVar2 = new in.swiggy.android.mxn.menu.c(l0Var.k(), l0Var.f55920k, l0Var.f55916g);
                        dagger.b bVar9 = l0Var.G;
                        if (bVar9 == null) {
                            Intrinsics.l("offersInjector");
                            throw null;
                        }
                        bVar9.injectMembers(cVar2);
                        cVar2.init();
                        return cVar2;
                    default:
                        Restaurant restaurant3 = l0Var.f55922m;
                        Map map3 = (Map) l0Var.g2.getF87262a();
                        Restaurant restaurant4 = l0Var.f55922m;
                        t tVar = new t(restaurant3, map3, restaurant4.p(), l0Var.f55918i, true, l0Var.f55921l);
                        dagger.b bVar10 = l0Var.y;
                        if (bVar10 == null) {
                            Intrinsics.l("injector");
                            throw null;
                        }
                        bVar10.injectMembers(tVar);
                        IMroCartService iMroCartService = l0Var.E;
                        if (iMroCartService == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        String str4 = restaurant4.mId;
                        ICartService cartService = CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(str4 != null ? str4 : "", null, 2, null));
                        cartService.getClass();
                        tVar.X1 = cartService;
                        tVar.init();
                        return tVar;
                }
            }
        });
        this.v2 = new Function1(this) { // from class: in.swiggy.android.menu.header.k0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i24 = i3;
                l0 l0Var = this.b;
                int iIntValue = ((Integer) obj).intValue();
                switch (i24) {
                    case 0:
                        l0Var.u2 = iIntValue;
                        l0Var.y1.f(false);
                        l0Var.A1.f(true);
                        break;
                    default:
                        l0Var.A1.f(false);
                        l0Var.V3().h(l0Var.u2, iIntValue, l0Var.f55916g == WidgetVariant.VARIANT_V3_BRAND_PAGES);
                        c cVarS3 = l0Var.S3();
                        in.swiggy.android.mvvm.services.k kVar = cVarS3.b;
                        ObservableBoolean observableBoolean2 = cVarS3.o;
                        in.swiggy.android.repositories.saveablecontexts.d dVar = cVarS3.f55838f;
                        int i25 = dVar.f62840i;
                        if (i25 >= 3 || observableBoolean2.b || !cVarS3.f55842j.b) {
                            cVarS3.b();
                        } else {
                            dVar.f62840i = i25 + 1;
                            dVar.f();
                            cVarS3.f55837e.k(false);
                            cVarS3.p.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie");
                            cVarS3.q.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            cVarS3.r.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                            observableBoolean2.f(true);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.w2 = new Function1(this) { // from class: in.swiggy.android.menu.header.k0
            public final /* synthetic */ l0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i24 = i2;
                l0 l0Var = this.b;
                int iIntValue = ((Integer) obj).intValue();
                switch (i24) {
                    case 0:
                        l0Var.u2 = iIntValue;
                        l0Var.y1.f(false);
                        l0Var.A1.f(true);
                        break;
                    default:
                        l0Var.A1.f(false);
                        l0Var.V3().h(l0Var.u2, iIntValue, l0Var.f55916g == WidgetVariant.VARIANT_V3_BRAND_PAGES);
                        c cVarS3 = l0Var.S3();
                        in.swiggy.android.mvvm.services.k kVar = cVarS3.b;
                        ObservableBoolean observableBoolean2 = cVarS3.o;
                        in.swiggy.android.repositories.saveablecontexts.d dVar = cVarS3.f55838f;
                        int i25 = dVar.f62840i;
                        if (i25 >= 3 || observableBoolean2.b || !cVarS3.f55842j.b) {
                            cVarS3.b();
                        } else {
                            dVar.f62840i = i25 + 1;
                            dVar.f();
                            cVarS3.f55837e.k(false);
                            cVarS3.p.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie");
                            cVarS3.q.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            cVarS3.r.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                            observableBoolean2.f(true);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.x2 = new in.swiggy.android.feature.search.u(this, i4);
    }

    public ObservableBoolean R3() {
        return this.k2;
    }

    public final c S3() {
        return (c) this.d2.getF87262a();
    }

    public final in.swiggy.android.commons.utils.contextservice.c T3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.x;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public ObservableInt U3() {
        return this.C1;
    }

    public final in.swiggy.android.menu.impl.a V3() {
        in.swiggy.android.menu.impl.a aVar = this.C;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("menuClickNavigationService");
        throw null;
    }

    public final a0 W3() {
        return (a0) this.o2.getF87262a();
    }

    public final o0 X3() {
        return (o0) this.K.getF87262a();
    }

    public boolean Y3() {
        return false;
    }

    public int Z3() {
        return ((Number) this.T1.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        ((in.swiggy.android.mxn.menu.c) this.m2.getF87262a()).getClass();
    }

    public final in.swiggy.android.mvvm.services.k a4() {
        in.swiggy.android.mvvm.services.k kVar = this.p;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public int b4() {
        return in.swiggy.android.menu.d.ic_placeholder_menu_header;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        ((in.swiggy.android.mxn.menu.c) this.m2.getF87262a()).getClass();
    }

    public ObservableBoolean c4() {
        return this.l2;
    }

    public int d4() {
        return ((Number) this.i2.getF87262a()).intValue();
    }

    public int e4() {
        return ((Number) this.j2.getF87262a()).intValue();
    }

    public String f4() {
        return this.f55922m.backgroundImage;
    }

    public boolean g4() {
        return false;
    }

    public TextStyle h4() {
        return this.p2;
    }

    public Integer i4() {
        return (Integer) this.Z1.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        List listA;
        j jVar;
        ObservableBoolean observableBoolean;
        OrderabilityCommunication orderabilityCommunication;
        TextMessage title;
        Restaurant restaurant = this.f55922m;
        String str = restaurant.contentDescription;
        if (str == null) {
            str = "";
        }
        this.c0.f(str);
        boolean z = false;
        W3().w.f(false);
        if (this.f55916g == WidgetVariant.VARIANT_V3_BRAND_PAGES) {
            this.e1 = true;
            S3().f55844l.f(2);
            S3().f55845m.f(true);
            S3().a();
        } else {
            boolean zL4 = l4();
            in.swiggy.android.tejas.feature.menu.header.model.f fVar = this.f55920k;
            if (zL4) {
                HashMap mapE = kotlin.collections.p0.e(new Pair("widgetId", this.f55914e.getWidgetId()), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurant.mId));
                in.swiggy.android.commons.utils.contextservice.c cVarT3 = T3();
                this.p0.f(((in.swiggy.android.commons.utils.contextservice.b) cVarT3).y(a4().n(in.swiggy.android.menu.c.dimen_460dp), a4().n(in.swiggy.android.menu.c.dimen_460dp), f4(), this.g1, ((in.swiggy.android.commons.utils.contextservice.b) cVarT3).r(), mapE));
                this.e1 = true;
                this.A0.f(b4());
            } else {
                OrderabilityCommunication orderabilityCommunication2 = restaurant.orderabilityCommunication;
                ObservableInt observableInt = this.x1;
                if (orderabilityCommunication2 == null || !orderabilityCommunication2.isRainNudge()) {
                    observableInt.f(in.swiggy.android.foodcartcommons.services.c.N(fVar.a().a(), 0));
                } else {
                    observableInt.f(in.swiggy.android.menu.d.menu_header_rain_comms_placeholder);
                }
            }
            in.swiggy.android.tejas.feature.menu.header.model.a aVarB = fVar.a().b();
            in.swiggy.android.tejas.commons.gradient.b bVarA = aVarB != null ? aVarB.a() : null;
            Integer numValueOf = (bVarA == null || (listA = bVarA.a()) == null) ? null : Integer.valueOf(listA.size());
            ObservableBoolean observableBoolean2 = this.V1;
            ObservableField observableField = this.U1;
            if (numValueOf != null && numValueOf.intValue() >= 2 && this.J) {
                try {
                    ArrayList arrayList = new ArrayList();
                    List listA2 = bVarA != null ? bVarA.a() : null;
                    if (listA2 != null && !listA2.isEmpty()) {
                        Iterator it = listA2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
                        }
                    }
                    observableField.f(new GradientDrawable(in.swiggy.android.tejas.commons.gradient.c.a(bVarA != null ? bVarA.b() : null), CollectionsKt.D0(arrayList)));
                    MenuType menuType = MenuType.DEFAULT;
                    observableBoolean2.f(true);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("TAG", e2);
                }
            } else if (fVar.a().f() == ViewType.VIEW_TYPE_TOING) {
                try {
                    int iN = in.swiggy.android.foodcartcommons.services.c.N("#4D02060C", 0);
                    observableField.f(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iN, iN}));
                    observableBoolean2.f(true);
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("TAG", e3);
                }
            }
        }
        OrderabilityCommunication orderabilityCommunication3 = restaurant.orderabilityCommunication;
        if (orderabilityCommunication3 != null ? orderabilityCommunication3.isRainNudge() : false) {
            com.facebook.internal.x.L(new z(this, 3), 1000L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
        }
        String str2 = restaurant.mLogo;
        boolean z2 = (str2 != null ? str2 : "").length() > 0;
        MenuType menuType2 = restaurant.menuType;
        boolean z3 = menuType2 == MenuType.HOMESTYLE_FOOD;
        boolean z4 = menuType2 == MenuType.CAFE;
        boolean z5 = X3().t.b == 0;
        ObservableBoolean observableBoolean3 = this.p1;
        observableBoolean3.f(z5);
        if (!g4()) {
            if ((z3 || z4) && !observableBoolean3.b) {
                U3().f(a4().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
            } else {
                boolean z6 = observableBoolean3.b;
                if (z6 && z2) {
                    if (com.google.android.play.core.appupdate.b.z0(X3().p)) {
                        U3().f(a4().n(in.swiggy.android.commonsui.ui.g.dimen_54dp));
                    } else {
                        U3().f(a4().n(in.swiggy.android.commonsui.ui.g.dimen_46dp));
                    }
                } else if (!z6) {
                    U3().f(a4().n(in.swiggy.android.dls.h.spacing_small));
                } else if (com.google.android.play.core.appupdate.b.z0(X3().p)) {
                    U3().f(a4().n(in.swiggy.android.commonsui.ui.g.dimen_48dp));
                } else {
                    U3().f(a4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
                }
            }
        }
        String str3 = (String) S3().f55843k.b;
        if (str3 != null && !StringsKt.T(str3)) {
            U3().f(a4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp) + U3().b);
        }
        if ((X3().p.length() > 0) && (orderabilityCommunication = restaurant.orderabilityCommunication) != null && orderabilityCommunication.getMessage() != null) {
            OrderabilityCommunication orderabilityCommunication4 = restaurant.orderabilityCommunication;
            String text = (orderabilityCommunication4 == null || (title = orderabilityCommunication4.getTitle()) == null) ? null : title.getText();
            TextMessage subTitle = restaurant.orderabilityCommunication.getSubTitle();
            String text2 = subTitle != null ? subTitle.getText() : null;
            TextMessage message = restaurant.orderabilityCommunication.getMessage();
            k().a(k().q("menu", "impression-menu-preorder-comm", restaurant.mId, null, androidx.camera.camera2.internal.l.v(defpackage.w.w("{\"title\":\"", text, "\",\"subtitle\":\"", text2, "\",\"message\":\""), message != null ? message.getText() : null, "\"}")));
        }
        c cVarS3 = S3();
        WidgetVariant widgetVariant = cVarS3.f55835c;
        in.swiggy.android.analytics.interfaces.a aVar = cVarS3.f55836d;
        if (widgetVariant == WidgetVariant.VARIANT_V3_BRAND_PAGES && !cVarS3.t) {
            cVarS3.t = true;
            aVar.a(aVar.v(0, "menu", "impression-brand-page", cVarS3.f55834a.mId, cVarS3.f55841i));
        }
        k().a(k().s("menu", "impression-menu-header", restaurant.mId, 0, "-", (Map) this.g2.getF87262a()));
        if (!((v) this.a2.getF87262a()).f56012h.b && com.google.android.play.core.appupdate.b.U(X3().f55962h) && (jVar = (j) this.X1.b) != null && (observableBoolean = jVar.H) != null && observableBoolean.b) {
            z = true;
        }
        this.s2.f(z);
    }

    public d0 j4() {
        return (d0) this.t2.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final void k4() {
        TextMessage message;
        OrderabilityCommunication orderabilityCommunication = X3().f55957c;
        String text = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null) ? null : message.getText();
        boolean z = text == null || text.length() == 0;
        ObservableBoolean observableBoolean = this.h2;
        observableBoolean.f(!z);
        observableBoolean.b();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f55913d;
    }

    public boolean l4() {
        String str = this.f55922m.backgroundImage;
        return !(str == null || str.length() == 0);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Lazy lazy = this.n2;
        if (lazy.isInitialized()) {
            ((t) lazy.getF87262a()).onCleared();
        }
    }
}

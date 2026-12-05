package in.swiggy.android.feature.landing.viewmodel;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.mndutils.navigation.c4;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.mndutils.navigation.n1;
import in.swiggy.android.mndutils.navigation.q4;
import in.swiggy.android.mndutils.navigation.w1;
import in.swiggy.android.mndutils.navigation.w3;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.searchresults.ListingDecoratorEngineSource;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.restaurant.model.CtaBehaviourType;
import in.swiggy.android.view.SwiggyToolbar;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public class u extends f implements in.swiggy.android.facets.a, in.swiggy.android.dishkit.interfaces.a, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.listingkit.handlers.a, in.swiggy.android.listingkit.handlers.c, in.swiggy.android.mndutils.explicitSignals.helpers.a, in.swiggy.android.menucommons.intefaces.a {
    public in.swiggy.android.mxn.renderer.b A2;
    public String A3;
    public dagger.a A4;
    public in.swiggy.android.discovery.timetracker.a B2;
    public String B3;
    public in.swiggy.android.swiggylocation.base.a B4;
    public dagger.b C2;
    public final ObservableField C3;
    public u1 C4;
    public in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c D2;
    public boolean D3;
    public String D4;
    public in.swiggy.android.widget.restaurant.commons.services.i E2;
    public boolean E3;
    public String E4;
    public io.reactivex.processors.c F2;
    public final Lazy F3;
    public final Lazy F4;
    public in.swiggy.android.commonapp_kit.feature.header.location.a G2;
    public final String G3;
    public final Lazy G4;
    public dagger.a H2;
    public float H3;
    public final Lazy H4;
    public in.swiggy.android.dish.impl.a I2;
    public final in.swiggy.android.listingkit.c I3;
    public final Lazy I4;
    public dagger.a J2;
    public final in.swiggy.android.listingkit.f J3;
    public final ObservableBoolean J4;
    public in.swiggy.android.cappingsdk.b K2;
    public final in.swiggy.android.mxn.grid.helpers.f K3;
    public final Lazy K4;
    public final Lazy L2;
    public final ObservableBoolean L3;
    public in.swiggy.android.commonsui.utils.dls.i L4;
    public final ObservableField M2;
    public String M3;
    public final Lazy M4;
    public final ObservableBoolean N2;
    public final k0 N3;
    public final Lazy N4;
    public final ObservableInt O2;
    public z O3;
    public final Lazy O4;
    public final ObservableField P2;
    public HashMap P3;
    public final in.swiggy.android.feature.landing.decoration.a P4;
    public boolean Q2;
    public Object Q3;
    public final in.swiggy.android.logging.listing.a Q4;
    public int R2;
    public final MutableLiveData R3;
    public final Lazy R4;
    public final ObservableField S2;
    public boolean S3;
    public final ObservableBoolean S4;
    public in.swiggy.android.services.h T2;
    public boolean T3;
    public float T4;
    public final ObservableInt U2;
    public final String U3;
    public final r U4;
    public final ObservableInt V2;
    public String V3;
    public String V4;
    public final ObservableInt W2;
    public String W3;
    public String W4;
    public final ObservableInt X2;
    public String X3;
    public String X4;
    public in.swiggy.android.tejas.feature.restaurant.model.p Y2;
    public String Y3;
    public boolean Y4;
    public final ObservableInt Z2;
    public String Z3;
    public final q Z4;
    public final ObservableInt a3;
    public String a4;
    public final s a5;
    public final ObservableInt b3;
    public String b4;
    public final ObservableBoolean c3;
    public final MediatorLiveData c4;
    public final String d3;
    public final MediatorLiveData d4;
    public Integer e3;
    public final ObservableField e4;
    public final SharedPreferences f2;
    public final ObservableInt f3;
    public final HashMap f4;
    public final com.google.android.play.core.integrity.d g2;
    public final ObservableBoolean g3;
    public final ObservableInt g4;
    public final in.swiggy.android.swiggylocation.reverseGeocode.a h2;
    public final ObservableBoolean h3;
    public boolean h4;
    public final in.swiggy.android.feature.address.dormantNudges.a i2;
    public final ObservableBoolean i3;
    public boolean i4;
    public final in.swiggy.android.nudgeFramework.d j2;
    public boolean j3;
    public Integer j4;
    public boolean k2;
    public final Lazy k3;
    public int k4;
    public final Lazy l2;
    public boolean l3;
    public dagger.a l4;
    public in.swiggy.android.tejas.feature.landing.a m2;
    public final ObservableField m3;
    public final Lazy m4;
    public in.swiggy.android.feature.landing.croutonbanner.b n2;
    public final ObservableInt n3;
    public final Lazy n4;
    public in.swiggy.android.feature.landing.croutonbanner.c o2;
    public final ObservableInt o3;
    public in.swiggy.android.differentialapps.b o4;
    public boolean p2;
    public String p3;
    public in.swiggy.android.commonsui.utils.dls.j p4;
    public boolean q2;
    public final boolean q3;
    public in.swiggy.android.splashcommon.b q4;
    public in.swiggy.android.listingkit.interfaces.k r2;
    public boolean r3;
    public in.swiggy.android.apputils.usecase.a r4;
    public dagger.b s2;
    public String s3;
    public in.swiggy.android.fragments.p004dynamicwidget.k s4;
    public dagger.b t2;
    public String t3;
    public final Lazy t4;
    public dagger.b u2;
    public String u3;
    public in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a u4;
    public in.swiggy.android.landingkit.b v2;
    public String v3;
    public dagger.a v4;
    public IMroCartService w2;
    public String w3;
    public in.swiggy.android.dagger.c w4;
    public dagger.a x2;
    public String x3;
    public final Lazy x4;
    public dagger.a y2;
    public String y3;
    public dagger.a y4;
    public io.reactivex.processors.b z2;
    public String z3;
    public dagger.a z4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.feature.landing.viewmodel.r] */
    public u(SharedPreferences sharedPreferences, com.google.android.play.core.integrity.d dVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar, in.swiggy.android.feature.address.dormantNudges.a aVar2, in.swiggy.android.nudgeFramework.d dVar2, in.swiggy.android.discovery.models.d dVar3) {
        super(sharedPreferences, dVar3);
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar2.getClass();
        this.f2 = sharedPreferences;
        this.g2 = dVar;
        this.h2 = aVar;
        this.i2 = aVar2;
        this.j2 = dVar2;
        int i2 = 15;
        this.l2 = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(i2));
        this.o2 = new in.swiggy.android.feature.landing.croutonbanner.c();
        this.L2 = LazyKt.lazy(new q(this, 1));
        this.M2 = new ObservableField("");
        int i3 = 0;
        this.N2 = new ObservableBoolean(false);
        int i4 = 8;
        this.O2 = new ObservableInt(8);
        this.P2 = new ObservableField();
        this.R2 = -1;
        this.S2 = new ObservableField(Float.valueOf(1.0f));
        this.U2 = new ObservableInt(8);
        this.V2 = new ObservableInt(8);
        this.W2 = new ObservableInt(0);
        this.X2 = new ObservableInt(8);
        this.Z2 = new ObservableInt(8);
        this.a3 = new ObservableInt(8);
        this.b3 = new ObservableInt(in.swiggy.android.commonsui.ui.f.ten_percent_black);
        this.c3 = new ObservableBoolean(false);
        this.d3 = "new_with_grey_background";
        this.f3 = new ObservableInt();
        this.g3 = new ObservableBoolean(false);
        this.h3 = new ObservableBoolean(false);
        this.i3 = new ObservableBoolean(false);
        this.k3 = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(16));
        Boolean bool = Boolean.FALSE;
        this.m3 = new ObservableField(bool);
        this.n3 = new ObservableInt(8);
        this.o3 = new ObservableInt(8);
        this.p3 = "";
        this.C3 = new ObservableField(ThemeCategories.THEME_DEFAULT);
        this.E3 = true;
        this.F3 = LazyKt.lazy(new q(this, 3));
        this.G3 = androidx.compose.ui.unit.a.g();
        this.I3 = new in.swiggy.android.listingkit.c();
        this.J3 = new in.swiggy.android.listingkit.f((List) this.Z, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.K3 = new in.swiggy.android.mxn.grid.helpers.f(this.Z, null, null, null, 30);
        this.L3 = new ObservableBoolean(false);
        this.P3 = new HashMap();
        this.R3 = new MutableLiveData(bool);
        this.U3 = "landing-page-proto";
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.c4 = mediatorLiveData;
        this.d4 = mediatorLiveData;
        this.e4 = new ObservableField(0);
        this.f4 = new HashMap();
        this.g4 = new ObservableInt(-1);
        this.m4 = LazyKt.lazy(new q(this, 4));
        this.n4 = LazyKt.lazy(new q(this, 5));
        this.t4 = LazyKt.lazy(new q(this, 6));
        this.x4 = LazyKt.lazy(new q(this, i4));
        this.D4 = "null";
        this.E4 = "";
        this.F4 = LazyKt.lazy(new q(this, 9));
        this.G4 = LazyKt.lazy(new q(this, 10));
        this.H4 = LazyKt.lazy(new q(this, 7));
        this.I4 = LazyKt.lazy(new q(this, 13));
        this.J4 = new ObservableBoolean(false);
        this.K4 = LazyKt.lazy(new q(this, i2));
        this.M4 = LazyKt.lazy(new q(this, 17));
        this.N4 = LazyKt.lazy(new q(this, 18));
        this.O4 = LazyKt.lazy(new q(this, 19));
        this.P4 = new in.swiggy.android.feature.landing.decoration.a(new s(this, i4));
        in.swiggy.android.logging.listing.a aVar3 = new in.swiggy.android.logging.listing.a();
        aVar3.f55574a = "landing_listing_error";
        this.Q4 = aVar3;
        c cVar = new c(this, 1);
        q qVar = new q(this, 20);
        this.R4 = LazyKt.lazy(new q(this, i3));
        this.Y1 = "landing-page-";
        this.q3 = sharedPreferences.getBoolean("collection_facet_tool_tip_shown", false);
        this.N3 = new k0(false, this.Y1, false, cVar, qVar, null, 288);
        this.S4 = new ObservableBoolean();
        this.T4 = 1.0f;
        this.U4 = new in.swiggy.android.repositories.cart.interfaces.a() { // from class: in.swiggy.android.feature.landing.viewmodel.r
            @Override // in.swiggy.android.repositories.cart.interfaces.a
            public final void onCartChanged() {
                u uVar = this.f49431a;
                if (uVar.L4().getCart().S() == 0) {
                    uVar.h4(in.swiggy.android.feature.landing.navigation.p.f49287a);
                }
            }
        };
        this.X4 = "";
        this.Z4 = new q(this, 2);
        this.a5 = new s(this, i3);
    }

    public static void Y5(u uVar) {
        in.swiggy.matchhours_kit.state.f fVarE = uVar.e5().e();
        if (fVarE != null) {
            uVar.c4.setValue(new in.swiggy.android.commons.utils.l(new w1(fVarE)));
        } else {
            uVar.getClass();
        }
    }

    public void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
    }

    public boolean A5() {
        IFeatureFlags iFeatureFlagsM4 = m4();
        if (in.swiggy.android.discovery.viewmodels.l.b == null) {
            String value = iFeatureFlagsM4.getValue("android_ipl_2025_config");
            try {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                if (value == null) {
                    value = "";
                }
                aVar.getClass();
                in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar.b(value, in.swiggy.matchhours.utils.f.Companion.serializer());
            } catch (Exception unused) {
                in.swiggy.android.discovery.viewmodels.l.b = null;
            }
        }
        in.swiggy.matchhours.utils.f fVar = in.swiggy.android.discovery.viewmodels.l.b;
        if (fVar != null) {
            return fVar.f85314g;
        }
        return false;
    }

    public void B1() {
        this.c4.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.u.f57388a));
    }

    public void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) {
        eVar.getClass();
        map.getClass();
    }

    public final boolean B5() {
        return this.D3;
    }

    public void C5(Bundle bundle) {
        String strConcat;
        if (bundle == null) {
            bundle = this.f57508a;
        }
        if (bundle != null) {
            boolean zE = Intrinsics.e(bundle.getString("show_location", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true");
            this.k2 = zE;
            this.N2.f(zE);
            this.M2.f(bundle.getString("header_title"));
            this.s3 = bundle.getString("id");
            this.t3 = bundle.getString("collection_id");
            this.Q3 = bundle.getParcelable("request_body");
            bundle.getBoolean("launched_from_deeplink_activity");
            this.V3 = bundle.getString("source_page");
            String string = bundle.getString("source_widget_type");
            this.X3 = string;
            String string2 = bundle.getString("source_banner_id");
            if (string != null) {
                strConcat = defpackage.w.n("source_widget_type=", string, "~source_banner_id=", string2);
            } else {
                strConcat = this.V3;
                if (strConcat != null) {
                    strConcat = "source_widget_type=".concat(strConcat);
                } else if (strConcat == null) {
                    strConcat = "-";
                }
            }
            this.a4 = strConcat;
            String string3 = bundle.getString("launchReferrer");
            if (string3 == null) {
                string3 = "";
            }
            this.Z1 = string3;
            this.J = bundle.getBoolean("IS_LAUNCHED_FROM_HOME");
            this.i3.f(bundle.getBoolean("showAsRootController"));
            this.Y3 = bundle.getString("redirectionLink");
            this.Z3 = bundle.getString("bg_color");
            this.i4 = kotlin.text.x.q(bundle.getString("IS_HALF_CARD_OPEN", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "True", true);
            kotlin.text.x.q(bundle.getString("type", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "tabbed_view", true);
            this.u3 = bundle.getString("landing_deeplink_tags");
            String string4 = bundle.getString("deeplink");
            this.w3 = string4;
            if (string4 != null && string4.length() != 0) {
                String str = this.w3;
                Q5(str != null ? str : "");
            }
            this.x3 = bundle.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
            this.y3 = bundle.getString("menu_item_id");
            this.z3 = bundle.getString("bl_id");
            this.M3 = bundle.getString("page_type");
            this.A3 = bundle.getString("aan");
            this.E3 = bundle.getBoolean("collectionComparisonChrome", true);
            F4();
        }
    }

    public final void D4() {
        this.p2 = true;
        k0 k0Var = this.N3;
        if (k0Var != null) {
            in.swiggy.android.feature.landing.croutonbanner.c cVar = this.o2;
            k0Var.a0(cVar.f49260a, cVar.b);
        }
        in.swiggy.android.feature.landing.croutonbanner.b bVar = this.n2;
        if (bVar != null) {
            bVar.b(CartCroutonPage.COLLECTIONS, this.o2, this.t3, this);
        } else {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
    }

    public void D5() {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        String str = this.t3;
        if (str == null) {
            str = "";
        }
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "landing-page", p0.i(new Pair("collection_id", str))));
    }

    public final void E4(List list) {
        k0 k0Var;
        in.swiggy.android.feature.landing.croutonbanner.b bVar = this.n2;
        if (bVar == null) {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
        in.swiggy.android.feature.landing.croutonbanner.c cVarA = bVar.a(list, new s(this, 5), in.swiggy.android.widget.list.label.di.a.n(this.Y1, new LandingCollectionFragmentViewModel$applyCartCroutonBannerConfig$2(0, this, u.class, "isMroCartSession", "isMroCartSession()Z", 0)));
        this.o2 = cVarA;
        if (this.p2 && (k0Var = this.N3) != null) {
            k0Var.a0(cVarA.f49260a, cVarA.b);
        }
        in.swiggy.android.feature.landing.croutonbanner.b bVar2 = this.n2;
        if (bVar2 != null) {
            bVar2.e(CartCroutonPage.COLLECTIONS, this.o2, this.t3, this);
        } else {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
    }

    public void E5() {
        h4(new in.swiggy.android.feature.landing.navigation.t(true));
    }

    public void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        h4(new in.swiggy.android.feature.landing.navigation.m(listingMenuItem.getMenuItem(), restaurant, analyticsData, function0));
    }

    public void F4() {
        ObservableBoolean observableBoolean;
        if (this.E3) {
            return;
        }
        this.W2.f(8);
        this.U2.f(8);
        this.V2.f(8);
        this.a3.f(8);
        this.Z2.f(8);
        this.O2.f(8);
        this.g3.f(false);
        this.h3.f(false);
        this.i3.f(true);
        this.X2.f(8);
        this.n3.f(8);
        this.o3.f(8);
        this.e4.f(0);
        k0 k0Var = this.N3;
        if (k0Var != null && (observableBoolean = k0Var.k2) != null) {
            observableBoolean.f(false);
        }
        kotlin.collections.f0.A(this.Z, new in.swiggy.android.dosplitbill.presentation.ui.b(24));
    }

    public final void F5(int i2) {
        ObservableBoolean observableBoolean;
        this.k4 = i2;
        androidx.databinding.b bVar = new androidx.databinding.b(this, 16);
        k0 k0Var = this.N3;
        if (k0Var == null || (observableBoolean = k0Var.k2) == null) {
            return;
        }
        observableBoolean.z(bVar);
    }

    public void G2(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        this.c4.setValue(new in.swiggy.android.commons.utils.l(new n1(str, i2, W4().d())));
    }

    public final void G4(in.swiggy.android.tejas.feature.listing.l lVar) {
        String str = this.s3;
        Iterator it = lVar.i().iterator();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((ListingCardEntity) it.next()) instanceof RIGEntity) {
                break;
            } else {
                i2++;
            }
        }
        boolean z2 = i2 != -1;
        if (Intrinsics.e(str, "ITEM_COLLECTION") && z2) {
            z = true;
        }
        ObservableInt observableInt = this.g4;
        if (z) {
            observableInt.f(Color.parseColor("#F2F3F3"));
            return;
        }
        if (Intrinsics.e(this.u3, "layout_VALUE_MEALS_ITEM_ADD") || Intrinsics.e(this.u3, "layout_VALUE_MEALS_RESTAURANT_MENU")) {
            observableInt.f(Color.parseColor("#F2F3F3"));
        } else if (com.google.android.play.core.appupdate.b.v0(this.Z3)) {
            observableInt.f(Color.parseColor(this.Z3));
        } else {
            observableInt.f(-1);
        }
    }

    public final void G5() {
        in.swiggy.matchhours.viewmodel.b bVarE5 = e5();
        bVarE5.g(new LandingCollectionFragmentViewModel$observeMatchState$1(1, this, u.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0), new LandingCollectionFragmentViewModel$observeMatchState$2(1, this, u.class, "updateMatchState", "updateMatchState(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new in.swiggy.dls.componentkit.orderitemcard.ui.c(bVarE5, 8));
    }

    public void H4(ApiSource apiSource, String str) {
        in.swiggy.android.tejas.feature.landing.b bVar;
        apiSource.getClass();
        String str2 = this.t3;
        if (str2 == null || StringsKt.T(str2)) {
            bVar = null;
        } else {
            bVar = new in.swiggy.android.tejas.feature.landing.b(this.P3, this.t3, this.G3);
        }
        Object obj = this.Q3;
        if (obj == null || (obj instanceof in.swiggy.android.tejas.feature.landing.b)) {
            this.Q3 = bVar;
        }
    }

    public final void H5(boolean z) {
        if (z) {
            D4();
        } else {
            I5();
        }
    }

    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.r2;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) {
            if (cVar instanceof in.swiggy.android.listingkit.actions.a) {
                W4().b(((in.swiggy.android.listingkit.actions.a) cVar).f55412a, (in.swiggy.android.widget.rxcards.kit.contracts.g) aVar);
                return;
            } else {
                if (cVar instanceof in.swiggy.android.listingkit.actions.b) {
                    W4().n((in.swiggy.android.widget.rxcards.kit.contracts.g) aVar);
                    return;
                }
                return;
            }
        }
        if (aVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.d) {
            if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.g) {
                W4().o(((in.swiggy.android.feature.explicitSignals.viewmodels.g) cVar).f48701a, (in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
            } else if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.e) {
                W4().a((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
            } else if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.f) {
                W4().l((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    public Object I4(in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        String str;
        String strB;
        if (Intrinsics.e(this.u3, "layout_VALUE_MEALS_RESTAURANT_MENU") || Intrinsics.e(this.u3, "layout_VALUE_MEALS_ITEM_ADD")) {
            in.swiggy.android.tejas.feature.landing.a aVarR4 = R4();
            String str2 = this.t3;
            if (str2 == null) {
                str2 = "";
                str = str2;
            } else {
                str = "";
            }
            String str3 = this.x3;
            String str4 = str2;
            String str5 = this.y3;
            String strValueOf = String.valueOf(eVar.f85061a);
            String strValueOf2 = String.valueOf(eVar.b);
            String str6 = this.u3;
            if (str6 == null) {
                str6 = str;
            }
            return aVarR4.h(str4, str3, str5, strValueOf, strValueOf2, str6, (ContinuationImpl) dVar);
        }
        in.swiggy.android.tejas.feature.landing.a aVarR5 = R4();
        String str7 = this.s3;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar = new in.swiggy.android.tejas.feature.listing.pagination.model.a(6, this.c0.f61615l, (Map) null);
        Object obj = this.Q3;
        String str8 = this.V3;
        String str9 = this.w3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str10 = this.A3;
        if (str10 != null && str10.length() != 0) {
            String str11 = this.A3;
            linkedHashMap.put("aan", str11 != null ? str11 : "");
        }
        String str12 = this.z3;
        if (str12 != null) {
            int iHashCode = str12.hashCode();
            if (iHashCode != 3148894) {
                if (iHashCode != 29066289) {
                    if (iHashCode == 1666822354 && str12.equals("dineout")) {
                        strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE);
                    } else {
                        strB = null;
                    }
                } else if (str12.equals("instamart")) {
                    strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE);
                } else {
                    strB = null;
                }
            } else if (str12.equals("food")) {
                strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_REGULAR.INSTANCE);
            } else {
                strB = null;
            }
        } else {
            strB = null;
        }
        if (strB != null) {
            linkedHashMap.put("business_line_id", strB);
        }
        return aVarR5.c(str7, d2, d3, (1024 & 16) != 0 ? null : aVar, (1024 & 32) != 0 ? null : obj, (1024 & 64) != 0 ? null : str8, (1024 & 128) != 0 ? null : str9, (1024 & 256) != 0 ? p0.c() : linkedHashMap, null, (1024 & 1024) != 0 ? null : null, (ContinuationImpl) dVar);
    }

    public final void I5() {
        this.p2 = false;
        k0 k0Var = this.N3;
        if (k0Var != null) {
            k0Var.a0(null, false);
        }
        in.swiggy.android.feature.landing.croutonbanner.b bVar = this.n2;
        if (bVar != null) {
            bVar.c(CartCroutonPage.COLLECTIONS, this);
        } else {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
    }

    public void J1(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, in.swiggy.android.widget.rxcards.viewmodels.l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.c4.setValue(new in.swiggy.android.commons.utils.l(new m1(restaurantEntity, map, eVar, map2, lVar)));
    }

    public final void J4(boolean z) {
        if (z) {
            return;
        }
        u1 u1Var = this.C4;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        u1 u1VarW = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new LandingCollectionFragmentViewModel$focusOnBackArrowA11y$1(2, null), 3);
        this.C4 = u1VarW;
        u1VarW.E(new s(this, 1));
    }

    public void J5() {
        ObservableBoolean observableBoolean;
        D4();
        boolean z = false;
        k0 k0Var = this.N3;
        if (k0Var != null && (observableBoolean = k0Var.k2) != null && !observableBoolean.b) {
            z = true;
        }
        X5(this.k4, z);
        e5().k();
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        if (this.E3) {
            this.e4.f(Integer.valueOf(z ? f4().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) : f4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp)));
        } else {
            F4();
        }
    }

    public final MutableLiveData K4() {
        return this.R3;
    }

    public void K5(String str) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        str.getClass();
        String str2 = this.Y1;
        FlowContext flowContextT = null;
        if (X4() != null && (cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(M4(), str).getCart()) != null) {
            flowContextT = cart.T();
        }
        h4(new in.swiggy.android.feature.landing.navigation.n(str, str2, flowContextT));
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.a5;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        S4().s();
        this.g1 = false;
        this.h4 = true;
        if (this.p1) {
            f.A4(this, null, 3);
        }
        this.p1 = false;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.o;
        if (cVar == null) {
            Intrinsics.l("mContextService");
            throw null;
        }
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
        numZ.getClass();
        this.f3.f(numZ.intValue());
    }

    public ICartService L4() {
        return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(M4(), this.x3);
    }

    public void L5() {
        h4(in.swiggy.android.feature.landing.navigation.o.f49286a);
    }

    public final IMroCartService M4() {
        IMroCartService iMroCartService = this.w2;
        if (iMroCartService != null) {
            return iMroCartService;
        }
        Intrinsics.l("cartServiceProvider");
        throw null;
    }

    public final String M5() {
        in.swiggy.android.dagger.c cVar = this.w4;
        return cVar != null ? ((in.swiggy.android.dagger.a) cVar).b(CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE) : "";
    }

    @Override // in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        this.g1 = true;
        this.h4 = false;
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.d N4() {
        return (in.swiggy.android.discovery.contextualtrigger.triggers.d) this.t4.getF87262a();
    }

    public i1 N5() {
        return new androidx.recyclerview.widget.u(this, 10);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        I5();
        d5().r(null, false);
        this.g1 = true;
        io.reactivex.processors.b bVar = this.z2;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.K3.m();
        in.swiggy.android.discovery.timetracker.a aVar = this.B2;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.b(this.Y1);
        in.swiggy.android.analytics.gtm.b.d(this.Y1);
        O4().l();
        e5().t();
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c O4() {
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar = this.D2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("discoveryContextualTriggerUseCase");
        throw null;
    }

    public final void O5(int i2, int i3) {
        this.X1.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
        this.V1.b();
        this.U1.b();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void P3() {
        d5().r(null, true);
        this.c4.setValue(new in.swiggy.android.commons.utils.l(q4.f57364a));
        O4().f();
        if (this.Q2) {
            in.swiggy.android.analytics.gtm.b.d(this.Y1);
        }
        this.Q2 = true;
        this.g1 = false;
        if (this.p1 || Intrinsics.e(this.s3, "PARTNER_REWARDS_LISTING_PAGE")) {
            f.A4(this, null, 3);
        }
        this.p1 = false;
        io.reactivex.processors.b bVar = this.z2;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        this.K3.n();
        ((in.swiggy.android.commons.utils.contextservice.b) V3()).M(u.class, f4().d(in.swiggy.android.commonapp.m.announce_landing_page_content_description, this.s3));
        boolean z = this.J;
        ObservableBoolean observableBoolean = this.g3;
        if (z && this.Y4) {
            h4(new in.swiggy.android.feature.landing.navigation.s(true));
            observableBoolean.f(false);
        } else {
            if (!z) {
                h4(new in.swiggy.android.feature.landing.navigation.t(this.Y4));
            }
            h4(new in.swiggy.android.feature.landing.navigation.s(this.Y4));
            observableBoolean.f(this.J);
        }
        if (a4().getBoolean("refresh_home_after_super_payment", false)) {
            a4().edit().putBoolean("refresh_profile", true).apply();
        }
        in.swiggy.android.discovery.timetracker.a aVar = this.B2;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.a(this.Y1);
        if (Intrinsics.e(this.s3, "ITEM_COLLECTION")) {
            in.swiggy.android.analytics.gtm.b.d(this.Y1);
        }
        String str = this.a4;
        if (str != null && !StringsKt.T(str) && !Intrinsics.e(this.a4, "-")) {
            in.swiggy.android.analytics.gtm.b.c(str);
        }
        if (this.h4) {
            R5();
        }
        d5().i();
        G5();
        e5().k();
    }

    public final LiveData P4() {
        return this.d4;
    }

    public final void P5(List list) {
        list.getClass();
        if (list.isEmpty() && this.C0) {
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            String string = f4().getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
            String string2 = f4().getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
            String str = this.Y1;
            String str2 = this.Z1;
            String str3 = this.t3;
            str.getClass();
            str2.getClass();
            if (str3 == null) {
                str3 = "-";
            }
            aVarB4.a(aVarB4.s(str, "impression-error-card", str3, 9999, in.swiggy.android.logging.error.b.a(string, string2, "miscellaneous_error", str2, null), null));
        }
    }

    public void Q0(ListingCardEntity listingCardEntity) {
        String requestId;
        listingCardEntity.getClass();
        boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.pageheader.model.a;
        in.swiggy.android.feature.landing.navigation.p pVar = in.swiggy.android.feature.landing.navigation.p.f49287a;
        if (z) {
            h4(pVar);
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            String str = this.Y1;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar2 = (in.swiggy.android.tejas.feature.listing.pageheader.model.a) listingCardEntity;
            RequestContextMetadata contextMetadata = aVar2.getContextMetadata();
            requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = aVar2.getWidgetId();
            aVar.getClass();
            b4().d(aVarB4.v(9999, str, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
            return;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) {
            h4(pVar);
            in.swiggy.android.analytics.interfaces.a aVarB5 = b4();
            String str2 = this.Y1;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar4 = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity;
            RequestContextMetadata contextMetadata2 = aVar4.getContextMetadata();
            requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
            String widgetId2 = aVar4.getWidgetId();
            aVar3.getClass();
            b4().d(aVarB5.v(9999, str2, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2)));
        }
    }

    public void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
    }

    public final in.swiggy.android.clusterwidget.usecase.a Q4() {
        return (in.swiggy.android.clusterwidget.usecase.a) this.k3.getF87262a();
    }

    public void Q5(String str) {
        in.swiggy.android.apputils.usecase.a aVar = this.r4;
        if (aVar != null) {
            aVar.d(str, this.t3, this.Y1);
        } else {
            Intrinsics.l("deeplinkAnalyticsUsecase");
            throw null;
        }
    }

    public final in.swiggy.android.tejas.feature.landing.a R4() {
        in.swiggy.android.tejas.feature.landing.a aVar = this.m2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("discoveryManager");
        throw null;
    }

    public void R5() {
        boolean zE = Intrinsics.e(this.s3, "ITEM_COLLECTION");
        b4().p(b4().t(this.Y1, zE ? "impression-collection-expanded" : "-", zE ? this.t3 : "-", 9999));
    }

    public final in.swiggy.android.discovery.viewmodels.i S4() {
        return (in.swiggy.android.discovery.viewmodels.i) this.M4.getF87262a();
    }

    public final void S5(in.swiggy.android.tejas.feature.listing.collection.model.g gVar) {
        gVar.getClass();
        if (!this.E3) {
            F4();
            return;
        }
        String strC = gVar.c();
        if (strC == null || strC.length() == 0) {
            return;
        }
        CTA ctaG = gVar.g();
        String type = ctaG != null ? ctaG.getType() : null;
        if (type == null || type.length() == 0 || this.n3.b != 8 || this.X2.b != 8) {
            return;
        }
        this.o3.f(0);
        q5(gVar);
        x5(true);
    }

    public final in.swiggy.android.dish.impl.a T4() {
        in.swiggy.android.dish.impl.a aVar = this.I2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dishClickNavigationService");
        throw null;
    }

    public final void T5(in.swiggy.android.services.h hVar) {
        this.T2 = hVar;
        if (hVar != null) {
            hVar.c(8);
        }
    }

    public final in.swiggy.android.commonsui.utils.dls.i U4() {
        in.swiggy.android.commonsui.utils.dls.i iVar = this.L4;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final void U5(String str, String str2) {
        String strQ;
        boolean z = this.Y4;
        in.swiggy.android.services.h hVar = this.T2;
        if (z) {
            if (hVar != null) {
                Toolbar toolbar = hVar.f64394a;
                if (toolbar instanceof SwiggyToolbar) {
                    ((SwiggyToolbar) toolbar).setTitleAllCaps(false);
                }
            }
            in.swiggy.android.services.h hVar2 = this.T2;
            if (hVar2 != null) {
                hVar2.h(str);
            }
        } else if (hVar != null) {
            if (str != null) {
                Locale locale = Locale.ROOT;
                strQ = o6.q(locale, str, locale);
            } else {
                strQ = null;
            }
            hVar.h(strQ);
        }
        in.swiggy.android.services.h hVar3 = this.T2;
        if (hVar3 != null) {
            hVar3.f64394a.setSubtitle(str2);
        }
    }

    public void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        map.getClass();
        B4();
        this.P3 = map;
        this.U2.f(8);
        f.A4(this, null, 3);
    }

    public final in.swiggy.android.commonsui.utils.dls.j V4() {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.p4;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final void V5(String str) {
        this.D4 = str == null ? "null" : str;
        in.swiggy.android.discovery.viewmodels.i iVarS4 = S4();
        String str2 = str != null ? str : "null";
        iVarS4.getClass();
        iVarS4.s0 = str2;
        if (this.N3 != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String str3 = this.t3;
            aVar.getClass();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str3);
        }
    }

    public final in.swiggy.android.feature.explicitSignals.helpers.d W4() {
        return (in.swiggy.android.feature.explicitSignals.helpers.d) this.O4.getF87262a();
    }

    public final void W5(in.swiggy.android.mvvm.base.a aVar) {
        if (!(aVar instanceof in.swiggy.android.feature.search.facets.f) || this.q3 || this.r3) {
            return;
        }
        in.swiggy.android.feature.search.facets.f fVar = (in.swiggy.android.feature.search.facets.f) aVar;
        ObservableInt observableInt = fVar.U1;
        int i2 = 0;
        fVar.X = false;
        for (Object obj : fVar.U) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar2 instanceof in.swiggy.android.feature.search.facets.s) {
                in.swiggy.android.feature.search.facets.s sVar = (in.swiggy.android.feature.search.facets.s) aVar2;
                if (Intrinsics.e(sVar.f50353a.j(), this.p3) && sVar.f50360i) {
                    this.p3 = "";
                    this.r3 = true;
                    if (i2 > 1) {
                        observableInt.f(i2);
                    }
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new LandingCollectionFragmentViewModel$showTooltipAfterDelay$1(sVar, null), 3);
                }
            } else if (aVar2 instanceof in.swiggy.android.feature.search.facets.k) {
                in.swiggy.android.feature.search.facets.k kVar = (in.swiggy.android.feature.search.facets.k) aVar2;
                if (Intrinsics.e(kVar.f50306a.j(), this.p3) && kVar.f50313i) {
                    this.p3 = "";
                    this.r3 = true;
                    if (i2 > 1) {
                        observableInt.f(i2);
                    }
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new LandingCollectionFragmentViewModel$showTooltipAfterDelayUX4$1(kVar, null), 3);
                }
            }
            i2 = i3;
        }
    }

    public void X(long j2, CalendarData calendarData) {
        h4(new in.swiggy.android.feature.landing.navigation.j(j2, this.Y1, calendarData));
    }

    public final FlowContext X4() {
        return (FlowContext) this.F3.getF87262a();
    }

    public final void X5(int i2, boolean z) {
        if (z) {
            N4().f41726k.invoke(0);
        } else {
            N4().f41726k.invoke(Integer.valueOf(i2));
        }
    }

    public final ObservableBoolean Y4() {
        return this.J4;
    }

    public final ObservableBoolean Z4() {
        return this.i3;
    }

    public in.swiggy.android.feature.landing.decoration.a a5() {
        return this.P4;
    }

    public final z b5() {
        return this.O3;
    }

    public final k0 c5() {
        return this.N3;
    }

    public final in.swiggy.android.clusterwidget.masthead.i d5() {
        return (in.swiggy.android.clusterwidget.masthead.i) this.n4.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
        String str = this.Y1;
        String str2 = this.t3;
        if (str2 == null) {
            str2 = "";
        }
        this.c4.setValue(new in.swiggy.android.commons.utils.l(new w3(popupInfo, str, str2)));
    }

    public final in.swiggy.matchhours.viewmodel.b e5() {
        return (in.swiggy.matchhours.viewmodel.b) this.F4.getF87262a();
    }

    public final in.swiggy.android.commonsui.analytics.d f5() {
        return (in.swiggy.android.commonsui.analytics.d) this.I4.getF87262a();
    }

    public final ObservableInt g5() {
        return this.g4;
    }

    public v1 h5() {
        return (v1) this.N4.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void i3(String str) {
        str.getClass();
        ((x0) this.l2.getF87262a()).getClass();
        x0.a(this.Z, str);
    }

    public final in.swiggy.matchhours.domain.d i5() {
        return (in.swiggy.matchhours.domain.d) this.G4.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        ScreenName screenName;
        String string;
        MutableLiveData mutableLiveData = d5().D;
        MediatorLiveData mediatorLiveData = this.c4;
        in.swiggy.android.utils.toolargetool.d.h(mutableLiveData, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(S4().B, mediatorLiveData);
        in.swiggy.android.commonapp_kit.feature.header.location.a aVar = this.G2;
        this.R = aVar != null ? new in.swiggy.android.feature.header.location.e(aVar, this.h2, this.Y1) : null;
        dagger.b bVar = this.A;
        if (bVar == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw null;
        }
        bVar.injectMembers(this.c0);
        dagger.b bVar2 = this.D;
        if (bVar2 == null) {
            Intrinsics.l("illustrationDetailsViewModelMemberInjector");
            throw null;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.W;
        bVar2.injectMembers(fVar);
        dagger.b bVar3 = this.E;
        if (bVar3 == null) {
            Intrinsics.l("errorLoggerMembersInjector");
            throw null;
        }
        bVar3.injectMembers(l4());
        in.swiggy.android.feature.header.location.e eVar = this.R;
        if (eVar != null) {
            dagger.b bVar4 = this.x;
            if (bVar4 == null) {
                Intrinsics.l("locationHeaderViewModelMembersInjector");
                throw null;
            }
            bVar4.injectMembers(eVar);
            in.swiggy.android.feature.header.location.e eVar2 = this.R;
            if (eVar2 != null) {
                eVar2.init();
            }
        }
        Bundle bundle = this.f57508a;
        final int i2 = 1;
        final int i3 = 0;
        boolean z = (bundle == null || (string = bundle.getString(CollectionLinkProcessor.THEME)) == null || !string.equalsIgnoreCase("gourmet_dark")) ? false : true;
        in.swiggy.android.commons.utils.a aVar2 = this.w;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar2).a())) {
            screenName = ScreenName.TOING_COLLECTION;
        } else {
            screenName = z ? ScreenName.COLLECTION_DARK : ScreenName.COLLECTION;
        }
        r4(screenName);
        io.reactivex.processors.c cVar = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).O;
        io.reactivex.android.schedulers.e eVar3 = this.x1;
        io.reactivex.internal.operators.flowable.a0 a0VarI = cVar.i(eVar3);
        final d dVar = new d(this, i3);
        io.reactivex.disposables.b bVarL = a0VarI.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.feature.landing.viewmodel.e
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                Function1 function1 = dVar;
                switch (i4) {
                    case 0:
                        ((d) function1).invoke(obj);
                        break;
                    case 1:
                        ((s) function1).invoke(obj);
                        break;
                    default:
                        ((s) function1).invoke(obj);
                        break;
                }
            }
        }, new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(23), 10));
        io.reactivex.disposables.a aVar3 = this.a2;
        aVar3.b(bVarL);
        in.swiggy.android.feature.header.location.e eVar4 = this.R;
        in.swiggy.android.viewmodelfactoryutils.error.e eVar5 = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar, eVar4 != null ? new BaseCollectionViewModel$init$4$1(0, eVar4, in.swiggy.android.feature.header.location.e.class, "changeLocation", "changeLocation()V", 0) : null, new BaseCollectionViewModel$init$5(0, this, f.class, "forceRefreshFromError", "forceRefreshFromError()V", 0), this.Y1);
        this.X = eVar5;
        dagger.b bVar5 = this.B;
        if (bVar5 == null) {
            Intrinsics.l("errorViewModelFactoryMembersInjector");
            throw null;
        }
        bVar5.injectMembers(eVar5);
        Q4().f31291a.f(0);
        Q4().b.f(64);
        C5(null);
        String strM5 = m5();
        strM5.getClass();
        e4().f(f4().d(in.swiggy.android.analytics.b.firebase_page_load_trace, strM5));
        J3(this.U2, new s(this, 4));
        String strO = androidx.camera.camera2.internal.l.o(this.Y1, this.s3);
        this.Y1 = strO;
        in.swiggy.android.feature.header.location.e eVar6 = this.R;
        if (eVar6 != null) {
            eVar6.x = strO;
        }
        k0 k0Var = this.N3;
        if (k0Var != null) {
            k0Var.f49384a = strO;
        }
        if (k0Var != null) {
            k0Var.u2 = String.valueOf(this.t3);
        }
        this.H3 = f4().n(in.swiggy.android.commonsui.ui.g.dimen_110dp);
        f4().n(in.swiggy.android.commonsui.ui.g.dimen_112dp);
        String str = this.s3;
        if (str != null && StringsKt.K(str, "SWIGGY_ONE", false)) {
            c4().l(((in.swiggy.android.repositories.saveablecontexts.f) d4()).N());
        }
        Object obj = n5().get();
        obj.getClass();
        this.A2 = new in.swiggy.android.mxn.renderer.b(this.Z, this.A1, (in.swiggy.android.viewmodelfactoryutils.l) obj, this.X1, V3(), new in.swiggy.android.feature.featureFlags.v2.constants.d(i2), null, null, null, null, 960);
        in.swiggy.android.feature.header.location.e eVar7 = this.R;
        int i4 = 3;
        final int i5 = 2;
        if (eVar7 != null) {
            io.reactivex.internal.operators.flowable.a0 a0VarI2 = eVar7.A.p(this.y1).i(eVar3);
            final s sVar = new s(this, 7);
            aVar3.b(a0VarI2.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.feature.landing.viewmodel.e
                @Override // io.reactivex.functions.b
                public final void accept(Object obj2) {
                    int i6 = i5;
                    Function1 function1 = sVar;
                    switch (i6) {
                        case 0:
                            ((d) function1).invoke(obj2);
                            break;
                        case 1:
                            ((s) function1).invoke(obj2);
                            break;
                        default:
                            ((s) function1).invoke(obj2);
                            break;
                    }
                }
            }, new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(26), 11)));
        } else {
            this.U = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) X3()).f85010f.getValue()).f84864a;
            f.A4(this, null, 3);
        }
        if (k0Var != null) {
            dagger.b bVar6 = this.s2;
            if (bVar6 == null) {
                Intrinsics.l("landingViewCartViewModelInjector");
                throw null;
            }
            bVar6.injectMembers(k0Var);
        }
        in.swiggy.android.discovery.viewmodels.i iVarS4 = S4();
        dagger.b bVar7 = this.C2;
        if (bVar7 == null) {
            Intrinsics.l("discoveryPageHeaderVmMembersInjector");
            throw null;
        }
        bVar7.injectMembers(iVarS4);
        iVarS4.k();
        iVarS4.x(this.Y1);
        iVarS4.r();
        if (k0Var != null) {
            k0Var.L();
        }
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class);
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_LANDING;
        HashMap map = this.f4;
        map.put(fVarA, widgetVariant);
        map.put(kotlin.jvm.internal.q.a(RestaurantEntity.class), WidgetVariant.VARIANT_BIG_CARD);
        map.put(kotlin.jvm.internal.q.a(getClass()), widgetVariant);
        this.O3 = new z(new LandingCollectionFragmentViewModel$init$4(1, this, u.class, "emit", "emit(Lin/swiggy/android/feature/landing/navigation/LandingCollectionEvents;)V", 0), this.Y1, f4(), c4(), this.d3, this.Y3, this.i4);
        h4(new in.swiggy.android.feature.landing.navigation.l(new s(this, i5)));
        io.reactivex.processors.c cVar2 = this.F2;
        if (cVar2 == null) {
            Intrinsics.l("hideRestoSubmitFeedback");
            throw null;
        }
        io.reactivex.internal.operators.flowable.a0 a0VarI3 = cVar2.i(eVar3);
        final s sVar2 = new s(this, i4);
        aVar3.b(a0VarI3.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.feature.landing.viewmodel.e
            @Override // io.reactivex.functions.b
            public final void accept(Object obj2) {
                int i6 = i2;
                Function1 function1 = sVar2;
                switch (i6) {
                    case 0:
                        ((d) function1).invoke(obj2);
                        break;
                    case 1:
                        ((s) function1).invoke(obj2);
                        break;
                    default:
                        ((s) function1).invoke(obj2);
                        break;
                }
            }
        }));
        com.facebook.appevents.j.O(m4().getValue("android_enable_tabbed_resaturant_view"), com.facebook.appevents.j.O("true", true));
        if (Intrinsics.e(this.u3, "layout_VALUE_MEALS_ITEM_ADD") || Intrinsics.e(this.u3, "layout_VALUE_MEALS_RESTAURANT_MENU")) {
            L4().setOnCartChangedListener(this.U4);
        }
        O4().e(e5());
        e5().i(new LandingCollectionFragmentViewModel$init$8(0, this, u.class, "observeMatchState", "observeMatchState()V", 0));
    }

    public final ObservableInt j5() {
        return this.f3;
    }

    public final int k5() {
        if (this.e3 == null) {
            this.e3 = Integer.valueOf(f4().n(in.swiggy.android.commonapp.f.action_bar_size) + this.f3.b);
        }
        Integer num = this.e3;
        num.getClass();
        return num.intValue();
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public in.swiggy.android.logging.listing.a l4() {
        return this.Q4;
    }

    public final ObservableField l5() {
        return this.C3;
    }

    public String m5() {
        return this.U3;
    }

    public final dagger.a n5() {
        dagger.a aVar = this.x2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    public final dagger.a o5() {
        dagger.a aVar = this.y2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("widgetRegistry");
        throw null;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f, androidx.lifecycle.ViewModel
    public void onCleared() {
        S4().e();
        for (in.swiggy.android.mvvm.base.a aVar : this.Z) {
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        super.onCleared();
    }

    @Override // in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public void onDestroy() {
        in.swiggy.android.landingkit.b bVar = this.v2;
        if (bVar == null) {
            Intrinsics.l("landingCallbacksObservable");
            throw null;
        }
        bVar.w();
        in.swiggy.android.mxn.renderer.b bVar2 = this.A2;
        if (bVar2 != null) {
            if (bVar2 == null) {
                Intrinsics.l("landingRenderer");
                throw null;
            }
            bVar2.o(-1);
        }
        ((x0) this.l2.getF87262a()).getClass();
        x0.b(this.Z);
        k0 k0Var = this.N3;
        if (k0Var != null) {
            k0Var.e0();
        }
        in.swiggy.android.feature.header.location.e eVar = this.R;
        if (eVar != null) {
            eVar.onCleared();
        }
        if (k0Var != null) {
            k0Var.R();
        }
        L4().removeOnCartChangedListener(this.U4);
        O4().e(null);
    }

    public final void p5(in.swiggy.android.tejas.feature.listing.collection.model.g gVar) {
        gVar.getClass();
        CTA ctaG = gVar.g();
        if (ctaG != null) {
            if (Intrinsics.e(ctaG.getType(), "calendar")) {
                CalendarData calendarDataE = gVar.e();
                if (calendarDataE != null) {
                    X(calendarDataE.getCalendarDetail().getStartDate(), calendarDataE);
                }
            } else {
                in.swiggy.android.listingkit.interfaces.k.v(I(), ctaG.getType(), ctaG.getLink(), null, 4);
            }
        }
        x5(false);
    }

    public void q5(in.swiggy.android.tejas.feature.listing.collection.model.g gVar) {
        gVar.getClass();
        h4(new in.swiggy.android.feature.landing.navigation.i(gVar, new in.swiggy.android.feature.home.b(5, this, gVar)));
    }

    public void r(List list, View view, HashMap map, boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r5(ListingCardEntity listingCardEntity) {
        CtaBehaviourType ctaBehaviourTypeA;
        z zVar;
        SearchBarItem data;
        String placeholder;
        SearchBarItem data2;
        CTA cta;
        boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.pageheader.model.a;
        ObservableInt observableInt = this.V2;
        ObservableInt observableInt2 = this.W2;
        int i2 = 0;
        if (z) {
            this.l3 = true;
            in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar = (in.swiggy.android.tejas.feature.listing.pageheader.model.a) listingCardEntity;
            this.b4 = aVar.getData().getTitle();
            U5(aVar.getData().getTitle(), aVar.getData().getSubtitle());
            this.U2.f(8);
            this.Z2.f(0);
            observableInt2.f(8);
            observableInt.f(8);
        } else {
            String str = "";
            Object obj = null;
            String strD = null;
            link = null;
            link = null;
            String link = null;
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) {
                observableInt2.f(8);
                observableInt.f(0);
                if (!this.J) {
                    E5();
                }
                this.g3.f(false);
                this.Y4 = true;
                h4(new in.swiggy.android.feature.landing.navigation.s(true));
                Object data3 = ((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity).a().getData();
                data3.getClass();
                SearchBarEntity searchBarEntityB = ((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data3).b();
                if (searchBarEntityB != null && (data2 = searchBarEntityB.getData()) != null && (cta = data2.getCta()) != null) {
                    link = cta.getLink();
                }
                this.V4 = link;
                if (searchBarEntityB != null && (data = searchBarEntityB.getData()) != null && (placeholder = data.getPlaceholder()) != null) {
                    str = placeholder;
                }
                this.X4 = str;
                String str2 = this.V4;
                this.m3.f(Boolean.valueOf(((str2 == null || str2.length() == 0) ? 1 : 0) ^ 1));
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.p) {
                in.swiggy.android.tejas.feature.restaurant.model.p pVar = (in.swiggy.android.tejas.feature.restaurant.model.p) listingCardEntity;
                this.Y2 = pVar;
                in.swiggy.android.tejas.feature.restaurant.model.o oVarA = pVar.a();
                if (oVarA == null || (ctaBehaviourTypeA = oVarA.a()) == null) {
                    ctaBehaviourTypeA = CtaBehaviourType.CTA_BEHAVIOUR_INVALID;
                }
                Object[] objArr = ctaBehaviourTypeA == CtaBehaviourType.CTA_BEHAVIOUR_ON_SCROLL;
                ObservableInt observableInt3 = this.X2;
                if (objArr == true) {
                    observableInt3.f(8);
                } else {
                    observableInt3.f(0);
                    boolean z2 = !Intrinsics.e(this.d3, "old");
                    ObservableBoolean observableBoolean = this.c3;
                    observableBoolean.f(z2);
                    if (observableBoolean.b) {
                        com.google.android.gms.internal.mlkit_genai_prompt.a.n(f4(), in.swiggy.android.commonsui.ui.g.dimen_131dp, this.e4);
                    }
                    in.swiggy.android.analytics.impl.a aVarC4 = c4();
                    String str3 = this.V3;
                    if (str3 == null) {
                        str3 = this.X3;
                    }
                    try {
                        ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).getClass();
                        ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).n(str3);
                    } catch (Throwable th) {
                        in.swiggy.android.analytics.impl.a.i(th);
                    }
                    z zVar2 = this.O3;
                    if (zVar2 != null) {
                        dagger.b bVar = this.t2;
                        if (bVar == null) {
                            Intrinsics.l("landingSuperPlanSelectionViewModelInjector");
                            throw null;
                        }
                        bVar.injectMembers(zVar2);
                    }
                    in.swiggy.android.tejas.feature.restaurant.model.p pVar2 = this.Y2;
                    if (pVar2 != null && (zVar = this.O3) != null) {
                        ObservableField observableField = zVar.f49474m;
                        ObservableField observableField2 = zVar.f49473l;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = pVar2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = pVar2.getWidgetId();
                        aVar2.getClass();
                        zVar.I = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                        in.swiggy.android.tejas.feature.restaurant.model.o oVarA2 = pVar2.a();
                        zVar.q = oVarA2;
                        if (oVarA2 != null) {
                            zVar.s = oVarA2.e();
                            String strF = oVarA2.f();
                            zVar.t = strF;
                            observableField2.f(z.m(strF));
                            String strD2 = oVarA2.d();
                            zVar.r = strD2;
                            observableField.f(strD2);
                            zVar.x.f(oVarA2.j());
                            zVar.k(oVarA2.g(), oVarA2.h());
                        }
                        zVar.e();
                        if (zVar.f49467f) {
                            zVar.p = true;
                            zVar.c();
                            zVar.n = true;
                        } else {
                            zVar.o = false;
                            zVar.j("impression-join-one-collapsed", observableField2.b + " " + observableField.b);
                        }
                    }
                }
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a) {
                in.swiggy.android.tejas.feature.listing.cta.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity;
                this.W3 = aVar3.a().d();
                h4(new in.swiggy.android.feature.landing.navigation.k(aVar3.a(), new in.swiggy.android.feature.home.b(6, this, aVar3)));
                kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
                String strD3 = aVar3.a().d();
                String strC = aVar3.a().c();
                if (strC == null || strC.length() == 0) {
                    strC = null;
                }
                in.swiggy.android.searchutils.analytics.c cVar = new in.swiggy.android.searchutils.analytics.c(strD3, strC);
                try {
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    strD = rVar2.d(in.swiggy.android.searchutils.analytics.c.Companion.serializer(), cVar);
                } catch (Throwable th2) {
                    in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while encoding : ", th2.getMessage())));
                }
                if (strD == null) {
                    strD = "";
                }
                this.E4 = strD;
                int i3 = t.f49433a[aVar3.a().a().ordinal()];
                ObservableInt observableInt4 = this.n3;
                if (i3 == 1) {
                    observableInt4.f(8);
                } else {
                    h4(in.swiggy.android.feature.landing.navigation.g.f49274a);
                    observableInt4.f(0);
                    b4().a(b4().f(9999, this.Y1, "impression-landing-page-floating-CTA", "-", this.E4));
                    in.swiggy.android.analytics.impl.a aVarC5 = c4();
                    String str4 = this.s3;
                    String str5 = this.W3;
                    aVarC5.r(str4, str5 != null ? str5 : "");
                }
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.collection.model.h) {
                S5(((in.swiggy.android.tejas.feature.listing.collection.model.h) listingCardEntity).a());
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                ObservableArrayList observableArrayList = this.Z;
                for (Object obj2 : observableArrayList) {
                    if (((in.swiggy.android.mvvm.base.a) obj2) instanceof in.swiggy.android.discovery.viewmodels.e) {
                        obj = obj2;
                        break;
                    }
                }
                in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) obj;
                if (aVar4 != null) {
                    this.P2.f((in.swiggy.android.discovery.viewmodels.e) aVar4);
                }
                Iterator<T> it = observableArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                        break;
                    } else {
                        i2++;
                    }
                }
                this.R2 = i2;
            }
        }
        F4();
    }

    public void s5(in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        eVar.getClass();
        apiSource.getClass();
        y4(apiSource);
        this.W.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.viewmodelfactoryutils.h.error_generic), f4().getString(in.swiggy.android.commonsui.ui.n.misc_error_title), f4().getString(in.swiggy.android.commonsui.ui.n.misc_error_message), f4().getString(in.swiggy.android.commonapp.m.retry), new in.swiggy.android.discovery.pageviewmodels.b0(1, new q(this, 12)));
    }

    public void t3(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.c4.setValue(new in.swiggy.android.commons.utils.l(new c4(gVar)));
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x022f  */
    /* JADX WARN: Type inference failed for: r24v0, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    public void t5(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) throws Throwable {
        boolean z;
        int i2;
        int i3;
        int iIntValue;
        eVar.getClass();
        apiSource.getClass();
        boolean z2 = false;
        this.V = false;
        y5();
        V5(lVar.h());
        this.Q.f(false);
        int i4 = 1;
        this.L.f(true);
        this.P.setValue(Boolean.FALSE);
        q4();
        in.swiggy.android.clusterwidget.k kVarV5 = v5(apiSource, lVar);
        in.swiggy.android.tejas.feature.home.model.m mVarG = lVar.g();
        in.swiggy.android.pagination.d dVar = this.c0;
        if (mVarG != null) {
            dVar.d(mVarG, lVar.i(), !in.swiggy.android.menu.header.s.x(apiSource));
        }
        Throwable th = null;
        if (this.C0) {
            this.c1 = 0;
            this.j4 = null;
            if (!this.e1) {
                this.e1 = true;
            }
            ObservableBoolean observableBoolean = this.L3;
            observableBoolean.f(true);
            observableBoolean.b();
            this.q2 = coil3.network.g.T(lVar, this.q2, MroCartScope.INSTANCE.fromScopeValue(M5()) == MroCartScope.AIP);
            E4(lVar.f());
            List listF = lVar.f();
            if (listF != null && !listF.isEmpty()) {
                z5(listF);
                e5().f(listF, false);
            }
            if (this.t3 != null) {
                O4().init();
                O4().f();
            }
        }
        List listI = lVar.i();
        d5().w(lVar, !this.P3.isEmpty(), p4().i(apiSource, lVar));
        Iterator it = listI.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ObservableArrayList observableArrayList = this.Z;
            if (!zHasNext) {
                ?? r24 = th;
                Iterator<T> it2 = observableArrayList.iterator();
                int i5 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i5 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof in.swiggy.android.dish.dishviewmodels.u) {
                        break;
                    } else {
                        i5++;
                    }
                }
                boolean z3 = i5 != -1;
                Iterator<T> it3 = observableArrayList.iterator();
                int i6 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i6 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.widget.rxcards.kit.contracts.c) {
                        break;
                    } else {
                        i6++;
                    }
                }
                boolean z4 = i6 != -1;
                boolean zE = Intrinsics.e(this.M3, "POP_ITEM_COLLECTION_LANDING");
                this.S3 = z3;
                k0 k0Var = this.N3;
                if (k0Var != null) {
                    k0Var.b0(z3 || z4 || zE, false);
                }
                if (k0Var != null) {
                    k0Var.L();
                }
                in.swiggy.android.searchresults.e.a(observableArrayList, f4(), ListingDecoratorEngineSource.LANDING, new in.swiggy.android.commonapp.navigator.d(z2));
                this.S4.f(this.C0);
                if (this.E3) {
                    String str = this.s3;
                    if (str != null ? StringsKt.K(str, "BULK_ORDER", false) : false) {
                        z = false;
                    } else {
                        String str2 = this.s3;
                        if ((str2 != null ? StringsKt.K(str2, "EATLISTS_COLLECTION_PAGE", false) : false) || zE) {
                            z = false;
                        } else {
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                in.swiggy.android.pagination.d.e(this.c0, z, null, 0, null, null, false, 0, 0, 0, 510);
                G4(lVar);
                if (Intrinsics.e(this.s3, "ITEM_COLLECTION")) {
                    Iterator it4 = this.P3.entrySet().iterator();
                    String strZ = "";
                    while (it4.hasNext()) {
                        strZ = strZ + ((Map.Entry) it4.next()).getKey() + ",";
                    }
                    if (com.google.android.play.core.appupdate.b.v0(strZ)) {
                        strZ = StringsKt.Z(strZ, ",");
                    }
                    c4().n(this.t3, this.b4, strZ, this.g2);
                } else if (this.C0) {
                    in.swiggy.android.analytics.impl.a aVarC4 = c4();
                    String str3 = this.t3;
                    String str4 = this.s3;
                    try {
                        ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).getClass();
                        ((in.swiggy.android.analytics.thirdparty.a) aVarC4.b()).y(str3, str4);
                    } catch (Throwable th2) {
                        in.swiggy.android.analytics.impl.a.i(th2);
                    }
                }
                in.swiggy.android.analytics.impl.a aVarC5 = c4();
                String str5 = this.s3;
                try {
                    if (aVarC5.a().f29959f.b()) {
                        in.swiggy.android.analytics.appsflyer.b bVarA = aVarC5.a();
                        bVarA.getClass();
                        HashMap map = new HashMap();
                        map.put("af_fusion_page_name", str5);
                        bVarA.a("af_fusion_page", map);
                    }
                } catch (Throwable th3) {
                    in.swiggy.android.analytics.impl.a.i(th3);
                }
                if (!this.T3 && this.S3) {
                    this.T3 = true;
                    String str6 = this.s3;
                    String str7 = this.t3;
                    if (str7 == null) {
                        str7 = "null";
                    }
                    b4().k(new in.swiggy.android.analytics.attribution.b(this.Y1, "checkout", (String) null, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str6, null, null, null, str7, this.D4, null, null, null, 14815), 44));
                }
                if (com.facebook.appevents.j.C(Boolean.valueOf(dVar.f61614k)) && observableArrayList.isEmpty()) {
                    s5(eVar, apiSource);
                } else {
                    u5(apiSource);
                }
                D5();
                if (((Boolean) this.K4.getF87262a()).booleanValue()) {
                    this.J4.f(true);
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r24, r24, new LandingCollectionFragmentViewModel$startAnalyticsForWidgets$1(this, r24), 3);
                    return;
                }
                return;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            this.c1 += i4;
            kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(listingCardEntity.getClass());
            WidgetVariant widgetVariant = WidgetVariant.VARIANT_V3;
            HashMap map2 = this.f4;
            map2.put(fVarA, widgetVariant);
            map2.put(kotlin.jvm.internal.q.a(LabelEntity.class), WidgetVariant.VARIANT_V2);
            int i7 = this.c1;
            String str8 = this.s3;
            Throwable th4 = th;
            Integer num = this.j4;
            Iterator it5 = lVar.i().iterator();
            int i8 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i2 = -1;
                    break;
                } else {
                    if (((ListingCardEntity) it5.next()) instanceof RIGEntity) {
                        i2 = i8;
                        break;
                    }
                    i8++;
                }
            }
            if (Intrinsics.e(str8, "ITEM_COLLECTION") && (i2 != -1)) {
                int i9 = i7 - 1;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    Iterator it6 = lVar.i().iterator();
                    int i10 = 0;
                    while (true) {
                        if (!it6.hasNext()) {
                            i10 = -1;
                            break;
                        } else if (((ListingCardEntity) it6.next()) instanceof RIGEntity) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    iIntValue = i10 == -1 ? 0 : i10;
                    this.j4 = Integer.valueOf(iIntValue);
                }
                i7 = i9 - iIntValue;
            }
            Object obj = n5().get();
            obj.getClass();
            in.swiggy.android.viewmodelfactoryutils.e eVar2 = (in.swiggy.android.viewmodelfactoryutils.e) obj;
            if (this.o4 == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw th4;
            }
            in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(eVar2, i7, listingCardEntity, observableArrayList, map2, BusinessLine.Food, null, null, 96);
            if (aVarB == null) {
                Object obj2 = o5().get();
                obj2.getClass();
                aVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj2, this.c1, listingCardEntity, null, null, null, null, 60);
            }
            if (aVarB != null) {
                if (aVarB instanceof in.swiggy.android.clusterwidget.k) {
                    in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) aVarB;
                    if (kVarV5 == null) {
                        Object obj3 = o5().get();
                        obj3.getClass();
                        in.swiggy.android.listingkit.widgets.c cVar = (in.swiggy.android.listingkit.widgets.c) obj3;
                        Object obj4 = n5().get();
                        obj4.getClass();
                        in.swiggy.android.clusterwidget.k.I0(kVar, cVar, (in.swiggy.android.viewmodelfactoryutils.l) obj4, map2, (HashMap) this.L2.getF87262a(), null, 112);
                        if (observableArrayList.isEmpty()) {
                            this.W2.f(8);
                            this.V2.f(0);
                            if (!this.J) {
                                E5();
                            }
                            this.g3.f(false);
                            this.Y4 = true;
                            h4(new in.swiggy.android.feature.landing.navigation.s(true));
                        }
                        observableArrayList.add(aVarB);
                        W5(aVarB);
                        i3 = this.c1;
                        if (aVarB instanceof in.swiggy.android.feature.search.searchbar.a) {
                            in.swiggy.android.feature.search.searchbar.a aVar = (in.swiggy.android.feature.search.searchbar.a) aVarB;
                            ObservableInt observableInt = this.A1;
                            observableInt.getClass();
                            aVar.f50498k = observableInt;
                            aVar.f50497j = i3;
                        }
                        h5().a(aVarB, listingCardEntity);
                    } else {
                        p4().k(kVar);
                    }
                } else {
                    observableArrayList.add(aVarB);
                    W5(aVarB);
                    i3 = this.c1;
                    if (aVarB instanceof in.swiggy.android.feature.search.searchbar.a) {
                        in.swiggy.android.feature.search.searchbar.a aVar2 = (in.swiggy.android.feature.search.searchbar.a) aVarB;
                        ObservableInt observableInt2 = this.A1;
                        observableInt2.getClass();
                        aVar2.f50498k = observableInt2;
                        aVar2.f50497j = i3;
                    }
                    h5().a(aVarB, listingCardEntity);
                }
            }
            r5(listingCardEntity);
            th = th4;
            i4 = 1;
        }
    }

    public final void u5(ApiSource apiSource) {
        apiSource.getClass();
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        if (cVarP4.g(apiSource)) {
            this.c4.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
            B4();
            if (this.D3 || !this.Y4) {
                return;
            }
            this.T4 = 1.0f;
            h4(new in.swiggy.android.feature.landing.navigation.s(true));
            h4(new in.swiggy.android.feature.landing.navigation.c(this.T4));
            this.a3.f(8);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public void v4(in.swiggy.koordinates.core.e eVar, ApiSource apiSource, String str) {
        eVar.getClass();
        apiSource.getClass();
        this.o3.f(8);
        H4(apiSource, str);
        this.V = true;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new LandingCollectionFragmentViewModel$makeAPICall$$inlined$launch$1(null, this, eVar, apiSource), 2);
    }

    public in.swiggy.android.clusterwidget.k v5(ApiSource apiSource, in.swiggy.android.tejas.feature.listing.l lVar) {
        apiSource.getClass();
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        if (!cVarP4.g(apiSource)) {
            return null;
        }
        ObservableBoolean observableBoolean = this.C1;
        observableBoolean.f(true);
        observableBoolean.b();
        ObservableInt observableInt = this.U1;
        observableInt.f(0);
        observableInt.b();
        p4().b();
        boolean zJ = p4().j(apiSource, lVar);
        ObservableArrayList observableArrayList = this.Z;
        if (zJ) {
            in.swiggy.android.clusterwidget.k kVarC = p4().c();
            j4.r(observableArrayList, 1);
            return kVarC;
        }
        in.swiggy.android.discovery.helpers.c cVarP5 = p4();
        cVarP5.getClass();
        if (cVarP5.g(apiSource)) {
            ((x0) this.l2.getF87262a()).getClass();
            x0.b(observableArrayList);
        }
        observableArrayList.clear();
        return null;
    }

    public final void w5(RecyclerView recyclerView) {
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iC1 = linearLayoutManager != null ? linearLayoutManager.c1() : -1;
        if (iC1 != -1) {
            this.c0.f(iC1, false);
        }
    }

    public void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
        Q4().d(str);
        f.A4(this, null, 3);
    }

    public final void x5(boolean z) {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t(this.Y1, z ? "impression-select-delivery-date-button" : "click-select-delivery-date-button", "-", 9999);
        if (z) {
            b4().a(cVarT);
        } else {
            b4().d(cVarT);
        }
    }

    public final void y5() {
        if (!this.E3) {
            F4();
            return;
        }
        in.swiggy.android.services.h hVar = this.T2;
        if (hVar != null) {
            hVar.c(0);
        }
        this.h3.f(!this.J);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public void z4(ApiSource apiSource, String str) {
        apiSource.getClass();
        in.swiggy.android.mxn.renderer.b bVar = this.A2;
        if (bVar != null) {
            bVar.o(-1);
        }
        z zVar = this.O3;
        if (zVar != null) {
            zVar.b();
        }
        this.X2.f(8);
        com.google.android.gms.internal.mlkit_genai_prompt.a.n(f4(), in.swiggy.android.commonsui.ui.g.dimen_0dp, this.e4);
        this.n3.f(8);
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        if (cVarP4.g(apiSource)) {
            ObservableBoolean observableBoolean = this.T1;
            observableBoolean.f(true);
            observableBoolean.b();
        } else {
            this.g4.f(-1);
            B4();
        }
        in.swiggy.android.discovery.helpers.c cVarP5 = p4();
        cVarP5.getClass();
        if (!cVarP5.g(apiSource)) {
            d5().d(true);
        }
        this.H.f(false);
        this.Q.f(false);
        in.swiggy.android.discovery.helpers.c cVarP6 = p4();
        cVarP6.getClass();
        boolean zG = cVarP6.g(apiSource);
        ObservableBoolean observableBoolean2 = this.K;
        if (zG) {
            observableBoolean2.f(true);
        } else {
            B4();
            this.L.f(false);
            this.P.setValue(Boolean.TRUE);
            boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(m4());
            ObservableBoolean observableBoolean3 = this.O;
            ObservableBoolean observableBoolean4 = this.N;
            ObservableBoolean observableBoolean5 = this.M;
            if (zA) {
                observableBoolean5.f(false);
                observableBoolean4.f(false);
                observableBoolean3.f(true);
                this.W1 = false;
            } else {
                observableBoolean5.f(!this.W1);
                observableBoolean4.f(this.W1);
                observableBoolean3.f(false);
            }
            observableBoolean2.f(false);
        }
        boolean z = in.swiggy.android.apputils.g0.f30329a;
        boolean z2 = in.swiggy.android.apputils.g0.f30330c;
        boolean z3 = in.swiggy.android.apputils.g0.f30331d;
        if (!z && !z2 && !z3 && ((in.swiggy.android.repositories.saveablecontexts.f) d4()).T()) {
            in.swiggy.android.analytics.impl.a aVarC4 = c4();
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) X3()).f85010f.getValue()).b;
            aVarC4.q(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null, in.swiggy.android.apputils.g0.f30336i, in.swiggy.android.apputils.g0.f30337j);
        }
        if (z2) {
            in.swiggy.android.apputils.g0.f30330c = false;
        }
        this.c0.g();
        this.c1 = -1;
        this.C0 = true;
        u1 u1Var = this.A0;
        if (u1Var != null) {
            if (u1Var.isCancelled()) {
                u1Var = null;
            }
            if (u1Var != null) {
                u1Var.e(null);
            }
        }
        in.swiggy.android.discovery.helpers.c cVarP7 = p4();
        cVarP7.getClass();
        if (!cVarP7.g(apiSource)) {
            ((ObservableArrayList) this.p0.b).clear();
        }
        in.swiggy.koordinates.core.e eVar = this.U;
        if (eVar != null) {
            v4(eVar, apiSource, str);
        }
    }

    public g1 z5(List list) {
        return kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new LandingCollectionFragmentViewModel$initDynamicWidgetPopUp$1(list, this, null), 3);
    }
}

package in.swiggy.android.feature.collection;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.gandalf.widgets.v2.NavBarConfig;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_tooltip_kit.e1;
import in.swiggy.android.instamart_tooltip_kit.y0;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.mndutils.navigation.h2;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.searchresults.ListingDecoratorEngineSource;
import in.swiggy.android.swiggylynx.model.gifting.GiftingProfilingMetaData;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.EventTriggerCtaConfigModel$EventTriggerCtaType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetAnimationType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.view.SwiggyToolbar;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;
import okhttp3.HttpUrl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class k0 extends in.swiggy.android.feature.landing.viewmodel.u {
    public dagger.a A5;
    public final MediatorLiveData A6;
    public final in.swiggy.android.feature.landing.decoration.a A7;
    public in.swiggy.android.mndutils.interfaces.p B5;
    public final MediatorLiveData B6;
    public Function2 B7;
    public ThemeType C5;
    public final in.swiggy.android.mvvm.aarch.g C6;
    public h C7;
    public final Lazy D5;
    public final Lazy D6;
    public Function1 D7;
    public LambdaSubscriber E5;
    public boolean E6;
    public boolean E7;
    public int F5;
    public final ObservableInt F6;
    public final ObservableBoolean F7;
    public int G5;
    public final ObservableInt G6;
    public final h0 G7;
    public final ObservableBoolean H5;
    public final ObservableInt H6;
    public float H7;
    public final ObservableBoolean I5;
    public int I6;
    public final c0 I7;
    public final ObservableBoolean J5;
    public String J6;
    public final c0 J7;
    public final ObservableBoolean K5;
    public final LinkedHashMap K6;
    public final i0 K7;
    public final ObservableField L5;
    public boolean L6;
    public final ObservableInt M5;
    public boolean M6;
    public final ObservableInt N5;
    public final v N6;
    public boolean O5;
    public final ObservableInt O6;
    public int P5;
    public final Lazy P6;
    public int Q5;
    public final Lazy Q6;
    public int R5;
    public String R6;
    public final ObservableField S5;
    public boolean S6;
    public String T5;
    public boolean T6;
    public String U5;
    public boolean U6;
    public HashMap V5;
    public boolean V6;
    public String W5;
    public boolean W6;
    public HashMap X5;
    public final ObservableBoolean X6;
    public final LinkedHashMap Y5;
    public BusinessLine Y6;
    public boolean Z5;
    public HeaderAppearance Z6;
    public boolean a6;
    public final ObservableBoolean a7;
    public final SharedPreferences b5;
    public boolean b6;
    public final ObservableInt b7;
    public final in.swiggy.android.listingkit.interfaces.k c5;
    public String c6;
    public RestaurantEntity c7;
    public final in.swiggy.android.logging.listing.a d5;
    public final ObservableInt d6;
    public final ObservableField d7;
    public final String e5;
    public int e6;
    public boolean e7;
    public Long f5;
    public final int f6;
    public final ObservableBoolean f7;
    public boolean g5;
    public final ObservableBoolean g6;
    public final HashMap g7;
    public in.swiggy.android.repositories.listing.d h5;
    public String h6;
    public final Lazy h7;
    public final in.swiggy.android.mndutils.m i5;
    public String i6;
    public final Lazy i7;
    public in.swiggy.android.apputils.relevance.a j5;
    public Rect j6;
    public FacetAnimationType j7;
    public dagger.a k5;
    public final ObservableBoolean k6;
    public final Lazy k7;
    public dagger.a l5;
    public final ObservableFloat l6;
    public final Lazy l7;
    public final Lazy m5;
    public final ObservableField m6;
    public final Lazy m7;
    public int n5;
    public final ObservableBoolean n6;
    public final Lazy n7;
    public boolean o5;
    public boolean o6;
    public final Lazy o7;
    public boolean p5;
    public final ObservableBoolean p6;
    public final Lazy p7;
    public Function0 q5;
    public final ObservableBoolean q6;
    public boolean q7;
    public in.swiggy.android.mvvm.services.k r5;
    public String r6;
    public NavBarConfig r7;
    public in.swiggy.android.giftingCart.d s5;
    public String s6;
    public final Lazy s7;
    public dagger.a t5;
    public boolean t6;
    public final in.swiggy.android.commonsui.utils.a t7;
    public in.swiggy.android.apputils.c0 u5;
    public boolean u6;
    public final ObservableBoolean u7;
    public in.swiggy.android.dochatbot.databinding.b v5;
    public boolean v6;
    public boolean v7;
    public ICartServiceProvider w5;
    public CollectionFtueConfig w6;
    public final Lazy w7;
    public in.swiggy.android.repositories.cart.interfaces.f x5;
    public boolean x6;
    public final in.swiggy.android.discovery.usecases.t0 x7;
    public dagger.a y5;
    public w0 y6;
    public final Lazy y7;
    public dagger.a z5;
    public final HashMap z6;
    public final Lazy z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(SharedPreferences sharedPreferences, com.google.android.play.core.integrity.d dVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar, in.swiggy.android.feature.address.dormantNudges.a aVar2, in.swiggy.android.nudgeFramework.d dVar2, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.discovery.models.d dVar3, in.swiggy.android.commons.utils.a aVar3) {
        super(sharedPreferences, dVar, aVar, aVar2, dVar2, dVar3);
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.b5 = sharedPreferences;
        this.c5 = kVar;
        in.swiggy.android.logging.listing.a aVar4 = new in.swiggy.android.logging.listing.a();
        aVar4.f55574a = "collection_listing_error";
        this.d5 = aVar4;
        this.e5 = "collection-page-proto";
        int i2 = 0;
        this.i5 = new in.swiggy.android.mndutils.m(0);
        this.m5 = LazyKt.lazy(new v(this, 13));
        this.C5 = ThemeType.DARK;
        this.D5 = LazyKt.lazy(new v(this, 5));
        this.F5 = -1;
        this.G5 = -1;
        this.H5 = new ObservableBoolean(false);
        this.I5 = new ObservableBoolean(false);
        this.J5 = new ObservableBoolean(false);
        this.K5 = new ObservableBoolean(false);
        this.L5 = new ObservableField();
        int i3 = 8;
        this.M5 = new ObservableInt(8);
        this.N5 = new ObservableInt(8);
        this.P5 = -1;
        this.Q5 = -1;
        this.S5 = new ObservableField("");
        this.V5 = new HashMap();
        this.Y5 = new LinkedHashMap();
        this.d6 = new ObservableInt(0);
        this.e6 = -1;
        this.f6 = -1;
        this.g6 = new ObservableBoolean(false);
        this.k6 = new ObservableBoolean(false);
        this.l6 = new ObservableFloat(1.0f);
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar3).a();
        appTypeA.getClass();
        this.m6 = new ObservableField(Integer.valueOf(com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.dls.g.orange1));
        int i4 = 1;
        this.n6 = new ObservableBoolean(true);
        this.p6 = new ObservableBoolean(false);
        this.q6 = new ObservableBoolean(true);
        this.u6 = true;
        this.z6 = new HashMap();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.A6 = mediatorLiveData;
        this.B6 = mediatorLiveData;
        in.swiggy.android.mvvm.aarch.g gVar = new in.swiggy.android.mvvm.aarch.g();
        this.C6 = gVar;
        this.D6 = LazyKt.lazy(new v(this, i2));
        this.F6 = new ObservableInt(-1);
        this.G6 = new ObservableInt(in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg);
        this.H6 = new ObservableInt(in.swiggy.android.commonsui.ui.h.ic_search_button_with_bg);
        this.J6 = "";
        this.K6 = new LinkedHashMap();
        in.swiggy.android.utils.toolargetool.d.h(gVar, mediatorLiveData);
        this.N6 = new v(this, 6);
        this.O6 = new ObservableInt(0);
        this.P6 = LazyKt.lazy(new in.swiggy.android.dochatbot.viewmodels.f(25));
        this.Q6 = LazyKt.lazy(new in.swiggy.android.dochatbot.viewmodels.f(26));
        this.X6 = new ObservableBoolean(false);
        this.Y6 = BusinessLine.Food;
        this.Z6 = HeaderAppearance.DEFAULT;
        this.a7 = new ObservableBoolean(true);
        this.b7 = new ObservableInt(0);
        this.d7 = new ObservableField();
        this.f7 = new ObservableBoolean(true);
        this.g7 = new HashMap();
        this.h7 = LazyKt.lazy(new v(this, i4));
        this.i7 = LazyKt.lazy(new in.swiggy.android.dochatbot.viewmodels.f(27));
        this.j7 = FacetAnimationType.ANIMATION_TYPE_INVALID;
        ViewType viewType = ViewType.VIEW_TYPE_INVALID;
        this.k7 = LazyKt.lazy(new v(this, i3));
        this.l7 = LazyKt.lazy(new v(this, 9));
        this.m7 = LazyKt.lazy(new v(this, 17));
        this.n7 = LazyKt.lazy(new v(this, 20));
        this.o7 = LazyKt.lazy(new v(this, 21));
        this.p7 = LazyKt.lazy(new v(this, 22));
        this.q7 = true;
        this.s7 = LazyKt.lazy(new v(this, 23));
        this.t7 = new in.swiggy.android.commonsui.utils.a(new kotlin.jvm.functions.c() { // from class: in.swiggy.android.feature.collection.e0
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                RecyclerView recyclerView = (RecyclerView) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                recyclerView.getClass();
                k0 k0Var = this.f48044a;
                k0Var.x6().i(iIntValue);
                if (((Boolean) k0Var.s7.getF87262a()).booleanValue()) {
                    ((in.swiggy.android.clusterwidget.themedrop.c) k0Var.o7.getF87262a()).j(iIntValue);
                    k0Var.d5().k(iIntValue);
                    in.swiggy.android.discovery.pageviewmodels.i0.d(k0Var.c7(), recyclerView, iIntValue, iIntValue2, CollectionsKt.d0(k0Var.Z) instanceof in.swiggy.android.feature.landing.viewmodel.m);
                }
                return Unit.f87273a;
            }
        });
        this.u7 = new ObservableBoolean(false);
        int i5 = 2;
        this.w7 = LazyKt.lazy(new v(this, i5));
        this.x7 = new in.swiggy.android.discovery.usecases.t0(this, i4);
        int i6 = 3;
        this.y7 = LazyKt.lazy(new v(this, i6));
        int i7 = 4;
        this.z7 = LazyKt.lazy(new v(this, i7));
        this.A7 = new in.swiggy.android.feature.landing.decoration.a(new c0(this, i5));
        this.F7 = new ObservableBoolean(true);
        this.G7 = new h0(this);
        this.H7 = 1.0f;
        this.I7 = new c0(this, i6);
        this.J7 = new c0(this, i7);
        this.K7 = new i0();
    }

    public static /* synthetic */ void X7(k0 k0Var) {
        k0Var.W7(k0Var.C5);
    }

    public static ThemeType Y7(NavBarConfig navBarConfig) {
        com.swiggy.gandalf.widgets.v2.ThemeType theme = navBarConfig != null ? navBarConfig.getTheme() : null;
        if (Intrinsics.e(theme, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
            return ThemeType.DARK;
        }
        return Intrinsics.e(theme, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_LIGHT.INSTANCE) ? ThemeType.LIGHT : ThemeType.DARK;
    }

    public static MealEntity p6(in.swiggy.android.tejas.feature.listing.l lVar, String str) {
        Object next;
        kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.s.i(kotlin.sequences.s.f(kotlin.sequences.s.l(kotlin.sequences.s.f(CollectionsKt.L(lVar.i()), g0.b), new in.swiggy.android.dosplitbill.presentation.ui.b(7)), g0.f48053c), new in.swiggy.android.dosplitbill.presentation.ui.b(8)));
        while (fVar.hasNext()) {
            next = fVar.next();
            if (Intrinsics.e(((MealEntity) next).getId(), str)) {
                return (MealEntity) next;
            }
        }
        next = null;
        return (MealEntity) next;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.facets.a
    public final void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
        if (!this.r3) {
            String strJ = eVar.j();
            this.p3 = strJ != null ? strJ : "";
            in.swiggy.android.facets.a.Y(this, map, str, null, false, 24);
            return;
        }
        String str2 = this.Y1;
        String str3 = this.t3;
        String str4 = this.u3;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str5 = this.D4;
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str5, str3);
        str2.getClass();
        AnalyticsData analyticsData = new AnalyticsData(str2, null, defpackage.w.m(str4, "~", str3), "impression-image-card-item", "click-image-card-item", null, null, mapC, 98, null);
        String strU = eVar.u();
        o6(new in.swiggy.android.feature.collection.navigation.v(view, strU != null ? strU : "", analyticsData, new v(this, 19)));
        Iterator<T> it = this.Z.iterator();
        it.getClass();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar2 instanceof in.swiggy.android.feature.search.facets.f) {
                ((in.swiggy.android.feature.search.facets.f) aVar2).X = true;
            }
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final boolean A5() {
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
            return fVar.f85313f;
        }
        return false;
    }

    public final in.swiggy.android.floatingcta.kit.b A6() {
        if (!this.p5) {
            return null;
        }
        dagger.a aVar = this.l5;
        if (aVar == null) {
            Intrinsics.l("optionalFloatingCtaBottomBarHeightListener");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.floatingcta.kit.b) in.swiggy.android.instamart_widgets.di.b.R((Optional) obj);
    }

    public final boolean A7() {
        return this.E7;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void B1() {
        this.A6.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.collection.navigation.c.f48091a));
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.facets.a
    public final void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) {
        eVar.getClass();
        map.getClass();
        String str2 = this.Y1;
        String str3 = this.t3;
        String str4 = this.u3;
        str2.getClass();
        o6(new in.swiggy.android.feature.collection.navigation.k(eVar, map, str, new AnalyticsData(str2, null, defpackage.w.m(str4, "~", str3), null, null, null, null, map2, ModuleDescriptor.MODULE_VERSION, null), new CollectionFragmentViewModel$onHalfCardFacetSelected$1(3, this, k0.class, "onHalfCardApplyClicked", "onHalfCardApplyClicked(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)V", 0), this.Y6, this.Y1));
    }

    public final int B6(int i2) {
        int i3 = this.f3.b;
        Integer numValueOf = Integer.valueOf(i3);
        Integer numValueOf2 = null;
        if (i3 <= 0) {
            numValueOf = null;
        }
        int iIntValue = 0;
        int iIntValue2 = (numValueOf == null && (numValueOf = ((in.swiggy.android.commons.utils.contextservice.b) V3()).u().z()) == null) ? 0 : numValueOf.intValue();
        boolean z = true;
        boolean z2 = i2 <= this.e6;
        if (this.g6.b) {
            z = z2;
        } else if (!T7() && (e7().f() || this.V6 || !k7())) {
            z = false;
        }
        int iM = z ? f4().m(in.swiggy.android.commonsui.ui.g.dimen_56dp) : 0;
        Iterator it = c7().o.iterator();
        if (it.hasNext()) {
            numValueOf2 = Integer.valueOf(((in.swiggy.android.discovery.pageviewmodels.j0) it.next()).f42240a);
            while (it.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((in.swiggy.android.discovery.pageviewmodels.j0) it.next()).f42240a);
                if (numValueOf2.compareTo(numValueOf3) > 0) {
                    numValueOf2 = numValueOf3;
                }
            }
        }
        int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : Integer.MAX_VALUE;
        if (z && c7().i() && i2 > iIntValue3) {
            h hVar = this.C7;
            iIntValue = hVar != null ? ((Number) hVar.invoke()).intValue() : f4().m(in.swiggy.android.commonsui.ui.g.dimen_105dp);
        }
        return iIntValue2 + iM + iIntValue;
    }

    public final void B7() {
        boolean zX7 = x7();
        in.swiggy.android.mndutils.m mVar = this.i5;
        if (zX7) {
            mVar.getClass();
            mVar.f57184c = "SECONDARY_FILTER_MODE";
        } else if (!this.g7.isEmpty()) {
            mVar.getClass();
            mVar.f57184c = "PRIMARY_FILTER_MODE";
        }
        R6().b = c7().i();
        in.swiggy.koordinates.core.e eVar = this.U;
        Double dValueOf = eVar != null ? Double.valueOf(eVar.f85061a) : null;
        in.swiggy.koordinates.core.e eVar2 = this.U;
        Double dValueOf2 = eVar2 != null ? Double.valueOf(eVar2.b) : null;
        if (eVar == null || dValueOf == null || dValueOf2 == null) {
            return;
        }
        this.Z5 = !n7();
        in.swiggy.android.feature.landing.viewmodel.f.w4(this, eVar, ApiSource.Filters, 4);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public final androidx.swiperefreshlayout.widget.l C4() {
        return new x(this);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public void C5(Bundle bundle) {
        String strT;
        Uri uri;
        Uri uri2;
        String queryParameter;
        Uri uri3;
        String queryParameter2;
        List<String> listPathSegments;
        Bundle bundle2 = bundle == null ? this.f57508a : bundle;
        if (bundle2 != null) {
            boolean z = false;
            boolean z2 = bundle2.getBoolean("is_landing_page", false);
            this.D3 = z2;
            this.d6.f(z2 ? 8 : 0);
            if (this.D3) {
                this.W2.f(8);
                this.H5.f(true);
                super.C5(bundle);
                return;
            }
            this.t3 = bundle2.getString("collection_id");
            String strValueOf = String.valueOf(bundle2.getString("launchReferrer"));
            if (kotlin.text.x.x(strValueOf, "swiggy://", false)) {
                strT = kotlin.text.x.t(strValueOf, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = kotlin.text.x.t(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(strValueOf, "toing://", false)) {
                strT = kotlin.text.x.t(strValueOf, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = kotlin.text.x.x(strValueOf, "instamart://", false) ? kotlin.text.x.t(strValueOf, "instamart://", "https://www.swiggy.com/", false) : strValueOf;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(strValueOf, "swiggy://", false) || kotlin.text.x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strValueOf, "instamart://", false) || kotlin.text.x.x(strValueOf, "swiggydiners://", false) || kotlin.text.x.x(strValueOf, "toing://", false)) {
                try {
                    int length = strValueOf.length();
                    int iQ = StringsKt.Q(strValueOf, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && strValueOf.charAt(iQ + 1) == '/' && strValueOf.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = strValueOf.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        strValueOf.substring(i3, i4);
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV != null) {
                httpUrlV.getHost();
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            String queryParameter3 = null;
            this.U5 = httpUrlV != null ? httpUrlV.queryParameter("search_context") : null;
            String string = bundle2.getString("collection_deeplink");
            if (string == null) {
                string = bundle2.getString("deeplink");
            }
            this.R6 = string;
            String string2 = bundle2.getString("collection_deeplink_tags");
            if (string2 == null && (string2 = bundle2.getString("landing_deeplink_tags")) == null) {
                String str = this.R6;
                string2 = (str == null || (uri3 = Uri.parse(str)) == null || (queryParameter2 = uri3.getQueryParameter("tags")) == null) ? null : StringsKt.u0(queryParameter2).toString();
            }
            this.u3 = string2;
            String string3 = bundle2.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
            if (string3 == null) {
                string3 = "";
            }
            this.h6 = string3;
            this.c6 = bundle2.getString("header_title");
            this.J = bundle2.getBoolean("IS_LAUNCHED_FROM_HOME");
            this.i3.f(bundle2.getBoolean("showAsRootController"));
            this.i6 = bundle2.getString("category");
            this.T6 = bundle2.getBoolean("fetch_favourites");
            this.U6 = bundle2.getBoolean("fetch_hidden");
            String string4 = bundle2.getString("launchReferrer");
            this.Z1 = string4 != null ? string4 : "";
            String string5 = bundle2.getString("delivery_date");
            if (string5 == null) {
                string5 = "0";
            }
            this.b2 = Long.parseLong(string5);
            String string6 = bundle2.getString("duration_offset");
            if (string6 == null) {
                string6 = "0";
            }
            long j2 = Long.parseLong(string6);
            if (j2 > 0) {
                this.b2 = System.currentTimeMillis() + j2;
            }
            String string7 = bundle2.getString("tooltip_freq");
            Integer.parseInt(string7 != null ? string7 : "0");
            Bundle bundle3 = this.f57508a;
            if ((bundle3 != null ? bundle3.getBoolean("hide_overlays") : false) && !this.V6) {
                z = true;
            }
            this.g6.f(z);
            String string8 = bundle2.getString("layout_type");
            if (string8 == null) {
                String str2 = this.R6;
                string8 = (str2 == null || (uri2 = Uri.parse(str2)) == null || (queryParameter = uri2.getQueryParameter("layout_type")) == null) ? null : StringsKt.u0(queryParameter).toString();
            }
            this.v3 = string8;
            this.r6 = bundle2.getString("pageType");
            this.s6 = bundle2.getString("businessLine");
            String str3 = this.R6;
            if (str3 != null && (uri = Uri.parse(str3)) != null) {
                queryParameter3 = uri.getQueryParameter("headerAppearance");
            }
            HeaderAppearance headerAppearance = HeaderAppearance.HEADERLESS_DARK_ICONS;
            if (!Intrinsics.e(queryParameter3, headerAppearance.getValue())) {
                headerAppearance = HeaderAppearance.DEFAULT;
            }
            this.Z6 = headerAppearance;
            this.s3 = bundle2.getString("id");
            boolean zE = Intrinsics.e(bundle2.getString("show_location", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true");
            this.k2 = zE;
            this.N2.f(zE);
            this.Q3 = bundle2.getParcelable("request_body");
            this.V3 = bundle2.getString("source_page");
            this.Y3 = bundle2.getString("redirectionLink");
            this.Z3 = bundle2.getString("bg_color");
            this.i4 = kotlin.text.x.q(bundle2.getString("IS_HALF_CARD_OPEN", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "True", true);
            kotlin.text.x.q(bundle2.getString("type", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "tabbed_view", true);
            if (this.D3) {
                this.u3 = bundle2.getString("landing_deeplink_tags");
            }
            this.x3 = bundle2.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
            this.y3 = bundle2.getString("menu_item_id");
            this.z3 = bundle2.getString("bl_id");
            this.A3 = bundle2.getString("aan");
            this.B3 = bundle2.getString(CollectionLinkProcessor.THEME);
            this.v6 = Boolean.parseBoolean(bundle2.getString(CollectionLinkProcessor.QUERY_PARAM_USE_MIN_HEIGHT_FOR_MASTHEAD));
        }
        this.g3.f(this.J);
        F4();
        boolean zS7 = s7();
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        if (k0Var != null) {
            k0Var.f49390h.f(zS7);
        }
        if (zS7) {
            this.C3.f(ThemeCategories.THEME_GOURMET);
        }
        X7(this);
    }

    public final in.swiggy.android.floatingcta.g C6() {
        if (!this.p5) {
            return null;
        }
        dagger.a aVar = this.k5;
        if (aVar == null) {
            Intrinsics.l("optionalFloatingCtaUseCase");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.floatingcta.g) in.swiggy.android.instamart_widgets.di.b.R((Optional) obj);
    }

    public final v C7() {
        return new v(this, 10);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public void D5() {
        String str = this.t3;
        if (str == null) {
            str = "";
        }
        Pair pair = new Pair("collection_id", str);
        String str2 = this.s3;
        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str2 != null ? str2 : ""));
        Long l2 = this.f5;
        if (l2 != null) {
            linkedHashMapI.put("collection_parse_response_ms", Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()));
        }
        this.f5 = null;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "collection", linkedHashMapI));
    }

    public final ObservableBoolean D6() {
        return this.J5;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    public final void D7(int i2, LinearLayoutManager linearLayoutManager) {
        View viewC;
        View viewC2;
        View viewC3;
        linearLayoutManager.getClass();
        if (!this.E3) {
            F4();
            return;
        }
        boolean z = this.g6.b;
        ObservableInt observableInt = this.d6;
        if (z) {
            observableInt.f(i2 == 0 ? 0 : 8);
            return;
        }
        ObservableInt observableInt2 = this.W2;
        ObservableInt observableInt3 = this.U2;
        ObservableField observableField = this.S2;
        if (i2 != 0) {
            observableField.f(Float.valueOf(1.0f));
            if (this.D3) {
                o6(new in.swiggy.android.feature.collection.navigation.b(1.0f));
            }
            observableInt.f(8);
            if (this.D3 && observableInt2.b == 0) {
                observableInt3.f(8);
            } else {
                observableInt3.f(0);
            }
            R7(false);
            return;
        }
        boolean z2 = true;
        boolean z3 = this.j6 == null;
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        if (iB1 == -1 || iD1 == -1) {
            z2 = false;
        } else {
            ObservableArrayList observableArrayList = this.Z;
            if (com.facebook.appevents.j.C(Boolean.valueOf(iD1 >= 0 && iD1 < observableArrayList.size())) || !(observableArrayList.get(iD1) instanceof in.swiggy.android.pagination.viewmodels.e) || iB1 != 0 || (viewC2 = linearLayoutManager.C(iD1)) == null || (viewC3 = linearLayoutManager.C(0)) == null) {
                z2 = false;
            } else {
                if (z3) {
                    Rect rect = new Rect();
                    this.j6 = rect;
                    viewC2.getLocalVisibleRect(rect);
                } else {
                    Rect rect2 = this.j6;
                    if ((rect2 != null ? rect2.height() : 0) <= 0) {
                        Rect rect3 = new Rect();
                        this.j6 = rect3;
                        viewC2.getLocalVisibleRect(rect3);
                    }
                }
                Rect rect4 = this.j6;
                if (rect4 == null) {
                    z2 = false;
                } else if ((viewC3.getHeight() - k5()) * 0.5f > viewC2.getHeight() - rect4.height()) {
                    observableField.f(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    if (this.D3) {
                        o6(new in.swiggy.android.feature.collection.navigation.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    }
                    observableInt.f(this.D3 ? 8 : 0);
                    this.A1.f(0);
                } else {
                    z2 = false;
                }
            }
        }
        if (z2) {
            return;
        }
        if (!this.E3) {
            F4();
            return;
        }
        if ((!this.D3 || this.l3) && (viewC = linearLayoutManager.C(0)) != null) {
            float bottom = viewC.getBottom() - k5();
            float height = viewC.getHeight() - k5();
            float f2 = ((height - bottom) * 2.0f) / height;
            observableField.f(Float.valueOf(f2));
            if (this.D3) {
                o6(new in.swiggy.android.feature.collection.navigation.b(kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f)));
            }
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                observableInt.f(8);
                R7(false);
                observableInt3.f(0);
                return;
            }
            observableInt3.f(8);
            observableInt.f(this.D3 ? 8 : 0);
            if (!this.D3) {
                R7(this.u6);
            }
            if (this.D3 && observableInt2.b == 0) {
                R7(false);
            }
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void E5() {
        o6(new in.swiggy.android.feature.collection.navigation.u());
    }

    public final dagger.a E6() {
        dagger.a aVar = this.t5;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("giftingWrapperUseCase");
        throw null;
    }

    public final void E7(int i2) {
        in.swiggy.android.floatingcta.kit.b bVarA6 = A6();
        if (bVarA6 != null) {
            bVarA6.a(i2);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        this.A6.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.collection.navigation.l(listingMenuItem.getAddButtonConfiguration(), analyticsData, listingMenuItem.getMenuItem(), restaurant, function0)));
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void F4() {
        super.F4();
        if (this.E3) {
            return;
        }
        this.d6.f(8);
        this.b7.f(8);
        this.H5.f(true);
    }

    public final ObservableBoolean F6() {
        return this.K5;
    }

    public final void F7() {
        if (this.D6.isInitialized()) {
            r6().h();
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void G2(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        this.A6.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.collection.navigation.o(str, i2, W4().d())));
    }

    public final ObservableBoolean G6() {
        return this.H5;
    }

    public final void G7() {
        if (this.D6.isInitialized()) {
            r6().h();
        }
        o6(in.swiggy.android.feature.collection.navigation.q.f48117a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0201  */
    /* JADX WARN: Code duplicated, block: B:96:0x0204  */
    /* JADX WARN: Code duplicated, block: B:98:0x0209  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public void H4(ApiSource apiSource, String str) {
        String str2;
        GiftingProfilingMetaData giftingProfilingMetaData;
        Map map;
        Object failure;
        Throwable thA;
        Uri uri;
        List<GiftingProfilingMetaData.Answer> list;
        ?? arrayList;
        apiSource.getClass();
        if (this.D3) {
            super.H4(apiSource, str);
            return;
        }
        boolean z = in.swiggy.android.feature.collection.usecase.d.f48247a;
        this.V5.clear();
        this.V5.putAll(in.swiggy.android.mxn.feature.filters.a.a(this.P3));
        HashMap map2 = this.X5;
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                if (!((Collection) entry.getValue()).isEmpty()) {
                    HashMap map3 = this.V5;
                    Object key = entry.getKey();
                    List list2 = (List) entry.getValue();
                    if (list2 != null) {
                        List<Facet> list3 = list2;
                        arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                        for (Facet facet : list3) {
                            arrayList.add(new FacetSelectionRequest(facet.getValue(), facet.getTitle()));
                        }
                    } else {
                        arrayList = EmptyList.f87280a;
                    }
                    map3.put(key, arrayList);
                }
            }
        }
        if (this.X5 == null) {
            this.X5 = new HashMap();
        }
        HashMap map4 = this.V5;
        HashMap map5 = this.X5;
        map4.getClass();
        boolean z2 = false;
        if (in.swiggy.android.feature.collection.usecase.d.f48247a) {
            GiftingProfilingMetaData giftingProfilingMetaData2 = in.swiggy.android.feature.collection.usecase.d.b;
            if (giftingProfilingMetaData2 != null && (list = giftingProfilingMetaData2.f64913c) != null) {
                for (GiftingProfilingMetaData.Answer answer : list) {
                    String str3 = answer.f64915a;
                    List<GiftingProfilingMetaData.Value> list4 = answer.b;
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list4, 10));
                    for (GiftingProfilingMetaData.Value value : list4) {
                        arrayList2.add(new FacetSelectionRequest(value.f64916a, value.b));
                    }
                    map4.put(str3, arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    for (GiftingProfilingMetaData.Value value2 : list4) {
                        String str4 = value2.f64916a;
                        arrayList3.add(new Facet(str4, str4, 2040, value2.b, false));
                    }
                    if (map5 != null) {
                    }
                }
            }
            in.swiggy.android.feature.collection.usecase.d.f48247a = false;
        }
        HashMap map6 = this.V5;
        LinkedHashMap linkedHashMap = (map6 == null || map6.isEmpty()) ? this.Y5 : new LinkedHashMap();
        in.swiggy.android.pagination.d dVar = this.c0;
        String str5 = dVar.f61615l;
        String str6 = this.W5;
        Map map7 = dVar.n;
        HashMap map8 = this.V5;
        HashMap mapA = in.swiggy.android.mxn.feature.filters.a.a(linkedHashMap);
        if (p7() && !this.j3) {
            z2 = true;
        }
        boolean z3 = z2;
        String str7 = this.u3;
        String str8 = this.h6;
        String str9 = this.t3;
        long j2 = this.b2 / 1000;
        String str10 = this.U5;
        String strC = Q4().c(this.C0);
        String strB = Q4().b(this.C0);
        boolean zP7 = p7();
        in.swiggy.android.mndutils.m mVar = this.i5;
        String str11 = zP7 ? (String) mVar.f57184c : (String) mVar.b;
        boolean z4 = R6().f42982e;
        String str12 = this.s6;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str13 = this.R6;
        if (str13 == null || StringsKt.T(str13)) {
            str2 = str12;
        } else {
            try {
                kotlin.k kVar = Result.b;
                String str14 = this.R6;
                if (str14 != null && (uri = Uri.parse(str14)) != null) {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    queryParameterNames.getClass();
                    for (String str15 : queryParameterNames) {
                        str2 = str12;
                        try {
                            String queryParameter = uri.getQueryParameter(str15);
                            if (queryParameter == null) {
                                queryParameter = "";
                            }
                            Uri uri2 = uri;
                            linkedHashMap2.put(str15, queryParameter);
                            uri = uri2;
                            str12 = str2;
                        } catch (Throwable th) {
                            th = th;
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                            thA = Result.a(failure);
                            if (thA != null) {
                                in.swiggy.android.commons.utils.w.l("LandingCollectionFragmentViewModel", thA);
                            }
                            giftingProfilingMetaData = in.swiggy.android.feature.collection.usecase.d.b;
                            if (giftingProfilingMetaData != null) {
                                map = giftingProfilingMetaData.b;
                            } else {
                                map = null;
                            }
                            if (map != null) {
                                linkedHashMap2.putAll(map);
                            }
                            if (str != null) {
                                linkedHashMap2.put("event_name", str);
                                linkedHashMap2.put("context_info", "claim");
                            }
                            if (linkedHashMap2.isEmpty()) {
                                linkedHashMap2 = null;
                            }
                            this.Q3 = new in.swiggy.android.tejas.feature.restaurant.model.d(str5, str6, map7, null, mapA, map8, null, z3, this.G3, str7, str8, str9, Long.valueOf(j2), str11, str10, null, null, str2, linkedHashMap2, null, null, null, strB, strC, null, this.g7, z4, null, z, X4(), null, null, null, null, null, null, -918978488, 15);
                        }
                    }
                }
                str2 = str12;
                failure = Unit.f87273a;
            } catch (Throwable th2) {
                th = th2;
                str2 = str12;
            }
            thA = Result.a(failure);
            if (thA != null) {
                in.swiggy.android.commons.utils.w.l("LandingCollectionFragmentViewModel", thA);
            }
        }
        giftingProfilingMetaData = in.swiggy.android.feature.collection.usecase.d.b;
        if (giftingProfilingMetaData != null) {
            map = giftingProfilingMetaData.b;
        } else {
            map = null;
        }
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        if (str != null) {
            linkedHashMap2.put("event_name", str);
            linkedHashMap2.put("context_info", "claim");
        }
        if (linkedHashMap2.isEmpty()) {
            linkedHashMap2 = null;
        }
        this.Q3 = new in.swiggy.android.tejas.feature.restaurant.model.d(str5, str6, map7, null, mapA, map8, null, z3, this.G3, str7, str8, str9, Long.valueOf(j2), str11, str10, null, null, str2, linkedHashMap2, null, null, null, strB, strC, null, this.g7, z4, null, z, X4(), null, null, null, null, null, null, -918978488, 15);
    }

    public final ObservableBoolean H6() {
        return this.k6;
    }

    public final void H7(ApiSource apiSource, String str) {
        this.X5 = null;
        this.W5 = null;
        this.V5 = new HashMap();
        this.F5 = -1;
        this.C0 = true;
        this.c0.g();
        K7();
        if (p4().f(apiSource)) {
            ObservableBoolean observableBoolean = this.T1;
            observableBoolean.f(true);
            observableBoolean.b();
        } else {
            R7(false);
            this.K.f(false);
            h6();
            ObservableArrayList observableArrayList = this.Z;
            k6(0, observableArrayList.size());
            ((in.swiggy.android.discovery.usecases.x0) this.l2.getF87262a()).getClass();
            in.swiggy.android.discovery.usecases.x0.b(observableArrayList);
            observableArrayList.clear();
            this.G5 = -1;
            d5().d(true);
        }
        c7().j();
        g6();
        z4(apiSource, str);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.c
    public final void I2(final in.swiggy.android.listingkit.actions.c cVar, final in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if (aVar instanceof in.swiggy.android.listingkit.interfaces.t) {
            if (cVar instanceof in.swiggy.android.instamart_tooltip_kit.a) {
                ((e1) this.m5.getF87262a()).b(((in.swiggy.android.instamart_tooltip_kit.a) cVar).f54315a, (in.swiggy.android.listingkit.interfaces.t) aVar, new in.swiggy.android.dosplitbill.presentation.ui.c(2));
                return;
            }
            if (cVar instanceof y0) {
                in.swiggy.android.mndutils.interfaces.p pVar = this.B5;
                if (pVar != null) {
                    pVar.D(((y0) cVar).f54470a);
                    return;
                } else {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
            }
            if (cVar instanceof in.swiggy.android.instamart_tooltip_kit.e) {
                in.swiggy.android.mndutils.interfaces.p pVar2 = this.B5;
                if (pVar2 != null) {
                    pVar2.w();
                    return;
                } else {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
            }
            return;
        }
        final int i2 = 0;
        if (aVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.b) {
            i7(cVar, new Function0(this) { // from class: in.swiggy.android.feature.collection.z
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    in.swiggy.android.mvvm.base.a aVar2 = aVar;
                    in.swiggy.android.listingkit.actions.c cVar2 = cVar;
                    k0 k0Var = this.b;
                    switch (i3) {
                        case 0:
                            ((in.swiggy.android.discovery.usecases.w0) k0Var.m7.getF87262a()).c(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.b) aVar2);
                            break;
                        default:
                            ((in.swiggy.android.discovery.usecases.w0) k0Var.m7.getF87262a()).d(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.a) aVar2);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            return;
        }
        if (aVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.a) {
            final int i3 = 1;
            i7(cVar, new Function0(this) { // from class: in.swiggy.android.feature.collection.z
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    in.swiggy.android.mvvm.base.a aVar2 = aVar;
                    in.swiggy.android.listingkit.actions.c cVar2 = cVar;
                    k0 k0Var = this.b;
                    switch (i4) {
                        case 0:
                            ((in.swiggy.android.discovery.usecases.w0) k0Var.m7.getF87262a()).c(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.b) aVar2);
                            break;
                        default:
                            ((in.swiggy.android.discovery.usecases.w0) k0Var.m7.getF87262a()).d(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.a) aVar2);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            return;
        }
        if (aVar instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
            R6().c(cVar, (in.swiggy.android.widget.primaryfilters.internal.e) aVar, null);
            return;
        }
        if (!(aVar instanceof in.swiggy.android.widget.primaryfilters.internal.n)) {
            super.I2(cVar, aVar);
            return;
        }
        in.swiggy.android.widget.primaryfilters.internal.h hVar = cVar instanceof in.swiggy.android.widget.primaryfilters.internal.h ? (in.swiggy.android.widget.primaryfilters.internal.h) cVar : null;
        if (hVar != null) {
            in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = hVar.f76440a;
            if (hVar2.d() != VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM && hVar2.d() != VegModeSelectType.VEG_MODE_TYPE_PURE_VEG) {
                this.c4.setValue(new in.swiggy.android.commons.utils.l(new h2(hVar2.b(), new c0(this, 12), false)));
                return;
            }
            String strC = hVar2.c();
            this.Y5.clear();
            x0(strC, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final Object I4(in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        String str;
        Object dVar2;
        Object dVar3;
        if (this.D3) {
            return super.I4(eVar, dVar);
        }
        if (this.T6) {
            in.swiggy.android.tejas.feature.landing.a aVarR4 = R4();
            String strValueOf = String.valueOf(eVar.f85061a);
            String strValueOf2 = String.valueOf(eVar.b);
            Object dVar4 = this.Q3;
            if (dVar4 == null) {
                dVar4 = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15);
            }
            return aVarR4.b(strValueOf, strValueOf2, dVar4, (ContinuationImpl) dVar);
        }
        if (this.U6) {
            in.swiggy.android.tejas.feature.landing.a aVarR5 = R4();
            String strValueOf3 = String.valueOf(eVar.f85061a);
            String strValueOf4 = String.valueOf(eVar.b);
            Object dVar5 = this.Q3;
            if (dVar5 == null) {
                dVar5 = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15);
            }
            return aVarR5.f(strValueOf3, strValueOf4, dVar5, (ContinuationImpl) dVar);
        }
        if (Intrinsics.e(this.v3, "MEAL_COLLECTION")) {
            in.swiggy.android.tejas.feature.landing.a aVarR6 = R4();
            String str2 = this.t3;
            String str3 = str2 == null ? "" : str2;
            String strValueOf5 = String.valueOf(eVar.f85061a);
            String strValueOf6 = String.valueOf(eVar.b);
            Object obj = this.Q3;
            if (obj == null) {
                dVar3 = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15);
            } else {
                dVar3 = obj;
            }
            return aVarR6.j(str3, strValueOf5, strValueOf6, dVar3, (ContinuationImpl) dVar);
        }
        if (!Intrinsics.e(this.u3, "layout_VALUE_MEALS") && !Intrinsics.e(this.u3, "layout_VALUE_MEALS_CUISINE") && !Intrinsics.e(this.v3, "ITEM_COLLECTION")) {
            in.swiggy.android.tejas.feature.landing.a aVarR7 = R4();
            String str4 = this.t3;
            String str5 = str4 == null ? "" : str4;
            String strValueOf7 = String.valueOf(eVar.f85061a);
            String strValueOf8 = String.valueOf(eVar.b);
            Object obj2 = this.Q3;
            return aVarR7.a(str5, strValueOf7, strValueOf8, "", obj2 == null ? new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15) : obj2, (ContinuationImpl) dVar);
        }
        in.swiggy.android.tejas.feature.landing.a aVarR8 = R4();
        String str6 = this.t3;
        String str7 = str6 != null ? str6 : "";
        String strValueOf9 = String.valueOf(eVar.f85061a);
        String strValueOf10 = String.valueOf(eVar.b);
        Object obj3 = this.Q3;
        if (obj3 == null) {
            dVar2 = new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15);
            str = strValueOf9;
        } else {
            str = strValueOf9;
            dVar2 = obj3;
        }
        return aVarR8.i(str7, str, strValueOf10, dVar2, dVar);
    }

    public final ObservableField I6() {
        return this.d7;
    }

    public final void I7() {
        this.K3.m();
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.c
    public void J1(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, in.swiggy.android.widget.rxcards.viewmodels.l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.c4.setValue(new in.swiggy.android.commons.utils.l(new m1(restaurantEntity, map, eVar, map2, lVar)));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void J5() {
        ObservableBoolean observableBoolean;
        boolean z;
        Restaurant data;
        D4();
        this.A6.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.feature.collection.navigation.z.f48138a));
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.E2;
        if (iVar == null) {
            Intrinsics.l("saveRestaurantService");
            throw null;
        }
        iVar.c();
        boolean z2 = this.T6;
        ObservableArrayList observableArrayList = this.Z;
        if (z2) {
            if (observableArrayList != null && observableArrayList.isEmpty()) {
                z = false;
                break;
            }
            Iterator<T> it = observableArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if ((aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) && com.facebook.appevents.j.C(Boolean.valueOf(((in.swiggy.android.widget.rxcards.viewmodels.p) ((in.swiggy.android.widget.rxcards.kit.contracts.g) aVar)).f2.b))) {
                    z = true;
                    break;
                }
            }
            in.swiggy.android.widget.restaurant.commons.services.i iVar2 = this.E2;
            if (iVar2 == null) {
                Intrinsics.l("saveRestaurantService");
                throw null;
            }
            in.swiggy.android.apputils.models.d dVar = iVar2.f77244d;
            if (dVar != null) {
                String str = dVar.f30364a;
                RestaurantEntity restaurantEntity = this.c7;
                if (Intrinsics.e(str, (restaurantEntity == null || (data = restaurantEntity.getData()) == null) ? null : data.mId) && com.facebook.appevents.j.C(Boolean.valueOf(dVar.b))) {
                    this.j3 = p7();
                    in.swiggy.android.feature.landing.viewmodel.f.A4(this, null, 3);
                } else if (z) {
                    this.j3 = p7();
                    in.swiggy.android.feature.landing.viewmodel.f.A4(this, null, 3);
                }
            } else if (z) {
                this.j3 = p7();
                in.swiggy.android.feature.landing.viewmodel.f.A4(this, null, 3);
            }
        }
        if (!this.J) {
            E5();
        }
        if (this.g6.b && k7()) {
            ObservableBoolean observableBoolean2 = this.q6;
            R7(observableBoolean2.b && !observableArrayList.isEmpty() && this.u6);
            if (!observableBoolean2.b) {
                this.F7.f(true);
                o6(in.swiggy.android.feature.collection.navigation.d.f48092a);
                L7();
            }
        } else {
            R7(Intrinsics.c((Float) this.S2.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && !observableArrayList.isEmpty());
        }
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        X5(this.k4, (k0Var == null || (observableBoolean = k0Var.k2) == null || observableBoolean.b) ? false : true);
        e5().k();
    }

    public final h0 J6() {
        return this.G7;
    }

    public final void J7() {
        c7().j();
        l7();
        in.swiggy.android.feature.landing.viewmodel.f.A4(this, ApiSource.Others, 2);
        if (v7() && this.w5 != null && this.x5 != null && this.D6.isInitialized()) {
            r6().i();
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) throws JSONException {
        super.K3(i2, i3, intent);
        if (i2 == 257) {
            LambdaSubscriber lambdaSubscriber = this.E5;
            if (com.facebook.appevents.j.C(lambdaSubscriber != null ? Boolean.valueOf(lambdaSubscriber.isDisposed()) : null)) {
                b7().f62804e = false;
                LambdaSubscriber lambdaSubscriber2 = this.E5;
                if (lambdaSubscriber2 != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber2);
                }
            }
            if (i3 != -1) {
                ArrayList arrayList = b7().f62807h;
                arrayList.getClass();
                this.W5 = in.swiggy.android.mxn.feature.filters.a.f(arrayList);
                this.X5 = in.swiggy.android.mxn.feature.filters.a.b(b7().f62805f);
                return;
            }
            this.O2.f(8);
            this.U2.f(8);
            in.swiggy.koordinates.core.e eVar = this.U;
            Double dValueOf = eVar != null ? Double.valueOf(eVar.f85061a) : null;
            in.swiggy.koordinates.core.e eVar2 = this.U;
            Double dValueOf2 = eVar2 != null ? Double.valueOf(eVar2.b) : null;
            if (eVar == null || dValueOf == null || dValueOf2 == null) {
                return;
            }
            t5(b7().a(), eVar, ApiSource.Filters);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void K5(String str) {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarU6;
        str.getClass();
        FlowContext flowContextT = null;
        if (X4() != null && (aVarU6 = u6()) != null) {
            flowContextT = aVarU6.T();
        }
        o6(new in.swiggy.android.feature.collection.navigation.m(str, this.Y1, this.b2, flowContextT));
    }

    public final c0 K6() {
        return this.J7;
    }

    public final void K7() {
        u1 u1Var = this.A0;
        if (u1Var != null) {
            if (u1Var.isCancelled()) {
                u1Var = null;
            }
            if (u1Var != null) {
                u1Var.e(null);
            }
        }
        this.e7 = true;
        this.C0 = true;
        this.c0.g();
        in.swiggy.android.mxn.renderer.b bVar = this.A2;
        if (bVar != null) {
            bVar.o(-1);
        }
        this.J5.f(false);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void L5() {
        o6(in.swiggy.android.feature.collection.navigation.n.f48113a);
    }

    public final in.swiggy.android.commoninterfaces.k L6() {
        return this.K7;
    }

    public final void L7() {
        if (T7() && this.g6.b) {
            x6().b();
        }
    }

    public final ObservableInt M6() {
        return this.d6;
    }

    public final void M7() {
        String str;
        if (Intrinsics.e(this.v3, "MEAL_COLLECTION") || !((str = this.V4) == null || str.length() == 0)) {
            ObservableField observableField = this.m3;
            Object obj = observableField.b;
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.e(obj, bool)) {
                return;
            }
            observableField.f(bool);
            X7(this);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public i1 N5() {
        return new j0(this);
    }

    public final in.swiggy.android.repositories.cart.interfaces.f N6() {
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.x5;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("mroPrefetchService");
        throw null;
    }

    public final void N7() {
        if (v7() && this.w5 != null && this.D6.isInitialized()) {
            r6().j();
        }
    }

    public final ObservableFloat O6() {
        return this.l6;
    }

    public final void O7(BusinessLine businessLine) {
        businessLine.getClass();
        this.Y6 = businessLine;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mvvm.aarch.a
    public void P3() {
        super.P3();
        if (!this.E7) {
            J5();
        }
        if (this.W6) {
            for (in.swiggy.android.mvvm.base.a aVar : this.Z) {
                if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                    ((in.swiggy.android.giftingCartKit.interfaces.a) aVar).O1(in.swiggy.android.giftingCartKit.operations.e.f51701a);
                }
            }
            in.swiggy.android.giftingCart.crouton.b bVarA = ((in.swiggy.android.discovery.gifting.f) E6().get()).a();
            bVarA.getClass();
            bVarA.a();
        }
    }

    public final ObservableInt P6() {
        return this.O6;
    }

    public final void P7(boolean z) {
        this.v7 = z;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.a
    public void Q0(ListingCardEntity listingCardEntity) {
        String requestId;
        String str;
        String requestId2;
        listingCardEntity.getClass();
        String str2 = "null";
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.b) {
            o6(in.swiggy.android.feature.collection.navigation.q.f48117a);
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            String str3 = this.Y1;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            in.swiggy.android.tejas.feature.restaurant.model.b bVar = (in.swiggy.android.tejas.feature.restaurant.model.b) listingCardEntity;
            RequestContextMetadata contextMetadata = bVar.getContextMetadata();
            if (contextMetadata != null && (requestId2 = contextMetadata.getRequestId()) != null) {
                str2 = requestId2;
            }
            String widgetId = bVar.getWidgetId();
            aVar.getClass();
            b4().d(aVarB4.v(9999, str3, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, widgetId)));
            return;
        }
        int i2 = 4;
        ArrayList arrayList = null;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
            List listL = bVar2.a().l();
            if (listL != null) {
                List<in.swiggy.android.tejas.feature.listing.facets.model.n> list = listL;
                arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar : list) {
                    arrayList.add(new in.swiggy.android.tejas.oldapi.models.listing.e(nVar.e(), nVar.i(), nVar.g(), nVar.c(), nVar.d(), nVar.h() ? 1 : 0, 1, nVar.f()));
                }
            }
            in.swiggy.android.repositories.listing.d dVarB7 = b7();
            List list2 = arrayList;
            if (arrayList == null) {
                list2 = EmptyList.f87280a;
            }
            dVarB7.e(list2);
            List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD = bVar2.a().d();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listD, 10));
            for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar : listD) {
                List<in.swiggy.android.tejas.feature.listing.facets.model.d> listE = eVar.e();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(listE, 10));
                for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : listE) {
                    arrayList3.add(new in.swiggy.android.tejas.oldapi.models.listing.c(dVar.a().getTitle(), dVar.a().getId(), dVar.a().getSelected() ? 1 : 0, 1, null));
                }
                int i3 = f0.b[eVar.r().ordinal()];
                if (i3 == 1) {
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO;
                } else if (i3 == 2) {
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX;
                } else if (i3 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                } else {
                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE;
                }
                arrayList2.add(new in.swiggy.android.tejas.oldapi.models.listing.b(eVar.k(), eVar.j(), arrayList3, str, 1, eVar.t(), Boolean.TRUE, Boolean.valueOf(eVar.b()), eVar.n()));
            }
            b7().d(arrayList2);
            b7().b(arrayList2);
            this.E5 = (LambdaSubscriber) b7().b.i(io.reactivex.android.schedulers.b.a()).l(new x(new w(this, arrayList2)), new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(6), i2));
            o6(new in.swiggy.android.feature.collection.navigation.j(this.Y6, this.B3));
            in.swiggy.android.analytics.interfaces.a aVarB5 = b4();
            String str4 = this.Y1;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata2 = bVar2.getContextMetadata();
            if (contextMetadata2 != null && (requestId = contextMetadata2.getRequestId()) != null) {
                str2 = requestId;
            }
            String widgetId2 = bVar2.getWidgetId();
            aVar2.getClass();
            b4().d(aVarB5.v(9999, str4, "click-sort-filter", str4, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, widgetId2)));
            return;
        }
        if (listingCardEntity instanceof RestaurantEntity) {
            this.c7 = (RestaurantEntity) listingCardEntity;
            return;
        }
        if (!(listingCardEntity instanceof BoltMenuItemEntity)) {
            super.Q0(listingCardEntity);
            return;
        }
        if (this.v7) {
            return;
        }
        BoltMenuItemEntity boltMenuItemEntity = (BoltMenuItemEntity) listingCardEntity;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(M4(), boltMenuItemEntity.getData().getRestaurant().mId).getCart();
        String strG0 = cart.g0();
        strG0.getClass();
        if (StringsKt.T(strG0)) {
            strG0 = null;
        }
        String strU = "";
        if (strG0 == null && (strG0 = boltMenuItemEntity.getData().getRestaurant().mId) == null) {
            strG0 = "";
        }
        int iS = cart.S();
        boolean z = this.L6;
        LinkedHashMap linkedHashMap = this.K6;
        if (!z) {
            for (MroCartEntry mroCartEntry : IMroCartService.getActiveCartEntries$default(M4(), null, 1, null)) {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = mroCartEntry.getCart();
                String restaurantId = mroCartEntry.getContext().getRestaurantId();
                if (StringsKt.T(restaurantId)) {
                    restaurantId = null;
                }
                if (restaurantId != null) {
                    linkedHashMap.put(restaurantId, Integer.valueOf(cart2.S()));
                }
            }
            this.L6 = true;
        }
        Integer num = (Integer) linkedHashMap.get(strG0);
        int iIntValue = num != null ? num.intValue() : Intrinsics.e(this.J6, strG0) ? this.I6 : 0;
        if (iIntValue > iS) {
            iIntValue = 0;
        }
        if (StringsKt.T(this.J6) && iIntValue > 0) {
            this.J6 = strG0;
        }
        boolean z2 = iS == 1;
        boolean z3 = iIntValue - iS == 0;
        if ((z2 && z3) || !Intrinsics.e(this.J6, strG0)) {
            this.J6 = "";
            iIntValue = 0;
        }
        boolean z4 = (v7() || this.g5 || Intrinsics.e(this.J6, strG0) || !(iIntValue < iS)) ? false : true;
        if (z4) {
            AnalyticsData analyticsData = boltMenuItemEntity.getAnalyticsData();
            if (analyticsData != null) {
                in.swiggy.android.analytics.interfaces.a aVarB6 = b4();
                String screenName = analyticsData.getScreenName();
                String clickObjectName = analyticsData.getClickObjectName();
                String value = analyticsData.getValue();
                Integer position = analyticsData.getPosition();
                b4().d(aVarB6.f(position != null ? position.intValue() : 9999, screenName, clickObjectName, value, analyticsData.getContext()));
            }
            String deeplink = boltMenuItemEntity.getDeeplink();
            String str5 = boltMenuItemEntity.getData().getRestaurant().mId;
            str5.getClass();
            String str6 = boltMenuItemEntity.getData().getMenuItem().mId;
            str6.getClass();
            if (deeplink != null && !StringsKt.T(deeplink)) {
                strU = in.swiggy.android.instamart_widgets.di.a.U(deeplink, str5, "layout_VALUE_MEALS_ITEM_ADD", str6);
            }
            in.swiggy.android.listingkit.interfaces.k.v(this.c5, "deeplink", strU, null, 4);
        }
        Double dF = boltMenuItemEntity.getData().getRestaurant().f();
        MovComputationType movComputationTypeE = boltMenuItemEntity.getData().getRestaurant().e();
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        if (k0Var != null) {
            movComputationTypeE.getClass();
            k0Var.g(z4, dF, movComputationTypeE, this.Y1, boltMenuItemEntity.getData().getRestaurant().mId);
        }
        this.J6 = strG0;
        this.I6 = iS;
        if (StringsKt.T(strG0)) {
            return;
        }
        if (iS == 0) {
            linkedHashMap.remove(strG0);
        } else {
            linkedHashMap.put(strG0, Integer.valueOf(iS));
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.facets.a
    public final void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
        String str2 = this.Y1;
        String str3 = this.t3;
        String str4 = this.u3;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str5 = this.D4;
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str5, str3);
        str2.getClass();
        o6(new in.swiggy.android.feature.collection.navigation.w(eVar, view, map, str, new AnalyticsData(str2, null, defpackage.w.m(str4, "~", str3), "impression-image-card-item", "click-image-card-item", null, null, mapC, 98, null), new CollectionFragmentViewModel$onPopupFacetSelected$1(3, this, k0.class, "onFacetItemClicked", "onFacetItemClicked(Ljava/lang/String;Ljava/util/HashMap;Z)V", 0), function1));
        com.facebook.appevents.internal.e.P(this.f2, "collection_facet_tool_tip_shown", Boolean.TRUE);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void Q5(String str) {
        in.swiggy.android.apputils.usecase.a aVar = this.r4;
        if (aVar == null) {
            Intrinsics.l("deeplinkAnalyticsUsecase");
            throw null;
        }
        String queryParameter = this.t3;
        if (queryParameter == null) {
            queryParameter = "";
        }
        String str2 = this.Y1;
        str2.getClass();
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameterNames().contains("collection_id")) {
            queryParameter = uri.getQueryParameter("collection_id");
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f30405a;
        String str3 = queryParameter == null ? "" : queryParameter;
        Uri uri2 = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str4 : queryParameterNames) {
            String queryParameter2 = uri2.getQueryParameter(str4);
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            linkedHashMap.put(str4, queryParameter2);
        }
        if (!linkedHashMap.containsKey("collection_id") && queryParameter != null && queryParameter.length() != 0) {
            linkedHashMap.put("collection_id", queryParameter);
        }
        if (!linkedHashMap.containsKey("is_external_link")) {
            linkedHashMap.put("is_external_link", String.valueOf(in.swiggy.android.apputils.g0.e(str)));
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMap);
        strC.getClass();
        aVar.f30405a.a(aVar2.q(str2, "deeplink_analytics", str3, "", strC));
    }

    public final ObservableBoolean Q6() {
        return this.n6;
    }

    public void Q7() {
        this.q7 = false;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public void R5() {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t(this.Y1, "impression-collection-expanded", this.t3, 9999);
        cVarT.getClass();
        b4().p(cVarT);
    }

    public final in.swiggy.android.discovery.usecases.u1 R6() {
        return (in.swiggy.android.discovery.usecases.u1) this.h7.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    public final void R7(boolean z) {
        if (this.V6) {
            z = true;
        } else if (this.Z6 == HeaderAppearance.HEADERLESS_DARK_ICONS) {
            z = false;
        } else if (s7()) {
            z = true;
        } else if (this.o4 == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        o6(new in.swiggy.android.feature.collection.navigation.t(z));
    }

    public final ObservableInt S6() {
        return this.F6;
    }

    public final void S7(boolean z) {
        this.E7 = z;
    }

    public final ObservableInt T6() {
        return this.H6;
    }

    public final boolean T7() {
        return e7().f() && !this.V6 && k7() && !this.D3;
    }

    public final Function0 U6() {
        return this.N6;
    }

    public final void U7(String str) {
        in.swiggy.android.mvvm.services.k kVar = this.r5;
        if (kVar == null) {
            Intrinsics.l("resourcesServices");
            throw null;
        }
        this.A6.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.collection.navigation.x(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(kVar.f(in.swiggy.android.menu.d.warning_filled), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 3000L, false, (in.swiggy.android.dls.a) null, 84), true)));
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.facets.a
    public final void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        HashMap map2;
        HashMap map3;
        HashMap map4;
        map.getClass();
        B4();
        K7();
        if (this.g6.b) {
            this.t6 = true;
            this.F7.f(true);
            L7();
        }
        boolean z3 = this.Y4;
        ObservableField observableField = this.S5;
        if (z3) {
            c8((String) observableField.b, null);
        } else {
            c8((String) observableField.b, f4().getString(in.swiggy.android.commonapp.m.items_loading));
        }
        X7(this);
        if (str != null && !StringsKt.T(str)) {
            this.W5 = str;
        }
        ObservableField observableField2 = this.P2;
        in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) observableField2.b;
        HashMap map5 = eVar != null ? eVar.Z : null;
        if (map5 != null) {
            for (Map.Entry entry : map5.entrySet()) {
                HashMap map6 = this.X5;
                if (Intrinsics.e(map6 != null ? Boolean.valueOf(map6.containsKey(entry.getKey())) : null, Boolean.TRUE) && (map4 = this.X5) != null) {
                }
                this.Y5.put(entry.getKey(), entry.getValue());
            }
        }
        in.swiggy.android.discovery.viewmodels.e eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.b;
        if (eVar2 != null && (map3 = eVar2.Z) != null) {
            map3.clear();
        }
        HashMap map7 = this.X5;
        if (map7 == null || map7.isEmpty()) {
            this.X5 = n6(map);
        } else {
            HashMap mapN6 = n6(map);
            if (mapN6 != null && (map2 = this.X5) != null) {
                map2.putAll(mapN6);
            }
        }
        int i2 = this.P5;
        ObservableArrayList observableArrayList = this.Z;
        if (i2 < observableArrayList.size()) {
            k6(this.P5, observableArrayList.size());
            boolean zU4 = u4();
            int i3 = this.P5;
            if (zU4) {
                i3++;
            }
            j4.r(observableArrayList, i3);
        }
        in.swiggy.android.feature.search.facets.u uVar = new in.swiggy.android.feature.search.facets.u(f4().m(in.swiggy.android.commonsui.ui.g.dimen_14dp), !u4(), false, false, s7() ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 44);
        this.L5.f(uVar);
        observableArrayList.add(uVar);
        c7().l(this.P5, !u4());
        this.a6 = this.U2.b == 0;
        this.Z5 = !n7();
        this.o6 = true;
        this.N5.f(0);
        if (this.O5 && this.a6) {
            this.Q5 = this.P5;
            int iIndexOf = observableArrayList.indexOf(uVar);
            if (this.P5 <= this.e6) {
                O5(iIndexOf, 0);
            }
        }
        B7();
    }

    public SharedPreferences V6() {
        return this.b5;
    }

    public final boolean V7() {
        Bundle bundle = this.f57508a;
        boolean zContainsKey = bundle != null ? bundle.containsKey("animationType") : false;
        Bundle bundle2 = this.f57508a;
        return zContainsKey && Intrinsics.e(bundle2 != null ? bundle2.getString("animationType") : null, "pocketHero");
    }

    public boolean W6() {
        return this.q7;
    }

    public final void W7(ThemeType themeType) {
        if (e7().f()) {
            this.C5 = themeType;
            x6().c(new in.swiggy.android.feature.collection.titleBar.models.a((String) this.S5.b, this.T5, Intrinsics.e(this.m3.b, Boolean.TRUE), this.C5, s7() ? ThemeType.GOURMET_DARK : ThemeType.LIGHT, this.J, this.g6.b));
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.menucommons.intefaces.a
    public final void X(long j2, CalendarData calendarData) {
        o6(new in.swiggy.android.feature.collection.navigation.g(j2, this.Y1, calendarData));
    }

    public final boolean X6() {
        return (this.I5.b || this.K5.b || y6().f48237c.b || this.J5.b) ? false : true;
    }

    public final ObservableBoolean Y6() {
        return this.u7;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0286  */
    /* JADX WARN: Code duplicated, block: B:189:0x03be  */
    /* JADX WARN: Code duplicated, block: B:191:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:193:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:195:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:199:0x0411  */
    /* JADX WARN: Code duplicated, block: B:200:0x0413  */
    /* JADX WARN: Code duplicated, block: B:203:0x041e  */
    /* JADX WARN: Code duplicated, block: B:205:0x0433  */
    /* JADX WARN: Code duplicated, block: B:206:0x043e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0442 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x0471  */
    /* JADX WARN: Code duplicated, block: B:223:0x047b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0508  */
    /* JADX WARN: Code duplicated, block: B:517:0x09df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:518:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:522:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:524:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:526:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:537:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:539:0x0a3e  */
    /* JADX WARN: Code duplicated, block: B:540:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:542:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:615:0x0a52 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0a50 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Z5(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) throws JSONException {
        ObservableArrayList observableArrayList;
        boolean z;
        boolean z2;
        int iNextIndex;
        in.swiggy.android.tejas.feature.home.model.g gVar;
        in.swiggy.android.floatingcta.g gVarC6;
        ArrayList arrayList;
        int i2;
        int i3;
        in.swiggy.android.mvvm.base.a aVar;
        in.swiggy.android.floatingcta.f fVar;
        in.swiggy.android.floatingcta.kit.a aVar2;
        IScrollAnchor iScrollAnchor;
        String anchorName;
        int iNextIndex2;
        int iNextIndex3;
        List listF;
        Object next;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarI0;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar;
        List listB;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c cVarA;
        List listA;
        in.swiggy.android.clusterwidget.k kVar;
        int i4;
        boolean z3;
        Map<String, String> metaData;
        Bundle bundle;
        Object next2;
        Object next3;
        in.swiggy.matchhours_kit.state.f fVar2;
        this.g5 = coil3.network.g.T(lVar, this.g5, v7());
        ObservableBoolean observableBoolean = this.Q;
        observableBoolean.f(false);
        this.P.setValue(Boolean.FALSE);
        q4();
        u0 u0VarY6 = y6();
        boolean zS7 = s7();
        if (u0VarY6.f48236a || zS7) {
            u0VarY6.b.f(false);
            u0VarY6.f48237c.f(false);
        }
        int i5 = 1;
        if (s7()) {
            String str = this.V4;
            if (str != null && str.length() != 0) {
                this.m3.f(Boolean.TRUE);
                X7(this);
                in.swiggy.android.services.h hVar = this.T2;
                if (hVar != null) {
                    hVar.k(in.swiggy.android.commonsui.ui.h.ic_search_dark);
                }
            }
            in.swiggy.android.services.h hVar2 = this.T2;
            if (hVar2 != null) {
                Toolbar toolbar = hVar2.f64394a;
                if (toolbar instanceof SwiggyToolbar) {
                    ((SwiggyToolbar) toolbar).C(false, true);
                }
                hVar2.a();
                if (toolbar instanceof SwiggyToolbar) {
                    ((SwiggyToolbar) toolbar).setNavigationUpButtonIconAppearance(in.swiggy.android.commonsui.ui.o.DefaultBackButtonIconAppearanceWhite);
                }
                hVar2.j();
                hVar2.l(ThemeType.DARK);
                hVar2.g(TextStyleV2.BODY1_NEUTRAL_MEDIUM);
                hVar2.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            }
        }
        in.swiggy.android.clusterwidget.k kVarV5 = v5(apiSource, lVar);
        in.swiggy.android.tejas.feature.home.model.m mVarG = lVar.g();
        in.swiggy.android.pagination.d dVar = this.c0;
        if (mVarG != null) {
            List listI = lVar.i();
            in.swiggy.android.discovery.helpers.c cVarP4 = p4();
            cVarP4.getClass();
            dVar.d(mVarG, listI, !cVarP4.g(apiSource));
        }
        Map<String, String> map = null;
        if (this.C0) {
            ObservableBoolean observableBoolean2 = this.L3;
            observableBoolean2.f(true);
            observableBoolean2.b();
            this.c1 = 0;
            E4(lVar.f());
            List listF2 = lVar.f();
            if (listF2 != null && !listF2.isEmpty()) {
                z5(listF2);
                in.swiggy.matchhours.viewmodel.b bVarE5 = e5();
                if (((Boolean) bVarE5.f85342l.invoke(in.swiggy.matchhours.utils.g.f85316a)).booleanValue()) {
                    in.swiggy.matchhours.state.a aVar3 = bVarE5.s;
                    if (Intrinsics.e((aVar3 == null || (fVar2 = ((in.swiggy.matchhours.state.b) aVar3).f85141a) == null) ? null : Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.u(fVar2)), Boolean.TRUE)) {
                        bVarE5.p(true);
                    }
                }
                List list = listF2;
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!(((HomeConfig) next2) instanceof ContextualTrigger));
                if ((next2 instanceof ContextualTrigger ? (ContextualTrigger) next2 : null) == null) {
                    O4().init();
                    O4().f();
                }
                e5().f(listF2, false);
                e5().k();
                in.swiggy.matchhours.domain.d dVarI5 = i5();
                c0 c0Var = new c0(this, i5);
                MutableLiveData mutableLiveData = dVarI5.b;
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (!(((HomeConfig) next3) instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b));
                in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar2 = next3 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b ? (in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b) next3 : null;
                dVarI5.f85131a.b(bVar2 != null);
                EventTriggerCtaConfigModel$EventTriggerCtaType eventTriggerCtaConfigModel$EventTriggerCtaTypeH = bVar2 != null ? bVar2.h() : null;
                int i6 = eventTriggerCtaConfigModel$EventTriggerCtaTypeH == null ? -1 : in.swiggy.matchhours.domain.c.f85130a[eventTriggerCtaConfigModel$EventTriggerCtaTypeH.ordinal()];
                if (i6 == 1) {
                    dVarI5.f85133d = c0Var;
                    mutableLiveData.setValue(bVar2);
                } else if (i6 != 2) {
                    mutableLiveData.setValue(null);
                    dVarI5.f85133d = null;
                } else {
                    mutableLiveData.setValue(bVar2);
                    dVarI5.f85133d = null;
                }
            }
        }
        d5().w(lVar, p7(), p4().i(apiSource, lVar));
        ApiSource apiSource2 = ApiSource.Others;
        ObservableBoolean observableBoolean3 = this.q6;
        if (apiSource == apiSource2 && e7().f()) {
            boolean z4 = this.g6.b;
            boolean z5 = (z4 && observableBoolean3.b) || !z4;
            if (this.d6.b == 0 && z5 && !this.V6 && k7()) {
                x6().g();
            }
        }
        Iterator it3 = lVar.i().iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            observableArrayList = this.Z;
            if (!zHasNext) {
                break;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it3.next();
            this.c1 += i5;
            Bundle bundle2 = this.f57508a;
            String string = (bundle2 == null || bundle2.containsKey("animationType") != i5 || (bundle = this.f57508a) == null) ? map : bundle.getString("animationType");
            RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
            if ((contextMetadata != null ? contextMetadata.getMetaData() : map) == null) {
                listingCardEntity.setContextMetadata(new RequestContextMetadata("null", null, new LinkedHashMap(), null, 8, null));
            }
            RequestContextMetadata contextMetadata2 = listingCardEntity.getContextMetadata();
            Iterator it4 = it3;
            HashMap map2 = this.g7;
            if (contextMetadata2 == null || (metaData = contextMetadata2.getMetaData()) == null) {
                observableArrayList = observableArrayList;
            } else {
                String str2 = this.t3;
                if (str2 != null) {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        metaData.put("collection_id", str2);
                    }
                }
                metaData.put("filter_state", map2.isEmpty() ? "0" : "1");
                metaData.put("filter_applied", R6().b());
                metaData.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
            }
            HashMap mapP = ((listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) && this.W6) ? androidx.compose.ui.unit.a.p("is_gifting_page", "true") : null;
            Object obj = n5().get();
            obj.getClass();
            in.swiggy.android.viewmodelfactoryutils.l lVar2 = (in.swiggy.android.viewmodelfactoryutils.l) obj;
            int i7 = this.c1;
            HashMap map3 = mapP;
            BusinessLine businessLine = this.Y6;
            HashMap map4 = new HashMap();
            if (string != 0 && string.length() != 0) {
                map4.put("animationType", string);
            }
            map4.put("filter_state", map2.isEmpty() ? "0" : "1");
            map4.put("filter_applied", R6().b());
            map4.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
            v vVar = this.v6 ? new v(this, 7) : null;
            HashMap map5 = this.z6;
            in.swiggy.android.mvvm.base.a aVarC = lVar2.c(i7, listingCardEntity, observableArrayList, map5, businessLine, vVar, map4);
            ObservableArrayList observableArrayList2 = observableArrayList;
            if (aVarC == null) {
                Object obj2 = o5().get();
                obj2.getClass();
                aVarC = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj2, this.c1, listingCardEntity, map3, null, null, null, 56);
            }
            if (aVarC != null && (aVarC instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.j)) {
                ((in.swiggy.android.widget.rxcards.viewmodels.rdg.j) aVarC).A = this.t3;
            }
            if (aVarC != null) {
                boolean z6 = u4() && apiSource == ApiSource.Filters;
                if (aVarC instanceof in.swiggy.android.widget.primaryfilters.b) {
                    int size = observableArrayList2.size();
                    int i8 = this.G5;
                    if (i8 < 0 || i8 >= size || !(observableArrayList2.get(i8) instanceof in.swiggy.android.widget.primaryfilters.b)) {
                        if (aVarC instanceof in.swiggy.android.clusterwidget.k) {
                            kVar = (in.swiggy.android.clusterwidget.k) aVarC;
                            if (kVarV5 == null) {
                                Object obj3 = o5().get();
                                obj3.getClass();
                                in.swiggy.android.listingkit.widgets.c cVar = (in.swiggy.android.listingkit.widgets.c) obj3;
                                Object obj4 = n5().get();
                                obj4.getClass();
                                in.swiggy.android.clusterwidget.k.I0(kVar, cVar, (in.swiggy.android.viewmodelfactoryutils.l) obj4, map5, (HashMap) this.L2.getF87262a(), null, 112);
                                if (this.D3 && observableArrayList2.isEmpty()) {
                                    this.W2.f(8);
                                    this.b7.f(8);
                                    if (this.D3) {
                                        i4 = 0;
                                    } else {
                                        i4 = 8;
                                    }
                                    this.V2.f(i4);
                                    if (!this.J) {
                                        E5();
                                    }
                                    this.g3.f(false);
                                    this.Y4 = true;
                                    h4(new in.swiggy.android.feature.landing.navigation.s(true));
                                }
                                z3 = true;
                            } else {
                                p4().k(kVar);
                                z3 = false;
                            }
                        } else if (!(aVarC instanceof in.swiggy.android.discovery.viewmodels.e) && z6 && (CollectionsKt.W(this.P5, observableArrayList2) instanceof in.swiggy.android.discovery.viewmodels.e) && p7()) {
                            T t = observableArrayList2.get(this.P5);
                            in.swiggy.android.discovery.viewmodels.e eVar2 = t instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) t : null;
                            if (eVar2 != null) {
                                ((in.swiggy.android.discovery.viewmodels.e) aVarC).O(eVar2);
                            }
                            observableArrayList2.set(this.P5, aVarC);
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        p4().e(aVarC, apiSource);
                        if (z3) {
                            observableArrayList2.add(aVarC);
                            W5(aVarC);
                            h5().a(aVarC, listingCardEntity);
                        }
                    } else {
                        T t2 = observableArrayList2.get(this.G5);
                        t2.getClass();
                        if (((in.swiggy.android.widget.primaryfilters.b) t2).q) {
                            if (this.C0) {
                                T t3 = observableArrayList2.get(this.G5);
                                t3.getClass();
                                ((in.swiggy.android.widget.primaryfilters.b) t3).P0(((in.swiggy.android.widget.primaryfilters.b) aVarC).F, true, false);
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                        } else if (aVarC instanceof in.swiggy.android.clusterwidget.k) {
                            kVar = (in.swiggy.android.clusterwidget.k) aVarC;
                            if (kVarV5 == null) {
                                Object obj5 = o5().get();
                                obj5.getClass();
                                in.swiggy.android.listingkit.widgets.c cVar2 = (in.swiggy.android.listingkit.widgets.c) obj5;
                                Object obj6 = n5().get();
                                obj6.getClass();
                                in.swiggy.android.clusterwidget.k.I0(kVar, cVar2, (in.swiggy.android.viewmodelfactoryutils.l) obj6, map5, (HashMap) this.L2.getF87262a(), null, 112);
                                if (this.D3) {
                                    this.W2.f(8);
                                    this.b7.f(8);
                                    if (this.D3) {
                                        i4 = 0;
                                    } else {
                                        i4 = 8;
                                    }
                                    this.V2.f(i4);
                                    if (!this.J) {
                                        E5();
                                    }
                                    this.g3.f(false);
                                    this.Y4 = true;
                                    h4(new in.swiggy.android.feature.landing.navigation.s(true));
                                }
                                z3 = true;
                            } else {
                                p4().k(kVar);
                                z3 = false;
                            }
                        } else {
                            if (!(aVarC instanceof in.swiggy.android.discovery.viewmodels.e)) {
                            }
                            z3 = true;
                        }
                        p4().e(aVarC, apiSource);
                        if (z3) {
                            observableArrayList2.add(aVarC);
                            W5(aVarC);
                            h5().a(aVarC, listingCardEntity);
                        }
                    }
                } else {
                    if (aVarC instanceof in.swiggy.android.clusterwidget.k) {
                        kVar = (in.swiggy.android.clusterwidget.k) aVarC;
                        if (kVarV5 == null) {
                            Object obj7 = o5().get();
                            obj7.getClass();
                            in.swiggy.android.listingkit.widgets.c cVar3 = (in.swiggy.android.listingkit.widgets.c) obj7;
                            Object obj8 = n5().get();
                            obj8.getClass();
                            in.swiggy.android.clusterwidget.k.I0(kVar, cVar3, (in.swiggy.android.viewmodelfactoryutils.l) obj8, map5, (HashMap) this.L2.getF87262a(), null, 112);
                            if (this.D3) {
                                this.W2.f(8);
                                this.b7.f(8);
                                if (this.D3) {
                                    i4 = 0;
                                } else {
                                    i4 = 8;
                                }
                                this.V2.f(i4);
                                if (!this.J) {
                                    E5();
                                }
                                this.g3.f(false);
                                this.Y4 = true;
                                h4(new in.swiggy.android.feature.landing.navigation.s(true));
                            }
                            z3 = true;
                        } else {
                            p4().k(kVar);
                            z3 = false;
                        }
                    } else {
                        if (!(aVarC instanceof in.swiggy.android.discovery.viewmodels.e)) {
                        }
                        z3 = true;
                    }
                    p4().e(aVarC, apiSource);
                    if (z3) {
                        observableArrayList2.add(aVarC);
                        W5(aVarC);
                        h5().a(aVarC, listingCardEntity);
                    }
                }
            }
            r5(listingCardEntity);
            List listF3 = lVar.f();
            if (this.C0 && !p7() && !this.Y4 && (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                if (listF3 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj9 : listF3) {
                        if (obj9 instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                            arrayList2.add(obj9);
                        }
                    }
                    in.swiggy.android.tejas.feature.home.transformers.g gVar2 = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList2);
                    if (gVar2 == null || (listB = gVar2.b()) == null) {
                        bVar = null;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj10 : listB) {
                            if (obj10 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                                arrayList3.add(obj10);
                            }
                        }
                        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a aVar4 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) CollectionsKt.firstOrNull(arrayList3);
                        if (aVar4 == null || (cVarA = aVar4.a()) == null || (listA = cVarA.a()) == null) {
                            bVar = null;
                        } else {
                            bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b) CollectionsKt.firstOrNull(listA);
                        }
                    }
                } else {
                    bVar = null;
                }
                in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeTypeM = bVar != null ? bVar.m() : null;
                ThemeType themeType = (bVar != null ? bVar.p() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK ? ThemeType.DARK : ThemeType.LIGHT;
                boolean z7 = (themeTypeM == null ? -1 : f0.f48046a[themeTypeM.ordinal()]) != 1;
                this.u6 = z7;
                R7(z7);
                ObservableInt observableInt = this.H6;
                ObservableInt observableInt2 = this.G6;
                if (z7) {
                    observableInt2.f(in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg);
                    observableInt.f(in.swiggy.android.commonsui.ui.h.ic_search_button_with_bg);
                } else {
                    observableInt2.f(in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg);
                    observableInt.f(in.swiggy.android.commonsui.ui.h.ic_search_button_with_ligth_bg);
                }
                W7(themeType);
            }
            if (aVarC instanceof in.swiggy.android.widget.primaryfilters.b) {
                in.swiggy.android.widget.primaryfilters.b bVar3 = (in.swiggy.android.widget.primaryfilters.b) aVarC;
                this.j7 = bVar3.o;
                Iterator it5 = bVar3.f76408a.a().c().iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) next).p());
                if (next != null) {
                    boolean z8 = this.G5 == -1;
                    if (bVar3.K0()) {
                        R6().f42982e = true;
                        if (map2.isEmpty() && (eVarI0 = bVar3.I0()) != null) {
                            map2.put(eVarI0.g(), kotlin.collections.a0.l(new in.swiggy.android.tejas.feature.restaurant.model.g(eVarI0.j())));
                        }
                        if (z8) {
                            Iterator<T> it6 = observableArrayList2.iterator();
                            int i9 = 0;
                            while (true) {
                                if (!it6.hasNext()) {
                                    i9 = -1;
                                    break;
                                } else if (((in.swiggy.android.mvvm.base.a) it6.next()) == aVarC) {
                                    break;
                                } else {
                                    i9++;
                                }
                            }
                            this.G5 = i9;
                        }
                    }
                    if (z8) {
                        y yVar = new y(this, bVar3, 0);
                        if (bVar3.u) {
                            yVar.invoke();
                        } else {
                            bVar3.v = yVar;
                        }
                    }
                }
            }
            it3 = it4;
            kVarV5 = kVarV5;
            i5 = 1;
            map = null;
        }
        List listI2 = lVar.i();
        if (!(listI2 instanceof Collection) || !listI2.isEmpty()) {
            Iterator it7 = listI2.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    z = false;
                    break;
                }
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) it7.next();
                if ((listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) || (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            ObservableBoolean observableBoolean4 = c7().r;
            observableBoolean4.f(true);
            observableBoolean4.b();
        }
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        if (k0Var != null) {
            k0Var.C2 = this.b2;
        }
        boolean zV7 = v7();
        ObservableBoolean observableBoolean5 = this.H5;
        if (zV7) {
            observableBoolean5.f(true);
            z2 = false;
            if (k0Var != null) {
                k0Var.b0(false, false);
            }
        } else {
            z2 = false;
            if (k0Var != null) {
                k0Var.b0(true, true);
            }
        }
        in.swiggy.android.searchresults.e.b(observableArrayList, f4(), null, new in.swiggy.android.commonapp.navigator.d(z2), 4);
        this.d7.f(this.x7);
        this.S4.f(this.C0);
        boolean zE = Intrinsics.e(this.r6, "POP_ITEM_COLLECTION_LANDING");
        if (this.D3) {
            Iterator<T> it8 = observableArrayList.iterator();
            int i10 = 0;
            while (true) {
                if (!it8.hasNext()) {
                    i10 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it8.next()) instanceof in.swiggy.android.dish.dishviewmodels.u) {
                    break;
                } else {
                    i10++;
                }
            }
            boolean z9 = i10 != -1;
            Iterator<T> it9 = observableArrayList.iterator();
            int i11 = 0;
            while (true) {
                if (!it9.hasNext()) {
                    i11 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it9.next()) instanceof in.swiggy.android.widget.rxcards.kit.contracts.c) {
                    break;
                } else {
                    i11++;
                }
            }
            observableBoolean5.f(v7() || !(z9 || (i11 != -1) || zE));
        }
        in.swiggy.android.pagination.d.e(this.c0, (!this.E3 || this.V6 || zE) ? false : true, null, 0, null, null, false, 0, 0, s7() ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark : 0, 254);
        this.a6 = false;
        if (com.facebook.appevents.j.C(Boolean.valueOf(dVar.f61614k)) && observableArrayList.isEmpty()) {
            s5(eVar, apiSource);
            in.swiggy.android.logging.listing.a aVarL4 = l4();
            boolean z10 = this.C0;
            String str3 = dVar.f61615l;
            String str4 = this.t3;
            if (str4 == null) {
                str4 = "";
            }
            aVarL4.a(z10, eVar, str3, str4);
        } else {
            in.swiggy.android.discovery.helpers.c cVarP5 = p4();
            cVarP5.getClass();
            if (cVarP5.g(apiSource)) {
                M7();
                this.c4.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                ObservableBoolean observableBoolean6 = this.e2;
                observableBoolean6.f(false);
                observableBoolean6.b();
                this.F7.f(true);
                observableBoolean3.f(true);
                observableBoolean3.b();
                L7();
            }
        }
        List listF4 = lVar.f();
        if ((listF4 != null ? listF4.size() : 0) > 0 && ((listF = lVar.f()) == null || !listF.isEmpty())) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new CollectionFragmentViewModel$showBottomContextualTriggerView$1(listF, this, null), 3);
        }
        boolean z11 = this.W6;
        boolean z12 = this.O5;
        ObservableInt observableInt3 = this.U2;
        ObservableBoolean observableBoolean7 = this.J5;
        if (z11) {
            if (z12 && this.R5 == 0 && !m6()) {
                ListIterator<T> listIterator = observableArrayList.listIterator(observableArrayList.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                            iNextIndex3 = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex3 = -1;
                        break;
                    }
                }
                if (iNextIndex3 > -1) {
                    observableArrayList.remove(iNextIndex3);
                }
                String string2 = f4().getString(in.swiggy.android.searchcommons.l.gifting_search_empty_state_title);
                String string3 = f4().getString(in.swiggy.android.searchresults.m.gifting_search_empty_state_description);
                Lazy lazy = this.Q6;
                in.swiggy.android.searchcommons.error.b bVar4 = (in.swiggy.android.searchcommons.error.b) lazy.getF87262a();
                int i12 = in.swiggy.android.searchcommons.i.gifting_empty_error_image;
                bVar4.getClass();
                string2.getClass();
                string3.getClass();
                bVar4.f63496a.f(string2);
                bVar4.b.f(string3);
                bVar4.f63497c.f(Integer.valueOf(i12));
                in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
                String str5 = this.Z1;
                str5.getClass();
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("error-title", string2).putOpt("error-description", string3).putOpt("error-type", "empty-response").putOpt("referrer", str5);
                jSONObjectPutOpt.getClass();
                aVarB4.a(aVarB4.s("gifting-plp", "impression-error-card", "-", 9999, in.swiggy.android.network.interceptors.v.q(jSONObjectPutOpt), null));
                observableBoolean7.f(this.W6);
                observableArrayList.add((in.swiggy.android.searchcommons.error.b) lazy.getF87262a());
                observableInt3.f(8);
            }
        } else if (z12 && this.R5 == 0 && !m6()) {
            ListIterator<T> listIterator2 = observableArrayList.listIterator(observableArrayList.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    if (((in.swiggy.android.mvvm.base.a) listIterator2.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                        iNextIndex = listIterator2.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            if (iNextIndex > -1) {
                observableArrayList.remove(iNextIndex);
            }
            in.swiggy.android.mvvm.services.k kVarF4 = f4();
            int i13 = in.swiggy.android.commonapp.k.item_quantity;
            int i14 = this.R5;
            c8((String) this.S5.b, kVarF4.g(new Object[]{Integer.valueOf(i14)}, i13, i14));
            X7(this);
            observableArrayList.add(a7());
            observableInt3.f(8);
        }
        if (!((Boolean) this.z7.getF87262a()).booleanValue()) {
            Iterator<T> it10 = observableArrayList.iterator();
            int i15 = 0;
            while (true) {
                if (!it10.hasNext()) {
                    i15 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it10.next()) instanceof in.swiggy.android.widget.primaryfilters.b) {
                    break;
                } else {
                    i15++;
                }
            }
            if (i15 != -1 && lVar.e() && !m6()) {
                ListIterator<T> listIterator3 = observableArrayList.listIterator(observableArrayList.size());
                while (true) {
                    if (listIterator3.hasPrevious()) {
                        if (((in.swiggy.android.mvvm.base.a) listIterator3.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                            iNextIndex2 = listIterator3.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex2 = -1;
                        break;
                    }
                }
                if (iNextIndex2 > -1) {
                    observableArrayList.remove(iNextIndex2);
                    observableArrayList.add(a7());
                    O5(iNextIndex2, 0);
                }
            }
        }
        j7();
        if (this.R5 <= 2) {
            c7().j();
        }
        List listF5 = lVar.f();
        if (listF5 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj11 : listF5) {
                if (obj11 instanceof in.swiggy.android.tejas.feature.home.model.g) {
                    arrayList4.add(obj11);
                }
            }
            gVar = (in.swiggy.android.tejas.feature.home.model.g) CollectionsKt.firstOrNull(arrayList4);
        } else {
            gVar = null;
        }
        boolean z13 = this.p5;
        if (z13 || gVar != null) {
            if (z13) {
                gVarC6 = C6();
                if (gVarC6 != null) {
                    if (gVar != null) {
                        gVarC6.c(gVar);
                    }
                    gVarC6.z = true;
                    gVarC6.e();
                    observableArrayList.getClass();
                    arrayList = new ArrayList();
                    i2 = 0;
                    for (Object obj12 : observableArrayList) {
                        i3 = i2 + 1;
                        if (i2 >= 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        aVar = (in.swiggy.android.mvvm.base.a) obj12;
                        if (aVar instanceof IScrollAnchor) {
                            iScrollAnchor = (IScrollAnchor) aVar;
                            if (CollectionsKt.N(in.swiggy.android.floatingcta.g.I, iScrollAnchor.getBehaviourType()) || (anchorName = iScrollAnchor.getAnchorName()) == null) {
                                fVar = null;
                            } else {
                                if (anchorName.length() <= 0) {
                                    anchorName = null;
                                }
                                if (anchorName == null) {
                                    fVar = null;
                                } else {
                                    fVar = new in.swiggy.android.floatingcta.f(iScrollAnchor.getScrollAnchorId(), anchorName, iScrollAnchor.getAnchorItemCount());
                                }
                            }
                        } else {
                            fVar = null;
                        }
                        if (fVar != null) {
                            aVar2 = new in.swiggy.android.floatingcta.kit.a(i2, fVar.f50729c, fVar.b, fVar.f50728a);
                        } else {
                            aVar2 = null;
                        }
                        if (aVar2 != null) {
                            arrayList.add(aVar2);
                        }
                        i2 = i3;
                    }
                    gVarC6.a(arrayList);
                }
            } else {
                dagger.a aVar5 = this.k5;
                if (aVar5 == null) {
                    Intrinsics.l("optionalFloatingCtaUseCase");
                    throw null;
                }
                Object obj13 = aVar5.get();
                obj13.getClass();
                if (in.swiggy.android.instamart_widgets.di.b.R((Optional) obj13) != null) {
                    this.p5 = true;
                    in.swiggy.android.floatingcta.kit.b bVarA6 = A6();
                    if (bVarA6 != null) {
                        bVarA6.i(this.n5, this.o5);
                    }
                    in.swiggy.android.floatingcta.g gVarC7 = C6();
                    if (gVarC7 != null) {
                        gVarC7.B = new b0(this, 0);
                        gVarC7.C = new v(this, 15);
                        gVarC7.D = new v(this, 16);
                    }
                    Function0 function0 = this.q5;
                    if (function0 != null) {
                        ((CollectionFloatingCtaCoordinator$bind$4) function0).invoke();
                    }
                    gVarC6 = C6();
                    if (gVarC6 != null) {
                        if (gVar != null) {
                            gVarC6.c(gVar);
                        }
                        gVarC6.z = true;
                        gVarC6.e();
                        observableArrayList.getClass();
                        arrayList = new ArrayList();
                        i2 = 0;
                        while (r3.hasNext()) {
                            i3 = i2 + 1;
                            if (i2 >= 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            aVar = (in.swiggy.android.mvvm.base.a) obj12;
                            if (aVar instanceof IScrollAnchor) {
                                iScrollAnchor = (IScrollAnchor) aVar;
                                if (CollectionsKt.N(in.swiggy.android.floatingcta.g.I, iScrollAnchor.getBehaviourType())) {
                                    fVar = null;
                                } else {
                                    fVar = null;
                                }
                            } else {
                                fVar = null;
                            }
                            if (fVar != null) {
                                aVar2 = new in.swiggy.android.floatingcta.kit.a(i2, fVar.f50729c, fVar.b, fVar.f50728a);
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                arrayList.add(aVar2);
                            }
                            i2 = i3;
                        }
                        gVarC6.a(arrayList);
                    }
                }
            }
        }
        if (this.E6 && !observableBoolean.b && !this.I5.b && !this.K5.b && !observableBoolean7.b && !this.X6.b && !y6().f48237c.b) {
            this.E6 = false;
            in.swiggy.android.partialcart.i iVar = r6().f61694h;
            if (iVar.c() && !in.swiggy.android.partialcart.i.d(iVar.b())) {
                iVar.e();
            }
        }
        D5();
    }

    public final ObservableBoolean Z6() {
        return this.f7;
    }

    public final void Z7(String str, boolean z) throws JSONException {
        String str2 = this.t3;
        String str3 = str2 == null ? "" : str2;
        JSONObject jSONObject = new JSONObject();
        String str4 = this.c6;
        jSONObject.put("entry_shown", str4 != null ? str4 : "");
        in.swiggy.android.analytics.gtm.c cVarF = b4().f(9999, this.Y1, str, str3, a1.o(jSONObject, jSONObject, "collection_id", str3));
        if (z) {
            b4().a(cVarF);
        } else {
            b4().d(cVarF);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final in.swiggy.android.feature.landing.decoration.a a5() {
        return this.A7;
    }

    public final void a6() throws JSONException {
        w0 w0Var = this.y6;
        if (w0Var == null) {
            return;
        }
        this.y6 = null;
        Z5(w0Var.f48268a, w0Var.b, w0Var.f48269c);
    }

    public final in.swiggy.android.feature.landing.viewmodel.m0 a7() {
        in.swiggy.android.feature.landing.viewmodel.m0 m0Var = new in.swiggy.android.feature.landing.viewmodel.m0();
        m0Var.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.foodcommons.d.sort_facets_no_results), f4().getString(in.swiggy.android.commonapp.m.no_results_title), f4().getString(in.swiggy.android.commonapp.m.no_results_description), null, null);
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        String str = this.Y1;
        String str2 = this.D4;
        boolean zIsEmpty = this.g7.isEmpty();
        String strB = R6().b();
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("filter_state", zIsEmpty ? "0" : "1");
        linkedHashMap.put("filter_applied", strB);
        linkedHashMap.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
        linkedHashMap.putAll(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, str2, null, 2));
        aVarB4.a(aVarB4.v(9999, str, "impression-empty-rx-list-error", "-", linkedHashMap));
        return m0Var;
    }

    public final void a8(com.swiggy.gandalf.widgets.v2.ThemeType themeType) {
        boolean zE = Intrinsics.e(themeType, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE);
        ObservableInt observableInt = this.H6;
        ObservableInt observableInt2 = this.G6;
        if (zE) {
            observableInt2.f(in.swiggy.android.commonsui.ui.h.ic_back_button_with_light_bg);
            observableInt.f(in.swiggy.android.commonsui.ui.h.ic_search_button_with_ligth_bg);
        } else {
            observableInt2.f(in.swiggy.android.commonsui.ui.h.ic_back_button_with_bg);
            observableInt.f(in.swiggy.android.commonsui.ui.h.ic_search_button_with_bg);
        }
    }

    public final void b6(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) throws JSONException {
        CollectionFtueConfig collectionFtueConfig;
        List listF;
        this.V = false;
        if (this.C0 && this.w6 == null && (listF = lVar.f()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.b) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.tejas.feature.home.model.pageconfig.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.b) CollectionsKt.firstOrNull(arrayList);
            if (bVar != null) {
                String strE = bVar.getLottieUrl();
                if (StringsKt.T(strE)) {
                    strE = null;
                }
                String strC = bVar.getCtaAssetId();
                if (StringsKt.T(strC)) {
                    strC = null;
                }
                int iD = bVar.getFtueMaxFrequency();
                Integer numValueOf = Integer.valueOf(iD);
                if (iD <= 0) {
                    numValueOf = null;
                }
                String strB = bVar.getBackgroundColor();
                this.w6 = new CollectionFtueConfig(strE, strC, StringsKt.T(strB) ? null : strB, numValueOf);
            }
        }
        w0 w0Var = this.y6;
        boolean z = this.C0;
        if (w0Var != null) {
            if (z && this.c0.f61615l == null) {
                this.y6 = new w0(lVar, eVar, apiSource);
                return;
            }
            return;
        }
        if (!z || !c6()) {
            Z5(lVar, eVar, apiSource);
            return;
        }
        this.y6 = new w0(lVar, eVar, apiSource);
        this.Q.f(false);
        this.P.setValue(Boolean.FALSE);
        this.M.f(false);
        this.N.f(false);
        if (c6() && (collectionFtueConfig = this.w6) != null) {
            String str = this.t3;
            if (str == null) {
                str = "";
            }
            String strConcat = "ftue_".concat(str);
            int iIntValue = Integer.valueOf(V6().getInt(strConcat, 0)).intValue();
            this.x6 = true;
            o6(new in.swiggy.android.feature.collection.navigation.r(collectionFtueConfig, new com.moengage.pushbase.internal.r(this, strConcat, iIntValue), new v(this, 11), new v(this, 12), new CollectionFragmentViewModel$maybePlayCollectionFtue$4(0, this, k0.class, "applyPendingListingAfterFtue", "applyPendingListingAfterFtue()V", 0)));
        }
    }

    public final in.swiggy.android.repositories.listing.d b7() {
        in.swiggy.android.repositories.listing.d dVar = this.h5;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("sortFilterContext");
        throw null;
    }

    public final void b8(boolean z) {
        Object next;
        Iterator<T> it = this.Z.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d));
        in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = next instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d ? (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) next : null;
        if (dVar != null) {
            dVar.A.f(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0037  */
    public final boolean c6() {
        CollectionFtueConfig collectionFtueConfig;
        String str;
        String str2;
        boolean z;
        if (!this.x6 && (collectionFtueConfig = this.w6) != null) {
            Integer num = collectionFtueConfig.f47999c;
            String str3 = collectionFtueConfig.f47998a;
            if ((str3 == null || StringsKt.T(str3)) && (((str = collectionFtueConfig.b) == null || StringsKt.T(str)) && ((str2 = collectionFtueConfig.f48000d) == null || StringsKt.T(str2)))) {
                if ((num != null ? num.intValue() : 0) > 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = true;
            }
            if (z) {
                int iIntValue = num != null ? num.intValue() : 0;
                SharedPreferences sharedPreferencesV6 = V6();
                String str4 = this.t3;
                if (str4 == null) {
                    str4 = "";
                }
                int iIntValue2 = Integer.valueOf(sharedPreferencesV6.getInt("ftue_".concat(str4), 0)).intValue();
                if (iIntValue == 0 || iIntValue2 < iIntValue) {
                    return true;
                }
            }
        }
        return false;
    }

    public final in.swiggy.android.discovery.pageviewmodels.i0 c7() {
        return (in.swiggy.android.discovery.pageviewmodels.i0) this.n7.getF87262a();
    }

    public final void c8(String str, String str2) {
        if (str == null || str.length() == 0) {
            String str3 = this.c6;
            str = (str3 == null || str3.length() == 0) ? "" : this.c6;
        }
        ObservableField observableField = this.S5;
        observableField.f(str);
        this.T5 = str2;
        U5((String) observableField.b, str2);
    }

    public final void d6() {
        for (in.swiggy.android.mvvm.base.a aVar : this.Z) {
            in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = aVar instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d ? (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) aVar : null;
            if (dVar != null) {
                dVar.Z.f(false);
            }
        }
    }

    public final ObservableField d7() {
        return this.m6;
    }

    public final void e6(int i2, LinearLayoutManager linearLayoutManager) {
        View viewC;
        View viewC2;
        if (this.U2.b != 0) {
            l7();
            return;
        }
        int i3 = this.R2;
        ObservableInt observableInt = this.O2;
        ObservableInt observableInt2 = this.M5;
        if (i3 != -1) {
            int iK5 = k5();
            int top = (linearLayoutManager == null || (viewC2 = linearLayoutManager.C(this.R2)) == null) ? -1 : viewC2.getTop();
            if (this.R2 <= i2) {
                observableInt.f(8);
                observableInt2.f(0);
                return;
            } else if (top > iK5 || top == -1) {
                l7();
                return;
            } else {
                observableInt.f(8);
                observableInt2.f(0);
                return;
            }
        }
        int i4 = this.f6;
        if (i4 == -1) {
            l7();
            return;
        }
        int iK6 = k5();
        int top2 = (linearLayoutManager == null || (viewC = linearLayoutManager.C(i4)) == null) ? -1 : viewC.getTop();
        if (i4 <= i2) {
            observableInt.f(0);
            observableInt2.f(8);
        } else if (top2 > iK6 || top2 == -1) {
            l7();
        } else {
            observableInt.f(0);
            observableInt2.f(8);
        }
    }

    public final in.swiggy.android.dochatbot.databinding.b e7() {
        in.swiggy.android.dochatbot.databinding.b bVar = this.v5;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("titleBarFeatureFlagProvider");
        throw null;
    }

    public final void f6() {
        try {
            kotlin.k kVar = Result.b;
            M4().clearAllFoodCarts(MroCartScope.PREORDER.getScopeValue());
            com.facebook.appevents.internal.e.P(V6(), "is_custom_flow_cart", Boolean.FALSE);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    public final int f7() {
        return (f4().m(in.swiggy.android.commonsui.ui.g.dimen_56dp) + this.f3.b) * (-1);
    }

    public final void g6() {
        this.g7.clear();
        this.X5 = null;
        this.W5 = null;
        this.Y5.clear();
        R6().a();
    }

    public final ObservableInt g7() {
        return this.b7;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final v1 h5() {
        in.swiggy.android.mxn.renderer.b bVar = this.A2;
        if (bVar == null) {
            Intrinsics.l("landingRenderer");
            throw null;
        }
        dagger.b bVar2 = this.u2;
        if (bVar2 == null) {
            Intrinsics.l("orchestratorProviderMembersInjector");
            throw null;
        }
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        String str = null;
        PageType.PAGE_TYPE_COLLECTION page_type_collection = PageType.PAGE_TYPE_COLLECTION.INSTANCE;
        if (s7()) {
            str = "gourmet_dark";
        }
        return new v1(bVar, bVar2, viewModelScope, page_type_collection, str);
    }

    public final void h6() {
        for (in.swiggy.android.mvvm.base.a aVar : this.Z) {
            in.swiggy.android.widget.rxcards.kit.contracts.d dVar = aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.d ? (in.swiggy.android.widget.rxcards.kit.contracts.d) aVar : null;
            if (dVar != null) {
                ((in.swiggy.android.widget.rxcards.viewmodels.e) dVar).I2.f(true);
            }
        }
    }

    public final c0 h7() {
        return this.I7;
    }

    public final void i6() {
        in.swiggy.android.mvvm.base.a aVar;
        int i2 = this.G5;
        if (i2 < 0 || (aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, this.Z)) == null || !(aVar instanceof in.swiggy.android.widget.primaryfilters.b)) {
            return;
        }
        in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) aVar;
        bVar.M.removeCallbacksAndMessages(null);
        bVar.y = null;
        Iterator it = bVar.F.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.widget.primaryfilters.internal.a) it.next()).getClass();
        }
        Iterator it2 = bVar.G.iterator();
        while (it2.hasNext()) {
            ((in.swiggy.android.widget.primaryfilters.internal.a) it2.next()).getClass();
        }
        EmptyList emptyList = EmptyList.f87280a;
        bVar.F = emptyList;
        bVar.G = emptyList;
    }

    public final void i7(in.swiggy.android.listingkit.actions.c cVar, Function0 function0) {
        if (!(cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.a)) {
            function0.invoke();
            return;
        }
        in.swiggy.android.discovery.usecases.w0 w0Var = (in.swiggy.android.discovery.usecases.w0) this.m7.getF87262a();
        in.swiggy.android.widgetitem.dishfirst.kit.actions.a aVar = (in.swiggy.android.widgetitem.dishfirst.kit.actions.a) cVar;
        MenuItemV2Entity menuItemV2Entity = aVar.f79488a;
        boolean zG = w0Var.g(aVar);
        function0.invoke();
        Double dF = menuItemV2Entity.getData().getRestaurant().f();
        MovComputationType movComputationTypeE = menuItemV2Entity.getData().getRestaurant().e();
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        if (k0Var != null) {
            movComputationTypeE.getClass();
            k0Var.g(zG, dF, movComputationTypeE, this.Y1, menuItemV2Entity.getData().getRestaurant().mId);
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        String str;
        boolean zE;
        super.init();
        in.swiggy.android.utils.toolargetool.d.h(R6().f42984g, this.c4);
        Q4().f31291a.f(((in.swiggy.android.commons.utils.contextservice.b) V3()).u().z().intValue());
        Q4().b.f(Q4().f31291a.b + 64);
        this.a7.f(!this.W6);
        boolean zV7 = V7();
        ObservableFloat observableFloat = this.l6;
        if (zV7) {
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            observableFloat.f(1.0f);
        }
        if (this.D3) {
            str = "landing-page-";
        } else if (this.T6) {
            str = CTAData.TYPE_FAVORITES;
        } else if (this.U6) {
            str = "collection-hidden";
        } else {
            str = this.W6 ? "gifting-plp" : "collection";
        }
        this.Y1 = str;
        boolean z = this.V6;
        in.swiggy.android.mvvm.aarch.g gVar = this.C6;
        if (z) {
            y6().getClass();
            this.O6.f(-16777216);
            gVar.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.collection.navigation.s(f4().a(in.swiggy.android.commonapp.e.black))));
        }
        String str2 = this.Y1;
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        if (str2 != null && !StringsKt.T(str2) && k0Var != null) {
            k0Var.v2 = str2;
        }
        String str3 = this.i6;
        if (str3 != null && !StringsKt.T(str3)) {
            this.Y1 = defpackage.w.m(this.Y1, "-", str3);
        }
        String str4 = this.t3;
        if (str4 != null && !StringsKt.T(str4) && k0Var != null) {
            k0Var.u2 = str4;
        }
        boolean zE2 = Intrinsics.e(this.u3, "layout_VALUE_MEALS");
        HashMap map = this.z6;
        if (zE2 || Intrinsics.e(this.u3, "layout_VALUE_MEALS_CUISINE")) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_COLLECTION_AF_MEALS);
        } else if (Intrinsics.e(this.v3, "ITEM_COLLECTION")) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), this.W6 ? WidgetVariant.VARIANT_GIFTING_ITEM_COLLECTION : WidgetVariant.VARIANT_ITEM_COLLECTION);
        } else if (Intrinsics.e(this.v3, "MEAL_COLLECTION")) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_MEAL_COLLECTION);
        } else {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_COLLECTION);
        }
        map.put(kotlin.jvm.internal.q.a(FilterUiType.class), u4() ? WidgetVariant.VARIANT_NEW_FILTERS : WidgetVariant.DEFAULT);
        map.put(kotlin.jvm.internal.q.a(RestaurantEntity.class), WidgetVariant.VARIANT_BIG_CARD);
        if (this.D3) {
            map.put(kotlin.jvm.internal.q.a(getClass()), WidgetVariant.VARIANT_LANDING);
        }
        if (s7()) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class), WidgetVariant.VARIANT_GOURMET_DARK);
        }
        gVar.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.collection.navigation.i(new c0(this, 5))));
        if (V7()) {
            Bundle bundle = this.f57508a;
            if (bundle != null ? bundle.containsKey("animationType") : false) {
                Bundle bundle2 = this.f57508a;
                zE = Intrinsics.e(bundle2 != null ? bundle2.getString("animationType") : null, "pocketHero");
            } else {
                zE = false;
            }
            this.n6.f(zE);
        }
        O4().e(e5());
        Bundle bundle3 = this.f57508a;
        String string = bundle3 != null ? bundle3.getString("launchReferrer") : null;
        if (string == null) {
            string = "";
        }
        Q5(string);
        if (this.W6) {
            ((in.swiggy.android.discovery.gifting.f) E6().get()).e(ViewModelKt.getViewModelScope(this));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new CollectionFragmentViewModel$listenToGiftingCartUpdates$1(this, null), 3);
        }
        if (k0Var != null) {
            k0Var.U1 = X4();
        }
        FlowContext flowContextX4 = X4();
        if (Intrinsics.e(flowContextX4 != null ? flowContextX4.getType() : null, CTAData.TYPE_PREORDER) && this.Y6 == BusinessLine.Food) {
            try {
                kotlin.k kVar = Result.b;
                com.facebook.appevents.internal.e.P(V6(), "is_custom_flow_cart", Boolean.TRUE);
                M4().clearAllFoodCarts(MroCartScope.PREORDER.getScopeValue());
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        this.f7.f(true);
        if (v7()) {
            this.H5.f(true);
            if (k0Var != null) {
                k0Var.b0(false, false);
            }
            if (this.w5 == null || this.x5 == null) {
                return;
            }
            this.E6 = !in.swiggy.android.partialcart.i.d(r6().f61694h.b());
            in.swiggy.android.partialcart.m.l(r6(), 1);
        }
    }

    public final void j6() {
        this.N5.f(8);
        boolean z = this.O5;
        ObservableArrayList observableArrayList = this.Z;
        if (z && x7() && this.P5 < observableArrayList.size()) {
            k6(this.P5, observableArrayList.size());
            j4.r(observableArrayList, this.P5);
        } else {
            if (!x7() || this.F5 + 1 >= observableArrayList.size() || b7().f62804e) {
                return;
            }
            j4.r(observableArrayList, this.F5 + 1);
        }
    }

    public final void j7() {
        if (this.C0) {
            if (!this.O5 || !p7() || !c7().i()) {
                if (!this.g7.isEmpty() && R6().b) {
                    O5(this.G5, Math.abs(f7()) + 1);
                    return;
                } else {
                    if (p7()) {
                        return;
                    }
                    O5(0, Math.abs(f7()));
                    return;
                }
            }
            if (c7().o.size() > 1) {
                O5(this.P5, Math.abs(f7()) + f4().m(in.swiggy.android.commonsui.ui.g.dimen_105dp));
            } else if (c7().e()) {
                O5(this.P5, Math.abs(f7()));
            }
        }
    }

    public final void k6(int i2, int i3) {
        Iterable iterableSubList = this.Z.subList(i2, i3);
        iterableSubList.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableSubList) {
            if (obj instanceof in.swiggy.swiggy.mxn_kit.interfaces.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.swiggy.mxn_kit.interfaces.b) it.next()).onDestroy();
        }
    }

    public final boolean k7() {
        return this.Z6 != HeaderAppearance.HEADERLESS_DARK_ICONS;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.feature.landing.viewmodel.f
    public in.swiggy.android.logging.listing.a l4() {
        return this.d5;
    }

    public final void l6() {
        in.swiggy.android.floatingcta.g gVarC6 = C6();
        if (gVarC6 != null) {
            gVarC6.b();
        }
    }

    public final void l7() {
        this.O2.f(8);
        this.M5.f(8);
    }

    @Override // in.swiggy.android.menucommons.intefaces.a
    public final void m3(List list) {
        o6(new in.swiggy.android.feature.collection.navigation.p(list));
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public String m5() {
        return this.e5;
    }

    public final boolean m6() {
        if (((Boolean) this.z7.getF87262a()).booleanValue()) {
            return false;
        }
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.Z;
        if (observableArrayList != null && observableArrayList.isEmpty()) {
            return false;
        }
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            if ((aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) || (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.j) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) || (aVar instanceof in.swiggy.android.mxn.gifting.grid.viewmodel.items.b)) {
                return true;
            }
        }
        return false;
    }

    public final void m7() {
        if (this.D6.isInitialized()) {
            r6().f61693g.c();
        }
    }

    public final HashMap n6(HashMap map) {
        map.getClass();
        if (map.isEmpty()) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((String) entry.getKey(), CollectionsKt.E0((List) entry.getValue()));
        }
        return map2;
    }

    public final boolean n7() {
        HashMap map = this.X5;
        if (map == null) {
            return false;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Collection) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void o6(in.swiggy.android.feature.collection.navigation.a0 a0Var) {
        this.A6.setValue(new in.swiggy.android.commons.utils.l(a0Var));
    }

    public final ObservableBoolean o7() {
        return this.p6;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.feature.landing.viewmodel.f, androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (this.D6.isInitialized()) {
            r6().m();
        }
        x6().cancel();
        super.onCleared();
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public void onDestroy() {
        super.onDestroy();
        i6();
        k6(0, this.Z.size());
        O4().e(null);
        LambdaSubscriber lambdaSubscriber = this.E5;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        in.swiggy.android.feature.collection.usecase.d.b = null;
        in.swiggy.android.feature.collection.usecase.d.f48247a = false;
    }

    public final boolean p7() {
        return !this.g7.isEmpty() || x7();
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void q5(in.swiggy.android.tejas.feature.listing.collection.model.g gVar) {
        gVar.getClass();
        o6(new in.swiggy.android.feature.collection.navigation.f(gVar, new q(1, this, gVar)));
    }

    public final in.swiggy.android.commonsui.utils.a q6() {
        return this.t7;
    }

    public final boolean q7() {
        in.swiggy.android.floatingcta.g gVarC6 = C6();
        return gVarC6 != null && ((Boolean) gVarC6.f50734f.getValue()).booleanValue();
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.facets.a
    public final void r(List list, View view, HashMap map, boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
        String str = this.Y1;
        String str2 = this.t3;
        String str3 = this.u3;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str4 = this.D4;
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str4, str2);
        str.getClass();
        o6(new in.swiggy.android.feature.collection.navigation.y(list, view, map, new AnalyticsData(str, null, defpackage.w.m(str3, "~", str2), "impression-image-card-item", "click-image-card-item", null, null, mapC, 98, null), new CollectionFragmentViewModel$onSortFilterClicked$1(2, this, k0.class, "onSortItemClicked", "onSortItemClicked(Lin/swiggy/android/tejas/feature/listing/facets/model/SortItem;Ljava/util/HashMap;)V", 0)));
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public final void r4(ScreenName screenName) {
        String string;
        screenName.getClass();
        Bundle bundle = this.f57508a;
        Integer numValueOf = null;
        this.V6 = Intrinsics.e(bundle != null ? bundle.getString("pageType") : null, "explore_page");
        Bundle bundle2 = this.f57508a;
        boolean zE = Intrinsics.e(bundle2 != null ? bundle2.getString("pageType") : null, "GIFTING");
        this.W6 = zE;
        this.H5.f(zE || v7());
        if (this.W6) {
            screenName = ScreenName.GIFTING;
        }
        if (!this.V6) {
            super.r4(screenName);
            return;
        }
        u0 u0VarY6 = y6();
        Bundle bundle3 = this.f57508a;
        if (bundle3 != null && (string = bundle3.getString("numOfSnapItems")) != null) {
            numValueOf = Integer.valueOf(com.facebook.appevents.j.S(2, string));
        }
        u0VarY6.f48236a = true;
        u0VarY6.f48238d.f(numValueOf != null ? numValueOf.intValue() : 2);
        u0VarY6.f48239e.f(2);
        u0VarY6.b.f(true);
        u0VarY6.f48237c.f(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public void r5(ListingCardEntity listingCardEntity) {
        String placeholder;
        SearchBarItem data;
        SearchBarItem data2;
        CTA cta;
        int i2;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.b;
        ObservableField observableField = this.m3;
        ObservableField observableField2 = this.S2;
        String link = null;
        link = null;
        link = null;
        if (z) {
            this.Y4 = true;
            this.M6 = true;
            this.l3 = true;
            if (!this.D3) {
                observableField2.f(fValueOf);
            }
            in.swiggy.android.tejas.feature.restaurant.model.b bVar = (in.swiggy.android.tejas.feature.restaurant.model.b) listingCardEntity;
            NavBarConfig navBarConfigE = bVar.a().e();
            this.r7 = navBarConfigE;
            R7(u7(navBarConfigE));
            c8(bVar.a().f(), null);
            NavBarConfig navBarConfig = this.r7;
            a8(navBarConfig != null ? navBarConfig.getTheme() : null);
            W7(Y7(this.r7));
        } else {
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                ObservableArrayList observableArrayList = this.Z;
                Iterator<T> it = observableArrayList.iterator();
                int i3 = 0;
                while (true) {
                    i2 = -1;
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                        break;
                    } else {
                        i3++;
                    }
                }
                this.P5 = i3;
                if (i3 != -1) {
                    T t = observableArrayList.get(i3);
                    t.getClass();
                    this.P2.f((in.swiggy.android.discovery.viewmodels.e) t);
                }
                this.O5 = this.P5 > -1;
                Iterator<T> it2 = observableArrayList.iterator();
                int i4 = 0;
                while (it2.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                }
                this.P5 = i2;
                this.R2 = i2;
                int iC = ((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity).a().c();
                this.R5 = iC;
                if (iC == 0) {
                    c7().q.f(false);
                    c7().o.clear();
                }
                in.swiggy.android.mvvm.services.k kVarF4 = f4();
                int i5 = in.swiggy.android.commonapp.k.item_quantity;
                int i6 = this.R5;
                String strG = kVarF4.g(new Object[]{Integer.valueOf(i6)}, i5, i6);
                if (!this.Y4 || this.M6) {
                    c8((String) this.S5.b, strG);
                    X7(this);
                }
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) {
                this.Y4 = true;
                this.l3 = true;
                this.V2.f(this.D3 ? 0 : 8);
                if (this.D3) {
                    this.b7.f(8);
                }
                if (!this.D3) {
                    observableField2.f(fValueOf);
                }
                if (!this.J) {
                    E5();
                }
                in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity;
                Object data3 = aVar.a().getData();
                in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c cVar = data3 instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c ? (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data3 : null;
                NavBarConfig navBarConfigA = cVar != null ? cVar.a() : null;
                this.r7 = navBarConfigA;
                R7(u7(navBarConfigA));
                in.swiggy.android.services.h hVar = this.T2;
                if (hVar != null) {
                    hVar.e(new io.reactivex.functions.a() { // from class: in.swiggy.android.feature.collection.d0
                        @Override // io.reactivex.functions.a
                        public final void run() {
                            this.f48042a.Z4.invoke();
                        }
                    });
                }
                c8(this.c6, null);
                W7(Y7(this.r7));
                if (aVar.a().getData() instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) {
                    Object data4 = aVar.a().getData();
                    data4.getClass();
                    a8(((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data4).a().getTheme());
                    Object data5 = aVar.a().getData();
                    data5.getClass();
                    SearchBarEntity searchBarEntityB = ((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data5).b();
                    if (searchBarEntityB != null && (data2 = searchBarEntityB.getData()) != null && (cta = data2.getCta()) != null) {
                        link = cta.getLink();
                    }
                    this.V4 = link;
                    this.W4 = this.i6;
                    if (searchBarEntityB == null || (data = searchBarEntityB.getData()) == null || (placeholder = data.getPlaceholder()) == null) {
                        placeholder = "";
                    }
                    this.X4 = placeholder;
                    String str = this.V4;
                    if (str != null && str.length() != 0) {
                        observableField.f(Boolean.TRUE);
                        boolean zS7 = s7();
                        in.swiggy.android.services.h hVar2 = this.T2;
                        if (zS7) {
                            if (hVar2 != null) {
                                hVar2.k(in.swiggy.android.commonsui.ui.h.ic_search_dark);
                            }
                        } else if (hVar2 != null) {
                            hVar2.k(in.swiggy.android.commonsui.ui.h.ic_scrolled_search);
                        }
                    }
                    Object data6 = aVar.a().getData();
                    data6.getClass();
                    W7(Y7(((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data6).a()));
                }
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.collection.model.h) {
                S5(((in.swiggy.android.tejas.feature.listing.collection.model.h) listingCardEntity).a());
            } else {
                super.r5(listingCardEntity);
            }
        }
        F4();
        if (Intrinsics.e(this.v3, "MEAL_COLLECTION")) {
            observableField.f(Boolean.TRUE);
            in.swiggy.android.services.h hVar3 = this.T2;
            if (hVar3 != null) {
                hVar3.k(in.swiggy.android.commonsui.ui.h.ic_scrolled_search);
            }
            in.swiggy.android.services.h hVar4 = this.T2;
            if (hVar4 != null) {
                hVar4.e(new io.reactivex.functions.a() { // from class: in.swiggy.android.feature.collection.d0
                    @Override // io.reactivex.functions.a
                    public final void run() {
                        this.f48042a.Z4.invoke();
                    }
                });
            }
        }
    }

    public final in.swiggy.android.partialcart.m r6() {
        return (in.swiggy.android.partialcart.m) this.D6.getF87262a();
    }

    public final boolean r7() {
        return this.W6;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final void s5(in.swiggy.koordinates.core.e eVar, ApiSource apiSource) throws JSONException {
        eVar.getClass();
        apiSource.getClass();
        this.I5.f(this.T6);
        this.U2.f(8);
        l7();
        this.K5.f(this.U6);
        B4();
        if (this.T6) {
            y4(apiSource);
            String string = f4().getString(in.swiggy.android.commonapp.m.no_results_found_favourites_title);
            String string2 = f4().getString(in.swiggy.android.commonapp.m.no_results_found_favourites_message);
            this.W.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.favorites_empty_screen), string, string2, null, null);
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            String str = this.Y1;
            String str2 = this.Z1;
            str.getClass();
            str2.getClass();
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("error-title", string).putOpt("error-description", string2).putOpt("error-type", "empty-response").putOpt("referrer", str2);
            jSONObjectPutOpt.getClass();
            aVarB4.a(aVarB4.s(str, "impression-error-card", "-", 9999, in.swiggy.android.network.interceptors.v.q(jSONObjectPutOpt), null));
        } else if (this.U6) {
            this.X6.f(true);
        } else if (this.V6) {
            y6().c(s7());
        } else {
            super.s5(eVar, apiSource);
        }
        if (this.o4 != null) {
            return;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final in.swiggy.android.partialcart.m s6() {
        return r6();
    }

    public final boolean s7() {
        String str = this.B3;
        return str != null && str.equalsIgnoreCase("gourmet_dark");
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void t3(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.A6.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.feature.collection.navigation.x(gVar, false)));
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0328  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public void t5(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) throws JSONException {
        Long lValueOf;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarF;
        String strB;
        List listB;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c cVarA;
        List listA;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar;
        Object next;
        int i2;
        Object next2;
        eVar.getClass();
        apiSource.getClass();
        if (!this.S6) {
            in.swiggy.android.tejas.feature.deferredaction.e eVar2 = in.swiggy.android.tejas.feature.deferredaction.e.INSTANCE;
            String str = this.Z1;
            eVar2.getClass();
            in.swiggy.android.tejas.feature.deferredaction.d dVarA = in.swiggy.android.tejas.feature.deferredaction.e.a(str);
            if (dVarA instanceof in.swiggy.android.tejas.feature.deferredaction.a) {
                MealEntity mealEntityP6 = p6(lVar, ((in.swiggy.android.tejas.feature.deferredaction.a) dVarA).b());
                if (mealEntityP6 != null) {
                    mealEntityP6.setDeferredAction(dVarA);
                    this.S6 = true;
                }
            } else if (dVarA instanceof in.swiggy.android.tejas.feature.deferredaction.c) {
                MealEntity mealEntityP7 = p6(lVar, ((in.swiggy.android.tejas.feature.deferredaction.c) dVarA).b());
                if (mealEntityP7 != null) {
                    mealEntityP7.setDeferredAction(dVarA);
                    this.S6 = true;
                }
            } else if (dVarA != null) {
                androidx.work.impl.model.p.j();
                return;
            }
        }
        if (this.C0) {
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            if (in.swiggy.android.perfmetrics.h.a("collection") != null) {
                lValueOf = Long.valueOf(SystemClock.uptimeMillis());
            } else {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        this.f5 = lValueOf;
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        boolean z = false;
        if (!cVarP4.g(apiSource)) {
            this.e7 = false;
        }
        this.K.f(true);
        V5(lVar.h());
        if (this.D3) {
            y5();
        }
        List listI = lVar.i();
        listI.getClass();
        if (com.facebook.appevents.j.C(Boolean.valueOf(this.O5))) {
            Iterator it = listI.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!(((ListingCardEntity) next2) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
            this.O5 = next2 != null;
        }
        boolean z2 = this.O5;
        HashMap map = this.g7;
        in.swiggy.android.repositories.listing.b bVar3 = in.swiggy.android.repositories.listing.b.f62800a;
        ObservableInt observableInt = this.U2;
        in.swiggy.android.pagination.d dVar = this.c0;
        ObservableArrayList observableArrayList = this.Z;
        if (!z2) {
            b7().f62803d = lVar;
            b7().f62801a.onNext(bVar3);
            if (!b7().f62804e) {
                if (p7()) {
                    if (x7()) {
                        k6(this.F5 + 1, observableArrayList.size());
                        observableArrayList.subList(this.F5 + 1, observableArrayList.size()).clear();
                        c7().l(this.P5, false);
                    } else if (!map.isEmpty()) {
                        boolean zY7 = y7(this.G5);
                        int i3 = this.G5;
                        if (zY7) {
                            i3++;
                        }
                        if (i3 >= 0 && i3 <= observableArrayList.size()) {
                            k6(i3, observableArrayList.size());
                            observableArrayList.subList(i3, observableArrayList.size()).clear();
                        }
                        c7().l(this.G5, false);
                    }
                } else if (lVar.e() && this.C0) {
                    k6(0, observableArrayList.size());
                    observableArrayList.clear();
                }
                b6(lVar, eVar, apiSource);
            }
        } else if (b7().f62804e) {
            b7().f62803d = lVar;
            b7().f62801a.onNext(bVar3);
        } else {
            ObservableInt observableInt2 = this.N5;
            if (observableInt2.b == 0) {
                observableInt2.f(8);
            }
            c7().getClass();
            in.swiggy.android.discovery.helpers.c cVarP5 = p4();
            cVarP5.getClass();
            boolean zG = cVarP5.g(apiSource);
            if (p7() && dVar.f61615l == null) {
                if (x7() && observableArrayList.size() > 0 && (i2 = this.P5) > -1 && i2 < observableArrayList.size()) {
                    k6(this.P5, observableArrayList.size());
                    boolean zU4 = u4();
                    int i4 = this.P5;
                    if (zU4) {
                        i4++;
                    }
                    j4.r(observableArrayList, i4);
                } else if (!map.isEmpty()) {
                    boolean zY8 = y7(this.G5);
                    int i5 = this.G5;
                    if (zY8) {
                        i5++;
                    }
                    if (i5 >= 0 && i5 <= observableArrayList.size()) {
                        k6(i5, observableArrayList.size());
                        observableArrayList.subList(i5, observableArrayList.size()).clear();
                    }
                }
            } else if (dVar.f61615l == null && this.C0 && !zG) {
                k6(0, observableArrayList.size());
                observableArrayList.clear();
            }
            Iterator it2 = lVar.i().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
            ListingCardEntity listingCardEntity = (ListingCardEntity) next;
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                this.R5 = ((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity).a().c();
            }
            if ((!this.O5 || this.R5 <= 2) && !this.Y4) {
                observableInt.f(8);
                O5(0, 0);
            } else {
                j7();
            }
            b6(lVar, eVar, apiSource);
        }
        if (this.o6) {
            this.k6.f(true);
            this.o6 = false;
        }
        if (this.U6 && lVar.i().isEmpty()) {
            this.X6.f(true);
        }
        if (this.D3) {
            in.swiggy.android.searchresults.e.a(observableArrayList, f4(), ListingDecoratorEngineSource.LANDING, new in.swiggy.android.commonapp.navigator.d(z));
            if (com.facebook.appevents.j.C(Boolean.valueOf(dVar.f61614k)) && observableArrayList.isEmpty()) {
                s5(eVar, apiSource);
            } else {
                u5(apiSource);
            }
        }
        boolean z3 = this.D3;
        ObservableInt observableInt3 = this.F6;
        if (z3) {
            G4(lVar);
            observableInt3.f(this.g4.b);
        } else {
            List listF = lVar.f();
            if (this.C0 && !p7()) {
                if (listF != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listF) {
                        if (obj instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                            arrayList.add(obj);
                        }
                    }
                    in.swiggy.android.tejas.feature.home.transformers.g gVar = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList);
                    if (gVar == null || (listB = gVar.b()) == null) {
                        bVarF = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listB) {
                            if (obj2 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                                arrayList2.add(obj2);
                            }
                        }
                        in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a aVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) CollectionsKt.firstOrNull(arrayList2);
                        if (aVar == null || (cVarA = aVar.a()) == null || (listA = cVarA.a()) == null || (bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b) CollectionsKt.firstOrNull(listA)) == null) {
                            bVarF = null;
                        } else {
                            bVarF = bVar.f();
                        }
                    }
                } else {
                    bVarF = null;
                }
                in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a aVar2 = bVarF instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVarF : null;
                if (aVar2 != null && (strB = aVar2.b()) != null) {
                    observableInt3.f(com.facebook.appevents.internal.e.Q(strB, -1));
                } else if (Intrinsics.e(this.u3, "layout_VALUE_MEALS") || Intrinsics.e(this.u3, "layout_VALUE_MEALS_CUISINE")) {
                    observableInt3.f(Color.parseColor("#F2F3F3"));
                } else if (this.V6) {
                    y6().getClass();
                    observableInt3.f(-16777216);
                } else {
                    observableInt3.f(-1);
                }
            }
        }
        if (this.C0) {
            HashMap map2 = this.X5;
            String strZ = "";
            if (map2 != null) {
                Iterator it3 = map2.entrySet().iterator();
                while (it3.hasNext()) {
                    strZ = ((Object) strZ) + ((Map.Entry) it3.next()).getKey() + ",";
                }
                if (strZ.length() > 0) {
                    strZ = StringsKt.Z(strZ, ",");
                }
            }
            c4().n(this.t3, this.s3, strZ, this.g2);
        }
        if (W6() && com.facebook.appevents.f.b) {
            c4().k("IRCTC_CollectionPage", null);
            Q7();
            String str2 = this.Y1;
            in.swiggy.android.analytics.gtm.c cVarT = b4().t(str2.length() != 0 ? str2 : "collection", "irctc_collection_screen_view", this.t3, 9999);
            cVarT.getClass();
            b4().p(cVarT);
        }
        if (this.D3) {
            boolean zK7 = k7();
            ObservableInt observableInt4 = this.W2;
            if (!zK7) {
                observableInt4.f(8);
            } else {
                if (this.d6.b == 0 || observableInt.b == 0 || this.V2.b == 0 || this.l3) {
                    return;
                }
                observableInt4.f(0);
            }
        }
    }

    public final ObservableInt t6() {
        return this.G6;
    }

    public final boolean t7() {
        return this.U6;
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a u6() {
        return super.L4().getCart();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    public final boolean u7(NavBarConfig navBarConfig) {
        boolean z = false;
        if (!e7().f()) {
            if (!Intrinsics.e(navBarConfig != null ? navBarConfig.getTheme() : null, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE)) {
                z = true;
            }
        } else if (Y7(navBarConfig) == ThemeType.DARK) {
            z = true;
        }
        this.u6 = z;
        return z;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final in.swiggy.android.clusterwidget.k v5(ApiSource apiSource, in.swiggy.android.tejas.feature.listing.l lVar) {
        apiSource.getClass();
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        boolean zG = cVarP4.g(apiSource);
        if (zG) {
            h6();
            k6(0, this.Z.size());
        }
        in.swiggy.android.clusterwidget.k kVarV5 = super.v5(apiSource, lVar);
        if (zG) {
            this.G5 = -1;
            this.e7 = false;
        }
        return kVarV5;
    }

    public final MediatorLiveData v6() {
        return this.B6;
    }

    public final boolean v7() {
        return MroCartScope.INSTANCE.fromScopeValue(M5()) == MroCartScope.AIP;
    }

    public final String w6() {
        if (e7().f()) {
            return "sticky_container_collection_tag_for_toolbar";
        }
        String str = this.t3;
        return str == null ? "" : str;
    }

    public final ObservableBoolean w7() {
        return this.F7;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.c
    public void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
        Q4().d(str);
        g6();
        in.swiggy.android.feature.landing.viewmodel.f.A4(this, null, 3);
        kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.vegmode.e.f68133a;
        in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.d.f68132a);
        in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.f.f68137a);
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public void x4(in.swiggy.android.tejas.commons.error.s sVar, ApiSource apiSource) {
        sVar.getClass();
        apiSource.getClass();
        x6().f();
        j6();
        if (this.O5) {
            this.U2.f(8);
            super.x4(sVar, apiSource);
        } else {
            if (!b7().f62804e) {
                super.x4(sVar, apiSource);
            }
            b7().f62801a.onNext(new in.swiggy.android.repositories.listing.a(sVar));
        }
        if (this.o4 != null) {
            return;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final in.swiggy.android.feature.collection.titleBar.controller.g x6() {
        return (in.swiggy.android.feature.collection.titleBar.controller.g) this.D5.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    public final boolean x7() {
        in.swiggy.android.discovery.viewmodels.e eVar;
        boolean z;
        if (!n7()) {
            String str = this.W5;
            if ((str == null || (eVar = (in.swiggy.android.discovery.viewmodels.e) this.P2.b) == null) ? true : eVar.d2(str)) {
                ArrayList arrayList = b7().f62807h;
                arrayList.getClass();
                if (in.swiggy.android.mxn.feature.filters.a.h(arrayList)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z && !this.Z5) {
                return false;
            }
        }
        return true;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.f
    public void y4(ApiSource apiSource) {
        apiSource.getClass();
        x6().f();
        j6();
        ObservableArrayList observableArrayList = this.Z;
        if (observableArrayList == null || observableArrayList.isEmpty() || apiSource == ApiSource.PullToRefresh) {
            R7(false);
        }
        in.swiggy.android.discovery.helpers.c cVarP4 = p4();
        cVarP4.getClass();
        if (cVarP4.g(apiSource)) {
            in.swiggy.android.floatingcta.g gVarC6 = C6();
            if (gVarC6 != null) {
                gVarC6.z = true;
                gVarC6.e();
            }
            M7();
        }
        if (this.O5) {
            this.U2.f(8);
            super.y4(apiSource);
            y6().c(s7());
        } else {
            if (!b7().f62804e) {
                super.y4(apiSource);
                y6().c(s7());
            }
            b7().f62801a.onNext(new in.swiggy.android.repositories.listing.a(new in.swiggy.android.tejas.commons.error.r(3, null, null)));
        }
    }

    public final u0 y6() {
        return (u0) this.P6.getF87262a();
    }

    public final boolean y7(int i2) {
        in.swiggy.android.widget.primaryfilters.b bVar = null;
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.Z;
            if (i2 < observableArrayList.size()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2);
                if (aVar instanceof in.swiggy.android.widget.primaryfilters.b) {
                    bVar = (in.swiggy.android.widget.primaryfilters.b) aVar;
                }
            }
        }
        if (bVar != null) {
            return bVar.q;
        }
        return false;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.feature.landing.viewmodel.f
    public void z4(ApiSource apiSource, String str) {
        apiSource.getClass();
        in.swiggy.android.floatingcta.g gVarC6 = C6();
        if (gVarC6 != null) {
            gVarC6.z = false;
            gVarC6.e();
        }
        ObservableField observableField = this.m3;
        if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
            observableField.f(Boolean.FALSE);
            X7(this);
        }
        if (apiSource == ApiSource.PullToRefresh) {
            x6().a();
        }
        this.J5.f(false);
        this.Z5 = false;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.Z;
        Iterator<T> it = observableArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
            in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = aVar2 instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d ? (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) aVar2 : null;
            if (dVar != null) {
                dVar.onRelease();
            }
        }
        b7().f62804e = false;
        b7().e(new ArrayList());
        b7().d(new ArrayList());
        b7().b(new ArrayList());
        R6().a();
        super.z4(apiSource, str);
        if (this.V6) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.n(f4(), in.swiggy.android.commonsui.ui.g.dimen_56dp, this.e4);
        }
        if (this.V6 || s7()) {
            u0 u0VarY6 = y6();
            boolean zS7 = s7();
            if (u0VarY6.f48236a || zS7) {
                u0VarY6.f48237c.f(false);
                u0VarY6.b.f(true);
            }
        }
        this.i5.f57184c = null;
        i6();
        R6().b = false;
        R6().f42982e = false;
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u
    public final g1 z5(List list) {
        return kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new CollectionFragmentViewModel$initDynamicWidgetPopUp$1(list, this, null), 3);
    }

    public final ObservableBoolean z6() {
        return this.I5;
    }

    public final ObservableBoolean z7() {
        return this.a7;
    }
}

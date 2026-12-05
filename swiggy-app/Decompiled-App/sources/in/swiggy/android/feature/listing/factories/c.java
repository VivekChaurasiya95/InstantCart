package in.swiggy.android.feature.listing.factories;

import android.content.SharedPreferences;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.transition.o;
import com.facebook.appevents.j;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.landing.viewmodel.l;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.StylizedText;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_widgets.userpasswidget.g;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mxn.coloredChips.i;
import in.swiggy.android.mxn.feature.stackedwidget.h;
import in.swiggy.android.mxn.feature.stackedwidget.n;
import in.swiggy.android.mxn.grid.nativemxn.GridLiteMode;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.tejas.im.featuredproducts.data.FeaturedProductsEntity;
import in.swiggy.android.tejas.im.infoWidget.data.InfoWidgetEntity;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerEntity;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerWidgetType;
import in.swiggy.android.tejas.im.oos.data.OutOfStockEntity;
import in.swiggy.android.tejas.im.pdp.data.ActionCardEntity;
import in.swiggy.android.tejas.im.pdp.data.ImOffersEntity;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import in.swiggy.android.tejas.im.pdp.data.LoudCalloutEntity;
import in.swiggy.android.tejas.im.pdp.data.TabularCardEntity;
import in.swiggy.android.tejas.im.pdp.data.ViewType;
import in.swiggy.android.tejas.im.userpass.UserPassWidgetEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.c0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.viewmodelfactoryutils.e {
    public final Set A;
    public final Set B;
    public final Set C;
    public final Set D;
    public final Set E;
    public final Set F;
    public final Set G;
    public final Set H;
    public final Set I;
    public final Set J;
    public final Set K;
    public final dagger.a L;
    public final dagger.b M;
    public final dagger.b N;
    public final k O;
    public final in.swiggy.android.differentialapps.b P;
    public final in.swiggy.android.viewmodelfactoryutils.b Q;
    public final in.swiggy.android.commons.utils.a R;
    public final Set S;
    public final in.swiggy.android.instamart.alerts.b T;
    public final in.swiggy.android.listingkit.utils.k U;
    public final in.swiggy.android.listingkit.utils.f V;
    public d0 W;
    public ThemeCategories X;
    public final Lazy Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f49493a;
    public final Lazy a0;
    public final dagger.b b;
    public final Lazy b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.b f49494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.b f49495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f49498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f49500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f49501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f49502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f49504m;
    public final p n;
    public final SharedPreferences o;
    public final io.reactivex.internal.disposables.a p;
    public final String q;
    public final String r;
    public final dagger.b s;
    public final dagger.b t;
    public final dagger.b u;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b v;
    public final MutableLiveData w;
    public final IFeatureFlags x;
    public final dagger.b y;
    public final dagger.b z;

    public c(in.swiggy.android.listingkit.interfaces.e eVar, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.e eVar2, in.swiggy.android.mvvm.e eVar3, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.listingkit.interfaces.k kVar2, p pVar, SharedPreferences sharedPreferences, io.reactivex.internal.disposables.a aVar3, String str2, String str3, dagger.b bVar5, dagger.b bVar6, dagger.b bVar7, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8, MutableLiveData mutableLiveData, w wVar, in.swiggy.android.commonsui.utils.p pVar2, IFeatureFlags iFeatureFlags, dagger.b bVar9, dagger.b bVar10, Set set, Set set2, Set set3, Set set4, Set set5, Set set6, Set set7, Set set8, Set set9, Set set10, Set set11, dagger.a aVar4, dagger.b bVar11, dagger.b bVar12, k kVar3, in.swiggy.android.differentialapps.b bVar13, in.swiggy.android.viewmodelfactoryutils.b bVar14, in.swiggy.android.commons.utils.a aVar5, Set set12, in.swiggy.android.instamart.alerts.b bVar15, in.swiggy.android.listingkit.utils.k kVar4, in.swiggy.android.listingkit.utils.f fVar) {
        eVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        str.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        eVar2.getClass();
        eVar3.getClass();
        cVar.getClass();
        aVar2.getClass();
        kVar2.getClass();
        pVar.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        bVar5.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        mutableLiveData.getClass();
        iFeatureFlags.getClass();
        bVar9.getClass();
        bVar10.getClass();
        aVar4.getClass();
        bVar11.getClass();
        bVar12.getClass();
        kVar3.getClass();
        bVar13.getClass();
        aVar5.getClass();
        this.f49493a = eVar;
        this.b = bVar2;
        this.f49494c = bVar3;
        this.f49495d = bVar4;
        this.f49496e = str;
        this.f49497f = kVar;
        this.f49498g = dVar;
        this.f49499h = aVar;
        this.f49500i = eVar2;
        this.f49501j = eVar3;
        this.f49502k = cVar;
        this.f49503l = aVar2;
        this.f49504m = kVar2;
        this.n = pVar;
        this.o = sharedPreferences;
        this.p = aVar3;
        this.q = str2;
        this.r = str3;
        this.s = bVar5;
        this.t = bVar6;
        this.u = bVar7;
        this.v = bVar8;
        this.w = mutableLiveData;
        this.x = iFeatureFlags;
        this.y = bVar9;
        this.z = bVar10;
        this.A = set;
        this.B = set2;
        this.C = set3;
        this.D = set4;
        this.E = set5;
        this.F = set6;
        this.G = set7;
        this.H = set8;
        this.I = set9;
        this.J = set10;
        this.K = set11;
        this.L = aVar4;
        this.M = bVar11;
        this.N = bVar12;
        this.O = kVar3;
        this.P = bVar13;
        this.Q = bVar14;
        this.R = aVar5;
        this.S = set12;
        this.T = bVar15;
        this.U = kVar4;
        this.V = fVar;
        this.X = ThemeCategories.THEME_DEFAULT;
        final int i2 = 0;
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.listing.factories.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                boolean zO;
                int i3 = i2;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                boolean zBooleanValue = false;
                c cVar2 = this.b;
                switch (i3) {
                    case 0:
                        try {
                            String string = cVar2.o.getString("stacked_widget_config", "{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar5 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar6 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}", new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (h) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    case 1:
                        String value = cVar2.x.getValue("enable_grid_widget_lite");
                        if (value == null) {
                            value = "true";
                        }
                        zO = j.O(value, false);
                        break;
                    case 2:
                        String value2 = cVar2.x.getValue("enable_grid_widget_lite_food");
                        if (value2 != null) {
                            str4 = value2;
                        }
                        zO = j.O(str4, false);
                        break;
                    default:
                        String value3 = cVar2.x.getValue("enable_grid_widget_lite_dineout");
                        if (value3 != null) {
                            str4 = value3;
                        }
                        zO = j.O(str4, false);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i3 = 1;
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.listing.factories.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                boolean zO;
                int i4 = i3;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                boolean zBooleanValue = false;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        try {
                            String string = cVar2.o.getString("stacked_widget_config", "{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar5 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar6 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}", new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (h) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    case 1:
                        String value = cVar2.x.getValue("enable_grid_widget_lite");
                        if (value == null) {
                            value = "true";
                        }
                        zO = j.O(value, false);
                        break;
                    case 2:
                        String value2 = cVar2.x.getValue("enable_grid_widget_lite_food");
                        if (value2 != null) {
                            str4 = value2;
                        }
                        zO = j.O(str4, false);
                        break;
                    default:
                        String value3 = cVar2.x.getValue("enable_grid_widget_lite_dineout");
                        if (value3 != null) {
                            str4 = value3;
                        }
                        zO = j.O(str4, false);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i4 = 2;
        this.a0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.listing.factories.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                boolean zO;
                int i5 = i4;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                boolean zBooleanValue = false;
                c cVar2 = this.b;
                switch (i5) {
                    case 0:
                        try {
                            String string = cVar2.o.getString("stacked_widget_config", "{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar5 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar6 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}", new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (h) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    case 1:
                        String value = cVar2.x.getValue("enable_grid_widget_lite");
                        if (value == null) {
                            value = "true";
                        }
                        zO = j.O(value, false);
                        break;
                    case 2:
                        String value2 = cVar2.x.getValue("enable_grid_widget_lite_food");
                        if (value2 != null) {
                            str4 = value2;
                        }
                        zO = j.O(str4, false);
                        break;
                    default:
                        String value3 = cVar2.x.getValue("enable_grid_widget_lite_dineout");
                        if (value3 != null) {
                            str4 = value3;
                        }
                        zO = j.O(str4, false);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i5 = 3;
        this.b0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.listing.factories.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objB;
                Object failure;
                boolean zO;
                int i6 = i5;
                String str4 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                boolean zBooleanValue = false;
                c cVar2 = this.b;
                switch (i6) {
                    case 0:
                        try {
                            String string = cVar2.o.getString("stacked_widget_config", "{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}");
                            if (string != null && !StringsKt.T(string)) {
                                try {
                                    kotlin.k kVar5 = Result.b;
                                    failure = Boolean.valueOf(new JSONObject(string).length() > 0);
                                } catch (Throwable th) {
                                    kotlin.k kVar6 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                if (Result.a(failure) != null) {
                                    failure = Boolean.FALSE;
                                }
                                zBooleanValue = ((Boolean) failure).booleanValue();
                                break;
                            }
                            if (zBooleanValue) {
                                in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                                cVarT.getClass();
                                objB = cVarT.b(string, new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$2().getType());
                            } else {
                                in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                                cVarT2.getClass();
                                objB = cVarT2.b("{\"numOfSessionsForShimmerAnim\":10,\"numOfSessionsForShimmerAnimV2\":{\"key\":\"SWTabsShimmerV2\",\"value\":10},\"numOfSeqForShimmerAnim\":3}", new BannerViewModelFactory$stackedWidgetConfig_delegate$lambda$0$$inlined$getWpJsonConfig$1().getType());
                            }
                            return (h) objB;
                        } catch (Exception unused) {
                            return null;
                        }
                    case 1:
                        String value = cVar2.x.getValue("enable_grid_widget_lite");
                        if (value == null) {
                            value = "true";
                        }
                        zO = j.O(value, false);
                        break;
                    case 2:
                        String value2 = cVar2.x.getValue("enable_grid_widget_lite_food");
                        if (value2 != null) {
                            str4 = value2;
                        }
                        zO = j.O(str4, false);
                        break;
                    default:
                        String value3 = cVar2.x.getValue("enable_grid_widget_lite_dineout");
                        if (value3 != null) {
                            str4 = value3;
                        }
                        zO = j.O(str4, false);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(GridEntity.class), q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a.class), q.a(in.swiggy.android.tejas.feature.listing.faq.model.a.class), q.a(in.swiggy.android.tejas.feature.home.model.stackedwidget.e.class), q.a(CrossSellItemsEntity.class), q.a(InlineBannerEntity.class), q.a(FeaturedProductsEntity.class), q.a(OutOfStockEntity.class), q.a(InfoWidgetEntity.class), q.a(ActionCardEntity.class), q.a(TabularCardEntity.class), q.a(InfoCardEntity.class), q.a(HeaderWidgetEntity.class), q.a(ImOffersEntity.class), q.a(LoudCalloutEntity.class), q.a(UserPassWidgetEntity.class)});
    }

    /* JADX WARN: Code duplicated, block: B:102:0x032e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0332  */
    /* JADX WARN: Code duplicated, block: B:109:0x0357  */
    /* JADX WARN: Code duplicated, block: B:112:0x0394  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:124:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x03df  */
    /* JADX WARN: Code duplicated, block: B:129:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:131:0x040c  */
    /* JADX WARN: Code duplicated, block: B:132:0x040e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0417  */
    /* JADX WARN: Code duplicated, block: B:142:0x0443  */
    /* JADX WARN: Code duplicated, block: B:148:0x0455  */
    /* JADX WARN: Code duplicated, block: B:151:0x0462  */
    /* JADX WARN: Code duplicated, block: B:153:0x0497  */
    /* JADX WARN: Code duplicated, block: B:155:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:157:0x04aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:159:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:160:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:161:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:163:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:164:0x04da  */
    /* JADX WARN: Code duplicated, block: B:166:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:168:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:169:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:171:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:172:0x0500  */
    /* JADX WARN: Code duplicated, block: B:174:0x0506  */
    /* JADX WARN: Code duplicated, block: B:212:0x059f  */
    /* JADX WARN: Code duplicated, block: B:214:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:215:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:221:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:223:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:234:0x05e1 A[DONT_INVERT, PHI: r5
  0x05e1: PHI (r5v84 int) = (r5v83 int), (r5v85 int) binds: [B:220:0x05b9, B:232:0x05dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:235:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:236:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:237:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:240:0x060a  */
    /* JADX WARN: Code duplicated, block: B:242:0x060d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x060f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0644  */
    /* JADX WARN: Code duplicated, block: B:246:0x064a  */
    /* JADX WARN: Code duplicated, block: B:247:0x0694  */
    /* JADX WARN: Code duplicated, block: B:285:0x0792  */
    /* JADX WARN: Code duplicated, block: B:286:0x0794  */
    /* JADX WARN: Code duplicated, block: B:288:0x0797  */
    /* JADX WARN: Code duplicated, block: B:289:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:291:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:292:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:301:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:305:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:306:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:308:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:310:0x0811 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x0813  */
    /* JADX WARN: Code duplicated, block: B:313:0x082a  */
    /* JADX WARN: Code duplicated, block: B:315:0x0831  */
    /* JADX WARN: Code duplicated, block: B:317:0x0840  */
    /* JADX WARN: Code duplicated, block: B:318:0x0842  */
    /* JADX WARN: Code duplicated, block: B:320:0x085f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x0861  */
    /* JADX WARN: Code duplicated, block: B:323:0x087d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0883  */
    /* JADX WARN: Code duplicated, block: B:326:0x0885  */
    /* JADX WARN: Code duplicated, block: B:328:0x08b0  */
    /* JADX WARN: Code duplicated, block: B:330:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:331:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:333:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:96:0x02df  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fc  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        g gVar;
        boolean z;
        DimensionReference reference;
        boolean z2;
        Map<String, String> extraData;
        int iE;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData2;
        Class cls;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar;
        boolean z3;
        boolean z4;
        boolean z5;
        WidgetVariant widgetVariant;
        boolean z6;
        boolean z7;
        boolean z8;
        AnalyticsData analyticsDataE;
        in.swiggy.android.mvvm.base.a dVar;
        ThemeType themeTypeE;
        boolean zH0;
        boolean z9;
        in.swiggy.android.listingkit.interfaces.k kVar;
        boolean z10;
        boolean z11;
        boolean z12;
        SearchEntryPoint searchEntryPoint;
        boolean z13;
        CTA action;
        CTA cta;
        String str;
        GridEntity gridEntity;
        char c2;
        in.swiggy.android.instamart.alerts.b bVar2;
        boolean z14;
        String link;
        boolean z15;
        in.swiggy.android.viewmodelfactoryutils.b bVar3;
        AutoscrollConfig autoscrollConfig;
        Enum autoScollType;
        in.swiggy.android.mxn.utils.extras.a aVar;
        AnalyticsData analyticsDataE2;
        GridWidgetItem widgetItem;
        boolean z16;
        ThemeType themeTypeE2;
        GridEntity gridEntity2;
        int i3;
        boolean zBooleanValue;
        CardGrid data;
        GridLayout layout;
        GridWidgetItem widgetItem2;
        GridLiteMode gridLiteMode;
        CornerRadius containerCornerRadius;
        AutoscrollConfig autoscrollConfig2;
        Boolean boolValueOf;
        int i4;
        GridHeaderData header;
        SectionIntro sectionIntro;
        int i5;
        MutableLiveData mutableLiveData;
        in.swiggy.android.differentialapps.b bVar4;
        io.reactivex.internal.disposables.a aVar2;
        p pVar;
        in.swiggy.android.listingkit.interfaces.k kVar2;
        dagger.b bVar5;
        dagger.b bVar6;
        in.swiggy.android.commonsui.view.fonts.d dVar2;
        in.swiggy.android.mvvm.e eVar;
        in.swiggy.android.mvvm.base.a vVar;
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar7;
        kotlin.jvm.internal.f fVarA;
        int size;
        int i6;
        RequestContextMetadata contextMetadata;
        String requestId;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        in.swiggy.android.listingkit.interfaces.e eVar2 = this.f49493a;
        AnalyticsData analyticsData = (AnalyticsData) eVar2.a(i2, listingCardEntity);
        if (eVar2 instanceof in.swiggy.android.mxn.analytics.c) {
            ((in.swiggy.android.mxn.analytics.c) eVar2).b = function0 != null ? (ArrayList) function0.invoke() : null;
        }
        boolean z17 = listingCardEntity instanceof HeaderWidgetEntity;
        String str2 = this.f49496e;
        if (z17) {
            in.swiggy.android.widget.commons.cardheader.h hVar = new in.swiggy.android.widget.commons.cardheader.h((HeaderWidgetEntity) listingCardEntity, this.f49502k, this.f49497f, this.f49498g, this.f49496e, businessLine, d().e(businessLine, null, str2));
            this.M.injectMembers(hVar);
            return hVar;
        }
        boolean z18 = listingCardEntity instanceof GridEntity;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f49502k;
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f49499h;
        in.swiggy.android.mvvm.services.k kVar3 = this.f49497f;
        char c3 = 2;
        IFeatureFlags iFeatureFlags = this.x;
        boolean z19 = true;
        if (!z18) {
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) {
                boolean zE = Intrinsics.e(this.o.getString("pre_search_new_ui_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true");
                BusinessLine businessLine2 = BusinessLine.Food;
                boolean z20 = businessLine == businessLine2 && ((in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity).a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES && j.O(iFeatureFlags.getValue("xp_food_ai_search"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                if (zE || z20) {
                    WidgetVariant widgetVariant2 = map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)) : null;
                    WidgetVariant widgetVariant3 = WidgetVariant.VARIANT_V2;
                    boolean z21 = widgetVariant2 == widgetVariant3 && ((in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity).a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES;
                    if ((map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class)) : null) == widgetVariant3) {
                        cls = in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class;
                        boolean z22 = ((in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity).a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES;
                        bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity;
                        z3 = z22;
                        z4 = z21;
                        if (bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES_V2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (map != null) {
                            widgetVariant = (WidgetVariant) map.get(q.a(cls));
                        } else {
                            widgetVariant = null;
                        }
                        if (widgetVariant == widgetVariant3) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6 && businessLine == businessLine2 && bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES) {
                            z7 = false;
                            if (j.O(iFeatureFlags.getValue("xp_food_ai_search"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                                z8 = true;
                            }
                            analyticsDataE = e(analyticsData, listingCardEntity, businessLine, null);
                            if (z4) {
                                dVar = new in.swiggy.android.feature.search.presearchquery.a(this.f49499h, this.x, this.f49502k, businessLine, this.v, d().e(businessLine, null, str2), this.f49504m, this.f49501j, this.f49497f, analyticsDataE, bVar, this.f49496e, function0);
                            } else {
                                if (z3) {
                                    return new in.swiggy.android.mxn.coloredChips.e(bVar, this.f49504m, this.f49497f, this.f49496e, businessLine, i2, this.O, this.f49499h);
                                }
                                if (z5) {
                                    return new i(bVar, this.f49504m, this.f49497f, this.f49496e, businessLine, i2, this.O, this.f49499h);
                                }
                                if (z8) {
                                    ThemeType themeTypeE3 = d().e(businessLine, null, str2);
                                    if (i2 == 1) {
                                        z12 = true;
                                    } else {
                                        z12 = z7;
                                    }
                                    dVar = new in.swiggy.android.feature.search.presearchquery.j(bVar, this.f49504m, z12, this.f49502k, this.f49501j, this.v, this.f49496e, businessLine, this.f49497f, analyticsDataE, themeTypeE3, this.x, this.f49499h);
                                } else if (z6) {
                                    themeTypeE = d().e(businessLine, null, str2);
                                    zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.R).a());
                                    z9 = z7;
                                    kVar = this.f49504m;
                                    if (zH0) {
                                        if (i2 == 1) {
                                            z11 = true;
                                        } else {
                                            z11 = z9;
                                        }
                                        kVar.getClass();
                                        cVar.getClass();
                                        in.swiggy.android.mvvm.e eVar3 = this.f49501j;
                                        eVar3.getClass();
                                        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8 = this.v;
                                        bVar8.getClass();
                                        str2.getClass();
                                        kVar3.getClass();
                                        themeTypeE.getClass();
                                        iFeatureFlags.getClass();
                                        aVar3.getClass();
                                        dVar = new in.swiggy.android.feature.search.presearchquery.g(bVar, kVar, z11, cVar, eVar3, bVar8, str2, businessLine, kVar3, analyticsDataE, themeTypeE, iFeatureFlags, aVar3);
                                    } else {
                                        if (i2 == 1) {
                                            z10 = true;
                                        } else {
                                            z10 = z9;
                                        }
                                        dVar = new in.swiggy.android.feature.search.presearchquery.f(bVar, kVar, z10, this.f49502k, this.f49501j, this.v, this.f49496e, businessLine, this.f49497f, analyticsDataE, themeTypeE, this.x, this.f49499h);
                                    }
                                } else {
                                    dVar = new in.swiggy.android.feature.search.presearchquery.d(this.f49499h, this.x, this.f49502k, businessLine, this.v, d().e(businessLine, null, str2), this.f49504m, this.f49501j, this.f49497f, analyticsDataE, bVar, this.f49496e, function0);
                                }
                            }
                            this.f49495d.injectMembers(dVar);
                            return dVar;
                        }
                        z7 = false;
                        z8 = z7;
                        analyticsDataE = e(analyticsData, listingCardEntity, businessLine, null);
                        if (z4) {
                            dVar = new in.swiggy.android.feature.search.presearchquery.a(this.f49499h, this.x, this.f49502k, businessLine, this.v, d().e(businessLine, null, str2), this.f49504m, this.f49501j, this.f49497f, analyticsDataE, bVar, this.f49496e, function0);
                        } else {
                            if (z3) {
                                return new in.swiggy.android.mxn.coloredChips.e(bVar, this.f49504m, this.f49497f, this.f49496e, businessLine, i2, this.O, this.f49499h);
                            }
                            if (z5) {
                                return new i(bVar, this.f49504m, this.f49497f, this.f49496e, businessLine, i2, this.O, this.f49499h);
                            }
                            if (z8) {
                                ThemeType themeTypeE4 = d().e(businessLine, null, str2);
                                if (i2 == 1) {
                                    z12 = true;
                                } else {
                                    z12 = z7;
                                }
                                dVar = new in.swiggy.android.feature.search.presearchquery.j(bVar, this.f49504m, z12, this.f49502k, this.f49501j, this.v, this.f49496e, businessLine, this.f49497f, analyticsDataE, themeTypeE4, this.x, this.f49499h);
                            } else if (z6) {
                                themeTypeE = d().e(businessLine, null, str2);
                                zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.R).a());
                                z9 = z7;
                                kVar = this.f49504m;
                                if (zH0) {
                                    if (i2 == 1) {
                                        z11 = true;
                                    } else {
                                        z11 = z9;
                                    }
                                    kVar.getClass();
                                    cVar.getClass();
                                    in.swiggy.android.mvvm.e eVar4 = this.f49501j;
                                    eVar4.getClass();
                                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVar9 = this.v;
                                    bVar9.getClass();
                                    str2.getClass();
                                    kVar3.getClass();
                                    themeTypeE.getClass();
                                    iFeatureFlags.getClass();
                                    aVar3.getClass();
                                    dVar = new in.swiggy.android.feature.search.presearchquery.g(bVar, kVar, z11, cVar, eVar4, bVar9, str2, businessLine, kVar3, analyticsDataE, themeTypeE, iFeatureFlags, aVar3);
                                } else {
                                    if (i2 == 1) {
                                        z10 = true;
                                    } else {
                                        z10 = z9;
                                    }
                                    dVar = new in.swiggy.android.feature.search.presearchquery.f(bVar, kVar, z10, this.f49502k, this.f49501j, this.v, this.f49496e, businessLine, this.f49497f, analyticsDataE, themeTypeE, this.x, this.f49499h);
                                }
                            } else {
                                dVar = new in.swiggy.android.feature.search.presearchquery.d(this.f49499h, this.x, this.f49502k, businessLine, this.v, d().e(businessLine, null, str2), this.f49504m, this.f49501j, this.f49497f, analyticsDataE, bVar, this.f49496e, function0);
                            }
                        }
                        this.f49495d.injectMembers(dVar);
                        return dVar;
                    }
                    cls = in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class;
                    bVar = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) listingCardEntity;
                    z3 = z22;
                    z4 = z21;
                    if (bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_GRADIENT_SEARCHES_V2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (map != null) {
                        widgetVariant = (WidgetVariant) map.get(q.a(cls));
                    } else {
                        widgetVariant = null;
                    }
                    if (widgetVariant == widgetVariant3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        z7 = false;
                        z8 = z7;
                    } else {
                        z7 = false;
                        z8 = z7;
                    }
                    analyticsDataE = e(analyticsData, listingCardEntity, businessLine, null);
                    if (z4) {
                        dVar = new in.swiggy.android.feature.search.presearchquery.a(this.f49499h, this.x, this.f49502k, businessLine, this.v, d().e(businessLine, null, str2), this.f49504m, this.f49501j, this.f49497f, analyticsDataE, bVar, this.f49496e, function0);
                    } else {
                        if (z3) {
                            return new in.swiggy.android.mxn.coloredChips.e(bVar, this.f49504m, this.f49497f, this.f49496e, businessLine, i2, this.O, this.f49499h);
                        }
                        if (z5) {
                            return new i(bVar, this.f49504m, this.f49497f, this.f49496e, businessLine, i2, this.O, this.f49499h);
                        }
                        if (z8) {
                            ThemeType themeTypeE5 = d().e(businessLine, null, str2);
                            if (i2 == 1) {
                                z12 = true;
                            } else {
                                z12 = z7;
                            }
                            dVar = new in.swiggy.android.feature.search.presearchquery.j(bVar, this.f49504m, z12, this.f49502k, this.f49501j, this.v, this.f49496e, businessLine, this.f49497f, analyticsDataE, themeTypeE5, this.x, this.f49499h);
                        } else if (z6) {
                            themeTypeE = d().e(businessLine, null, str2);
                            zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.R).a());
                            z9 = z7;
                            kVar = this.f49504m;
                            if (zH0) {
                                if (i2 == 1) {
                                    z11 = true;
                                } else {
                                    z11 = z9;
                                }
                                kVar.getClass();
                                cVar.getClass();
                                in.swiggy.android.mvvm.e eVar5 = this.f49501j;
                                eVar5.getClass();
                                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar10 = this.v;
                                bVar10.getClass();
                                str2.getClass();
                                kVar3.getClass();
                                themeTypeE.getClass();
                                iFeatureFlags.getClass();
                                aVar3.getClass();
                                dVar = new in.swiggy.android.feature.search.presearchquery.g(bVar, kVar, z11, cVar, eVar5, bVar10, str2, businessLine, kVar3, analyticsDataE, themeTypeE, iFeatureFlags, aVar3);
                            } else {
                                if (i2 == 1) {
                                    z10 = true;
                                } else {
                                    z10 = z9;
                                }
                                dVar = new in.swiggy.android.feature.search.presearchquery.f(bVar, kVar, z10, this.f49502k, this.f49501j, this.v, this.f49496e, businessLine, this.f49497f, analyticsDataE, themeTypeE, this.x, this.f49499h);
                            }
                        } else {
                            dVar = new in.swiggy.android.feature.search.presearchquery.d(this.f49499h, this.x, this.f49502k, businessLine, this.v, d().e(businessLine, null, str2), this.f49504m, this.f49501j, this.f49497f, analyticsDataE, bVar, this.f49496e, function0);
                        }
                    }
                    this.f49495d.injectMembers(dVar);
                    return dVar;
                }
            } else {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) {
                    in.swiggy.android.mxn.feature.menuv2.viewmodels.a aVar4 = new in.swiggy.android.mxn.feature.menuv2.viewmodels.a((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity, this.f49496e, businessLine, Intrinsics.e(map2 != null ? (String) map2.getOrDefault("animationType", "") : null, "pocketHero"), this.X, function0);
                    this.s.injectMembers(aVar4);
                    return aVar4;
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.faq.model.a) {
                    return new l((in.swiggy.android.tejas.feature.listing.faq.model.a) listingCardEntity, i2, this.f49496e, this.f49499h, this.f49498g, this.f49497f, this.f49504m);
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e) {
                    in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar6 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) listingCardEntity;
                    this.U.f(eVar6, businessLine);
                    if (businessLine == BusinessLine.Instamart) {
                        analyticsDataCopyWithExtraParams = e(analyticsData, listingCardEntity, businessLine, map2);
                    } else {
                        AnalyticsData analyticsData2 = analyticsData == null ? new AnalyticsData(this.f49496e, null, null, null, null, null, null, null, 254, null) : analyticsData;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strI = eVar6.a().i();
                        aVar5.getClass();
                        HashMap mapB = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.b(listingCardEntity, strI);
                        if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
                            mapB.putAll(extraData2);
                        }
                        analyticsDataCopyWithExtraParams = analyticsData2.copyWithExtraParams(mapB);
                    }
                    n nVar = new n(eVar6, this.f49496e, this.f49499h, this.f49502k, this.f49497f, this.f49498g, this.f49504m, this.n, this.f49500i, this.p, this.o, (h) this.Y.getF87262a(), analyticsDataCopyWithExtraParams, businessLine, function0, this.X, d().e(businessLine, null, str2), map2);
                    this.u.injectMembers(nVar);
                    nVar.init();
                    return nVar;
                }
                if (listingCardEntity instanceof CrossSellItemsEntity) {
                    in.swiggy.android.instamart_widgets.crossitems.c cVar2 = (in.swiggy.android.instamart_widgets.crossitems.c) CollectionsKt.V(this.A);
                    if (cVar2 != null) {
                        CrossSellItemsEntity crossSellItemsEntity = (CrossSellItemsEntity) listingCardEntity;
                        AnalyticsData analyticsDataE3 = e(crossSellItemsEntity.getData().getAnalytics(), listingCardEntity, businessLine, null);
                        str2.getClass();
                        in.swiggy.android.instamart_widgets.crossitems.b bVar11 = new in.swiggy.android.instamart_widgets.crossitems.b(crossSellItemsEntity, businessLine, str2, analyticsDataE3, function0, map2, map);
                        cVar2.f54519a.injectMembers(bVar11);
                        bVar11.T3();
                        return bVar11;
                    }
                } else if (listingCardEntity instanceof InlineBannerEntity) {
                    in.swiggy.android.instamart_widgets.inlinebanner.e eVar7 = (in.swiggy.android.instamart_widgets.inlinebanner.e) CollectionsKt.V(this.B);
                    if (eVar7 != null) {
                        InlineBannerEntity inlineBannerEntity = (InlineBannerEntity) listingCardEntity;
                        AnalyticsData analyticsDataE4 = e(inlineBannerEntity.getData().getAnalyticsData(), listingCardEntity, businessLine, null);
                        str2.getClass();
                        kVar3.getClass();
                        iFeatureFlags.getClass();
                        in.swiggy.android.instamart_widgets.inlinebanner.d dVar3 = new in.swiggy.android.instamart_widgets.inlinebanner.d(inlineBannerEntity, businessLine, str2, kVar3, analyticsDataE4, function0, map2, map, i2, iFeatureFlags);
                        eVar7.f54648a.injectMembers(dVar3);
                        in.swiggy.android.tejas.im.inlinebanner.data.a aVar6 = dVar3.z;
                        List items = aVar6.getItems();
                        int size2 = items != null ? items.size() : 0;
                        dagger.a aVar7 = dVar3.w;
                        if (aVar7 == null) {
                            Intrinsics.l("instamartDependenciesProvider");
                            throw null;
                        }
                        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar8 = ((in.swiggy.android.widget.instamart.item.kit.dependencies.a) aVar7.get()).f74370a;
                        dagger.a aVar9 = dVar3.w;
                        if (aVar9 == null) {
                            Intrinsics.l("instamartDependenciesProvider");
                            throw null;
                        }
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar10 = ((in.swiggy.android.widget.instamart.item.kit.dependencies.a) aVar9.get()).b;
                        Lazy lazy = dVar3.G;
                        in.swiggy.swiggy.mxn_kit.common.d dVar4 = (in.swiggy.swiggy.mxn_kit.common.d) ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).f54661e.getF87262a();
                        int i7 = (dVar4 == null || (iE = dVar4.e()) < 0) ? 0 : iE;
                        ItemWidgetType viewType = aVar6.getViewType();
                        Lazy lazy2 = dVar3.E;
                        int i8 = ((Boolean) lazy2.getF87262a()).booleanValue() ? 0 : dVar3.f54646l + 1;
                        InlineBannerEntity inlineBannerEntity2 = dVar3.f54638d;
                        String widgetId = inlineBannerEntity2.getWidgetId();
                        AnalyticsData analyticsData3 = dVar3.f54642h;
                        if (analyticsData3 != null && (extraData = analyticsData3.getExtraData()) != null) {
                            extraData.get("requestId");
                        }
                        in.swiggy.address.formV2.ui.buildingPhoto.e eVar8 = new in.swiggy.address.formV2.ui.buildingPhoto.e(dVar3, 9);
                        in.swiggy.android.imCart.listeners.k kVar4 = (in.swiggy.android.imCart.listeners.k) dVar3.Y.getF87262a();
                        GridLayout layout2 = inlineBannerEntity2.getData().getLayout();
                        int rows = layout2 != null ? layout2.getRows() : 1;
                        GridLayout layout3 = inlineBannerEntity2.getData().getLayout();
                        int columns = layout3 != null ? layout3.getColumns() : 1;
                        GridLayout layout4 = inlineBannerEntity2.getData().getLayout();
                        GridItemOrdering itemOrdering = layout4 != null ? layout4.getItemOrdering() : null;
                        HashMap map3 = dVar3.f54645k;
                        if (map3 == null) {
                            map3 = new HashMap();
                        }
                        if (dVar3.S3().n() == InlineBannerWidgetType.HEADER_STRIP) {
                            map3.put(q.a(c0.class), WidgetVariant.VARIANT_SEARCH_SIMILAR_ITEM_OOS_WIDGET);
                        }
                        ItemStyle itemStyle = ((in.swiggy.android.instamart_widgets.inlinebanner.usecase.e) lazy.getF87262a()).b;
                        Dimension width = itemStyle != null ? itemStyle.getWidth() : null;
                        boolean z23 = i7 > 0;
                        if (width == null) {
                            z = z23;
                        } else {
                            int i9 = in.swiggy.android.instamart.utils.a.f54185a[width.getType().ordinal()];
                            z = i9 == 1 || (i9 == 2 && (((reference = width.getReference()) == DimensionReference.RELATIVE_DIMENSION_REFERENCE_DEVICE_WIDTH || reference == DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH || reference == DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH) && width.getValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && size2 > kotlin.math.c.b(1.0f / width.getValue())));
                        }
                        dVar3.X = in.swiggy.android.mxn.feature.floatingwidget.view.a.b(aVar8, dVar3.U, viewType, i7, 0, i8, dVar3.f54640f, widgetId, eVar8, null, kVar4, rows, columns, itemOrdering, dVar3.f54643i, map3, aVar10, z);
                        ObservableInt observableInt = new ObservableInt();
                        in.swiggy.android.widget.instamart.item.kit.model.a aVar11 = new in.swiggy.android.widget.instamart.item.kit.model.a();
                        List items2 = inlineBannerEntity2.getData().getItems();
                        if (items2 == null) {
                            items2 = EmptyList.f87280a;
                        }
                        List list2 = items2;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            z2 = false;
                            break;
                        }
                        Iterator it = list2.iterator();
                        loop4: while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            List<Variation> variations = ((IMProductWithAnalytics) it.next()).getItem().getVariations();
                            if (!(variations instanceof Collection) || !variations.isEmpty()) {
                                Iterator<T> it2 = variations.iterator();
                                while (it2.hasNext()) {
                                    String quantityLeftText = ((Variation) it2.next()).getQuantityLeftText();
                                    if (quantityLeftText != null && quantityLeftText.length() > 0) {
                                        z2 = true;
                                        break loop4;
                                    }
                                }
                            }
                        }
                        aVar11.f74441f = z2;
                        int i10 = 0;
                        for (Object obj : list2) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                a0.p();
                                throw null;
                            }
                            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
                            aVar11.f74437a = androidx.camera.camera2.internal.l.o(aVar11.f74437a, iMProductWithAnalytics.getItem().getBrand());
                            aVar11.f74438c = aVar11.f74438c || iMProductWithAnalytics.getItem().getInStock();
                            f0 f0Var = dVar3.X;
                            if (f0Var == null) {
                                Intrinsics.l("genericInstamartItemViewModelFactory");
                                throw null;
                            }
                            if (!((Boolean) lazy2.getF87262a()).booleanValue()) {
                                i10 = i11;
                            }
                            ObservableInt observableInt2 = observableInt;
                            in.swiggy.android.widget.instamart.item.kit.model.a aVar12 = aVar11;
                            in.swiggy.android.widget.instamart.item.kit.interfaces.a aVarJ = f0Var.j(i10, observableInt2, dVar3.f54639e, iMProductWithAnalytics, aVar12);
                            if (aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                                aVar12.f74440e = Math.max(aVar12.f74440e, ((in.swiggy.android.widget.instamart.item.kit.c) aVarJ).b());
                            }
                            dVar3.Z.add(aVarJ);
                            observableInt = observableInt2;
                            aVar11 = aVar12;
                            i10 = i11;
                        }
                        return dVar3;
                    }
                } else {
                    if (listingCardEntity instanceof FeaturedProductsEntity) {
                        in.swiggy.android.instamart_widgets.featuredproducts.m mVar = (in.swiggy.android.instamart_widgets.featuredproducts.m) CollectionsKt.V(this.C);
                        if (mVar == null) {
                            return null;
                        }
                        ThemeType themeTypeE6 = d().e(businessLine, null, str2);
                        int i12 = b.f49492c[this.X.ordinal()];
                        if (i12 == 1) {
                            themeTypeE6 = ThemeType.GOURMET_DARK;
                        } else if (i12 == 2) {
                            themeTypeE6 = ThemeType.DINEOUT_DARK;
                        } else if (businessLine == BusinessLine.Instamart) {
                            themeTypeE6 = (themeTypeE6 == ThemeType.DARK || themeTypeE6 == ThemeType.INSTAMART_DARK) ? ThemeType.INSTAMART_DARK : ThemeType.INSTAMART_LIGHT;
                        }
                        FeaturedProductsEntity featuredProductsEntity = (FeaturedProductsEntity) listingCardEntity;
                        return mVar.a(featuredProductsEntity, businessLine, this.f49496e, this.f49497f, e(featuredProductsEntity.getData().getAnalyticsData(), listingCardEntity, businessLine, null), function0, map2, map, this.x, i2, themeTypeE6);
                    }
                    if (listingCardEntity instanceof OutOfStockEntity) {
                        in.swiggy.android.instamart_widgets.oos.d dVar5 = (in.swiggy.android.instamart_widgets.oos.d) CollectionsKt.V(this.D);
                        if (dVar5 != null) {
                            OutOfStockEntity outOfStockEntity = (OutOfStockEntity) listingCardEntity;
                            return dVar5.a(outOfStockEntity, businessLine, this.f49496e, e(outOfStockEntity.getData().getAnalytics(), listingCardEntity, businessLine, null), function0, map2, map, this.f49497f);
                        }
                    } else if (listingCardEntity instanceof InfoWidgetEntity) {
                        in.swiggy.android.instamart_widgets.infowidget.b bVar12 = (in.swiggy.android.instamart_widgets.infowidget.b) CollectionsKt.V(this.E);
                        if (bVar12 != null) {
                            InfoWidgetEntity infoWidgetEntity = (InfoWidgetEntity) listingCardEntity;
                            return bVar12.a(infoWidgetEntity, businessLine, this.f49496e, e(infoWidgetEntity.getData().getAnalytics(), listingCardEntity, businessLine, null), function0, map2, this.f49497f);
                        }
                    } else if (listingCardEntity instanceof ActionCardEntity) {
                        in.swiggy.android.instamart_widgets.pdp.actioncard.c cVar3 = (in.swiggy.android.instamart_widgets.pdp.actioncard.c) CollectionsKt.V(this.F);
                        if (cVar3 != null) {
                            ActionCardEntity actionCardEntity = (ActionCardEntity) listingCardEntity;
                            return cVar3.a(actionCardEntity, businessLine, this.f49496e, e(actionCardEntity.getData().getAnalytics(), listingCardEntity, businessLine, null), function0, map);
                        }
                    } else if (listingCardEntity instanceof TabularCardEntity) {
                        in.swiggy.android.instamart_widgets.pdp.tabular.c cVar4 = (in.swiggy.android.instamart_widgets.pdp.tabular.c) CollectionsKt.V(this.G);
                        if (cVar4 != null) {
                            TabularCardEntity tabularCardEntity = (TabularCardEntity) listingCardEntity;
                            e(tabularCardEntity.getData().getAnalytics(), listingCardEntity, businessLine, null);
                            str2.getClass();
                            in.swiggy.android.instamart_widgets.pdp.tabular.b bVar13 = new in.swiggy.android.instamart_widgets.pdp.tabular.b(tabularCardEntity, businessLine, str2, function0, map);
                            cVar4.f54855a.injectMembers(bVar13);
                            bVar13.S3(bVar13.f54852k);
                            if (bVar13.R3()) {
                                return bVar13;
                            }
                            in.swiggy.android.mvvm.services.k kVar5 = bVar13.f54848g;
                            if (kVar5 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            bVar13.p.f(kVar5.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp));
                            in.swiggy.android.mvvm.services.k kVar6 = bVar13.f54848g;
                            if (kVar6 != null) {
                                bVar13.q.f(kVar6.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp));
                                return bVar13;
                            }
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                    } else if (listingCardEntity instanceof ImOffersEntity) {
                        in.swiggy.android.instamart_widgets.pdp.offerpanel.f fVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.f) CollectionsKt.V(this.J);
                        if (fVar != null) {
                            ArrayList arrayListA = fVar.a("", ((ImOffersEntity) listingCardEntity).getData().getOfferPanels(), "store-item-view-instamart", true);
                            in.swiggy.android.instamart_widgets.pdp.offerpanel.k kVar7 = (in.swiggy.android.instamart_widgets.pdp.offerpanel.k) CollectionsKt.V(this.K);
                            if (kVar7 != null) {
                                return kVar7.a(arrayListA, null, true);
                            }
                        }
                    } else if (listingCardEntity instanceof LoudCalloutEntity) {
                        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b bVar14 = (in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b) this.L.get();
                        if (bVar14 != null) {
                            in.swiggy.android.instamart_base.obd.a data2 = ((LoudCalloutEntity) listingCardEntity).getData();
                            data2.getClass();
                            HashMap mapE = p0.e(new Pair("id", "obdId"));
                            StylizedText stylizedText = data2.getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
                            if (stylizedText == null) {
                                stylizedText = new StylizedText((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Cta) null, (Analytics) null, 511, (DefaultConstructorMarker) null);
                            }
                            String endImageId = data2.getEndImageId();
                            String strA = (endImageId == null || endImageId.length() == 0) ? "" : in.swiggy.android.commons.utils.contextservice.c.a(bVar14.f59862c, endImageId, mapE);
                            String backgroundColor = data2.getBackgroundColor();
                            String str3 = backgroundColor != null ? backgroundColor : "";
                            Analytics analytics = data2.getAnalytics();
                            if (analytics == null) {
                                analytics = new Analytics("", (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Map) null, 254, (DefaultConstructorMarker) null);
                            }
                            return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a(new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a(strA, str3, stylizedText, analytics), bVar14.f59861a, bVar14.b, "store-item-view-instamart", true);
                        }
                    } else if (listingCardEntity instanceof InfoCardEntity) {
                        InfoCardEntity infoCardEntity = (InfoCardEntity) listingCardEntity;
                        if (infoCardEntity.getData().getViewType() == ViewType.VIEW_TYPE_INNER || infoCardEntity.getData().getViewType() == ViewType.VIEW_TYPE_ITEM_PASS) {
                            in.swiggy.android.instamart_widgets.pdp.infocard.f fVar2 = (in.swiggy.android.instamart_widgets.pdp.infocard.f) CollectionsKt.V(this.H);
                            if (fVar2 != null) {
                                return fVar2.a(infoCardEntity, businessLine, this.f49496e, e(infoCardEntity.getData().getAnalytics(), listingCardEntity, businessLine, map2), function0, i2 + 1, (map != null ? (WidgetVariant) map.get(q.a(InfoCardEntity.class)) : null) == WidgetVariant.VARIANT_PDP);
                            }
                        } else {
                            in.swiggy.android.instamart_widgets.pdp.infocard.c cVar5 = (in.swiggy.android.instamart_widgets.pdp.infocard.c) CollectionsKt.V(this.I);
                            if (cVar5 != null) {
                                str2.getClass();
                                in.swiggy.android.instamart_widgets.pdp.infocard.b bVar15 = new in.swiggy.android.instamart_widgets.pdp.infocard.b(infoCardEntity, businessLine, str2, e(infoCardEntity.getData().getAnalytics(), listingCardEntity, businessLine, map2), function0, i2 + 1, map);
                                cVar5.f54779a.injectMembers(bVar15);
                                return bVar15;
                            }
                        }
                    } else {
                        if (listingCardEntity instanceof in.swiggy.android.mxn.oos.a) {
                            in.swiggy.android.mxn.oos.b bVar16 = ((in.swiggy.android.mxn.oos.a) listingCardEntity).f60022a;
                            in.swiggy.android.mxn.grid.viewmodels.oos.d dVar6 = new in.swiggy.android.mxn.grid.viewmodels.oos.d(bVar16.f60023a, bVar16.b, bVar16.f60024c, bVar16.a(), this.f49502k, this.f49496e);
                            this.N.injectMembers(dVar6);
                            dVar6.init();
                            return dVar6;
                        }
                        if ((listingCardEntity instanceof UserPassWidgetEntity) && (gVar = (g) CollectionsKt.V(this.S)) != null) {
                            AnalyticsData analyticsDataE5 = e(analyticsData, listingCardEntity, businessLine, map2);
                            return gVar.a((UserPassWidgetEntity) listingCardEntity, i2, analyticsDataE5, function0, analyticsDataE5.getExtraData(), 0, 0);
                        }
                    }
                }
            }
            return null;
        }
        GridEntity gridEntity3 = (GridEntity) listingCardEntity;
        str2.getClass();
        if (businessLine == BusinessLine.Instamart) {
            GridWidgetItem widgetItem3 = gridEntity3.getData().getWidgetItem();
            boolean z24 = widgetItem3 instanceof in.swiggy.android.tejas.im.multicategory.models.b;
            searchEntryPoint = null;
            in.swiggy.android.instamart.alerts.b bVar17 = this.T;
            if (z24) {
                in.swiggy.android.tejas.im.multicategory.models.b bVar18 = (in.swiggy.android.tejas.im.multicategory.models.b) widgetItem3;
                int i13 = in.swiggy.android.instamart.alerts.a.f53406a[bVar18.a().ordinal()];
                if (i13 == 1) {
                    str = "because_you_bought";
                } else if (i13 == 2) {
                    str = "recently_viewed";
                }
                String str4 = str;
                int i14 = 0;
                for (Object obj2 : bVar18.getItems()) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.im.analytics.b bVar19 = (in.swiggy.android.tejas.im.analytics.b) obj2;
                    CTA ctaA = bVar19.a();
                    if (ctaA == null || (link = ctaA.getLink()) == null || StringsKt.T(link)) {
                        gridEntity = gridEntity3;
                        String strD = in.swiggy.android.instamart.alerts.b.d(gridEntity3.getWidgetId(), in.swiggy.android.instamart.alerts.b.i(ctaA != null ? ctaA.getAnalytics() : null), in.swiggy.android.instamart.alerts.b.i(bVar19.b()), in.swiggy.android.instamart.alerts.b.i(gridEntity.getData().getAnalytics()));
                        String strB = in.swiggy.android.instamart.alerts.b.b(ctaA != null ? ctaA.getAnalytics() : null);
                        String strB2 = in.swiggy.android.instamart.alerts.b.b(bVar19.b());
                        AnalyticsData analyticsDataB = bVar19.b();
                        String strD2 = in.swiggy.android.instamart.alerts.b.d(strB, strB2, analyticsDataB != null ? analyticsDataB.getValue() : null, in.swiggy.android.instamart.alerts.b.b(gridEntity.getData().getAnalytics()));
                        c2 = 2;
                        bVar2 = bVar17;
                        z14 = true;
                        bVar2.g(i14, strD, strD2, in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.a(ctaA != null ? ctaA.getAnalytics() : null), in.swiggy.android.instamart.alerts.b.a(bVar19.b())), str2, in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.f(ctaA != null ? ctaA.getAnalytics() : null), in.swiggy.android.instamart.alerts.b.f(bVar19.b()), in.swiggy.android.instamart.alerts.b.f(gridEntity.getData().getAnalytics())), str4, "entity");
                    } else {
                        gridEntity = gridEntity3;
                        c2 = c3;
                        z14 = z19;
                        bVar2 = bVar17;
                    }
                    z19 = z14;
                    bVar17 = bVar2;
                    i14 = i15;
                    gridEntity3 = gridEntity;
                    kVar3 = kVar3;
                    c3 = c2;
                    cVar = cVar;
                }
                gridEntity3 = gridEntity3;
                cVar = cVar;
                kVar3 = kVar3;
                z13 = false;
            } else {
                gridEntity3 = gridEntity3;
                cVar = cVar;
                kVar3 = kVar3;
                z13 = false;
                if (widgetItem3 instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a) {
                    FooterEntity footer = gridEntity3.getData().getFooter();
                    if (footer != null && (cta = footer.getCta()) != null) {
                        String link2 = cta.getLink();
                        if (link2 != null && !StringsKt.T(link2)) {
                            cta = null;
                        }
                        if (cta != null) {
                            bVar17.g(0, gridEntity3.getWidgetId(), in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.b(cta.getAnalytics()), in.swiggy.android.instamart.alerts.b.b(gridEntity3.getData().getAnalytics())), in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.a(cta.getAnalytics()), in.swiggy.android.instamart.alerts.b.a(gridEntity3.getData().getAnalytics())), str2, in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.f(cta.getAnalytics()), in.swiggy.android.instamart.alerts.b.f(gridEntity3.getData().getAnalytics())), "item_collection", "item_collection_footer");
                        }
                    }
                    GridHeaderData header2 = gridEntity3.getData().getHeader();
                    if (header2 != null && (action = header2.getAction()) != null) {
                        String link3 = action.getLink();
                        if (link3 != null && !StringsKt.T(link3)) {
                            action = null;
                        }
                        if (action != null) {
                            bVar17.g(0, gridEntity3.getWidgetId(), in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.b(action.getAnalytics()), in.swiggy.android.instamart.alerts.b.b(gridEntity3.getData().getAnalytics())), in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.a(action.getAnalytics()), in.swiggy.android.instamart.alerts.b.a(gridEntity3.getData().getAnalytics())), str2, in.swiggy.android.instamart.alerts.b.d(in.swiggy.android.instamart.alerts.b.f(action.getAnalytics()), in.swiggy.android.instamart.alerts.b.f(gridEntity3.getData().getAnalytics())), "item_collection", "header");
                        }
                    }
                }
            }
            if (businessLine == BusinessLine.Instamart) {
                this.V.b(gridEntity3.getData().getWidgetItem(), businessLine, gridEntity3.getWidgetId());
            }
            if (gridEntity3.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                GridWidgetItem widgetItem4 = gridEntity3.getData().getWidgetItem();
                widgetItem4.getClass();
                ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem4).f(this.q);
                GridWidgetItem widgetItem5 = gridEntity3.getData().getWidgetItem();
                widgetItem5.getClass();
                ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem5).e(this.r);
            }
            z15 = gridEntity3.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a;
            bVar3 = this.Q;
            if (z15) {
                if (analyticsData == null) {
                    analyticsData = new AnalyticsData(this.f49496e, null, null, null, null, null, null, null, 254, null);
                }
                contextMetadata = gridEntity3.getContextMetadata();
                if (contextMetadata != null || (requestId = contextMetadata.getRequestId()) == null) {
                    requestId = "null";
                }
                in.swiggy.android.feature.home.grid.nativemn.b bVar20 = new in.swiggy.android.feature.home.grid.nativemn.b(gridEntity3, this.f49500i, analyticsData.copyWithExtraParams(requestId, gridEntity3.getWidgetId()), this.f49497f, this.f49503l, this.f49498g, this.f49499h, this.f49502k, this.x, this.P, this.y, this.z, this.f49504m, this.n, this.p, WidgetVariant.VARIANT_V3, businessLine, function0, map, bVar3);
                this.t.injectMembers(bVar20);
                return bVar20;
            }
            boolean zA = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.A(iFeatureFlags, r17);
            autoscrollConfig = gridEntity3.getData().getLayout().getAutoscrollConfig();
            if (autoscrollConfig != null) {
                autoScollType = autoscrollConfig.getAutoScollType();
            } else {
                autoScollType = searchEntryPoint;
            }
            if (autoScollType != AutoscrollType.CONTINUOUS || zA || gridEntity3.getData().getShouldUsePercTracker()) {
                aVar = new in.swiggy.android.mxn.utils.extras.a(z13, new in.swiggy.android.commonsui.analytics.g(), z13);
            } else {
                aVar = searchEntryPoint;
            }
            analyticsDataE2 = e(analyticsData, listingCardEntity, businessLine, map2);
            widgetItem = gridEntity3.getData().getWidgetItem();
            if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                bVar7 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
                if (bVar7.getWidgetType() == WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID) {
                    in.swiggy.android.dosplitbill.presentation.ui.b bVar21 = new in.swiggy.android.dosplitbill.presentation.ui.b(28);
                    int iS = com.bumptech.glide.f.s(list, i2, bVar21, z13) + i2;
                    fVarA = q.a(in.swiggy.android.listingkit.interfaces.a.class);
                    kotlin.jvm.internal.f fVarA2 = q.a(in.swiggy.android.widget.rxcards.kit.contracts.e.class);
                    if (list.size() > i2) {
                        size = i2;
                    } else {
                        size = list.size();
                    }
                    i6 = 0;
                    int i16 = 0;
                    while (i6 < size) {
                        int i17 = size;
                        if (!fVarA.g(list.get(i6)) && !fVarA2.g(list.get(i6))) {
                            i16++;
                        }
                        i6++;
                        size = i17;
                    }
                    bVar7.g(new in.swiggy.android.tejas.feature.home.grid.model.favourite.a(iS, com.bumptech.glide.f.s(list, i2, bVar21, true) + i16 + 1));
                }
            }
            if ((widgetItem instanceof GridGenericDinersoneRestaurantSection) || ((GridGenericDinersoneRestaurantSection) widgetItem).getWidgetType() != DinersoneSectionType.PAGER) {
                z16 = false;
            } else {
                z16 = true;
            }
            themeTypeE2 = d().e(businessLine, searchEntryPoint, str2);
            if (z16) {
                in.swiggy.android.mxn.grid.nativemxn.x xVar = new in.swiggy.android.mxn.grid.nativemxn.x(gridEntity3, this.f49500i, analyticsDataE2, this.f49497f, this.f49498g, this.f49499h, this.f49502k, this.x, this.y, this.z, this.f49504m, this.n, this.p, this.P, this.w, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3);
                this.f49494c.injectMembers(xVar);
                return xVar;
            }
            gridEntity2 = gridEntity3;
            i3 = b.f49491a[businessLine.ordinal()];
            if (i3 != 1) {
                zBooleanValue = ((Boolean) this.Z.getF87262a()).booleanValue();
            } else if (i3 != 2) {
                zBooleanValue = ((Boolean) this.a0.getF87262a()).booleanValue();
            } else if (i3 != 3) {
                zBooleanValue = false;
            } else {
                zBooleanValue = ((Boolean) this.b0.getF87262a()).booleanValue();
            }
            if (zBooleanValue) {
                data = gridEntity2.getData();
                layout = data.getLayout();
                widgetItem2 = data.getWidgetItem();
                int itemsCount = widgetItem2.getItemsCount();
                if (!(widgetItem2 instanceof DineoutRestaurantSection)) {
                    header = data.getHeader();
                    if (header != null) {
                        sectionIntro = header.getSectionIntro();
                    } else {
                        sectionIntro = null;
                    }
                    if (sectionIntro != null) {
                        gridLiteMode = GridLiteMode.FULL;
                    } else if (layout.getBackGroundInfo() != null) {
                        gridLiteMode = GridLiteMode.FULL;
                    } else {
                        gridLiteMode = GridLiteMode.FULL;
                    }
                } else if (layout.getBackGroundInfo() != null && layout.getSeparatorConfig() == null && layout.getForegroundAsset() == null && layout.getScrollBarInfo() == null && layout.getScrollDotIndicator() == null && layout.getPageIndicator() == null && layout.getBackgroundAsset() == null && ((containerCornerRadius = layout.getContainerStyle().getContainerCornerRadius()) == null || (containerCornerRadius.getTopLeft() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerCornerRadius.getTopRight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerCornerRadius.getBottomLeft() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && containerCornerRadius.getBottomRight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
                    WidgetBorderStyle borderStyle = layout.getBorderStyle();
                    if (borderStyle == null) {
                        autoscrollConfig2 = layout.getAutoscrollConfig();
                        if (autoscrollConfig2 != null) {
                            boolValueOf = Boolean.valueOf(autoscrollConfig2.isEnabled());
                        } else {
                            boolValueOf = null;
                        }
                        if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                            gridLiteMode = GridLiteMode.FULL;
                        } else {
                            i4 = 1;
                            if (itemsCount != 1) {
                                if (itemsCount >= i4) {
                                    gridLiteMode = GridLiteMode.LIST;
                                } else {
                                    gridLiteMode = GridLiteMode.FULL;
                                }
                            } else if (gridEntity2.getData().getHeader() != null && gridEntity2.getData().getFooter() == null && ((widgetItem2 instanceof GridImageSection) || (widgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) || (widgetItem2 instanceof GridMediaSection))) {
                                gridLiteMode = GridLiteMode.SINGLE_ITEM;
                            } else {
                                i4 = 1;
                                if (itemsCount >= i4) {
                                    gridLiteMode = GridLiteMode.LIST;
                                } else {
                                    gridLiteMode = GridLiteMode.FULL;
                                }
                            }
                        }
                    } else {
                        List listV = x.v(new WidgetBorder[]{borderStyle.getTop(), borderStyle.getBottom(), borderStyle.getLeft(), borderStyle.getRight()});
                        if (listV.isEmpty()) {
                            autoscrollConfig2 = layout.getAutoscrollConfig();
                            if (autoscrollConfig2 != null) {
                                boolValueOf = Boolean.valueOf(autoscrollConfig2.isEnabled());
                            } else {
                                boolValueOf = null;
                            }
                            if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                                gridLiteMode = GridLiteMode.FULL;
                            } else {
                                i4 = 1;
                                if (itemsCount != 1) {
                                    if (gridEntity2.getData().getHeader() != null) {
                                    }
                                    i4 = 1;
                                    if (itemsCount >= i4) {
                                        gridLiteMode = GridLiteMode.LIST;
                                    } else {
                                        gridLiteMode = GridLiteMode.FULL;
                                    }
                                } else if (itemsCount >= i4) {
                                    gridLiteMode = GridLiteMode.LIST;
                                } else {
                                    gridLiteMode = GridLiteMode.FULL;
                                }
                            }
                        } else {
                            Iterator it3 = listV.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    WidgetBorder widgetBorder = (WidgetBorder) it3.next();
                                    String color = widgetBorder.getColor();
                                    if ((color == null || color.length() == 0) && widgetBorder.getHeight() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    }
                                } else {
                                    autoscrollConfig2 = layout.getAutoscrollConfig();
                                    if (autoscrollConfig2 != null) {
                                        boolValueOf = Boolean.valueOf(autoscrollConfig2.isEnabled());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (!Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                                        i4 = 1;
                                        if (itemsCount != 1) {
                                            if (gridEntity2.getData().getHeader() != null) {
                                            }
                                            i4 = 1;
                                            if (itemsCount >= i4) {
                                                gridLiteMode = GridLiteMode.LIST;
                                            } else {
                                                gridLiteMode = GridLiteMode.FULL;
                                            }
                                        } else if (itemsCount >= i4) {
                                            gridLiteMode = GridLiteMode.LIST;
                                        } else {
                                            gridLiteMode = GridLiteMode.FULL;
                                        }
                                    }
                                }
                                gridLiteMode = GridLiteMode.FULL;
                            }
                        }
                    }
                } else {
                    gridLiteMode = GridLiteMode.FULL;
                }
            } else {
                gridLiteMode = GridLiteMode.FULL;
            }
            i5 = b.b[gridLiteMode.ordinal()];
            mutableLiveData = this.w;
            bVar4 = this.P;
            aVar2 = this.p;
            pVar = this.n;
            kVar2 = this.f49504m;
            bVar5 = this.z;
            bVar6 = this.y;
            dVar2 = this.f49498g;
            eVar = this.f49500i;
            if (i5 != 1) {
                in.swiggy.android.commons.utils.contextservice.c cVar6 = cVar;
                in.swiggy.android.mvvm.services.k kVar8 = kVar3;
                ThemeCategories themeCategories = this.X;
                eVar.getClass();
                analyticsDataE2.getClass();
                kVar8.getClass();
                dVar2.getClass();
                aVar3.getClass();
                cVar6.getClass();
                bVar6.getClass();
                bVar5.getClass();
                kVar2.getClass();
                pVar.getClass();
                aVar2.getClass();
                bVar4.getClass();
                mutableLiveData.getClass();
                themeTypeE2.getClass();
                themeCategories.getClass();
                vVar = new in.swiggy.android.mxn.grid.nativemxn.v(gridEntity2, eVar, analyticsDataE2, kVar8, dVar2, aVar3, cVar6, iFeatureFlags, bVar6, bVar5, kVar2, pVar, aVar2, bVar4, mutableLiveData, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3, themeCategories);
            } else if (i5 != 2) {
                ThemeCategories themeCategories2 = this.X;
                eVar.getClass();
                analyticsDataE2.getClass();
                kVar3.getClass();
                dVar2.getClass();
                aVar3.getClass();
                cVar.getClass();
                bVar6.getClass();
                bVar5.getClass();
                kVar2.getClass();
                pVar.getClass();
                aVar2.getClass();
                bVar4.getClass();
                mutableLiveData.getClass();
                themeTypeE2.getClass();
                themeCategories2.getClass();
                vVar = new in.swiggy.android.mxn.grid.nativemxn.w(gridEntity2, eVar, analyticsDataE2, kVar3, dVar2, aVar3, cVar, iFeatureFlags, bVar6, bVar5, kVar2, pVar, aVar2, bVar4, mutableLiveData, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3, themeCategories2);
            } else {
                if (i5 == 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                vVar = new u(gridEntity2, this.f49500i, analyticsDataE2, this.f49497f, this.f49498g, this.f49499h, this.f49502k, this.x, this.y, this.z, this.f49504m, this.n, this.p, this.P, this.w, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3, this.X);
            }
            this.b.injectMembers(vVar);
            return vVar;
        }
        searchEntryPoint = null;
        z13 = false;
        if (businessLine == BusinessLine.Instamart) {
            this.V.b(gridEntity3.getData().getWidgetItem(), businessLine, gridEntity3.getWidgetId());
        }
        if (gridEntity3.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
            GridWidgetItem widgetItem6 = gridEntity3.getData().getWidgetItem();
            widgetItem6.getClass();
            ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem6).f(this.q);
            GridWidgetItem widgetItem7 = gridEntity3.getData().getWidgetItem();
            widgetItem7.getClass();
            ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem7).e(this.r);
        }
        z15 = gridEntity3.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a;
        bVar3 = this.Q;
        if (z15) {
            if (analyticsData == null) {
                analyticsData = new AnalyticsData(this.f49496e, null, null, null, null, null, null, null, 254, null);
            }
            contextMetadata = gridEntity3.getContextMetadata();
            if (contextMetadata != null) {
                requestId = "null";
            } else {
                requestId = "null";
            }
            in.swiggy.android.feature.home.grid.nativemn.b bVar22 = new in.swiggy.android.feature.home.grid.nativemn.b(gridEntity3, this.f49500i, analyticsData.copyWithExtraParams(requestId, gridEntity3.getWidgetId()), this.f49497f, this.f49503l, this.f49498g, this.f49499h, this.f49502k, this.x, this.P, this.y, this.z, this.f49504m, this.n, this.p, WidgetVariant.VARIANT_V3, businessLine, function0, map, bVar3);
            this.t.injectMembers(bVar22);
            return bVar22;
        }
        boolean zA2 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.A(iFeatureFlags, r17);
        autoscrollConfig = gridEntity3.getData().getLayout().getAutoscrollConfig();
        if (autoscrollConfig != null) {
            autoScollType = autoscrollConfig.getAutoScollType();
        } else {
            autoScollType = searchEntryPoint;
        }
        if (autoScollType != AutoscrollType.CONTINUOUS) {
            aVar = new in.swiggy.android.mxn.utils.extras.a(z13, new in.swiggy.android.commonsui.analytics.g(), z13);
        } else {
            aVar = searchEntryPoint;
        }
        analyticsDataE2 = e(analyticsData, listingCardEntity, businessLine, map2);
        widgetItem = gridEntity3.getData().getWidgetItem();
        if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
            bVar7 = (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem;
            if (bVar7.getWidgetType() == WidgetType.WIDGET_TYPE_BIG_RX_CARD_GRID) {
                in.swiggy.android.dosplitbill.presentation.ui.b bVar23 = new in.swiggy.android.dosplitbill.presentation.ui.b(28);
                int iS2 = com.bumptech.glide.f.s(list, i2, bVar23, z13) + i2;
                fVarA = q.a(in.swiggy.android.listingkit.interfaces.a.class);
                kotlin.jvm.internal.f fVarA3 = q.a(in.swiggy.android.widget.rxcards.kit.contracts.e.class);
                if (list.size() > i2) {
                    size = i2;
                } else {
                    size = list.size();
                }
                i6 = 0;
                int i18 = 0;
                while (i6 < size) {
                    int i19 = size;
                    if (!fVarA.g(list.get(i6))) {
                    }
                    i6++;
                    size = i19;
                }
                bVar7.g(new in.swiggy.android.tejas.feature.home.grid.model.favourite.a(iS2, com.bumptech.glide.f.s(list, i2, bVar23, true) + i18 + 1));
            }
        }
        if (widgetItem instanceof GridGenericDinersoneRestaurantSection) {
            z16 = false;
        } else {
            z16 = false;
        }
        themeTypeE2 = d().e(businessLine, searchEntryPoint, str2);
        if (z16) {
            in.swiggy.android.mxn.grid.nativemxn.x xVar2 = new in.swiggy.android.mxn.grid.nativemxn.x(gridEntity3, this.f49500i, analyticsDataE2, this.f49497f, this.f49498g, this.f49499h, this.f49502k, this.x, this.y, this.z, this.f49504m, this.n, this.p, this.P, this.w, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3);
            this.f49494c.injectMembers(xVar2);
            return xVar2;
        }
        gridEntity2 = gridEntity3;
        i3 = b.f49491a[businessLine.ordinal()];
        if (i3 != 1) {
            zBooleanValue = ((Boolean) this.Z.getF87262a()).booleanValue();
        } else if (i3 != 2) {
            zBooleanValue = ((Boolean) this.a0.getF87262a()).booleanValue();
        } else if (i3 != 3) {
            zBooleanValue = false;
        } else {
            zBooleanValue = ((Boolean) this.b0.getF87262a()).booleanValue();
        }
        if (zBooleanValue) {
            gridLiteMode = GridLiteMode.FULL;
        } else {
            data = gridEntity2.getData();
            layout = data.getLayout();
            widgetItem2 = data.getWidgetItem();
            int itemsCount2 = widgetItem2.getItemsCount();
            if (!(widgetItem2 instanceof DineoutRestaurantSection)) {
                header = data.getHeader();
                if (header != null) {
                    sectionIntro = header.getSectionIntro();
                } else {
                    sectionIntro = null;
                }
                if (sectionIntro != null) {
                    gridLiteMode = GridLiteMode.FULL;
                } else if (layout.getBackGroundInfo() != null) {
                    gridLiteMode = GridLiteMode.FULL;
                } else {
                    gridLiteMode = GridLiteMode.FULL;
                }
            } else if (layout.getBackGroundInfo() != null) {
                gridLiteMode = GridLiteMode.FULL;
            } else {
                gridLiteMode = GridLiteMode.FULL;
            }
        }
        i5 = b.b[gridLiteMode.ordinal()];
        mutableLiveData = this.w;
        bVar4 = this.P;
        aVar2 = this.p;
        pVar = this.n;
        kVar2 = this.f49504m;
        bVar5 = this.z;
        bVar6 = this.y;
        dVar2 = this.f49498g;
        eVar = this.f49500i;
        if (i5 != 1) {
            in.swiggy.android.commons.utils.contextservice.c cVar7 = cVar;
            in.swiggy.android.mvvm.services.k kVar9 = kVar3;
            ThemeCategories themeCategories3 = this.X;
            eVar.getClass();
            analyticsDataE2.getClass();
            kVar9.getClass();
            dVar2.getClass();
            aVar3.getClass();
            cVar7.getClass();
            bVar6.getClass();
            bVar5.getClass();
            kVar2.getClass();
            pVar.getClass();
            aVar2.getClass();
            bVar4.getClass();
            mutableLiveData.getClass();
            themeTypeE2.getClass();
            themeCategories3.getClass();
            vVar = new in.swiggy.android.mxn.grid.nativemxn.v(gridEntity2, eVar, analyticsDataE2, kVar9, dVar2, aVar3, cVar7, iFeatureFlags, bVar6, bVar5, kVar2, pVar, aVar2, bVar4, mutableLiveData, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3, themeCategories3);
        } else if (i5 != 2) {
            ThemeCategories themeCategories4 = this.X;
            eVar.getClass();
            analyticsDataE2.getClass();
            kVar3.getClass();
            dVar2.getClass();
            aVar3.getClass();
            cVar.getClass();
            bVar6.getClass();
            bVar5.getClass();
            kVar2.getClass();
            pVar.getClass();
            aVar2.getClass();
            bVar4.getClass();
            mutableLiveData.getClass();
            themeTypeE2.getClass();
            themeCategories4.getClass();
            vVar = new in.swiggy.android.mxn.grid.nativemxn.w(gridEntity2, eVar, analyticsDataE2, kVar3, dVar2, aVar3, cVar, iFeatureFlags, bVar6, bVar5, kVar2, pVar, aVar2, bVar4, mutableLiveData, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3, themeCategories4);
        } else {
            if (i5 == 3) {
                androidx.work.impl.model.p.j();
                return null;
            }
            vVar = new u(gridEntity2, this.f49500i, analyticsDataE2, this.f49497f, this.f49498g, this.f49499h, this.f49502k, this.x, this.y, this.z, this.f49504m, this.n, this.p, this.P, this.w, aVar, businessLine, themeTypeE2, function0, map, map2, bVar3, this.X);
        }
        this.b.injectMembers(vVar);
        return vVar;
    }

    public final d0 d() {
        d0 d0Var = this.W;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public final AnalyticsData e(AnalyticsData analyticsData, ListingCardEntity listingCardEntity, BusinessLine businessLine, HashMap map) {
        AnalyticsData analyticsDataG = o.G(analyticsData, listingCardEntity, this.f49496e, map);
        if (businessLine != BusinessLine.Instamart) {
            return analyticsDataG;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsDataG.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        String strF = this.O.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "-";
        }
        linkedHashMap.put("storeId", strF);
        linkedHashMap.put("bl", "IM");
        if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) {
            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
        }
        if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) {
            String str = (String) linkedHashMap.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            linkedHashMap.put("requestId", str != null ? str : "-");
            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        }
        if (linkedHashMap.containsKey(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION)) {
            linkedHashMap.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION);
        }
        return AnalyticsData.copy$default(analyticsDataG, null, null, null, null, null, null, null, linkedHashMap, 127, null);
    }
}

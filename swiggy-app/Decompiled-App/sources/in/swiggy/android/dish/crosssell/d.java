package in.swiggy.android.dish.crosssell;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.animation.AccelerateInterpolator;
import androidx.camera.core.impl.utils.executor.i;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dish.dishviewmodels.i0;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {
    public in.swiggy.android.dishkit.interfaces.a A;
    public final ObservableField A0;
    public final ObservableInt A1;
    public k B;
    public ICartServiceProvider C;
    public final ObservableField C0;
    public final ArrayList C1;
    public ICartService D;
    public in.swiggy.android.repositories.interfaces.b E;
    public SharedPreferences F;
    public dagger.a G;
    public f H;
    public k I;
    public dagger.a J;
    public dagger.a K;
    public dagger.a L;
    public dagger.a M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableBoolean P;
    public final ObservableField Q;
    public final ObservableInt R;
    public final ObservableInt S;
    public final ObservableField T;
    public final ObservableBoolean T1;
    public Drawable U;
    public final ObservableFloat U1;
    public final ObservableField V;
    public final ObservableInt V1;
    public final ObservableField W;
    public int W1;
    public final ObservableBoolean X;
    public ValueAnimator X1;
    public final ObservableArrayList Y;
    public ValueAnimator Y1;
    public final ObservableInt Z;
    public final ObservableBoolean Z1;
    public final ObservableBoolean a2;
    public final ObservableInt b2;
    public final LinkedHashSet c0;
    public final ObservableBoolean c1;
    public final Lazy c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.crossSell.model.a f43356d;
    public final Lazy d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f43357e;
    public final ObservableBoolean e1;
    public final Lazy e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f43358f;
    public final Lazy f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f43359g;
    public final ObservableFloat g1;
    public final Lazy g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MenuItem f43360h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f43361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f43363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Set f43364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Restaurant f43365m;
    public String n;
    public boolean o;
    public String p;
    public final l p0;
    public final ObservableField p1;
    public final Function1 q;
    public final ObservableFloat r;
    public final ObservableBoolean s;
    public boolean t;
    public in.swiggy.android.listingkit.handlers.a u;
    public in.swiggy.android.commons.utils.contextservice.c v;
    public in.swiggy.android.analytics.interfaces.a w;
    public dagger.b x;
    public final ObservableBoolean x1;
    public in.swiggy.android.cartkit.interfaces.a y;
    public final ObservableBoolean y1;
    public in.swiggy.android.listingkit.interfaces.k z;

    public d(in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar2, MenuItem menuItem, int i2, boolean z, int i3, Set set, Restaurant restaurant, String str, boolean z2, boolean z3, in.swiggy.android.dls.span.d dVar, int i4) {
        in.swiggy.android.analytics.attribution.b bVar2 = (i4 & 4) != 0 ? null : bVar;
        MenuItem menuItem2 = (i4 & 16) != 0 ? null : menuItem;
        final int i5 = 0;
        int i6 = (i4 & 32) != 0 ? 0 : i2;
        boolean z4 = (i4 & 64) != 0 ? false : z;
        int i7 = (i4 & 128) != 0 ? 0 : i3;
        Set set2 = (i4 & 256) != 0 ? null : set;
        Restaurant restaurant2 = (i4 & 512) != 0 ? new Restaurant() : restaurant;
        String str2 = (i4 & 1024) != 0 ? null : str;
        final int i8 = 1;
        boolean z5 = (i4 & Barcode.FORMAT_PDF417) != 0 ? true : z2;
        boolean z6 = (i4 & 4096) != 0 ? true : z3;
        in.swiggy.android.dls.span.d dVar2 = (i4 & 16384) == 0 ? dVar : null;
        aVar.getClass();
        aVar2.getClass();
        restaurant2.getClass();
        this.f43356d = aVar;
        this.f43357e = analyticsData;
        this.f43358f = bVar2;
        this.f43359g = aVar2;
        this.f43360h = menuItem2;
        this.f43361i = i6;
        this.f43362j = z4;
        this.f43363k = i7;
        this.f43364l = set2;
        this.f43365m = restaurant2;
        this.n = str2;
        this.o = z5;
        this.p = "";
        this.q = dVar2;
        this.r = new ObservableFloat(z6 ? 0.0f : 1.0f);
        this.s = new ObservableBoolean(false);
        this.t = z6;
        this.N = new ObservableField();
        this.O = new ObservableField();
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableField();
        this.R = new ObservableInt();
        this.S = new ObservableInt();
        this.T = new ObservableField();
        this.V = new ObservableField();
        this.W = new ObservableField();
        this.X = new ObservableBoolean(z4);
        this.Y = new ObservableArrayList();
        this.Z = new ObservableInt(0);
        this.c0 = new LinkedHashSet();
        this.p0 = new l(this, i8);
        this.A0 = new ObservableField();
        this.C0 = new ObservableField();
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableBoolean(false);
        this.g1 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.p1 = new ObservableField("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/cross_sell_icon_lottie.lottie");
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableInt(0);
        this.C1 = new ArrayList();
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableFloat(1.0f);
        this.V1 = new ObservableInt();
        this.Z1 = new ObservableBoolean(false);
        this.a2 = new ObservableBoolean(false);
        this.b2 = new ObservableInt();
        this.c2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.crosssell.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i5;
                d dVar3 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = dVar3.f43356d;
                        RequestContextMetadata contextMetadata = aVar4.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = aVar4.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        return dVar3.U3().getCart();
                    case 2:
                        return Integer.valueOf(dVar3.Z3().n(g.dimen_4dp));
                    case 3:
                        return new a(dVar3.Z3().n(h.spacing_medium), ((Number) dVar3.e2.getF87262a()).intValue());
                    default:
                        Restaurant restaurant3 = dVar3.f43365m;
                        ICartService iCartServiceU3 = dVar3.U3();
                        dagger.a aVar5 = dVar3.G;
                        if (aVar5 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj = aVar5.get();
                        obj.getClass();
                        return Boolean.valueOf(h0.u(restaurant3, iCartServiceU3, (IFeatureFlags) obj));
                }
            }
        });
        this.d2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.crosssell.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                d dVar3 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = dVar3.f43356d;
                        RequestContextMetadata contextMetadata = aVar4.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = aVar4.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        return dVar3.U3().getCart();
                    case 2:
                        return Integer.valueOf(dVar3.Z3().n(g.dimen_4dp));
                    case 3:
                        return new a(dVar3.Z3().n(h.spacing_medium), ((Number) dVar3.e2.getF87262a()).intValue());
                    default:
                        Restaurant restaurant3 = dVar3.f43365m;
                        ICartService iCartServiceU3 = dVar3.U3();
                        dagger.a aVar5 = dVar3.G;
                        if (aVar5 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj = aVar5.get();
                        obj.getClass();
                        return Boolean.valueOf(h0.u(restaurant3, iCartServiceU3, (IFeatureFlags) obj));
                }
            }
        });
        final int i9 = 2;
        this.e2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.crosssell.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                d dVar3 = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = dVar3.f43356d;
                        RequestContextMetadata contextMetadata = aVar4.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = aVar4.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        return dVar3.U3().getCart();
                    case 2:
                        return Integer.valueOf(dVar3.Z3().n(g.dimen_4dp));
                    case 3:
                        return new a(dVar3.Z3().n(h.spacing_medium), ((Number) dVar3.e2.getF87262a()).intValue());
                    default:
                        Restaurant restaurant3 = dVar3.f43365m;
                        ICartService iCartServiceU3 = dVar3.U3();
                        dagger.a aVar5 = dVar3.G;
                        if (aVar5 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj = aVar5.get();
                        obj.getClass();
                        return Boolean.valueOf(h0.u(restaurant3, iCartServiceU3, (IFeatureFlags) obj));
                }
            }
        });
        final int i10 = 3;
        this.f2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.crosssell.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                d dVar3 = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = dVar3.f43356d;
                        RequestContextMetadata contextMetadata = aVar4.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = aVar4.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        return dVar3.U3().getCart();
                    case 2:
                        return Integer.valueOf(dVar3.Z3().n(g.dimen_4dp));
                    case 3:
                        return new a(dVar3.Z3().n(h.spacing_medium), ((Number) dVar3.e2.getF87262a()).intValue());
                    default:
                        Restaurant restaurant3 = dVar3.f43365m;
                        ICartService iCartServiceU3 = dVar3.U3();
                        dagger.a aVar5 = dVar3.G;
                        if (aVar5 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj = aVar5.get();
                        obj.getClass();
                        return Boolean.valueOf(h0.u(restaurant3, iCartServiceU3, (IFeatureFlags) obj));
                }
            }
        });
        final int i11 = 4;
        this.g2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dish.crosssell.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                d dVar3 = this.b;
                switch (i12) {
                    case 0:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = dVar3.f43356d;
                        RequestContextMetadata contextMetadata = aVar4.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = aVar4.getWidgetId();
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        return dVar3.U3().getCart();
                    case 2:
                        return Integer.valueOf(dVar3.Z3().n(g.dimen_4dp));
                    case 3:
                        return new a(dVar3.Z3().n(h.spacing_medium), ((Number) dVar3.e2.getF87262a()).intValue());
                    default:
                        Restaurant restaurant3 = dVar3.f43365m;
                        ICartService iCartServiceU3 = dVar3.U3();
                        dagger.a aVar5 = dVar3.G;
                        if (aVar5 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj = aVar5.get();
                        obj.getClass();
                        return Boolean.valueOf(h0.u(restaurant3, iCartServiceU3, (IFeatureFlags) obj));
                }
            }
        });
    }

    public static MenuItem S3(in.swiggy.android.mvvm.base.a aVar) {
        if (aVar instanceof i0) {
            return ((i0) aVar).f43568a;
        }
        if (aVar instanceof in.swiggy.android.widgetitem.dishfirst.h) {
            return ((in.swiggy.android.widgetitem.dishfirst.h) aVar).f79450a.getMenuItem();
        }
        return null;
    }

    public static boolean f4(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (in.swiggy.android.accounts.utils.b.v().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (in.swiggy.android.accounts.utils.b.v().contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Set setI0 = CollectionsKt.I0(arrayList2);
        if (linkedHashSetH0.isEmpty()) {
            return true;
        }
        Set set2 = setI0;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return true;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (!linkedHashSetH0.contains((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void R3() {
        if (this.a2.b) {
            return;
        }
        if (this.y1.b) {
            in.swiggy.android.listingkit.handlers.a aVar = this.u;
            if (aVar != null) {
                aVar.Q0(this.f43356d);
            }
        } else {
            this.f43362j = !this.f43362j;
            l4();
            i4();
            m4(true);
            this.X.f(this.f43362j);
        }
        k4(false);
        Function1 function1 = this.q;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.f43362j));
        } else {
            k().d(X3("click-cross-sell-expand-collapse-button", (Map) this.c2.getF87262a()));
        }
    }

    public final boolean T3(String str, int i2, LinkedHashSet linkedHashSet) {
        str.getClass();
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = this.f43356d;
        ArrayList arrayList = (ArrayList) aVar.b().b().b().get(str);
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                ListingMenuItem listingMenuItem = (ListingMenuItem) aVar.b().b().c().get((String) it.next());
                if (listingMenuItem != null) {
                    if (g4(listingMenuItem, i2, linkedHashSet)) {
                        i3++;
                    }
                    if (i3 >= aVar.b().g()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final ICartService U3() {
        ICartService iCartService = this.D;
        if (iCartService != null) {
            return iCartService;
        }
        ICartServiceProvider iCartServiceProvider = this.C;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        String str = this.f43365m.mId;
        if (str == null) {
            str = "";
        }
        f fVar = this.H;
        if (fVar == null) {
            Intrinsics.l("flowUtil");
            throw null;
        }
        boolean z = fVar.b.b;
        if (fVar != null) {
            ICartService iCartService2 = fVar.f30324a;
            return in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str, z, iCartService2 != null ? iCartService2 : null);
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final String V3() {
        MenuItem menuItem = this.f43360h;
        if (menuItem != null) {
            return menuItem.mId;
        }
        return null;
    }

    public final String W3() {
        String str;
        String str2 = this.f43362j ? "expanded" : "collapsed";
        ArrayList arrayList = new ArrayList();
        Iterator it = this.C1.iterator();
        while (it.hasNext()) {
            MenuItem menuItemS3 = S3((in.swiggy.android.mvvm.base.a) it.next());
            if (menuItemS3 != null && (str = menuItemS3.mId) != null) {
                arrayList.add(str);
            }
        }
        String strV3 = V3();
        if (strV3 == null) {
            strV3 = "";
        }
        String strK = i.k("{}", "source_item_id", strV3);
        String str3 = this.n;
        String strM = i.m(i.m(i.m(strK, "source_item_section", str3 != null ? str3 : ""), "state", str2), "shown_item_ids", arrayList.toString());
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((in.swiggy.android.repositories.cart.interfaces.cart.a) this.d2.getF87262a()).B().iterator();
        while (it2.hasNext()) {
            arrayList2.add(((MenuItemInCart) it2.next()).m().mId);
        }
        return i.m(strM, "soft_cart_items", arrayList2.toString());
    }

    public final in.swiggy.android.analytics.gtm.c X3(String str, Map map) {
        String screenName;
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        AnalyticsData analyticsData = this.f43357e;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "menu";
        }
        String str2 = this.f43365m.mId;
        String strValueOf = String.valueOf(this.f43361i);
        String strW3 = W3();
        String strValueOf2 = String.valueOf(((Boolean) this.g2.getF87262a()).booleanValue());
        strValueOf2.getClass();
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        linkedHashMap.put("is_extra_offer_unlocked", strValueOf2);
        in.swiggy.android.analytics.gtm.c cVarI = aVarK.i(screenName, str, str2, strValueOf, strW3, linkedHashMap);
        cVarI.getClass();
        return cVarI;
    }

    public final float Y3() {
        int iN;
        boolean z;
        int iIntValue;
        int iIntValue2;
        ArrayList arrayList = this.C1;
        Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
        in.swiggy.android.widgetitem.dishfirst.h hVar = objFirstOrNull instanceof in.swiggy.android.widgetitem.dishfirst.h ? (in.swiggy.android.widgetitem.dishfirst.h) objFirstOrNull : null;
        if (hVar == null) {
            if (h4()) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                        if (aVar instanceof i0) {
                            i0 i0Var = (i0) aVar;
                            if (h0.c0(i0Var.f43568a, i0Var.b)) {
                                z = true;
                                break;
                            }
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                ObservableInt observableInt = this.V1;
                if (observableInt.b == 1) {
                    iN = z ? Z3().n(g.dimen_130dp) : Z3().n(g.dimen_118dp);
                } else if (z) {
                    int iN2 = Z3().n(g.dimen_124dp);
                    int iN3 = Z3().n(h.spacing_x_large);
                    int i2 = observableInt.b;
                    iIntValue = iN2 * i2;
                    iIntValue2 = (i2 - 1) * iN3;
                } else {
                    iN = Z3().n(g.dimen_250dp);
                }
            } else {
                iN = Z3().n(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_default_height);
            }
            return Z3().n(h.spacing_x_small) + iN;
        }
        iIntValue = ((Number) hVar.E.getF87262a()).intValue();
        iIntValue2 = ((Number) this.e2.getF87262a()).intValue();
        iN = iIntValue2 + iIntValue;
        return Z3().n(h.spacing_x_small) + iN;
    }

    public final k Z3() {
        k kVar = this.B;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void a4() {
        k().a(X3("impression-cross-sell", (Map) this.c2.getF87262a()));
        ObservableArrayList observableArrayList = this.Y;
        if (observableArrayList == null || !observableArrayList.isEmpty()) {
            Iterator<T> it = observableArrayList.iterator();
            while (it.hasNext()) {
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof s) {
                    this.c0.clear();
                    ObservableInt observableInt = this.Z;
                    observableInt.f(observableInt.b + 1);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
    public final void b4(String str) {
        int iF;
        boolean z;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar;
        char c2;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        boolean z2;
        MenuItem menuItem;
        String str2;
        String str3;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = this.f43356d;
        ArrayList arrayList = (ArrayList) aVar2.b().b().b().get(V3());
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            iF = 0;
            while (it.hasNext()) {
                ListingMenuItem listingMenuItem = (ListingMenuItem) aVar2.b().b().c().get((String) it.next());
                if (listingMenuItem != null && g4(listingMenuItem, this.f43363k, this.f43364l)) {
                    iF++;
                }
            }
        } else {
            iF = 0;
        }
        if (iF >= aVar2.b().f()) {
            iF = aVar2.b().f();
        }
        char c3 = 2;
        ObservableInt observableInt = this.V1;
        boolean z3 = true;
        if (iF <= 3 || !h4() || c4()) {
            observableInt.f(1);
            this.W1 = iF;
        } else {
            observableInt.f(2);
            this.W1 = (int) Math.ceil(iF / 2.0f);
        }
        ObservableArrayList observableArrayList = this.Y;
        ArrayList arrayList2 = this.C1;
        ArrayList arrayListJ0 = CollectionsKt.j0(observableArrayList, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayListJ0) {
            if (obj instanceof in.swiggy.android.widgetitem.dishfirst.h) {
                arrayList3.add(obj);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            ((in.swiggy.android.widgetitem.dishfirst.h) it2.next()).onDestroy();
        }
        arrayList2.clear();
        observableArrayList.clear();
        ArrayList arrayList4 = (ArrayList) aVar2.b().b().b().get(V3());
        if (arrayList4 != null) {
            for (Iterator it3 = arrayList4.iterator(); it3.hasNext(); it3 = it3) {
                ListingMenuItem listingMenuItem2 = (ListingMenuItem) aVar2.b().b().c().get((String) it3.next());
                if (listingMenuItem2 == null || arrayList2.size() >= aVar2.b().f() || !g4(listingMenuItem2, this.f43363k, this.f43364l)) {
                    aVar = aVar2;
                    c2 = c3;
                } else {
                    boolean zD4 = d4();
                    AnalyticsData analyticsDataCopyWithModifiedValue = this.f43357e;
                    if (zD4) {
                        if (str != 0 && str.length() != 0) {
                            if (analyticsDataCopyWithModifiedValue != null) {
                                analyticsDataCopyWithModifiedValue = analyticsDataCopyWithModifiedValue.copyWithModifiedContext(str);
                            } else {
                                analyticsData = null;
                            }
                        }
                        analyticsData = analyticsDataCopyWithModifiedValue;
                    } else if (analyticsDataCopyWithModifiedValue != null) {
                        String str4 = listingMenuItem2.getMenuItem().mId;
                        str4.getClass();
                        analyticsDataCopyWithModifiedValue = analyticsDataCopyWithModifiedValue.copyWithModifiedValue(str4);
                        analyticsData = analyticsDataCopyWithModifiedValue;
                    } else {
                        analyticsData = null;
                    }
                    if (c4()) {
                        int size = arrayList2.size();
                        if (analyticsData == null) {
                            analyticsData = new AnalyticsData("menu", listingMenuItem2.getMenuItem().mId, null, null, null, null, null, null, 252, null);
                        }
                        Restaurant restaurant = this.f43365m;
                        boolean z4 = z3;
                        AnalyticsData analyticsDataCopyWithModifiedImpressionObjectName = analyticsData.copyWithModifiedValue(restaurant.mId + "~" + listingMenuItem2.getMenuItem().mId).copyWithModifiedImpressionObjectName("impression-favorite-dish-item");
                        r rVar = t.f32023a;
                        ObservableBoolean observableBoolean = this.y1;
                        Map mapQ = androidx.compose.ui.unit.a.q("section", observableBoolean.b ? "99 cross sell" : "cross sell");
                        aVar = aVar2;
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        z1 z1Var = z1.f88597a;
                        AnalyticsData analyticsDataCopy$default = AnalyticsData.copy$default(analyticsDataCopyWithModifiedImpressionObjectName.copyWithModifiedContext(rVar2.d(new r0(z1Var, z1Var), mapQ)), null, null, null, null, null, Integer.valueOf(size), null, null, 223, null);
                        in.swiggy.android.cartkit.interfaces.a aVar3 = this.y;
                        if (aVar3 == null) {
                            Intrinsics.l("cartCommunicationService");
                            throw null;
                        }
                        in.swiggy.android.listingkit.handlers.a aVar4 = this.u;
                        in.swiggy.android.dishkit.interfaces.a aVar5 = this.A;
                        in.swiggy.android.listingkit.interfaces.k kVar = this.z;
                        if (kVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        String strValueOf = String.valueOf(size);
                        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
                        if (contextMetadata != null) {
                            contextMetadata.getRequestId();
                        }
                        dagger.a aVar6 = this.M;
                        if (aVar6 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar6.get())).a();
                        ArrayList arrayList5 = (ArrayList) aVar.b().b().b().get(V3());
                        if (arrayList5 == null || arrayList5.isEmpty()) {
                            analyticsData2 = analyticsDataCopy$default;
                            z2 = false;
                        } else {
                            Iterator it4 = arrayList5.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    analyticsData2 = analyticsDataCopy$default;
                                    ListingMenuItem listingMenuItem3 = (ListingMenuItem) aVar.b().b().c().get((String) it4.next());
                                    if (listingMenuItem3 == null || (menuItem = listingMenuItem3.getMenuItem()) == null || (str2 = menuItem.rating) == null || str2.length() == 0 || (str3 = menuItem.ratingCountV2) == null || str3.length() == 0) {
                                        analyticsDataCopy$default = analyticsData2;
                                    } else {
                                        z2 = z4;
                                    }
                                } else {
                                    analyticsData2 = analyticsDataCopy$default;
                                    z2 = false;
                                }
                            }
                        }
                        String strValueOf2 = String.valueOf(this.f43361i);
                        dagger.a aVar7 = this.G;
                        if (aVar7 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj2 = aVar7.get();
                        obj2.getClass();
                        in.swiggy.android.widgetitem.dishfirst.h hVar = new in.swiggy.android.widgetitem.dishfirst.h(listingMenuItem2, restaurant, analyticsData2, this.f43359g, aVar3, aVar4, aVar5, kVar, strValueOf, appTypeA, z2, false, null, strValueOf2, (IFeatureFlags) obj2, null, false, androidx.compose.ui.unit.a.q("section", observableBoolean.b ? "99 cross sell" : "cross sell"), Integer.valueOf(g.dimen_4dp), 196608);
                        dagger.a aVar8 = this.K;
                        if (aVar8 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj3 = aVar8.get();
                        obj3.getClass();
                        hVar.t = (j) obj3;
                        dagger.a aVar9 = this.J;
                        if (aVar9 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        Object obj4 = aVar9.get();
                        obj4.getClass();
                        hVar.v = (in.swiggy.android.commonsui.utils.dls.i) obj4;
                        dagger.a aVar10 = this.L;
                        if (aVar10 == null) {
                            Intrinsics.l("differentialAppExperienceProvider");
                            throw null;
                        }
                        Object obj5 = aVar10.get();
                        obj5.getClass();
                        hVar.u = (in.swiggy.android.differentialapps.b) obj5;
                        ICartServiceProvider iCartServiceProvider = this.C;
                        if (iCartServiceProvider == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        hVar.w = iCartServiceProvider;
                        ICartService iCartServiceU3 = U3();
                        iCartServiceU3.getClass();
                        hVar.x = iCartServiceU3;
                        in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        hVar.y = cVar;
                        hVar.z = Z3();
                        hVar.A = k();
                        hVar.init();
                        arrayList2.add(hVar);
                        z3 = z4;
                        c2 = 2;
                    } else {
                        aVar = aVar2;
                        boolean z5 = z3;
                        MenuItem menuItem2 = listingMenuItem2.getMenuItem();
                        Restaurant restaurant2 = this.f43365m;
                        in.swiggy.android.cartkit.interfaces.a aVar11 = this.y;
                        if (aVar11 == null) {
                            Intrinsics.l("cartCommunicationService");
                            throw null;
                        }
                        in.swiggy.android.dishkit.interfaces.a aVar12 = this.A;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = this.z;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        int size2 = arrayList2.size() + 1;
                        String str5 = this.n;
                        String str6 = str5 == null ? "" : str5;
                        String strV3 = V3();
                        String str7 = strV3 == null ? "" : strV3;
                        int size3 = arrayList2.size() + 1;
                        c2 = 2;
                        boolean z6 = (size3 == z5 || (size3 == 2 && observableInt.b == 2)) ? z5 ? 1 : 0 : false;
                        boolean z7 = ((int) ((float) Math.ceil((double) (((float) (arrayList2.size() + (z5 ? 1 : 0))) / ((float) observableInt.b))))) == this.W1;
                        SharedPreferences sharedPreferences = this.F;
                        if (sharedPreferences == null) {
                            Intrinsics.l("mSharedPreferences");
                            throw null;
                        }
                        z3 = true;
                        i0 i0Var = new i0(menuItem2, restaurant2, analyticsData, this.f43359g, aVar11, aVar12, kVar2, size2, str6, str7, z6, z7, com.facebook.appevents.j.O(sharedPreferences.getString("cache_cross_sell_image", "true"), true), this.p);
                        dagger.b bVar = this.x;
                        if (bVar == null) {
                            Intrinsics.l("gridDishItemViewModelInjector");
                            throw null;
                        }
                        bVar.injectMembers(i0Var);
                        ICartServiceProvider iCartServiceProvider2 = this.C;
                        if (iCartServiceProvider2 == null) {
                            Intrinsics.l("cartServiceProvider");
                            throw null;
                        }
                        i0Var.r = iCartServiceProvider2;
                        i0Var.init();
                        arrayList2.add(i0Var);
                    }
                }
                c3 = c2;
                aVar2 = aVar;
            }
        }
        if (arrayList2.size() <= 0) {
            z3 = false;
        }
        this.T1.f(z3);
        boolean z8 = this.f43362j;
        ObservableInt observableInt2 = this.A1;
        ObservableFloat observableFloat = this.g1;
        if (z8) {
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            observableInt2.f((int) Y3());
            z = false;
        } else {
            observableFloat.f(Z3().n(h.spacing_medium));
            z = false;
            observableInt2.f(0);
        }
        k4(z);
        this.U1.f(1.0f);
        a4();
    }

    public final boolean c4() {
        if (d4() || this.f43356d.getWidgetType() != WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT) {
            return false;
        }
        dagger.a aVar = this.G;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = ((IFeatureFlags) aVar.get()).getValue("menu_cross_sell_compact_item_kill_switch");
        if (value == null) {
            value = "true";
        }
        return com.facebook.appevents.j.O(value, false);
    }

    public final boolean d4() {
        f fVar = this.H;
        if (fVar != null) {
            return fVar.b.b;
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final boolean e4(MenuItem menuItem) {
        menuItem.getClass();
        if (!d4()) {
            return ((in.swiggy.android.repositories.cart.interfaces.cart.a) this.d2.getF87262a()).J(menuItem);
        }
        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = U3().getDineoutCart();
        return (dineoutCart != null ? ((in.swiggy.android.docart.cart.a) dineoutCart).e(menuItem) : 0) > 0;
    }

    public final boolean g4(ListingMenuItem listingMenuItem, int i2, Set set) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            boolean z = false;
            if (set != null) {
                List list = listingMenuItem.getMenuItem().menuFilterIds;
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                if (f4(list, set) && !e4(listingMenuItem.getMenuItem())) {
                    z = true;
                }
            } else {
                int i3 = listingMenuItem.getMenuItem().crossSellFilterClassifier;
                boolean zE4 = e4(listingMenuItem.getMenuItem());
                if (!d4() || i2 == 7) {
                    if ((i3 & i2) == i3 && !zE4) {
                        z = true;
                    }
                } else if (i2 == i3 && !zE4) {
                    z = true;
                }
            }
            failure = Boolean.valueOf(z);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = Boolean.FALSE;
        }
        return ((Boolean) failure).booleanValue();
    }

    public final boolean h4() {
        in.swiggy.android.repositories.interfaces.b bVar = this.E;
        if (bVar != null) {
            return ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("cross_sell_variant", "1").equals(APIConstants.AUTH_OUTSIDE_PAYU) || this.y1.b;
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    public final void i4() {
        Iterator it = this.C1.iterator();
        it.getClass();
        boolean z = false;
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            MenuItem menuItemS3 = S3((in.swiggy.android.mvvm.base.a) next);
            String str = menuItemS3 != null ? menuItemS3.mImagePath : null;
            if (str != null && str.length() != 0) {
                i2++;
                if (i2 == 1) {
                    in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
                    if (cVar == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    this.A0.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, Z3().n(g.dimen_44dp), Z3().n(g.dimen_44dp), str, null, 56));
                } else if (i2 == 2) {
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = this.v;
                    if (cVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    this.C0.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar2, Z3().n(g.dimen_44dp), Z3().n(g.dimen_44dp), str, null, 56));
                } else {
                    continue;
                }
            }
        }
        this.x1.f(i2 < 2 && !this.f43362j);
        if (i2 >= 2 && !this.f43362j) {
            z = true;
        }
        this.c1.f(z);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2;
        int i3;
        this.e1.f(true);
        this.X.f(this.f43362j);
        l4();
        i4();
        m4(false);
        boolean zD4 = d4();
        ObservableInt observableInt = this.S;
        if (zD4) {
            this.b2.f(in.swiggy.dls.componentkit.d.white);
            observableInt.f(in.swiggy.dls.componentkit.d.white);
            i2 = in.swiggy.android.dls.f.colorBackgroundSecondary;
        } else {
            observableInt.f(in.swiggy.android.dls.g.slate05);
            i2 = in.swiggy.android.dls.f.colorBackgroundPrimary;
        }
        ThemeType themeType = ThemeType.LIGHT;
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i3 = q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = q.Theme_Swiggy_Dineout_Light;
        }
        this.R.f(Z3().t(i2, i3));
        String strE = this.f43356d.b().e();
        if (strE != null) {
            k kVar = this.I;
            if (kVar == null) {
                Intrinsics.l("mResourcesService");
                throw null;
            }
            Drawable drawableF = kVar.f(com.bumptech.glide.d.Q());
            drawableF.getClass();
            this.U = drawableF;
            in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            k kVar2 = this.I;
            if (kVar2 == null) {
                Intrinsics.l("mResourcesService");
                throw null;
            }
            int iN = kVar2.n(g.dimen_64dp);
            k kVar3 = this.I;
            if (kVar3 != null) {
                this.T.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, kVar3.n(g.dimen_64dp), strE, null, 56));
            } else {
                Intrinsics.l("mResourcesService");
                throw null;
            }
        }
    }

    public final void j4(boolean z) {
        this.t = z;
        this.s.f(false);
        this.r.f(z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final void k4(boolean z) {
        int i2;
        if (this.f43362j && d4()) {
            i2 = in.swiggy.dls.componentkit.d.white;
        } else if (this.f43362j) {
            i2 = in.swiggy.android.dish.f.solid_color_secondary_bg;
        } else {
            i2 = d4() ? in.swiggy.android.dish.f.cross_sell_collapse_dm_rounded_bg : in.swiggy.android.dish.f.cross_sell_collapse_rounded_bg;
        }
        this.b2.f(i2);
        this.a2.f(z);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f43357e;
    }

    public final void l4() {
        String str;
        boolean z = this.y1.b;
        ObservableField observableField = this.W;
        ObservableField observableField2 = this.V;
        int i2 = 0;
        ObservableBoolean observableBoolean = this.P;
        ObservableField observableField3 = this.N;
        if (z) {
            SharedPreferences sharedPreferences = this.F;
            if (sharedPreferences == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            observableField3.f(sharedPreferences.getString("menu_cross_sell_title_for_reorder", "Suggested pairings for"));
            MenuItem menuItem = this.f43360h;
            if (menuItem == null || (str = menuItem.mName) == null) {
                str = "";
            }
            observableField2.f(str);
            observableField.f("");
            observableBoolean.f(false);
            return;
        }
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = this.f43356d;
        observableField3.f(aVar.b().h());
        TextInfoV2 textInfoV2I = aVar.b().i();
        if (textInfoV2I != null) {
            this.O.f(in.swiggy.android.mxn.utils.a.d(textInfoV2I));
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
        }
        TextInfoV2 textInfoV2C = aVar.b().c();
        if (textInfoV2C != null) {
            this.Q.f(in.swiggy.android.mxn.utils.a.d(textInfoV2C));
        }
        ArrayList arrayList = this.C1;
        Iterator it = arrayList.iterator();
        it.getClass();
        String strConcat = "";
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            MenuItem menuItemS3 = S3((in.swiggy.android.mvvm.base.a) next);
            String str2 = menuItemS3 != null ? menuItemS3.mName : null;
            if (str2 == null) {
                str2 = "";
            }
            strConcat = strConcat.concat(str2);
            i2++;
            if (i2 >= 2) {
                break;
            } else if (i2 < arrayList.size()) {
                strConcat = strConcat.concat(", ");
            }
        }
        observableField2.f(strConcat);
        if (arrayList.size() - i2 > 0) {
            observableField.f(Z3().d(in.swiggy.android.dish.j.more_item_text, Integer.valueOf(arrayList.size() - i2)));
        } else {
            observableField.f("");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m4(boolean z) {
        Object[] objArr = 0;
        final int i2 = 1;
        if (!z) {
            boolean z2 = this.f43362j;
            ObservableArrayList observableArrayList = this.Y;
            if (z2) {
                observableArrayList.clear();
                observableArrayList.addAll(this.C1);
                this.U1.f(1.0f);
            } else {
                observableArrayList.clear();
            }
            this.T1.f(observableArrayList.size() > 0);
            return;
        }
        ValueAnimator valueAnimator = this.X1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.Y1;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        boolean z3 = this.f43362j;
        float fY3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.g1.b, z3 ? 0.0f : Z3().n(h.spacing_medium));
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.dish.crosssell.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        valueAnimator3.getClass();
                        ObservableInt observableInt = dVar.A1;
                        ObservableFloat observableFloat = dVar.U1;
                        ObservableBoolean observableBoolean = dVar.T1;
                        Object animatedValue = valueAnimator3.getAnimatedValue();
                        animatedValue.getClass();
                        observableInt.f((int) ((Float) animatedValue).floatValue());
                        boolean z4 = dVar.f43362j;
                        if (!z4 || observableInt.b != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            if (!z4 || observableInt.b != dVar.Y3()) {
                                if (!dVar.f43362j && observableInt.b == dVar.Y3()) {
                                    observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    observableBoolean.f(true);
                                    break;
                                } else if (!dVar.f43362j && observableInt.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    observableBoolean.f(false);
                                    dVar.e1.f(true);
                                    break;
                                }
                            } else {
                                new Handler().postDelayed(new in.swiggy.android.commonsui.swipeslider.e(dVar, 9), 25L);
                                break;
                            }
                        } else {
                            observableBoolean.f(true);
                            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            break;
                        }
                        break;
                    default:
                        valueAnimator3.getClass();
                        ObservableFloat observableFloat2 = dVar.g1;
                        Object animatedValue2 = valueAnimator3.getAnimatedValue();
                        animatedValue2.getClass();
                        observableFloat2.f(((Float) animatedValue2).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.X1 = valueAnimatorOfFloat;
        if (this.f43362j) {
            fY3 = Y3();
        }
        ValueAnimator valueAnimator3 = this.Y1;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.Y1;
        if (valueAnimator4 != null) {
            valueAnimator4.removeAllListeners();
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.A1.b, fY3);
        valueAnimatorOfFloat2.setDuration(150L);
        valueAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        final Object[] objArr2 = objArr == true ? 1 : 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: in.swiggy.android.dish.crosssell.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                int i3 = objArr2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        valueAnimator5.getClass();
                        ObservableInt observableInt = dVar.A1;
                        ObservableFloat observableFloat = dVar.U1;
                        ObservableBoolean observableBoolean = dVar.T1;
                        Object animatedValue = valueAnimator5.getAnimatedValue();
                        animatedValue.getClass();
                        observableInt.f((int) ((Float) animatedValue).floatValue());
                        boolean z4 = dVar.f43362j;
                        if (!z4 || observableInt.b != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            if (!z4 || observableInt.b != dVar.Y3()) {
                                if (!dVar.f43362j && observableInt.b == dVar.Y3()) {
                                    observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    observableBoolean.f(true);
                                    break;
                                } else if (!dVar.f43362j && observableInt.b == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    observableBoolean.f(false);
                                    dVar.e1.f(true);
                                    break;
                                }
                            } else {
                                new Handler().postDelayed(new in.swiggy.android.commonsui.swipeslider.e(dVar, 9), 25L);
                                break;
                            }
                        } else {
                            observableBoolean.f(true);
                            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            break;
                        }
                        break;
                    default:
                        valueAnimator5.getClass();
                        ObservableFloat observableFloat2 = dVar.g1;
                        Object animatedValue2 = valueAnimator5.getAnimatedValue();
                        animatedValue2.getClass();
                        observableFloat2.f(((Float) animatedValue2).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat2.start();
        this.Y1 = valueAnimatorOfFloat2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        a4();
    }
}

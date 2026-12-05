package in.swiggy.android.menupage.provider;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.appevents.j;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.storyView.model.BrandPageMediaType;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.dish.dishviewmodels.p0;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.instamart_tooltip_kit.e1;
import in.swiggy.android.instamart_tooltip_kit.y0;
import in.swiggy.android.listingkit.interfaces.t;
import in.swiggy.android.menu.header.MenuHeaderViewModelV4$MenuHeaderActions;
import in.swiggy.android.menu.header.MenuHeaderViewModelV5$MenuHeaderActions;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.menupage.viewmodel.g;
import in.swiggy.android.menupage.viewmodel.i;
import in.swiggy.android.menupage.viewmodel.m;
import in.swiggy.android.menupage.viewmodel.x;
import in.swiggy.android.menupage.widgetviewmodel.MenuFilterAction;
import in.swiggy.android.menupage.widgetviewmodel.k;
import in.swiggy.android.menupage.widgetviewmodel.r;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.network.requests.o;
import in.swiggy.android.viewmodelfactoryutils.l;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.listingkit.handlers.a, in.swiggy.android.dishkit.interfaces.a, in.swiggy.android.mxn.feature.home.offer.f, in.swiggy.android.listingkit.handlers.c {
    public h1 A;
    public in.swiggy.android.dish.crosssell.d A0;
    public Function0 A1;
    public in.swiggy.android.cappingsdk.b B;
    public in.swiggy.android.commons.utils.a C;
    public k C0;
    public final Lazy C1;
    public in.swiggy.android.commons.utils.contextservice.c D;
    public in.swiggy.android.repositories.interfaces.b E;
    public p F;
    public ICartService G;
    public in.swiggy.android.analytics.interfaces.a H;
    public SharedPreferences I;
    public IFeatureFlags J;
    public dagger.b K;
    public dagger.b L;
    public dagger.b M;
    public in.swiggy.grouporder.a N;
    public in.swiggy.android.widgetitem.dishfirst.kit.c O;
    public final HashMap P;
    public final Lazy Q;
    public final HashMap R;
    public in.swiggy.android.menupage.viewmodel.e S;
    public boolean T;
    public final Lazy T1;
    public int U;
    public boolean U1;
    public String V;
    public boolean V1;
    public String W;
    public String[] W1;
    public final ObservableField X;
    public int X1;
    public ImageViewState Y;
    public final ObservableField Y1;
    public String Z;
    public final Lazy Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menupage.viewmodel.d f56517a;
    public final Lazy a2;
    public final ObservableArrayList b;
    public final Lazy b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f56518c;
    public boolean c0;
    public in.swiggy.android.menucommons.viewmodel.d c1;
    public final Lazy c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f56519d;
    public final in.swiggy.android.food.feature.offers.bottomsheet.a d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f56520e;
    public final ObservableArrayList e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f56521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function1 f56522g;
    public x g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f56523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.jvm.functions.c f56524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f56525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.relevance.b f56526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.reactivex.disposables.a f56527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f56528m;
    public final d0 n;
    public final String o;
    public final c0 p;
    public final ArrayList p0;
    public int p1;
    public final i q;
    public final Function0 r;
    public boolean s;
    public in.swiggy.android.mvvm.services.k t;
    public FilterUiType u;
    public in.swiggy.android.menupage.profilingsignal.b v;
    public in.swiggy.android.dish.browsability.a w;
    public in.swiggy.android.menucommons.intefaces.c x;
    public Function0 x1;
    public dagger.a y;
    public Function0 y1;
    public l z;

    public e(in.swiggy.android.menupage.viewmodel.d dVar, ObservableArrayList observableArrayList, m mVar, in.swiggy.android.menupage.viewmodel.f fVar, in.swiggy.android.menupage.viewmodel.f fVar2, i iVar, in.swiggy.android.menupage.viewmodel.f fVar3, Function0 function0, g gVar, in.swiggy.android.menu.impl.a aVar, in.swiggy.android.tejas.feature.relevance.b bVar, io.reactivex.disposables.a aVar2, in.swiggy.koordinates.compass.core.b bVar2, d0 d0Var, String str, c0 c0Var, i iVar2, Function0 function1) {
        dVar.getClass();
        observableArrayList.getClass();
        fVar.getClass();
        gVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        d0Var.getClass();
        this.f56517a = dVar;
        this.b = observableArrayList;
        this.f56518c = mVar;
        this.f56519d = fVar;
        this.f56520e = fVar2;
        this.f56521f = iVar;
        this.f56522g = fVar3;
        this.f56523h = function0;
        this.f56524i = gVar;
        this.f56525j = aVar;
        this.f56526k = bVar;
        this.f56527l = aVar2;
        this.f56528m = bVar2;
        this.n = d0Var;
        this.o = str;
        this.p = c0Var;
        this.q = iVar2;
        this.r = function1;
        this.P = new HashMap();
        this.Q = LazyKt.lazy(new in.swiggy.android.lottieloader.b(7));
        this.R = new HashMap();
        EmptyList emptyList = EmptyList.f87280a;
        this.S = new in.swiggy.android.menupage.viewmodel.e(emptyList, emptyList);
        this.U = Integer.MAX_VALUE;
        this.X = new ObservableField(new r());
        this.Y = ImageViewState.IMAGE_VIEW_INVALID;
        this.Z = "";
        this.p0 = new ArrayList();
        this.e1 = new ObservableArrayList();
        this.p1 = -1;
        final int i2 = 1;
        this.C1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.provider.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                boolean z = false;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf((((Number) eVar.b2.getF87262a()).intValue() * 16) / 9);
                    case 1:
                        HashMap map = j.O(eVar.j().getValue("menu_shimmer_v5_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) ? (HashMap) f.b.getF87262a() : (HashMap) f.f56530c.getF87262a();
                        dagger.a aVar3 = eVar.y;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                        map2.putAll(map);
                        return map2;
                    case 2:
                        if (StringsKt.K(((h) eVar.o()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new in.swiggy.android.menupage.usecase.c(eVar.p);
                    case 4:
                        SharedPreferences sharedPreferences = eVar.I;
                        if (sharedPreferences != null) {
                            return new e1(sharedPreferences, eVar.j());
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    default:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).b.d());
                }
            }
        });
        final int i3 = 2;
        this.T1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.provider.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                boolean z = false;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf((((Number) eVar.b2.getF87262a()).intValue() * 16) / 9);
                    case 1:
                        HashMap map = j.O(eVar.j().getValue("menu_shimmer_v5_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) ? (HashMap) f.b.getF87262a() : (HashMap) f.f56530c.getF87262a();
                        dagger.a aVar3 = eVar.y;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                        map2.putAll(map);
                        return map2;
                    case 2:
                        if (StringsKt.K(((h) eVar.o()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new in.swiggy.android.menupage.usecase.c(eVar.p);
                    case 4:
                        SharedPreferences sharedPreferences = eVar.I;
                        if (sharedPreferences != null) {
                            return new e1(sharedPreferences, eVar.j());
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    default:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).b.d());
                }
            }
        });
        this.V1 = true;
        this.X1 = Integer.MAX_VALUE;
        this.Y1 = new ObservableField(Boolean.FALSE);
        final int i4 = 3;
        this.Z1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.provider.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                boolean z = false;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf((((Number) eVar.b2.getF87262a()).intValue() * 16) / 9);
                    case 1:
                        HashMap map = j.O(eVar.j().getValue("menu_shimmer_v5_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) ? (HashMap) f.b.getF87262a() : (HashMap) f.f56530c.getF87262a();
                        dagger.a aVar3 = eVar.y;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                        map2.putAll(map);
                        return map2;
                    case 2:
                        if (StringsKt.K(((h) eVar.o()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new in.swiggy.android.menupage.usecase.c(eVar.p);
                    case 4:
                        SharedPreferences sharedPreferences = eVar.I;
                        if (sharedPreferences != null) {
                            return new e1(sharedPreferences, eVar.j());
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    default:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).b.d());
                }
            }
        });
        final int i5 = 4;
        this.a2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.provider.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                boolean z = false;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        return Integer.valueOf((((Number) eVar.b2.getF87262a()).intValue() * 16) / 9);
                    case 1:
                        HashMap map = j.O(eVar.j().getValue("menu_shimmer_v5_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) ? (HashMap) f.b.getF87262a() : (HashMap) f.f56530c.getF87262a();
                        dagger.a aVar3 = eVar.y;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                        map2.putAll(map);
                        return map2;
                    case 2:
                        if (StringsKt.K(((h) eVar.o()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new in.swiggy.android.menupage.usecase.c(eVar.p);
                    case 4:
                        SharedPreferences sharedPreferences = eVar.I;
                        if (sharedPreferences != null) {
                            return new e1(sharedPreferences, eVar.j());
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    default:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).b.d());
                }
            }
        });
        final int i6 = 5;
        this.b2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.provider.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                boolean z = false;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        return Integer.valueOf((((Number) eVar.b2.getF87262a()).intValue() * 16) / 9);
                    case 1:
                        HashMap map = j.O(eVar.j().getValue("menu_shimmer_v5_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) ? (HashMap) f.b.getF87262a() : (HashMap) f.f56530c.getF87262a();
                        dagger.a aVar3 = eVar.y;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                        map2.putAll(map);
                        return map2;
                    case 2:
                        if (StringsKt.K(((h) eVar.o()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new in.swiggy.android.menupage.usecase.c(eVar.p);
                    case 4:
                        SharedPreferences sharedPreferences = eVar.I;
                        if (sharedPreferences != null) {
                            return new e1(sharedPreferences, eVar.j());
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    default:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).b.d());
                }
            }
        });
        final int i7 = 0;
        this.c2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menupage.provider.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                boolean z = false;
                e eVar = this.b;
                switch (i8) {
                    case 0:
                        return Integer.valueOf((((Number) eVar.b2.getF87262a()).intValue() * 16) / 9);
                    case 1:
                        HashMap map = j.O(eVar.j().getValue("menu_shimmer_v5_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) ? (HashMap) f.b.getF87262a() : (HashMap) f.f56530c.getF87262a();
                        dagger.a aVar3 = eVar.y;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        HashMap map2 = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                        map2.putAll(map);
                        return map2;
                    case 2:
                        if (StringsKt.K(((h) eVar.o()).b("browsability_xp", "old_ui"), "new_ui", false) && !((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    case 3:
                        return new in.swiggy.android.menupage.usecase.c(eVar.p);
                    case 4:
                        SharedPreferences sharedPreferences = eVar.I;
                        if (sharedPreferences != null) {
                            return new e1(sharedPreferences, eVar.j());
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    default:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).b.d());
                }
            }
        });
        this.d2 = new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 29);
    }

    public static /* synthetic */ ArrayList A(e eVar, List list, String str, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return eVar.z(str, null, list);
    }

    public static void C(ObservableArrayList observableArrayList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.menu.category.h) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.menu.category.h) it.next()).J.f(false);
        }
        in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) CollectionsKt.d0(arrayList);
        if (hVar != null) {
            hVar.J.f(true);
            ArrayList arrayList2 = hVar.f55691f;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (obj2 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                    arrayList3.add(obj2);
                }
            }
            in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) CollectionsKt.d0(arrayList3);
            if (c0Var != null) {
                c0Var.C1.f(false);
                c0Var.T1.f(false);
            }
        }
    }

    public final void D(in.swiggy.android.mvvm.base.a aVar) {
        boolean z = aVar instanceof in.swiggy.android.dish.dishviewmodels.c0;
        ObservableArrayList observableArrayList = this.b;
        HashMap map = this.P;
        if (!z) {
            if (aVar instanceof in.swiggy.android.dish.reorder.a) {
                map.put(Integer.valueOf(Integer.hashCode(((in.swiggy.android.dish.reorder.a) aVar).f43794d.f43734a)), Integer.valueOf(observableArrayList.indexOf(aVar)));
            }
        } else {
            in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar;
            map.put(Integer.valueOf(c0Var.L.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            ImageViewState imageViewState = this.Y;
            if (imageViewState != ImageViewState.IMAGE_VIEW_INVALID) {
                c0Var.q4(imageViewState == ImageViewState.IMAGE_VIEW_ENLARGED);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void E(List list, boolean z) {
        Object next;
        int menuCategoryCount;
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            boolean z2 = aVar instanceof in.swiggy.android.menu.category.m;
            HashMap map = this.P;
            ObservableArrayList observableArrayList = this.b;
            if (z2) {
                int iIndexOf = observableArrayList.indexOf(aVar);
                in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) aVar;
                ArrayList arrayList = mVar.f55714f;
                map.put(Integer.valueOf(mVar.f55713e.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
                if (z && mVar.r.b) {
                    observableArrayList.addAll(iIndexOf + 1, arrayList);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        D((in.swiggy.android.mvvm.base.a) it2.next());
                    }
                }
            } else if (aVar instanceof k) {
                map.put(Integer.valueOf(((k) aVar).f57031e.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
                this.U = observableArrayList.indexOf(aVar);
            } else if (aVar instanceof in.swiggy.android.feature.menuv2.viewmodel.k) {
                map.put(Integer.valueOf(((in.swiggy.android.feature.menuv2.viewmodel.k) aVar).f49599d.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            } else if (aVar instanceof in.swiggy.android.menu.category.h) {
                int iIndexOf2 = observableArrayList.indexOf(aVar);
                in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) aVar;
                ArrayList arrayList2 = hVar.f55691f;
                ListingCardEntity listingCardEntity = hVar.f55690e;
                map.put(Integer.valueOf(listingCardEntity != null ? listingCardEntity.hashCode() : 0), Integer.valueOf(iIndexOf2));
                if (z && hVar.H.b) {
                    observableArrayList.addAll(iIndexOf2 + 1, arrayList2);
                    if (hVar.f55696k != null) {
                        Iterator it3 = arrayList2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) next;
                            if ((aVar2 instanceof u) && (((u) aVar2).f59351a.getData().getWidgetItem() instanceof GridDishFirstSection)) {
                                break;
                            }
                        }
                        in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) next;
                        if (aVar3 == null || !(aVar3 instanceof u)) {
                            menuCategoryCount = 0;
                        } else {
                            GridWidgetItem widgetItem = ((u) aVar3).f59351a.getData().getWidgetItem();
                            widgetItem.getClass();
                            menuCategoryCount = ((GridDishFirstSection) widgetItem).getMenuCategoryCount();
                        }
                        hVar.t.q(hVar, in.swiggy.android.menu.category.h.p0[0], Integer.valueOf(menuCategoryCount));
                        hVar.u = hVar.V3(hVar.S3(), true);
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        D((in.swiggy.android.mvvm.base.a) it4.next());
                    }
                }
            } else if (aVar instanceof in.swiggy.android.dish.toppicks.a) {
                int iIndexOf3 = observableArrayList.indexOf(aVar);
                if (z) {
                    for (in.swiggy.android.mvvm.base.a aVar4 : ((in.swiggy.android.dish.toppicks.a) aVar).f43838e) {
                        if (aVar4 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                            map.put(Integer.valueOf(((in.swiggy.android.dish.dishviewmodels.c0) aVar4).L.hashCode()), Integer.valueOf(iIndexOf3));
                        }
                    }
                }
            } else if (aVar instanceof x) {
                H((x) aVar);
            } else if (aVar instanceof in.swiggy.android.menu.category.j) {
                int iIndexOf4 = observableArrayList.indexOf(aVar);
                in.swiggy.android.menu.category.j jVar = (in.swiggy.android.menu.category.j) aVar;
                ArrayList<in.swiggy.android.mvvm.base.a> arrayList3 = jVar.f55701e;
                map.put(Integer.valueOf(jVar.f55700d.hashCode()), Integer.valueOf(iIndexOf4));
                if (z && jVar.r.b) {
                    observableArrayList.addAll(iIndexOf4 + 1, arrayList3);
                }
                for (in.swiggy.android.mvvm.base.a aVar5 : arrayList3) {
                    aVar5.getClass();
                    p0 p0Var = (p0) aVar5;
                    p0Var.Y3(this.Y == ImageViewState.IMAGE_VIEW_ENLARGED);
                    String str = jVar.p;
                    str.getClass();
                    p0Var.Q = str;
                }
            }
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        this.f56525j.e("MenuFragmentViewModel", listingMenuItem.getMenuItem(), restaurant, analyticsData, new in.swiggy.android.lottieloader.b(6), z);
    }

    public final void G(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            boolean z = aVar instanceof in.swiggy.android.menu.category.m;
            HashMap map = this.P;
            ObservableArrayList observableArrayList = this.b;
            if (z) {
                map.put(Integer.valueOf(((in.swiggy.android.menu.category.m) aVar).f55713e.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            } else if (aVar instanceof k) {
                map.put(Integer.valueOf(((k) aVar).f57031e.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
                this.U = observableArrayList.indexOf(aVar);
            } else if (aVar instanceof in.swiggy.android.feature.menuv2.viewmodel.k) {
                map.put(Integer.valueOf(((in.swiggy.android.feature.menuv2.viewmodel.k) aVar).f49599d.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            } else if (aVar instanceof in.swiggy.android.menu.category.h) {
                ListingCardEntity listingCardEntity = ((in.swiggy.android.menu.category.h) aVar).f55690e;
                map.put(Integer.valueOf(listingCardEntity != null ? listingCardEntity.hashCode() : 0), Integer.valueOf(observableArrayList.indexOf(aVar)));
            } else if (aVar instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                map.put(Integer.valueOf(((in.swiggy.android.dish.dishviewmodels.c0) aVar).L.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            } else if (aVar instanceof in.swiggy.android.dish.crosssell.d) {
                map.put(Integer.valueOf(((in.swiggy.android.dish.crosssell.d) aVar).f43356d.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            } else if (aVar instanceof x) {
                H((x) aVar);
            } else if (aVar instanceof u) {
                map.put(Integer.valueOf(((u) aVar).f59351a.hashCode()), Integer.valueOf(observableArrayList.indexOf(aVar)));
            }
        }
    }

    public final void H(x xVar) {
        int i2 = 0;
        for (Object obj : xVar.f56944e) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            boolean z = aVar instanceof in.swiggy.android.dish.dishviewmodels.c0;
            ObservableArrayList observableArrayList = this.b;
            HashMap map = this.P;
            if (z) {
                map.put(Integer.valueOf(((in.swiggy.android.dish.dishviewmodels.c0) aVar).L.hashCode()), Integer.valueOf(observableArrayList.indexOf(this.g1) + i2));
            } else if (aVar instanceof in.swiggy.android.menu.category.m) {
                map.put(Integer.valueOf(((in.swiggy.android.menu.category.m) aVar).f55713e.hashCode()), Integer.valueOf(observableArrayList.indexOf(this.g1) + i2));
            } else if (aVar instanceof in.swiggy.android.dish.crosssell.d) {
                map.put(Integer.valueOf(((in.swiggy.android.dish.crosssell.d) aVar).f43356d.hashCode()), Integer.valueOf(observableArrayList.indexOf(this.g1) + i2));
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0207  */
    /* JADX WARN: Code duplicated, block: B:130:0x0213  */
    /* JADX WARN: Code duplicated, block: B:144:0x0252  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:201:0x0345  */
    /* JADX WARN: Code duplicated, block: B:209:0x0379 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x037b  */
    /* JADX WARN: Code duplicated, block: B:211:0x0383  */
    /* JADX WARN: Code duplicated, block: B:213:0x0386  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:230:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:239:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:241:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        in.swiggy.android.mvvm.base.a aVar2;
        boolean z;
        String str;
        int i2;
        boolean z2;
        ObservableInt observableInt;
        int i3;
        boolean z3;
        boolean z4;
        double dDoubleValue;
        double dDoubleValue2;
        Double longitude;
        Double latitude;
        String str2;
        Iterator<T> it;
        int i4;
        int i5;
        in.swiggy.android.mvvm.base.a aVar3;
        e eVar = this;
        cVar.getClass();
        aVar.getClass();
        boolean z5 = aVar instanceof t;
        in.swiggy.android.menupage.viewmodel.d dVar = eVar.f56517a;
        int i6 = 0;
        ObservableArrayList observableArrayList = eVar.b;
        Object obj = null;
        if (z5) {
            if (cVar instanceof in.swiggy.android.instamart_tooltip_kit.a) {
                ((e1) eVar.a2.getF87262a()).b(((in.swiggy.android.instamart_tooltip_kit.a) cVar).f54315a, (t) aVar, new in.swiggy.android.dosplitbill.presentation.ui.c(16));
            } else if (cVar instanceof y0) {
                p pVar = eVar.F;
                if (pVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                pVar.D(((y0) cVar).f54470a);
            } else if (cVar instanceof in.swiggy.android.instamart_tooltip_kit.e) {
                p pVar2 = eVar.F;
                if (pVar2 == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                pVar2.w();
            }
        } else if (!(aVar instanceof in.swiggy.android.menupage.widgetviewmodel.c)) {
            int i7 = 1;
            if (!(aVar instanceof k)) {
                if (((aVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.b) || (aVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.a) || (aVar instanceof in.swiggy.android.dish.pdp.viewmodels.h)) && (cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.c)) {
                    DishCollectionType dishCollectionType = ((in.swiggy.android.widgetitem.dishfirst.kit.actions.c) cVar).f79490a;
                    k kVar = eVar.C0;
                    if (!(kVar != null ? kVar.k4() : false)) {
                        in.swiggy.android.menucommons.helpers.a aVar4 = aVar instanceof in.swiggy.android.menucommons.helpers.a ? (in.swiggy.android.menucommons.helpers.a) aVar : null;
                        if (aVar4 != null) {
                            boolean z6 = aVar instanceof in.swiggy.android.dish.pdp.viewmodels.h;
                            if (z6) {
                                in.swiggy.android.widgetitem.dishfirst.kit.c cVar2 = eVar.O;
                                if (cVar2 == null) {
                                    Intrinsics.l("crossSellSharedViewModel");
                                    throw null;
                                }
                                aVar2 = cVar2.b;
                            } else {
                                aVar2 = aVar;
                            }
                            Iterator<T> it2 = observableArrayList.iterator();
                            int i8 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i8 = -1;
                                    break;
                                }
                                in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) it2.next();
                                if (aVar5 instanceof u) {
                                    u uVar = (u) aVar5;
                                    GridEntity gridEntity = uVar.f59351a;
                                    if (!(gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) || CollectionsKt.X(uVar.I, aVar2) == -1) {
                                        z4 = false;
                                    } else {
                                        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                                        widgetItem.getClass();
                                        if (Intrinsics.e(((GridDishFirstSection) widgetItem).getDishCollectionType(), dishCollectionType)) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                    }
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    break;
                                } else {
                                    i8++;
                                }
                            }
                            if (i8 == -1) {
                                i2 = 0;
                            } else {
                                T t = observableArrayList.get(i8);
                                t.getClass();
                                u uVar2 = (u) t;
                                ObservableBoolean observableBoolean = uVar2.V;
                                GridEntity gridEntity2 = uVar2.f59351a;
                                int iIndexOf = uVar2.I.indexOf(aVar);
                                if (z6 || iIndexOf != -1) {
                                    in.swiggy.android.dish.crosssell.d dVar2 = eVar.A0;
                                    if (dVar2 != null) {
                                        String str3 = aVar4.b3().getMenuItem().mId;
                                        str3.getClass();
                                        k kVar2 = eVar.C0;
                                        if (dVar2.T3(str3, 7, kVar2 != null ? kVar2.d4() : null)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        GridHeaderData header = gridEntity2.getData().getHeader();
                                        String title = header != null ? header.getTitle() : null;
                                        boolean z7 = Intrinsics.e(dishCollectionType, DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE) || Intrinsics.e(dishCollectionType, DishCollectionType.DISH_COLLECTION_TYPE_TOPPICKS.INSTANCE);
                                        int iG = eVar.g();
                                        boolean z8 = z7;
                                        int i9 = i8 + 1;
                                        boolean z9 = i9 == iG;
                                        in.swiggy.android.menucommons.helpers.a aVar6 = (in.swiggy.android.menucommons.helpers.a) aVar;
                                        String str4 = aVar6.b3().getMenuItem().mId;
                                        in.swiggy.android.dish.crosssell.d dVar3 = eVar.A0;
                                        boolean zE = Intrinsics.e(str4, dVar3 != null ? dVar3.V3() : null);
                                        boolean z10 = aVar6.w0().b > 0;
                                        if (z9) {
                                            str = title;
                                            if (zE) {
                                                if (!z10) {
                                                    w();
                                                    observableBoolean.f(true);
                                                }
                                            } else if (z10) {
                                                v();
                                                i2 = 0;
                                                observableBoolean.f(false);
                                                eVar = this;
                                                eVar.c(i9, aVar, str, iIndexOf, gridEntity2.getData().getLayout().getColumns(), z8);
                                                z2 = true;
                                            }
                                            eVar = this;
                                            i2 = 0;
                                            z2 = false;
                                        } else {
                                            if (z6) {
                                                i3 = -1;
                                                if (iG != -1) {
                                                    str = title;
                                                    if (zE) {
                                                        if (!z10) {
                                                            w();
                                                            observableBoolean.f(true);
                                                        }
                                                    } else if (z10) {
                                                        v();
                                                        i2 = 0;
                                                        observableBoolean.f(false);
                                                        eVar = this;
                                                        eVar.c(i9, aVar, str, iIndexOf, gridEntity2.getData().getLayout().getColumns(), z8);
                                                        z2 = true;
                                                    }
                                                    eVar = this;
                                                    i2 = 0;
                                                    z2 = false;
                                                }
                                            } else {
                                                i3 = -1;
                                            }
                                            if (iG != i3) {
                                                String str5 = title;
                                                String str6 = aVar4.b3().getMenuItem().mId;
                                                in.swiggy.android.dish.crosssell.d dVar4 = eVar.A0;
                                                if (Intrinsics.e(dVar4 != null ? dVar4.V3() : null, str6)) {
                                                    i2 = 0;
                                                } else {
                                                    if (aVar6.w0().b > 0) {
                                                        eVar.v();
                                                        Iterator<T> it3 = observableArrayList.iterator();
                                                        int i10 = 0;
                                                        while (true) {
                                                            if (!it3.hasNext()) {
                                                                i8 = -1;
                                                                break;
                                                            }
                                                            in.swiggy.android.mvvm.base.a aVar7 = (in.swiggy.android.mvvm.base.a) it3.next();
                                                            if (aVar7 instanceof u) {
                                                                u uVar3 = (u) aVar7;
                                                                if (!(uVar3.f59351a.getData().getWidgetItem() instanceof GridDishFirstSection) || uVar3.I.indexOf(aVar) == -1) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = true;
                                                                }
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z3) {
                                                                i8 = i10;
                                                                break;
                                                            }
                                                            i10++;
                                                        }
                                                        T t2 = observableArrayList.get(i8);
                                                        t2.getClass();
                                                        ((u) t2).V.f(false);
                                                        eVar.c(i8 + 1, aVar, str5, iIndexOf, gridEntity2.getData().getLayout().getColumns(), z8);
                                                        eVar = this;
                                                    }
                                                    eVar = this;
                                                    i2 = 0;
                                                    z2 = false;
                                                }
                                            } else if (aVar6.w0().b > 0) {
                                                observableBoolean.f(false);
                                                eVar.c(i9, aVar, title, iIndexOf, gridEntity2.getData().getLayout().getColumns(), z8);
                                            } else {
                                                i2 = 0;
                                                z2 = false;
                                            }
                                            i2 = 0;
                                            z2 = true;
                                        }
                                        eVar.G(observableArrayList);
                                        x xVar = eVar.g1;
                                        if (xVar != null) {
                                            xVar.V3();
                                        }
                                        if (z2) {
                                            x xVar2 = eVar.g1;
                                            if (xVar2 == null || (observableInt = xVar2.f56947h) == null) {
                                                in.swiggy.android.menupage.viewmodel.d.u0(dVar, i8);
                                            } else {
                                                observableInt.f(i8);
                                            }
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                } else {
                                    i2 = 0;
                                }
                            }
                        }
                    }
                }
                if (cVar instanceof in.swiggy.android.listingkit.rvactions.d) {
                    it = observableArrayList.iterator();
                    i4 = i2;
                    while (true) {
                        if (it.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        aVar3 = (in.swiggy.android.mvvm.base.a) it.next();
                        if (!(aVar3 instanceof in.swiggy.android.menu.category.h) && Intrinsics.e(((in.swiggy.android.menu.category.h) aVar3).f55689d.j(), ((in.swiggy.android.listingkit.rvactions.d) cVar).f55458a)) {
                            i5 = i4;
                            break;
                        }
                        i4++;
                    }
                    if (i5 != -1) {
                        ObservableInt observableInt2 = dVar.u;
                        observableInt2.f(i5);
                        observableInt2.b();
                    }
                }
            }
            if (cVar instanceof in.swiggy.android.listingkit.rvactions.a) {
                in.swiggy.android.listingkit.rvactions.a aVar8 = (in.swiggy.android.listingkit.rvactions.a) cVar;
                if (aVar8.b != null) {
                    in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) eVar.f56528m).f85010f.getValue()).f84864a;
                    in.swiggy.grouporder.a aVar9 = eVar.N;
                    if (aVar9 == null) {
                        Intrinsics.l("groupCartMenuSessionHandler");
                        throw null;
                    }
                    if (!aVar9.b.b) {
                        dDoubleValue = eVar2.f85061a;
                    } else {
                        if (aVar9 == null) {
                            Intrinsics.l("groupCartMenuSessionHandler");
                            throw null;
                        }
                        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar3 = aVar9.f84375d;
                        dDoubleValue = (eVar3 == null || (latitude = eVar3.getLatitude()) == null) ? eVar2.f85061a : latitude.doubleValue();
                    }
                    double d2 = dDoubleValue;
                    in.swiggy.grouporder.a aVar10 = eVar.N;
                    if (aVar10 == null) {
                        Intrinsics.l("groupCartMenuSessionHandler");
                        throw null;
                    }
                    if (!aVar10.b.b) {
                        dDoubleValue2 = eVar2.b;
                    } else {
                        if (aVar10 == null) {
                            Intrinsics.l("groupCartMenuSessionHandler");
                            throw null;
                        }
                        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar4 = aVar10.f84375d;
                        dDoubleValue2 = (eVar4 == null || (longitude = eVar4.getLongitude()) == null) ? eVar2.b : longitude.doubleValue();
                    }
                    io.reactivex.internal.operators.single.d dVarE = new io.reactivex.internal.operators.single.d(eVar.f56526k.c(aVar8.b, d2, dDoubleValue2, new in.swiggy.android.tejas.feature.relevance.model.g(aVar8.f55455a)), io.reactivex.android.schedulers.b.a(), 0).e(io.reactivex.schedulers.f.f86927c);
                    ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new c(new in.swiggy.android.dls.span.d(24, eVar, aVar8), i6), new c(new r1(25), i7));
                    dVarE.c(consumerSingleObserver);
                    eVar.f56527l.b(consumerSingleObserver);
                }
            } else if (cVar instanceof in.swiggy.android.listingkit.rvactions.b) {
                eVar.s = true;
            } else if (cVar instanceof in.swiggy.android.listingkit.rvactions.c) {
                for (Object obj2 : observableArrayList) {
                    if (((in.swiggy.android.mvvm.base.a) obj2) instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                        obj = obj2;
                        break;
                    }
                }
                in.swiggy.android.mvvm.base.a aVar11 = (in.swiggy.android.mvvm.base.a) obj;
                if (aVar11 instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                    in.swiggy.android.menupage.widgetviewmodel.c cVar3 = (in.swiggy.android.menupage.widgetviewmodel.c) aVar11;
                    cVar3.C.f(Float.valueOf(cVar3.f56992d.s(in.swiggy.android.commonsui.ui.g.dimen_16dp) + ((in.swiggy.android.listingkit.rvactions.c) cVar).f55457a));
                }
            }
        } else if ((cVar instanceof in.swiggy.android.menupage.widgetviewmodel.a) && (str2 = ((in.swiggy.android.menupage.widgetviewmodel.a) cVar).f56988a) != null) {
            kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
            n.w(eVar.n, kotlinx.coroutines.scheduling.d.f88225a, null, new MenuVMProvider$onItemAction$1(eVar, str2, null), 2);
        }
        i2 = 0;
        if (cVar instanceof in.swiggy.android.listingkit.rvactions.d) {
            it = observableArrayList.iterator();
            i4 = i2;
            while (true) {
                if (it.hasNext()) {
                    i5 = -1;
                    break;
                } else {
                    aVar3 = (in.swiggy.android.mvvm.base.a) it.next();
                    if (!(aVar3 instanceof in.swiggy.android.menu.category.h)) {
                    }
                    i4++;
                }
            }
            if (i5 != -1) {
                ObservableInt observableInt3 = dVar.u;
                observableInt3.f(i5);
                observableInt3.b();
            }
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.d2;
    }

    /* JADX WARN: Code duplicated, block: B:268:0x054f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x0551  */
    /* JADX WARN: Code duplicated, block: B:271:0x055f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0564  */
    /* JADX WARN: Code duplicated, block: B:275:0x056b  */
    /* JADX WARN: Code duplicated, block: B:277:0x056f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0577  */
    /* JADX WARN: Code duplicated, block: B:281:0x057f  */
    /* JADX WARN: Code duplicated, block: B:283:0x0582  */
    /* JADX WARN: Code duplicated, block: B:285:0x0586  */
    /* JADX WARN: Code duplicated, block: B:286:0x058b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0591  */
    /* JADX WARN: Code duplicated, block: B:289:0x059f  */
    /* JADX WARN: Code duplicated, block: B:290:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:294:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:296:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:297:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:359:? A[RETURN, SYNTHETIC] */
    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) throws Throwable {
        in.swiggy.android.mvvm.base.a aVar;
        String strV3;
        in.swiggy.android.dish.dishviewmodels.c0 c0Var;
        boolean z;
        String str;
        in.swiggy.android.dish.crosssell.d dVar;
        String strV4;
        boolean z2;
        String str2;
        in.swiggy.android.dish.crosssell.d dVar2;
        String strV5;
        boolean z3;
        String strY3;
        ObservableArrayList observableArrayList;
        String lowerCase;
        listingCardEntity.getClass();
        boolean z4 = listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.i;
        in.swiggy.android.menupage.viewmodel.d dVar3 = this.f56517a;
        boolean z5 = true;
        if (z4) {
            HashMap map = dVar3.w;
            ObservableInt observableInt = dVar3.u;
            String link = ((in.swiggy.android.tejas.feature.home.model.i) listingCardEntity).a().getAction().getLink();
            if (link != null) {
                Locale locale = Locale.ROOT;
                locale.getClass();
                lowerCase = link.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            Integer num = (Integer) map.get(lowerCase);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue > 0) {
                observableInt.f(iIntValue + 1);
                this.f56525j.f56023c.f(true);
                observableInt.b();
                this.f56523h.invoke();
            }
        }
        Integer num2 = (Integer) this.P.get(Integer.valueOf(listingCardEntity.hashCode()));
        if (num2 == null || num2.intValue() < 0) {
            return;
        }
        int iIntValue2 = num2.intValue();
        ObservableArrayList observableArrayList2 = this.b;
        int size = observableArrayList2.size();
        ObservableArrayList observableArrayList3 = this.e1;
        if (iIntValue2 >= observableArrayList3.size() + size) {
            return;
        }
        int iIntValue3 = num2.intValue();
        int iIndexOf = observableArrayList2.indexOf(this.g1);
        if (1 > iIndexOf || iIndexOf >= iIntValue3 || num2.intValue() < observableArrayList2.indexOf(this.g1)) {
            aVar = (in.swiggy.android.mvvm.base.a) observableArrayList2.get(num2.intValue());
        } else {
            int iIntValue4 = num2.intValue() - observableArrayList2.indexOf(this.g1);
            Integer numValueOf = Integer.valueOf(iIntValue4);
            aVar = (in.swiggy.android.mvvm.base.a) observableArrayList3.get(iIntValue4);
            num2 = numValueOf;
        }
        if (aVar instanceof in.swiggy.android.menu.category.m) {
            int iIntValue5 = num2.intValue();
            in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) aVar;
            if (this.g1 != null) {
                iIntValue5 = observableArrayList3.indexOf(mVar);
                observableArrayList = observableArrayList3;
            } else {
                observableArrayList = observableArrayList2;
            }
            ObservableBoolean observableBoolean = mVar.r;
            ObservableBoolean observableBoolean2 = mVar.n;
            ArrayList arrayList = mVar.f55714f;
            if (observableBoolean.b) {
                observableArrayList.addAll(iIntValue5 + 1, arrayList);
            } else if (arrayList.size() + iIntValue5 < observableArrayList.size()) {
                v();
                observableArrayList.subList(iIntValue5 + 1, arrayList.size() + iIntValue5 + 1).clear();
            }
            E(observableArrayList2, false);
            if (this.g1 != null) {
                if (iIntValue5 == observableArrayList3.size() - 1 || (observableArrayList3.get(iIntValue5 + 1) instanceof in.swiggy.android.menu.category.h)) {
                    observableBoolean2.f(true);
                } else {
                    observableBoolean2.f(false);
                }
            }
            x xVar = this.g1;
            if (xVar != null) {
                xVar.V3();
            }
            dVar3.q0(observableArrayList);
            return;
        }
        boolean z6 = aVar instanceof k;
        Function1 function1 = this.f56519d;
        if (z6) {
            int iIntValue6 = num2.intValue();
            k kVar = (k) aVar;
            MenuFilterAction menuFilterAction = kVar.H;
            int i2 = menuFilterAction == null ? -1 : d.f56516a[menuFilterAction.ordinal()];
            if (i2 != -1) {
                int i3 = 2;
                if (i2 == 1) {
                    in.swiggy.android.menupage.usecase.c cVarE = e();
                    if (!kVar.L) {
                        cVarE.getClass();
                    } else if (!cVarE.f56704f && ((Boolean) cVarE.f56700a.f30301e.getF87262a()).booleanValue()) {
                        cVarE.f56704f = true;
                        cVarE.f56701c = null;
                    }
                    this.X.b();
                    ArrayList arrayList2 = kVar.M;
                    if (arrayList2 != null && arrayList2.isEmpty()) {
                        z3 = false;
                        break;
                    }
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = false;
                            break;
                        }
                        in.swiggy.android.tejas.feature.menu.filter.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.filter.model.a) it.next();
                        if (aVar2.e().isVegToggle() && aVar2.j()) {
                            z3 = true;
                            break;
                        }
                    }
                    this.T = z3;
                    s.b = z3;
                    v();
                    if (!this.S.f56916a.isEmpty()) {
                        List list = this.S.b;
                        int i4 = in.swiggy.android.menupage.utils.a.f56716a;
                        ArrayList arrayListC = in.swiggy.android.menupage.utils.a.c(list, CollectionsKt.E0(kVar.d4()));
                        if (this.w == null) {
                            Intrinsics.l("menuBrowsabilityUsecase");
                            throw null;
                        }
                        in.swiggy.android.dish.browsability.a.b(this.o, arrayListC);
                        observableArrayList3.clear();
                        ArrayList arrayListZ = z(null, null, arrayListC);
                        if (this.Y != ImageViewState.IMAGE_VIEW_INVALID) {
                            r(arrayListZ);
                        }
                        ArrayList arrayList3 = new ArrayList(arrayListZ);
                        if (this.s) {
                            arrayList3.removeIf(new com.newrelic.agent.android.aei.a(new r1(24), i3));
                            k kVar2 = this.C0;
                            if (kVar2 != null) {
                                kVar2.C.f57079h.f(Float.valueOf(m().s(in.swiggy.android.dls.h.spacing_medium)));
                            }
                            this.s = false;
                        }
                        int i5 = iIntValue6 + 1;
                        List<in.swiggy.android.mvvm.base.a> listSubList = observableArrayList2.subList(i5, observableArrayList2.size());
                        listSubList.getClass();
                        for (in.swiggy.android.mvvm.base.a aVar3 : listSubList) {
                            if (aVar3 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                                in.swiggy.android.widget.instamart.item.kit.marker.c.k(((in.swiggy.android.dish.dishviewmodels.c0) aVar3).G);
                            }
                        }
                        in.swiggy.android.menucommons.viewmodel.d dVar4 = this.c1;
                        if (dVar4 != null && dVar4.f56171d != null) {
                            dVar4.a().removeOnCartChangedListener(dVar4);
                        }
                        j4.r(observableArrayList2, i5);
                        if (this.Y != ImageViewState.IMAGE_VIEW_INVALID) {
                            r(arrayList3);
                        }
                        if (i(arrayList3)) {
                            k kVar3 = this.C0;
                            if (kVar3 == null || (strY3 = kVar3.Y3()) == null) {
                                strY3 = "";
                            }
                            in.swiggy.android.menupage.widgetviewmodel.f fVar = new in.swiggy.android.menupage.widgetviewmodel.f(f(), strY3);
                            in.swiggy.android.menucommons.viewmodel.d dVar5 = this.c1;
                            if (dVar5 != null) {
                                arrayList3.add(arrayList3.indexOf(dVar5) + 1, fVar);
                            } else {
                                observableArrayList2.add(fVar);
                            }
                            observableArrayList2.addAll(arrayList3);
                            dagger.b bVar = this.L;
                            if (bVar == null) {
                                Intrinsics.l("menuEmptyFilterViewModelInjector");
                                throw null;
                            }
                            bVar.injectMembers(fVar);
                        } else {
                            observableArrayList2.addAll(i5, arrayList3);
                        }
                        s();
                        x xVar2 = this.g1;
                        if (xVar2 != null) {
                            xVar2.W3();
                        }
                        E(arrayList3, true);
                        dVar3.q0(observableArrayList2);
                    }
                    this.Y = kVar.g4() ? ImageViewState.IMAGE_VIEW_ENLARGED : ImageViewState.IMAGE_VIEW_COLLAPSED;
                    r(observableArrayList2);
                    Boolean bool = Boolean.TRUE;
                    Boolean bool2 = Boolean.FALSE;
                    kotlin.jvm.functions.c cVar = this.f56524i;
                    cVar.invoke(bool, num2, bool2);
                    Pair pair = (this.g1 != null && (observableArrayList2.get(iIntValue6 + 1) instanceof in.swiggy.android.menucommons.viewmodel.e)) ? new Pair(3, bool) : new Pair(1, bool2);
                    int iIntValue7 = ((Number) pair.f87263a).intValue();
                    Boolean bool3 = (Boolean) pair.b;
                    bool3.getClass();
                    cVar.invoke(bool2, Integer.valueOf(iIntValue6 + iIntValue7), bool3);
                } else if (i2 == 2) {
                    function1.invoke(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "search_feature_position", "menu landing search bar"), "search_state", "normal"));
                } else {
                    if (i2 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "search_feature_position", "menu landing search bar"), "search_state", "normal");
                    Function1 function2 = this.f56520e;
                    if (function2 != null) {
                        function2.invoke(strD);
                    }
                }
                kVar.H = null;
                return;
            }
            return;
        }
        if (aVar instanceof in.swiggy.android.menu.category.h) {
            int iIntValue8 = num2.intValue();
            in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) aVar;
            ObservableBoolean observableBoolean3 = hVar.H;
            ArrayList arrayList4 = hVar.f55691f;
            if (observableBoolean3.b) {
                observableArrayList2.addAll(iIntValue8 + 1, arrayList4);
            } else if (arrayList4.size() + iIntValue8 + 1 < observableArrayList2.size()) {
                v();
                int iIndexOf2 = observableArrayList2.indexOf(hVar);
                if (iIndexOf2 >= 0) {
                    observableArrayList2.subList(iIndexOf2 + 1, arrayList4.size() + iIndexOf2 + 1).clear();
                }
            }
            E(observableArrayList2, false);
            dVar3.q0(observableArrayList2);
            return;
        }
        boolean z7 = aVar instanceof h0;
        i iVar = this.f56521f;
        if (z7) {
            h0 h0Var = (h0) aVar;
            MenuHeaderViewModelV4$MenuHeaderActions menuHeaderViewModelV4$MenuHeaderActions = MenuHeaderViewModelV4$MenuHeaderActions.SEARCH_BUTTON_CLICKED;
            MenuHeaderViewModelV4$MenuHeaderActions menuHeaderViewModelV4$MenuHeaderActions2 = h0Var.f55885m;
            RestaurantEntity restaurantEntity = h0Var.f55877e;
            if (menuHeaderViewModelV4$MenuHeaderActions == menuHeaderViewModelV4$MenuHeaderActions2) {
                String strD2 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "search_feature_position", "menu header"), "search_state", "normal");
                if (function1 != null) {
                    function1.invoke(strD2);
                }
            } else if (MenuHeaderViewModelV4$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED == menuHeaderViewModelV4$MenuHeaderActions2) {
                iVar.invoke();
            } else {
                MenuHeaderViewModelV4$MenuHeaderActions menuHeaderViewModelV4$MenuHeaderActions3 = MenuHeaderViewModelV4$MenuHeaderActions.ADD_TO_FAVOURITE_ICON_CLICKED;
                if (menuHeaderViewModelV4$MenuHeaderActions3 == h0Var.V3().J || menuHeaderViewModelV4$MenuHeaderActions3 == h0Var.Y3().T) {
                    o oVar = new o(true, restaurantEntity.getData().mId);
                    Function1 function3 = this.f56522g;
                    if (function3 != null) {
                        function3.invoke(oVar);
                    }
                } else {
                    MenuHeaderViewModelV4$MenuHeaderActions menuHeaderViewModelV4$MenuHeaderActions4 = MenuHeaderViewModelV4$MenuHeaderActions.REMOVE_FROM_FAVOURITE_ICON_CLICKED;
                    if (menuHeaderViewModelV4$MenuHeaderActions4 == h0Var.V3().J || menuHeaderViewModelV4$MenuHeaderActions4 == h0Var.Y3().T) {
                        o oVar2 = new o(false, restaurantEntity.getData().mId);
                        Function1 function4 = this.f56522g;
                        if (function4 != null) {
                            function4.invoke(oVar2);
                        }
                    }
                }
            }
            MenuHeaderViewModelV4$MenuHeaderActions menuHeaderViewModelV4$MenuHeaderActions5 = MenuHeaderViewModelV4$MenuHeaderActions.INVALID;
            menuHeaderViewModelV4$MenuHeaderActions5.getClass();
            h0Var.f55885m = menuHeaderViewModelV4$MenuHeaderActions5;
            in.swiggy.android.menu.header.a0 a0VarV3 = h0Var.V3();
            a0VarV3.getClass();
            a0VarV3.J = menuHeaderViewModelV4$MenuHeaderActions5;
            return;
        }
        if (aVar instanceof l0) {
            l0 l0Var = (l0) aVar;
            MenuHeaderViewModelV5$MenuHeaderActions menuHeaderViewModelV5$MenuHeaderActions = MenuHeaderViewModelV5$MenuHeaderActions.SEARCH_BUTTON_CLICKED;
            MenuHeaderViewModelV5$MenuHeaderActions menuHeaderViewModelV5$MenuHeaderActions2 = l0Var.o;
            RestaurantEntity restaurantEntity2 = l0Var.f55914e;
            if (menuHeaderViewModelV5$MenuHeaderActions == menuHeaderViewModelV5$MenuHeaderActions2) {
                String strD3 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "search_feature_position", "menu header"), "search_state", "normal");
                if (function1 != null) {
                    function1.invoke(strD3);
                }
            } else if (MenuHeaderViewModelV5$MenuHeaderActions.TOOLBAR_BACK_BUTTON_CLICKED == menuHeaderViewModelV5$MenuHeaderActions2) {
                iVar.invoke();
            } else {
                MenuHeaderViewModelV5$MenuHeaderActions menuHeaderViewModelV5$MenuHeaderActions3 = MenuHeaderViewModelV5$MenuHeaderActions.ADD_TO_FAVOURITE_ICON_CLICKED;
                if (menuHeaderViewModelV5$MenuHeaderActions3 == l0Var.W3().K || menuHeaderViewModelV5$MenuHeaderActions3 == l0Var.j4().U) {
                    o oVar3 = new o(true, restaurantEntity2.getData().mId);
                    Function1 function5 = this.f56522g;
                    if (function5 != null) {
                        function5.invoke(oVar3);
                    }
                } else {
                    MenuHeaderViewModelV5$MenuHeaderActions menuHeaderViewModelV5$MenuHeaderActions4 = MenuHeaderViewModelV5$MenuHeaderActions.REMOVE_FROM_FAVOURITE_ICON_CLICKED;
                    if (menuHeaderViewModelV5$MenuHeaderActions4 == l0Var.W3().K || menuHeaderViewModelV5$MenuHeaderActions4 == l0Var.j4().U) {
                        o oVar4 = new o(false, restaurantEntity2.getData().mId);
                        Function1 function6 = this.f56522g;
                        if (function6 != null) {
                            function6.invoke(oVar4);
                        }
                    }
                }
            }
            MenuHeaderViewModelV5$MenuHeaderActions menuHeaderViewModelV5$MenuHeaderActions5 = MenuHeaderViewModelV5$MenuHeaderActions.INVALID;
            menuHeaderViewModelV5$MenuHeaderActions5.getClass();
            l0Var.o = menuHeaderViewModelV5$MenuHeaderActions5;
            in.swiggy.android.menu.header.a0 a0VarW3 = l0Var.W3();
            a0VarW3.getClass();
            a0VarW3.K = menuHeaderViewModelV5$MenuHeaderActions5;
            return;
        }
        if (!(aVar instanceof in.swiggy.android.dish.toppicks.a)) {
            if (aVar instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                p(num2.intValue(), (in.swiggy.android.dish.dishviewmodels.c0) aVar, true);
                return;
            }
            if (aVar instanceof in.swiggy.android.dish.crosssell.d) {
                in.swiggy.android.dish.crosssell.d dVar6 = this.A0;
                if (dVar6 != null && (strV3 = dVar6.V3()) != null) {
                    this.p0.add(strV3);
                }
                v();
                return;
            }
            if (aVar instanceof in.swiggy.android.dish.reorder.a) {
                int iIntValue9 = num2.intValue();
                in.swiggy.android.dish.reorder.a aVar4 = (in.swiggy.android.dish.reorder.a) aVar;
                observableArrayList2.remove(aVar4);
                observableArrayList2.addAll(iIntValue9, aVar4.f43795e);
                E(observableArrayList2, false);
                return;
            }
            if (aVar instanceof in.swiggy.android.menu.category.j) {
                int iIntValue10 = num2.intValue();
                in.swiggy.android.menu.category.j jVar = (in.swiggy.android.menu.category.j) aVar;
                ObservableBoolean observableBoolean4 = jVar.r;
                ArrayList arrayList5 = jVar.f55701e;
                if (observableBoolean4.b) {
                    observableArrayList2.addAll(iIntValue10 + 1, arrayList5);
                } else if (arrayList5.size() + iIntValue10 + 1 < observableArrayList2.size()) {
                    observableArrayList2.subList(iIntValue10 + 1, arrayList5.size() + iIntValue10 + 1).clear();
                }
                E(observableArrayList2, false);
                dVar3.q0(observableArrayList2);
                return;
            }
            return;
        }
        int iIntValue11 = num2.intValue();
        in.swiggy.android.dish.toppicks.a aVar5 = (in.swiggy.android.dish.toppicks.a) aVar;
        if (j.O(((h) o()).b("cross_sell_reorder", "true"), false)) {
            in.swiggy.android.mvvm.base.a aVar6 = null;
            for (in.swiggy.android.mvvm.base.a aVar7 : aVar5.f43838e) {
                if (aVar7 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                    String widgetId = ((in.swiggy.android.dish.dishviewmodels.c0) aVar7).L.getWidgetId();
                    MenuItemV2Entity menuItemV2Entity = listingCardEntity instanceof MenuItemV2Entity ? (MenuItemV2Entity) listingCardEntity : null;
                    if (Intrinsics.e(widgetId, menuItemV2Entity != null ? menuItemV2Entity.getWidgetId() : null)) {
                        aVar6 = aVar7;
                    }
                }
            }
            c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar6;
        } else {
            c0Var = null;
        }
        if (c0Var != null) {
            ObservableInt observableInt2 = c0Var.x;
            MenuItemV2Entity menuItemV2Entity2 = c0Var.L;
            k kVar4 = this.C0;
            LinkedHashSet linkedHashSetD4 = kVar4 != null ? kVar4.d4() : null;
            in.swiggy.android.dish.crosssell.d dVar7 = this.A0;
            if (dVar7 != null) {
                String str3 = menuItemV2Entity2.getData().getMenuItem().mId;
                str3.getClass();
                if (dVar7.T3(str3, 7, linkedHashSetD4)) {
                    int iG = g();
                    int i6 = iIntValue11 + 1;
                    if (i6 == iG) {
                        String str4 = menuItemV2Entity2.getData().getMenuItem().mId;
                        in.swiggy.android.dish.crosssell.d dVar8 = this.A0;
                        if (Intrinsics.e(str4, dVar8 != null ? dVar8.V3() : null)) {
                            if (observableInt2.b > 0) {
                                return;
                            }
                            c0Var.z4();
                            c0Var.l2 = false;
                            w();
                            z2 = false;
                        } else if (i6 == iG) {
                            str2 = menuItemV2Entity2.getData().getMenuItem().mId;
                            dVar2 = this.A0;
                            if (dVar2 != null) {
                                strV5 = dVar2.V3();
                            } else {
                                strV5 = null;
                            }
                            if (!Intrinsics.e(str2, strV5)) {
                                z = false;
                                if (iG == -1) {
                                    str = menuItemV2Entity2.getData().getMenuItem().mId;
                                    dVar = this.A0;
                                    if (dVar != null) {
                                        strV4 = dVar.V3();
                                    } else {
                                        strV4 = null;
                                    }
                                    if (Intrinsics.e(strV4, str)) {
                                        return;
                                    }
                                    if (observableInt2.b > 0) {
                                        v();
                                        b(i6, c0Var);
                                        z2 = false;
                                    } else {
                                        c0Var.z4();
                                        z2 = false;
                                        c0Var.l2 = false;
                                    }
                                } else if (observableInt2.b > 0) {
                                    b(i6, c0Var);
                                    z2 = false;
                                } else {
                                    c0Var.z4();
                                    c0Var.l2 = false;
                                    z2 = z;
                                }
                            } else if (observableInt2.b > 0) {
                                v();
                                b(i6, c0Var);
                                z2 = false;
                            } else {
                                c0Var.z4();
                                z = false;
                                c0Var.l2 = false;
                                z2 = z;
                            }
                        } else {
                            z = false;
                            if (iG == -1) {
                                str = menuItemV2Entity2.getData().getMenuItem().mId;
                                dVar = this.A0;
                                if (dVar != null) {
                                    strV4 = dVar.V3();
                                } else {
                                    strV4 = null;
                                }
                                if (Intrinsics.e(strV4, str)) {
                                    return;
                                }
                                if (observableInt2.b > 0) {
                                    v();
                                    b(i6, c0Var);
                                    z2 = false;
                                } else {
                                    c0Var.z4();
                                    z2 = false;
                                    c0Var.l2 = false;
                                }
                            } else if (observableInt2.b > 0) {
                                b(i6, c0Var);
                                z2 = false;
                            } else {
                                c0Var.z4();
                                c0Var.l2 = false;
                                z2 = z;
                            }
                        }
                        z5 = z2;
                    } else if (i6 == iG) {
                        str2 = menuItemV2Entity2.getData().getMenuItem().mId;
                        dVar2 = this.A0;
                        if (dVar2 != null) {
                            strV5 = dVar2.V3();
                        } else {
                            strV5 = null;
                        }
                        if (!Intrinsics.e(str2, strV5)) {
                            z = false;
                            if (iG == -1) {
                                str = menuItemV2Entity2.getData().getMenuItem().mId;
                                dVar = this.A0;
                                if (dVar != null) {
                                    strV4 = dVar.V3();
                                } else {
                                    strV4 = null;
                                }
                                if (Intrinsics.e(strV4, str)) {
                                    return;
                                }
                                if (observableInt2.b > 0) {
                                    v();
                                    b(i6, c0Var);
                                    z2 = false;
                                } else {
                                    c0Var.z4();
                                    z2 = false;
                                    c0Var.l2 = false;
                                    z5 = z2;
                                }
                            } else if (observableInt2.b > 0) {
                                b(i6, c0Var);
                                z2 = false;
                            } else {
                                c0Var.z4();
                                c0Var.l2 = false;
                                z2 = z;
                                z5 = z2;
                            }
                        } else if (observableInt2.b > 0) {
                            v();
                            b(i6, c0Var);
                            z2 = false;
                        } else {
                            c0Var.z4();
                            z = false;
                            c0Var.l2 = false;
                            z2 = z;
                            z5 = z2;
                        }
                    } else {
                        z = false;
                        if (iG == -1) {
                            str = menuItemV2Entity2.getData().getMenuItem().mId;
                            dVar = this.A0;
                            if (dVar != null) {
                                strV4 = dVar.V3();
                            } else {
                                strV4 = null;
                            }
                            if (Intrinsics.e(strV4, str)) {
                                return;
                            }
                            if (observableInt2.b > 0) {
                                v();
                                b(i6, c0Var);
                                z2 = false;
                            } else {
                                c0Var.z4();
                                z2 = false;
                                c0Var.l2 = false;
                                z5 = z2;
                            }
                        } else if (observableInt2.b > 0) {
                            b(i6, c0Var);
                            z2 = false;
                        } else {
                            c0Var.z4();
                            c0Var.l2 = false;
                            z2 = z;
                            z5 = z2;
                        }
                    }
                    G(observableArrayList2);
                    c0Var.l2 = z2;
                    if (z5) {
                        in.swiggy.android.menupage.viewmodel.d.u0(dVar3, observableArrayList2.indexOf(aVar5));
                    }
                }
            }
        }
    }

    public final void a(int i2, in.swiggy.android.dish.crosssell.d dVar, in.swiggy.android.mvvm.base.a aVar) {
        ObservableArrayList observableArrayList = this.b;
        if (i2 >= observableArrayList.size()) {
            return;
        }
        ObservableArrayList observableArrayList2 = this.e1;
        if (observableArrayList2.contains(aVar)) {
            dVar.k4(true);
            observableArrayList2.add(i2, dVar);
        } else {
            dVar.k4(false);
            observableArrayList.add(i2, dVar);
        }
    }

    public final void b(int i2, in.swiggy.android.dish.dishviewmodels.c0 c0Var) {
        MenuItemV2Entity menuItemV2Entity = c0Var.L;
        if (this.p0.contains(menuItemV2Entity.getData().getMenuItem().mId)) {
            return;
        }
        c0Var.s2.f(false);
        in.swiggy.android.dish.crosssell.d dVar = this.A0;
        if (dVar != null) {
            dVar.f43361i = i2;
            dVar.f43360h = menuItemV2Entity.getData().getMenuItem();
            dVar.f43362j = true;
            dVar.o = true;
            dVar.j4(true);
            dVar.f43363k = 7;
            k kVar = this.C0;
            dVar.f43364l = kVar != null ? kVar.d4() : null;
            Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
            restaurant.getClass();
            dVar.f43365m = restaurant;
            dVar.n = c0Var.T3();
            dVar.y1.f(c0Var instanceof in.swiggy.android.dish.reorder.d);
            c0Var.C1.f(false);
            a(i2, dVar, c0Var);
            dVar.b4(null);
            dVar.Z1.f(menuItemV2Entity.getIsLastItem());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    public final void c(int i2, in.swiggy.android.mvvm.base.a aVar, String str, int i3, int i4, boolean z) {
        in.swiggy.android.dish.crosssell.d dVar;
        boolean z2;
        boolean z3;
        if (aVar instanceof in.swiggy.android.menucommons.helpers.a) {
            in.swiggy.android.menucommons.helpers.a aVar2 = (in.swiggy.android.menucommons.helpers.a) aVar;
            if (this.p0.contains(aVar2.b3().getMenuItem().mId) || (dVar = this.A0) == null) {
                return;
            }
            dVar.f43361i = i2;
            dVar.f43360h = aVar2.b3().getMenuItem();
            dVar.f43362j = true;
            dVar.o = !z;
            in.swiggy.android.commons.utils.contextservice.c cVarF = f();
            if (i4 < 1) {
                i4 = 1;
            }
            if (com.facebook.appevents.c.f15950a) {
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVarF;
                float fT = bVar.t();
                if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z3 = false;
                } else {
                    in.swiggy.android.commons.utils.j jVar = bVar.b;
                    z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                }
                if (z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            dVar.j4(i3 < 0 || i3 % 2 == 0);
            if (z2 && i4 > 2) {
                Integer numValueOf = Integer.valueOf(i3);
                if (i3 < 0) {
                    numValueOf = null;
                }
                float fC = kotlin.ranges.r.c((kotlin.ranges.r.d(numValueOf != null ? numValueOf.intValue() % i4 : 0, 0, i4 - 1) + 0.5f) / i4, 0.016666668f, 0.98333335f);
                dVar.s.f(true);
                dVar.r.f(kotlin.ranges.r.c(fC, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
            }
            dVar.f43363k = 7;
            k kVar = this.C0;
            dVar.f43364l = kVar != null ? kVar.d4() : null;
            Restaurant restaurant = aVar2.b3().getRestaurant();
            restaurant.getClass();
            dVar.f43365m = restaurant;
            dVar.n = str;
            dVar.y1.f(z);
            a(i2, dVar, aVar);
            dVar.b4(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public final Object d(List list, ArrayList arrayList, ContinuationImpl continuationImpl) throws Throwable {
        MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1 menuVMProvider$buildInitialFilteredDataSetIfNeeded$1;
        int i2;
        CoroutineContext coroutineContext;
        List list2;
        int i3;
        if (continuationImpl instanceof MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1) {
            menuVMProvider$buildInitialFilteredDataSetIfNeeded$1 = (MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1) continuationImpl;
            int i4 = menuVMProvider$buildInitialFilteredDataSetIfNeeded$1.f56494e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                menuVMProvider$buildInitialFilteredDataSetIfNeeded$1.f56494e = i4 - Integer.MIN_VALUE;
            } else {
                menuVMProvider$buildInitialFilteredDataSetIfNeeded$1 = new MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1(this, continuationImpl);
            }
        } else {
            menuVMProvider$buildInitialFilteredDataSetIfNeeded$1 = new MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1(this, continuationImpl);
        }
        MenuVMProvider$buildInitialFilteredDataSetIfNeeded$1 menuVMProvider$buildInitialFilteredDataSetIfNeeded$2 = menuVMProvider$buildInitialFilteredDataSetIfNeeded$1;
        Object objD = menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.f56492c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.f56494e;
        if (i5 == 0) {
            kotlin.l.b(objD);
            if (!j.O(j().getValue("menu_filter_pre_render_blink_fix"), j.O("true", false))) {
                return list;
            }
            Iterator it = list.iterator();
            int i6 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof k) {
                    i2 = i6;
                    break;
                }
                i6++;
            }
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i7 = -1;
                    break;
                }
                if (((ListingCardEntity) it2.next()) instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) {
                    break;
                }
                i7++;
            }
            if (i2 != -1 && i7 != -1) {
                Object obj = list.get(i2);
                obj.getClass();
                k kVar = (k) obj;
                LinkedHashSet linkedHashSetT3 = kVar.T3();
                kVar.p1 = true;
                kVar.T3();
                boolean z = kVar.g1;
                this.T = z;
                s.b = z;
                if (!linkedHashSetT3.isEmpty()) {
                    String value = j().getValue("disable_menu_optimisations_v2");
                    if (j.O(value != null ? value : "true", false)) {
                        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                        coroutineContext = kotlinx.coroutines.internal.m.f88127a;
                    } else {
                        coroutineContext = o0.f88175a;
                    }
                    CoroutineContext coroutineContext2 = coroutineContext;
                    MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1 menuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1 = new MenuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1(arrayList, i7, linkedHashSetT3, this, null);
                    menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.f56491a = list;
                    menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.b = i2;
                    menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.f56494e = 1;
                    objD = n.D(coroutineContext2, menuVMProvider$buildInitialFilteredDataSetIfNeeded$filteredDataSetTail$1, menuVMProvider$buildInitialFilteredDataSetIfNeeded$2);
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    list2 = list;
                    i3 = i2;
                }
            }
            return list;
        }
        if (i5 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i3 = menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.b;
        list2 = menuVMProvider$buildInitialFilteredDataSetIfNeeded$2.f56491a;
        kotlin.l.b(objD);
        return CollectionsKt.j0((List) objD, list2.subList(0, i3 + 1));
    }

    public final in.swiggy.android.menupage.usecase.c e() {
        return (in.swiggy.android.menupage.usecase.c) this.Z1.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
        this.c0 = false;
        if (((Boolean) this.q.invoke()).booleanValue()) {
            return;
        }
        p pVar = this.F;
        if (pVar != null) {
            pVar.o(this.Z, popupInfo);
        } else {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c f() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.D;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final int g() {
        in.swiggy.android.dish.crosssell.d dVar = this.A0;
        ObservableArrayList observableArrayList = this.e1;
        return observableArrayList.contains(dVar) ? observableArrayList.indexOf(this.A0) : this.b.indexOf(this.A0);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    public final boolean i(List list) {
        boolean z;
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (obj instanceof in.swiggy.android.menu.category.h) {
                arrayList.add(obj);
            }
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
        ObservableArrayList observableArrayList = this.e1;
        if (objFirstOrNull == null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof in.swiggy.android.menu.category.m) {
                    arrayList2.add(obj2);
                }
            }
            if (CollectionsKt.firstOrNull(arrayList2) != null || observableArrayList.size() > 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z2 = z && ((Boolean) this.r.invoke()).booleanValue();
        in.swiggy.android.menu.impl.a aVar = this.f56525j;
        if (z2) {
            aVar.f56023c.f(true);
        } else if (z) {
            aVar.f56023c.f(false);
        } else {
            aVar.f56023c.f(observableArrayList.size() > 0);
        }
        return z && !z2;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void i3(String str) {
        str.getClass();
        ((x0) this.Q.getF87262a()).getClass();
        x0.a(this.b, str);
    }

    public final IFeatureFlags j() {
        IFeatureFlags iFeatureFlags = this.J;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final h1 k() {
        h1 h1Var = this.A;
        if (h1Var != null) {
            return h1Var;
        }
        Intrinsics.l("menuItemRestaurant");
        throw null;
    }

    public final ObservableField l() {
        return this.X;
    }

    public final in.swiggy.android.mvvm.services.k m() {
        in.swiggy.android.mvvm.services.k kVar = this.t;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final HashMap n() {
        return (HashMap) this.C1.getF87262a();
    }

    public final in.swiggy.android.repositories.interfaces.b o() {
        in.swiggy.android.repositories.interfaces.b bVar = this.E;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("xExperimentContext");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    public final void p(int i2, in.swiggy.android.dish.dishviewmodels.c0 c0Var, boolean z) {
        boolean z2;
        x xVar;
        ObservableInt observableInt;
        MenuItemV2Entity menuItemV2Entity = c0Var.L;
        ObservableInt observableInt2 = c0Var.x;
        k kVar = this.C0;
        if (kVar != null ? kVar.k4() : false) {
            return;
        }
        in.swiggy.android.dish.crosssell.d dVar = this.A0;
        boolean z3 = true;
        if (dVar != null) {
            String str = menuItemV2Entity.getData().getMenuItem().mId;
            str.getClass();
            k kVar2 = this.C0;
            if (dVar.T3(str, 7, kVar2 != null ? kVar2.d4() : null)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            int iG = g();
            int i3 = i2 + 1;
            ObservableArrayList observableArrayList = this.e1;
            ObservableArrayList observableArrayList2 = this.b;
            if (i3 != iG) {
                if (iG != -1) {
                    String str2 = menuItemV2Entity.getData().getMenuItem().mId;
                    in.swiggy.android.dish.crosssell.d dVar2 = this.A0;
                    if (Intrinsics.e(dVar2 != null ? dVar2.V3() : null, str2)) {
                        return;
                    }
                    if (observableInt2.b > 0) {
                        v();
                        b((observableArrayList.contains(c0Var) ? observableArrayList.indexOf(c0Var) : observableArrayList2.indexOf(c0Var)) + 1, c0Var);
                    } else {
                        c0Var.z4();
                        c0Var.l2 = false;
                    }
                } else if (observableInt2.b > 0) {
                    b(i3, c0Var);
                } else {
                    c0Var.z4();
                    c0Var.l2 = false;
                }
                G(observableArrayList2);
                xVar = this.g1;
                if (xVar != null) {
                    xVar.V3();
                }
                c0Var.l2 = false;
                if (z3 || !z) {
                }
                int iIndexOf = observableArrayList.contains(c0Var) ? observableArrayList.indexOf(c0Var) : observableArrayList2.indexOf(c0Var);
                x xVar2 = this.g1;
                if (xVar2 == null || (observableInt = xVar2.f56947h) == null) {
                    in.swiggy.android.menupage.viewmodel.d.u0(this.f56517a, iIndexOf);
                    return;
                } else {
                    observableInt.f(iIndexOf);
                    return;
                }
            }
            if (observableInt2.b > 0) {
                return;
            }
            c0Var.z4();
            c0Var.l2 = false;
            w();
            z3 = false;
            G(observableArrayList2);
            xVar = this.g1;
            if (xVar != null) {
                xVar.V3();
            }
            c0Var.l2 = false;
            if (z3) {
            }
        }
    }

    public final void q(in.swiggy.android.dish.dishviewmodels.c0 c0Var) {
        if (((Boolean) this.T1.getF87262a()).booleanValue()) {
            boolean zEquals = ((h) o()).b("browsability_xp", "old_ui").equals("new_ui_with_small_card");
            MenuItem menuItem = c0Var.f43692j;
            if (zEquals) {
                menuItem.imageViewState = ImageViewState.IMAGE_VIEW_COLLAPSED;
            } else {
                menuItem.imageViewState = ImageViewState.IMAGE_VIEW_ENLARGED;
            }
            c0Var.r4();
        }
    }

    public final void r(List list) {
        boolean z = this.Y == ImageViewState.IMAGE_VIEW_ENLARGED;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if (aVar instanceof in.swiggy.android.menu.category.h) {
                    for (in.swiggy.android.mvvm.base.a aVar2 : ((in.swiggy.android.menu.category.h) aVar).f55691f) {
                        if (aVar2 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                            ((in.swiggy.android.dish.dishviewmodels.c0) aVar2).q4(z);
                        }
                    }
                }
                if (aVar instanceof in.swiggy.android.menu.category.m) {
                    for (in.swiggy.android.mvvm.base.a aVar3 : ((in.swiggy.android.menu.category.m) aVar).f55714f) {
                        if (aVar3 instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                            ((in.swiggy.android.dish.dishviewmodels.c0) aVar3).q4(z);
                        }
                    }
                }
                if (aVar instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                    ((in.swiggy.android.dish.dishviewmodels.c0) aVar).q4(z);
                }
                if (aVar instanceof p0) {
                    ((p0) aVar).Y3(z);
                }
                if (aVar instanceof in.swiggy.android.menu.category.j) {
                    in.swiggy.android.menu.category.j jVar = (in.swiggy.android.menu.category.j) aVar;
                    if (!jVar.f55703g) {
                        for (in.swiggy.android.mvvm.base.a aVar4 : jVar.f55701e) {
                            aVar4.getClass();
                            ((p0) aVar4).Y3(z);
                        }
                    }
                }
            }
        }
    }

    public final void s() {
        k kVar;
        if (this.c1 == null || (kVar = this.C0) == null) {
            return;
        }
        kVar.G.f(false);
        kVar.C.f57079h.f(Float.valueOf(m().s(k.x1)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object u(ArrayList arrayList, ArrayList arrayList2, ContinuationImpl continuationImpl) throws Throwable {
        MenuVMProvider$processInitialData$1 menuVMProvider$processInitialData$1;
        Object next;
        Object next2;
        Integer num;
        Object next3;
        Object next4;
        Object next5;
        if (continuationImpl instanceof MenuVMProvider$processInitialData$1) {
            menuVMProvider$processInitialData$1 = (MenuVMProvider$processInitialData$1) continuationImpl;
            int i2 = menuVMProvider$processInitialData$1.f56503e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuVMProvider$processInitialData$1.f56503e = i2 - Integer.MIN_VALUE;
            } else {
                menuVMProvider$processInitialData$1 = new MenuVMProvider$processInitialData$1(this, continuationImpl);
            }
        } else {
            menuVMProvider$processInitialData$1 = new MenuVMProvider$processInitialData$1(this, continuationImpl);
        }
        Object objD = menuVMProvider$processInitialData$1.f56501c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuVMProvider$processInitialData$1.f56503e;
        if (i3 == 0) {
            kotlin.l.b(objD);
            this.p0.clear();
            menuVMProvider$processInitialData$1.f56500a = arrayList;
            menuVMProvider$processInitialData$1.b = arrayList2;
            menuVMProvider$processInitialData$1.f56503e = 1;
            objD = d(arrayList, arrayList2, menuVMProvider$processInitialData$1);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList2 = menuVMProvider$processInitialData$1.b;
            arrayList = menuVMProvider$processInitialData$1.f56500a;
            kotlin.l.b(objD);
        }
        List list = (List) objD;
        ObservableArrayList observableArrayList = this.b;
        observableArrayList.clear();
        observableArrayList.addAll(list);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : observableArrayList) {
            if (obj2 instanceof in.swiggy.android.dish.dishviewmodels.u) {
                arrayList3.add(obj2);
            }
        }
        in.swiggy.android.dish.dishviewmodels.u uVar = (in.swiggy.android.dish.dishviewmodels.u) CollectionsKt.firstOrNull(arrayList3);
        if (uVar != null) {
            observableArrayList.indexOf(uVar);
            uVar.C = true;
        }
        C(observableArrayList);
        C(this.e1);
        if (i(list)) {
            in.swiggy.android.menucommons.viewmodel.d dVar = this.c1;
            int iIndexOf = dVar != null ? observableArrayList.indexOf(dVar) : observableArrayList.indexOf(this.C0);
            k kVar = this.C0;
            in.swiggy.android.menupage.widgetviewmodel.f fVar = new in.swiggy.android.menupage.widgetviewmodel.f(f(), kVar != null ? kVar.Y3() : null);
            observableArrayList.add(iIndexOf + 1, fVar);
            dagger.b bVar = this.L;
            if (bVar == null) {
                Intrinsics.l("menuEmptyFilterViewModelInjector");
                throw null;
            }
            bVar.injectMembers(fVar);
        }
        x xVar = this.g1;
        if (xVar != null) {
            xVar.W3();
        }
        E(list, true);
        if (!((h) o()).b("bysf_auto_scroll", "v3").equals("v3") && !k().f56068f) {
            Iterator it = observableArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it.next();
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next5;
                if (aVar instanceof u) {
                    GridEntity gridEntity = ((u) aVar).f59351a;
                    if (gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) {
                        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                        widgetItem.getClass();
                        if (Intrinsics.e(((GridDishFirstSection) widgetItem).getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) next5;
            if (aVar2 != null) {
                this.p1 = observableArrayList.indexOf(aVar2);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : observableArrayList) {
                if (obj3 instanceof in.swiggy.android.dish.toppicks.a) {
                    arrayList4.add(obj3);
                }
            }
            in.swiggy.android.mvvm.aarch.a aVar3 = (in.swiggy.android.dish.toppicks.a) CollectionsKt.firstOrNull(arrayList4);
            if (aVar3 != null) {
                x(aVar3, null, observableArrayList.indexOf(aVar3) - 1);
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : observableArrayList) {
                if (obj4 instanceof in.swiggy.android.dish.reorder.f) {
                    arrayList5.add(obj4);
                }
            }
            in.swiggy.android.mvvm.aarch.a aVar4 = (in.swiggy.android.dish.reorder.f) CollectionsKt.firstOrNull(arrayList5);
            if (aVar4 != null) {
                x(aVar4, null, observableArrayList.indexOf(aVar4) - 1);
            }
        }
        this.f56517a.q0(observableArrayList);
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.menupage.widgetviewmodel.c));
        in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) next;
        s();
        Iterator it3 = arrayList.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next2) instanceof k));
        in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) next2;
        if (aVar6 != null) {
            k kVar2 = (k) aVar6;
            r rVar = kVar2.C;
            this.X.f(rVar);
            if (aVar5 instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                kVar2.J = true;
                kVar2.G.f(false);
                rVar.f57079h.f(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                in.swiggy.android.menupage.widgetviewmodel.c cVar = (in.swiggy.android.menupage.widgetviewmodel.c) aVar5;
                Iterator it4 = kVar2.f57031e.a().b().iterator();
                do {
                    if (!it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                } while (!((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next4).getFilterType().isVegToggle());
                in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next4;
                cVar.f56997i = cVar2 != null ? cVar2.getIsSelected() : false;
            } else {
                kVar2.J = false;
                rVar.f57079h.f(Float.valueOf(kVar2.b4().s(k.x1)));
            }
            num = new Integer(arrayList.indexOf(aVar6));
        } else {
            num = null;
        }
        Iterator it5 = arrayList2.iterator();
        do {
            if (!it5.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it5.next();
        } while (!(((ListingCardEntity) next3) instanceof in.swiggy.android.tejas.feature.menu.filter.model.b));
        ListingCardEntity listingCardEntity = (ListingCardEntity) next3;
        Integer num2 = listingCardEntity != null ? new Integer(arrayList2.indexOf((in.swiggy.android.tejas.feature.menu.filter.model.b) listingCardEntity)) : null;
        if (num != null && num2 != null) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            List listSubList = arrayList.subList(iIntValue + 1, arrayList.size());
            List listSubList2 = arrayList2.subList(iIntValue2 + 1, arrayList2.size());
            listSubList2.getClass();
            this.S = new in.swiggy.android.menupage.viewmodel.e(listSubList, listSubList2);
        }
        return Unit.f87273a;
    }

    public final void v() {
        in.swiggy.android.dish.crosssell.d dVar = this.A0;
        ObservableArrayList observableArrayList = this.e1;
        if (!observableArrayList.contains(dVar)) {
            observableArrayList = this.b;
        }
        int iIndexOf = observableArrayList.indexOf(this.A0);
        if (iIndexOf > 0) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(iIndexOf - 1);
            if (aVar instanceof in.swiggy.android.dish.dishviewmodels.c0) {
                in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar;
                c0Var.z4();
                c0Var.l2 = false;
            } else if (aVar instanceof u) {
                ((u) aVar).V.f(true);
            }
        }
        observableArrayList.remove(this.A0);
        G(observableArrayList);
    }

    public final void w() {
        in.swiggy.android.dish.crosssell.d dVar = this.A0;
        ObservableArrayList observableArrayList = this.e1;
        if (observableArrayList.contains(dVar)) {
            observableArrayList.remove(this.A0);
        } else {
            this.b.remove(this.A0);
        }
    }

    public final void x(in.swiggy.android.mvvm.aarch.a aVar, ListingCardEntity listingCardEntity, int i2) {
        if (this.p1 != -1) {
            return;
        }
        String strB = ((h) o()).b("bysf_auto_scroll", "v3");
        if ((listingCardEntity != null ? listingCardEntity.getData() : null) instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.c) {
            Object data = listingCardEntity.getData();
            data.getClass();
            Integer numK = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.c) data).k();
            if ((numK != null ? numK.intValue() : 0) > 0) {
                if (strB.equals("v3")) {
                    return;
                }
                this.p1 = i2;
                return;
            }
        }
        if (strB.equals("v2")) {
            if (aVar instanceof in.swiggy.android.dish.toppicks.a) {
                if (((in.swiggy.android.dish.toppicks.a) aVar).f43840g) {
                    this.p1 = i2;
                }
            } else if (aVar instanceof in.swiggy.android.dish.reorder.f) {
                this.p1 = i2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0233  */
    /* JADX WARN: Code duplicated, block: B:108:0x024e A[LOOP:3: B:106:0x0248->B:108:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:0x0268  */
    /* JADX WARN: Code duplicated, block: B:113:0x0276  */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0280  */
    /* JADX WARN: Code duplicated, block: B:118:0x028f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0293  */
    /* JADX WARN: Code duplicated, block: B:121:0x029e  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:144:0x0308  */
    /* JADX WARN: Code duplicated, block: B:146:0x0310  */
    /* JADX WARN: Code duplicated, block: B:148:0x0317  */
    /* JADX WARN: Code duplicated, block: B:150:0x0326  */
    /* JADX WARN: Code duplicated, block: B:152:0x0350  */
    /* JADX WARN: Code duplicated, block: B:153:0x0353  */
    /* JADX WARN: Code duplicated, block: B:155:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:162:0x0408  */
    /* JADX WARN: Code duplicated, block: B:170:0x0442  */
    /* JADX WARN: Code duplicated, block: B:172:0x0463  */
    /* JADX WARN: Code duplicated, block: B:174:0x0467  */
    /* JADX WARN: Code duplicated, block: B:175:0x046a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0473  */
    /* JADX WARN: Code duplicated, block: B:179:0x047d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0481  */
    /* JADX WARN: Code duplicated, block: B:182:0x048b  */
    /* JADX WARN: Code duplicated, block: B:184:0x048f  */
    /* JADX WARN: Code duplicated, block: B:186:0x049b  */
    /* JADX WARN: Code duplicated, block: B:187:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:188:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:192:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:193:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:194:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:196:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:199:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:201:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:240:0x059e  */
    /* JADX WARN: Code duplicated, block: B:242:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:244:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:246:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:248:0x0609  */
    /* JADX WARN: Code duplicated, block: B:250:0x0617  */
    /* JADX WARN: Code duplicated, block: B:252:0x0630  */
    /* JADX WARN: Code duplicated, block: B:254:0x0641  */
    /* JADX WARN: Code duplicated, block: B:256:0x064a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0663  */
    /* JADX WARN: Code duplicated, block: B:259:0x0667  */
    /* JADX WARN: Code duplicated, block: B:260:0x0680  */
    /* JADX WARN: Code duplicated, block: B:262:0x0684  */
    /* JADX WARN: Code duplicated, block: B:274:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:283:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:296:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:302:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:305:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:306:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:309:0x070f  */
    /* JADX WARN: Code duplicated, block: B:312:0x071a  */
    /* JADX WARN: Code duplicated, block: B:315:0x0727  */
    /* JADX WARN: Code duplicated, block: B:319:0x0749  */
    /* JADX WARN: Code duplicated, block: B:334:0x077c  */
    /* JADX WARN: Code duplicated, block: B:336:0x0781  */
    /* JADX WARN: Code duplicated, block: B:338:0x0788  */
    /* JADX WARN: Code duplicated, block: B:341:0x0794  */
    /* JADX WARN: Code duplicated, block: B:343:0x079a  */
    /* JADX WARN: Code duplicated, block: B:345:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:348:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:350:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:351:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:352:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:356:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:358:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:360:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:362:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:363:0x0806  */
    /* JADX WARN: Code duplicated, block: B:366:0x080b  */
    /* JADX WARN: Code duplicated, block: B:367:0x080f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0814  */
    /* JADX WARN: Code duplicated, block: B:396:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:398:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x023b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x0835 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x082d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x0827 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:413:0x078e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x07a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x081f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:417:0x0815 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x0412 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x042a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x075b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:93:0x0207  */
    /* JADX WARN: Code duplicated, block: B:97:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0218  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v5, types: [java.lang.Throwable, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    public final ArrayList z(String str, Map map, List list) throws Throwable {
        Throwable th;
        ArrayList arrayList;
        boolean z;
        List listSubList;
        List info;
        Long imageMaxDuration;
        CardGrid data;
        Long lottieMaxDuration;
        CardGrid data2;
        CardGrid data3;
        LinkedHashSet linkedHashSet;
        int i2;
        int i3;
        ListingCardEntity listingCardEntity;
        ListingCardEntity gridEntity;
        l lVar;
        int size;
        HashMap map2;
        WidgetVariant widgetVariant;
        kotlin.jvm.internal.f fVarA;
        FilterUiType filterUiType;
        ?? r21;
        WidgetVariant widgetVariant2;
        int i4;
        in.swiggy.android.mvvm.base.a aVarB;
        ArrayList arrayList2;
        boolean z2;
        char c2;
        dagger.a aVar;
        in.swiggy.android.listingkit.widgets.d dVarB;
        boolean z3;
        HashMap map3;
        in.swiggy.android.menucommons.viewmodel.d dVar;
        ICartService iCartService;
        in.swiggy.android.dish.crosssell.d dVar2;
        ICartService iCartService2;
        k kVar;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String[] strArr;
        ArrayList arrayList3;
        Iterator it;
        Object next;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar;
        Function0 function0;
        Function0 function1;
        boolean z8;
        boolean z9;
        Function0 function2;
        GridEntity gridEntity2;
        CardGrid data4;
        GridWidgetItem widgetItem;
        in.swiggy.android.menu.category.k kVar2;
        Ref$ObjectRef ref$ObjectRef;
        GridEntity gridEntity3;
        AutoscrollConfig autoscrollConfig;
        Collection collectionB;
        GridWidgetItem widgetItem2;
        GridDishFirstSection gridDishFirstSection;
        Object objR;
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items;
        Collection collection;
        Collection collection2;
        ArrayList arrayList4;
        Iterator it2;
        ArrayList arrayList5;
        Iterator it3;
        MenuItemV2Entity menuItemV2EntityC;
        Object obj;
        ListingMenuItem data5;
        MenuItem menuItem;
        e eVar = this;
        ArrayList arrayListS = androidx.activity.a.s(list);
        boolean zIsEmpty = list.isEmpty();
        d0 d0Var = eVar.n;
        ObservableField observableField = eVar.Y1;
        int i5 = 0;
        if (!zIsEmpty) {
            Throwable th2 = null;
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            Object obj2 = list.get(0);
            GridEntity gridEntity4 = obj2 instanceof GridEntity ? (GridEntity) obj2 : null;
            GridWidgetItem widgetItem3 = (gridEntity4 == null || (data3 = gridEntity4.getData()) == null) ? null : data3.getWidgetItem();
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.a aVar2 = widgetItem3 instanceof in.swiggy.android.tejas.commons.oldapi.models.restaurant.a ? (in.swiggy.android.tejas.commons.oldapi.models.restaurant.a) widgetItem3 : null;
            if (aVar2 == null || (info = aVar2.getInfo()) == null) {
                th = null;
                arrayList = arrayListS;
                z = false;
            } else {
                boolean z10 = false;
                for (Object obj3 : info) {
                    observableField.f(Boolean.TRUE);
                    boolean z11 = obj3 instanceof GridImageItem;
                    Lazy lazy = eVar.b2;
                    Lazy lazy2 = eVar.c2;
                    if (z11) {
                        BrandPageMediaType brandPageMediaType = BrandPageMediaType.IMAGE;
                        GridImageItem gridImageItem = (GridImageItem) obj3;
                        arrayList6.add(new in.swiggy.android.commonsui.view.storyView.model.d(brandPageMediaType, in.swiggy.android.commons.utils.contextservice.c.l(eVar.f(), ((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), gridImageItem.getImageId(), null, 56)));
                        arrayList7.add(new in.swiggy.android.commonsui.view.storyView.model.d(brandPageMediaType, gridImageItem.getImageId()));
                    } else if (obj3 instanceof RemoteLottieEntity) {
                        BrandPageMediaType brandPageMediaType2 = BrandPageMediaType.LOTTIE;
                        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) obj3;
                        String lottieUrl = remoteLottieEntity.getData().getLottieUrl();
                        in.swiggy.android.commons.utils.contextservice.c cVarF = eVar.f();
                        int iIntValue = ((Number) lazy2.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        String thumbnail = remoteLottieEntity.getData().getThumbnail();
                        if (thumbnail == null) {
                            thumbnail = "";
                        }
                        arrayList6.add(new in.swiggy.android.commonsui.view.storyView.model.d(brandPageMediaType2, lottieUrl, "", "", in.swiggy.android.commons.utils.contextservice.c.l(cVarF, iIntValue, iIntValue2, thumbnail, null, 56)));
                        arrayList7.add(new in.swiggy.android.commonsui.view.storyView.model.d(brandPageMediaType2, remoteLottieEntity.getData().getLottieUrl()));
                    }
                    Object obj4 = list.get(i5);
                    GridEntity gridEntity5 = obj4 instanceof GridEntity ? (GridEntity) obj4 : null;
                    GridWidgetItem widgetItem4 = (gridEntity5 == null || (data2 = gridEntity5.getData()) == null) ? null : data2.getWidgetItem();
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.a aVar3 = widgetItem4 instanceof in.swiggy.android.tejas.commons.oldapi.models.restaurant.a ? (in.swiggy.android.tejas.commons.oldapi.models.restaurant.a) widgetItem4 : null;
                    long jLongValue = 0;
                    long jLongValue2 = (aVar3 == null || (lottieMaxDuration = aVar3.getLottieMaxDuration()) == null) ? 0L : lottieMaxDuration.longValue();
                    Object obj5 = list.get(i5);
                    GridEntity gridEntity6 = obj5 instanceof GridEntity ? (GridEntity) obj5 : null;
                    GridWidgetItem widgetItem5 = (gridEntity6 == null || (data = gridEntity6.getData()) == null) ? null : data.getWidgetItem();
                    in.swiggy.android.tejas.commons.oldapi.models.restaurant.a aVar4 = widgetItem5 instanceof in.swiggy.android.tejas.commons.oldapi.models.restaurant.a ? (in.swiggy.android.tejas.commons.oldapi.models.restaurant.a) widgetItem5 : null;
                    if (aVar4 != null && (imageMaxDuration = aVar4.getImageMaxDuration()) != null) {
                        jLongValue = imageMaxDuration.longValue();
                    }
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    n.w(d0Var, kotlinx.coroutines.internal.m.f88127a, null, new MenuVMProvider$setBrandPageLayout$1$1(eVar, arrayList6, jLongValue2, jLongValue, arrayList7, null), 2);
                    th2 = null;
                    arrayListS = arrayListS;
                    z10 = true;
                    i5 = 0;
                }
                th = th2;
                arrayList = arrayListS;
                z = z10;
            }
            if (z) {
                listSubList = list.subList(1, list.size());
            }
            int i6 = in.swiggy.android.menupage.utils.a.f56716a;
            listSubList.getClass();
            List<ListingCardEntity> list2 = listSubList;
            linkedHashSet = new LinkedHashSet();
            for (ListingCardEntity listingCardEntity2 : list2) {
                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                    collectionB = in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity2).c().h());
                } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
                    List listA = ((in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity2).a().a();
                    arrayList5 = new ArrayList();
                    it3 = listA.iterator();
                    while (it3.hasNext()) {
                        menuItemV2EntityC = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) it3.next()).c();
                        if (menuItemV2EntityC != null || (data5 = menuItemV2EntityC.getData()) == null || (menuItem = data5.getMenuItem()) == null) {
                            obj = th;
                        } else {
                            obj = menuItem.menuFilterIds;
                        }
                        if (obj != null) {
                            arrayList5.add(obj);
                        }
                    }
                    collectionB = b0.r(arrayList5);
                } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                    List listH = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity2).b().h();
                    arrayList4 = new ArrayList();
                    for (Object obj6 : listH) {
                        if (obj6 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                            arrayList4.add(obj6);
                        }
                    }
                    collectionB = new ArrayList();
                    it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        f0.u(in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) it2.next()).b().f()), collectionB);
                    }
                } else if (listingCardEntity2 instanceof MenuItemV2Entity) {
                    collection = ((MenuItemV2Entity) listingCardEntity2).getData().getMenuItem().menuFilterIds;
                    collection2 = collection;
                    if (collection == null) {
                        collection2 = EmptyList.f87280a;
                    }
                    collectionB = collection2;
                } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                    collectionB = in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity2).a().a());
                } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
                    collectionB = in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity2).d());
                } else if (listingCardEntity2 instanceof GridEntity) {
                    widgetItem2 = ((GridEntity) listingCardEntity2).getData().getWidgetItem();
                    if (widgetItem2 instanceof GridDishFirstSection) {
                        gridDishFirstSection = (GridDishFirstSection) widgetItem2;
                    } else {
                        gridDishFirstSection = th;
                    }
                    if (gridDishFirstSection != 0 || (items = gridDishFirstSection.getItems()) == null) {
                        objR = th;
                    } else {
                        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> list3 = items;
                        ArrayList arrayList8 = new ArrayList(b0.q(list3, 10));
                        Iterator<T> it4 = list3.iterator();
                        while (it4.hasNext()) {
                            arrayList8.add(((in.swiggy.android.tejas.commons.feature.dishfirst.a) it4.next()).getMenuItem().getMenuItem().menuFilterIds);
                        }
                        objR = b0.r(arrayList8);
                    }
                    if (objR == null) {
                        objR = EmptyList.f87280a;
                    }
                    collectionB = (Collection) objR;
                } else {
                    collectionB = EmptyList.f87280a;
                }
                f0.u(collectionB, linkedHashSet);
            }
            i2 = 0;
            for (Object obj7 : list2) {
                i3 = i2 + 1;
                if (i2 >= 0) {
                    Throwable th3 = th;
                    a0.p();
                    throw th3;
                }
                listingCardEntity = (ListingCardEntity) obj7;
                if (listingCardEntity instanceof GridEntity) {
                    gridEntity3 = (GridEntity) listingCardEntity;
                    if (gridEntity3.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
                        RequestContextMetadata contextMetadata = gridEntity3.getContextMetadata();
                        int rows = gridEntity3.getData().getLayout().getRows();
                        int columns = gridEntity3.getData().getLayout().getColumns();
                        if (((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                            autoscrollConfig = th;
                        } else {
                            autoscrollConfig = new AutoscrollConfig(true, 2, 2, null, 8, null);
                        }
                        GridLayout gridLayout = new GridLayout(rows, columns, true, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, new ContainerStyle(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, null, null, null, null, null, null, 510, null), null, false, null, autoscrollConfig, null, null, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, null, 16746624, null);
                        CardGrid data6 = gridEntity3.getData();
                        gridEntity = new GridEntity(data6.copy((16382 & 1) != 0 ? data6.header : null, (16382 & 2) != 0 ? data6.layout : gridLayout, (16382 & 4) != 0 ? data6.widgetItem : null, (16382 & 8) != 0 ? data6.id : null, (16382 & 16) != 0 ? data6.footer : null, (16382 & 32) != 0 ? data6.type : null, (16382 & 64) != 0 ? data6.isMenuVisitable : false, (16382 & 128) != 0 ? data6.analytics : null, (16382 & 256) != 0 ? data6.animationConfig : null, (16382 & 512) != 0 ? data6.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data6.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data6.entityType : null, (16382 & 4096) != 0 ? data6.frequencyCapping : null, (16382 & 8192) != 0 ? data6.entityId : null), gridEntity3.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity.setContextMetadata(contextMetadata);
                    } else {
                        gridEntity = listingCardEntity;
                    }
                } else {
                    gridEntity = listingCardEntity;
                }
                eVar.k().b(gridEntity);
                if ((listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) && map != null) {
                    for (ListingCardEntity listingCardEntity3 : ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().h()) {
                        if (listingCardEntity3 instanceof MenuItemV2Entity) {
                            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity3;
                            map.put(menuItemV2Entity.getData().getMenuItem().mId, menuItemV2Entity.getData());
                        } else if (listingCardEntity3 instanceof MenuItemEntity) {
                            MenuItemEntity menuItemEntity = (MenuItemEntity) listingCardEntity3;
                            map.put(menuItemEntity.getData().getMenuItem().mId, menuItemEntity.getData());
                        }
                    }
                }
                lVar = eVar.z;
                if (lVar != null) {
                    Throwable th4 = th;
                    Intrinsics.l("viewModelFactory");
                    throw th4;
                }
                size = arrayList.size();
                map2 = new HashMap();
                kotlin.jvm.internal.f fVarA2 = q.a(MenuItemV2Entity.class);
                widgetVariant = WidgetVariant.VARIANT_V3;
                map2.put(fVarA2, widgetVariant);
                fVarA = q.a(FilterUiType.class);
                filterUiType = eVar.u;
                r21 = th;
                if (filterUiType != null) {
                    Intrinsics.l("filterUiType");
                    throw r21;
                }
                if (filterUiType == FilterUiType.New) {
                    widgetVariant2 = WidgetVariant.VARIANT_NEW_FILTERS;
                } else {
                    widgetVariant2 = WidgetVariant.VARIANT_FOOD;
                }
                map2.put(fVarA, widgetVariant2);
                if (gridEntity instanceof GridEntity) {
                    map2.put(q.a(GridEntity.class), widgetVariant);
                } else if (gridEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                    map2.put(q.a(in.swiggy.android.tejas.feature.menu.reorder.model.b.class), widgetVariant);
                } else if (gridEntity instanceof RestaurantEntity) {
                    if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
                        map2.put(q.a(RestaurantEntity.class), WidgetVariant.VARIANT_V3_BRAND_PAGES);
                    } else {
                        map2.put(q.a(RestaurantEntity.class), widgetVariant);
                    }
                } else if (gridEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
                    if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
                        map2.put(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class), WidgetVariant.VARIANT_V3_BRAND_PAGES);
                    } else {
                        map2.put(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class), widgetVariant);
                    }
                } else if (gridEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
                    map2.put(q.a(in.swiggy.android.tejas.feature.menu.carousel.model.c.class), widgetVariant);
                }
                i4 = i2;
                ArrayList arrayList9 = arrayList;
                aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, size, gridEntity, arrayList9, map2, null, null, null, 112);
                arrayList2 = arrayList9;
                if (aVarB != null) {
                    if (aVarB instanceof in.swiggy.android.menu.category.k) {
                        kVar2 = (in.swiggy.android.menu.category.k) aVarB;
                        ref$ObjectRef = new Ref$ObjectRef();
                        if (((Boolean) this.T1.getF87262a()).booleanValue() || kVar2.b) {
                            n.w(d0Var, r21, r21, new MenuVMProvider$setItemCategory$3(arrayList2, kVar2, ref$ObjectRef, this, null), 3);
                        } else {
                            ObservableArrayList observableArrayList = this.e1;
                            if (observableArrayList.isEmpty()) {
                                if (this.g1 == null) {
                                    Restaurant restaurantA = k().a();
                                    in.swiggy.android.analytics.interfaces.a aVar5 = this.H;
                                    if (aVar5 == null) {
                                        Intrinsics.l("swiggyEventHandler");
                                        throw r21;
                                    }
                                    x xVar = new x(restaurantA, observableArrayList, aVar5);
                                    this.g1 = xVar;
                                    dagger.b bVar = this.K;
                                    if (bVar == null) {
                                        Intrinsics.l("menuTabSectionViewModelInjector");
                                        throw r21;
                                    }
                                    bVar.injectMembers(xVar);
                                    ICartService iCartService3 = this.G;
                                    if (iCartService3 == null) {
                                        Intrinsics.l("cartService");
                                        throw r21;
                                    }
                                    xVar.x = iCartService3;
                                }
                                x xVar2 = this.g1;
                                if (xVar2 != null) {
                                    in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) CollectionsKt.d0(arrayList2);
                                    in.swiggy.android.mvvm.base.a aVar7 = aVar6;
                                    if (aVar6 == null) {
                                        aVar7 = this.C0;
                                    }
                                    if (aVar7 != null) {
                                        if (aVar7 instanceof k) {
                                            ((k) aVar7).G.f(false);
                                        } else {
                                            k kVar3 = this.C0;
                                            if (kVar3 != null) {
                                                kVar3.G.f(this.c1 == null);
                                            }
                                        }
                                    }
                                    arrayList2.add(new in.swiggy.android.menucommons.viewmodel.e(m().getString(in.swiggy.android.menupage.k.explore_dishes), 14));
                                    arrayList2.add(xVar2);
                                }
                            }
                            observableArrayList.addAll(kVar2.a());
                        }
                    } else {
                        arrayList2 = arrayList2;
                        if (aVarB instanceof in.swiggy.android.mxn.grid.basevm.d) {
                            this.X1 = i4;
                            arrayList2.add(aVarB);
                            gridEntity2 = ((in.swiggy.android.mxn.grid.basevm.d) aVarB).f59351a;
                            data4 = gridEntity2.getData();
                            data4.getClass();
                            if (data4.getWidgetItem() instanceof GridSimilarRestaurantSection) {
                                GridWidgetItem widgetItem6 = gridEntity2.getData().getWidgetItem();
                                widgetItem6.getClass();
                                ((GridSimilarRestaurantSection) widgetItem6).setAnchorRestId(str);
                                GridWidgetItem widgetItem7 = gridEntity2.getData().getWidgetItem();
                                widgetItem7.getClass();
                                this.V = ((GridSimilarRestaurantSection) widgetItem7).getCollectionId();
                                GridWidgetItem widgetItem8 = gridEntity2.getData().getWidgetItem();
                                widgetItem8.getClass();
                                this.W = ((GridSimilarRestaurantSection) widgetItem8).getTheme();
                            } else {
                                if (gridEntity2.getData().getWidgetItem() instanceof GridDishFirstSection) {
                                    widgetItem = gridEntity2.getData().getWidgetItem();
                                    widgetItem.getClass();
                                    if (Intrinsics.e(((GridDishFirstSection) widgetItem).getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE)) {
                                        z2 = false;
                                        k().f56068f = false;
                                    }
                                }
                                e().a(aVarB, true);
                            }
                            z2 = false;
                            e().a(aVarB, true);
                        } else {
                            z2 = false;
                            z3 = aVarB instanceof h0;
                            map3 = this.P;
                            if (z3) {
                                map3.put(Integer.valueOf(((h0) aVarB).f55877e.hashCode()), Integer.valueOf(i4));
                                arrayList2.add(aVarB);
                            } else if (aVarB instanceof l0) {
                                map3.put(Integer.valueOf(((l0) aVarB).f55920k.hashCode()), Integer.valueOf(i4));
                                arrayList2.add(aVarB);
                            } else if (aVarB instanceof k) {
                                arrayList2.add(aVarB);
                                kVar = (k) aVarB;
                                this.C0 = kVar;
                                try {
                                    if (this.p1 == -1 || ((function2 = this.x1) != null && ((Boolean) function2.invoke()).booleanValue())) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    z4 = z9;
                                } catch (Exception e2) {
                                    w.l("MenuFragmentViewModel", e2);
                                    z4 = false;
                                }
                                try {
                                    function1 = this.y1;
                                    if (function1 == null && ((Boolean) function1.invoke()).booleanValue()) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    z5 = z8;
                                } catch (Exception e3) {
                                    w.l("MenuFragmentViewModel", e3);
                                    z5 = false;
                                }
                                try {
                                    function0 = this.A1;
                                    if (function0 == null && ((Boolean) function0.invoke()).booleanValue()) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                } catch (Exception e4) {
                                    w.l("MenuFragmentViewModel", e4);
                                }
                                if (!z4 || z5 || z6) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                strArr = this.W1;
                                if (strArr != null) {
                                    arrayList3 = kotlin.collections.x.T(strArr);
                                } else {
                                    arrayList3 = new ArrayList();
                                }
                                kVar.P = arrayList3;
                                kVar.Q = CollectionsKt.H0(linkedHashSet);
                                if (linkedHashSet.contains(MenuItem.VEG)) {
                                    kVar.Q.add(MenuItem.NON_VEG);
                                }
                                if (linkedHashSet.contains(MenuItem.NON_VEG)) {
                                    kVar.Q.add(MenuItem.VEG);
                                }
                                if (linkedHashSet.contains(MenuItem.EGG)) {
                                    kVar.Q.add(MenuItem.VEG);
                                    kVar.Q.add(MenuItem.NON_VEG);
                                }
                                kVar.T = z7;
                                it = kVar.f57031e.a().b().iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next).getFilterType().isImageViewEnlarged());
                                cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next;
                                if (cVar == null && cVar.getIsSelected()) {
                                    int i7 = kVar.c4().f62839h;
                                    c2 = 2;
                                    if (!(i7 >= 2)) {
                                        this.Y = ImageViewState.IMAGE_VIEW_ENLARGED;
                                    }
                                }
                            } else {
                                c2 = 2;
                                if (aVarB instanceof in.swiggy.android.dish.crosssell.d) {
                                    dVar2 = (in.swiggy.android.dish.crosssell.d) aVarB;
                                    iCartService2 = this.G;
                                    if (iCartService2 != null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    dVar2.D = iCartService2;
                                    arrayList2.add(aVarB);
                                } else if (aVarB instanceof in.swiggy.android.menucommons.viewmodel.d) {
                                    dVar = (in.swiggy.android.menucommons.viewmodel.d) aVarB;
                                    iCartService = this.G;
                                    if (iCartService != null) {
                                        Intrinsics.l("cartService");
                                        throw null;
                                    }
                                    dVar.f56172e = iCartService;
                                    this.c1 = dVar;
                                    arrayList2.add(aVarB);
                                } else if (aVarB instanceof in.swiggy.android.dish.toppicks.a) {
                                    e().a(aVarB, true);
                                    arrayList2.add(aVarB);
                                } else {
                                    arrayList2.add(aVarB);
                                }
                            }
                        }
                        c2 = 2;
                    }
                    aVar = this.y;
                    if (aVar != null) {
                        Intrinsics.l("widgetRegistry");
                        throw null;
                    }
                    Object obj8 = aVar.get();
                    obj8.getClass();
                    dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj8, i4, listingCardEntity, null, null, null, null, 60);
                    if (dVarB == null) {
                        if (dVarB instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                            if (!this.U1) {
                                this.V1 = ((Boolean) n.z(EmptyCoroutineContext.f87364a, new MenuVMProvider$transformEntityToViewModel$1$3$1(this, dVarB, null))).booleanValue();
                                this.U1 = true;
                            }
                            if (this.V1) {
                                arrayList2.add(dVarB);
                            }
                        } else {
                            arrayList2.add(dVarB);
                        }
                    }
                    arrayList = arrayList2;
                    eVar = this;
                    i2 = i3;
                    th = null;
                } else {
                    arrayList2 = arrayList2;
                }
                c2 = 2;
                z2 = false;
                aVar = this.y;
                if (aVar != null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                Object obj9 = aVar.get();
                obj9.getClass();
                dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj9, i4, listingCardEntity, null, null, null, null, 60);
                if (dVarB == null) {
                    if (dVarB instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                        if (!this.U1) {
                            this.V1 = ((Boolean) n.z(EmptyCoroutineContext.f87364a, new MenuVMProvider$transformEntityToViewModel$1$3$1(this, dVarB, null))).booleanValue();
                            this.U1 = true;
                        }
                        if (this.V1) {
                            arrayList2.add(dVarB);
                        }
                    } else {
                        arrayList2.add(dVarB);
                    }
                }
                arrayList = arrayList2;
                eVar = this;
                i2 = i3;
                th = null;
            }
            return arrayList;
        }
        th = null;
        arrayList = arrayListS;
        listSubList = list;
        int i8 = in.swiggy.android.menupage.utils.a.f56716a;
        listSubList.getClass();
        List<ListingCardEntity> list4 = listSubList;
        linkedHashSet = new LinkedHashSet();
        while (r2.hasNext()) {
            if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                collectionB = in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity2).c().h());
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
                List listA2 = ((in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity2).a().a();
                arrayList5 = new ArrayList();
                it3 = listA2.iterator();
                while (it3.hasNext()) {
                    menuItemV2EntityC = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) it3.next()).c();
                    if (menuItemV2EntityC != null) {
                        obj = th;
                    } else {
                        obj = th;
                    }
                    if (obj != null) {
                        arrayList5.add(obj);
                    }
                }
                collectionB = b0.r(arrayList5);
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                List listH2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity2).b().h();
                arrayList4 = new ArrayList();
                while (r3.hasNext()) {
                    if (obj6 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
                        arrayList4.add(obj6);
                    }
                }
                collectionB = new ArrayList();
                it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    f0.u(in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) it2.next()).b().f()), collectionB);
                }
            } else if (listingCardEntity2 instanceof MenuItemV2Entity) {
                collection = ((MenuItemV2Entity) listingCardEntity2).getData().getMenuItem().menuFilterIds;
                collection2 = collection;
                if (collection == null) {
                    collection2 = EmptyList.f87280a;
                }
                collectionB = collection2;
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                collectionB = in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity2).a().a());
            } else if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
                collectionB = in.swiggy.android.menupage.utils.a.b(((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity2).d());
            } else if (listingCardEntity2 instanceof GridEntity) {
                widgetItem2 = ((GridEntity) listingCardEntity2).getData().getWidgetItem();
                if (widgetItem2 instanceof GridDishFirstSection) {
                    gridDishFirstSection = (GridDishFirstSection) widgetItem2;
                } else {
                    gridDishFirstSection = th;
                }
                if (gridDishFirstSection != 0) {
                    objR = th;
                } else {
                    objR = th;
                }
                if (objR == null) {
                    objR = EmptyList.f87280a;
                }
                collectionB = (Collection) objR;
            } else {
                collectionB = EmptyList.f87280a;
            }
            f0.u(collectionB, linkedHashSet);
        }
        i2 = 0;
        while (r11.hasNext()) {
            i3 = i2 + 1;
            if (i2 >= 0) {
                Throwable th5 = th;
                a0.p();
                throw th5;
            }
            listingCardEntity = (ListingCardEntity) obj7;
            if (listingCardEntity instanceof GridEntity) {
                gridEntity3 = (GridEntity) listingCardEntity;
                if (gridEntity3.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
                    RequestContextMetadata contextMetadata2 = gridEntity3.getContextMetadata();
                    int rows2 = gridEntity3.getData().getLayout().getRows();
                    int columns2 = gridEntity3.getData().getLayout().getColumns();
                    if (((in.swiggy.android.commons.utils.contextservice.b) eVar.f()).H()) {
                        autoscrollConfig = th;
                    } else {
                        autoscrollConfig = new AutoscrollConfig(true, 2, 2, null, 8, null);
                    }
                    GridLayout gridLayout2 = new GridLayout(rows2, columns2, true, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, new ContainerStyle(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, null, null, null, null, null, null, 510, null), null, false, null, autoscrollConfig, null, null, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, false ? 1 : 0, null, 16746624, null);
                    CardGrid data7 = gridEntity3.getData();
                    gridEntity = new GridEntity(data7.copy((16382 & 1) != 0 ? data7.header : null, (16382 & 2) != 0 ? data7.layout : gridLayout2, (16382 & 4) != 0 ? data7.widgetItem : null, (16382 & 8) != 0 ? data7.id : null, (16382 & 16) != 0 ? data7.footer : null, (16382 & 32) != 0 ? data7.type : null, (16382 & 64) != 0 ? data7.isMenuVisitable : false, (16382 & 128) != 0 ? data7.analytics : null, (16382 & 256) != 0 ? data7.animationConfig : null, (16382 & 512) != 0 ? data7.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data7.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data7.entityType : null, (16382 & 4096) != 0 ? data7.frequencyCapping : null, (16382 & 8192) != 0 ? data7.entityId : null), gridEntity3.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                    gridEntity.setContextMetadata(contextMetadata2);
                } else {
                    gridEntity = listingCardEntity;
                }
            } else {
                gridEntity = listingCardEntity;
            }
            eVar.k().b(gridEntity);
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                while (r4.hasNext()) {
                    if (listingCardEntity3 instanceof MenuItemV2Entity) {
                        MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) listingCardEntity3;
                        map.put(menuItemV2Entity2.getData().getMenuItem().mId, menuItemV2Entity2.getData());
                    } else if (listingCardEntity3 instanceof MenuItemEntity) {
                        MenuItemEntity menuItemEntity2 = (MenuItemEntity) listingCardEntity3;
                        map.put(menuItemEntity2.getData().getMenuItem().mId, menuItemEntity2.getData());
                    }
                }
            }
            lVar = eVar.z;
            if (lVar != null) {
                Throwable th6 = th;
                Intrinsics.l("viewModelFactory");
                throw th6;
            }
            size = arrayList.size();
            map2 = new HashMap();
            kotlin.jvm.internal.f fVarA3 = q.a(MenuItemV2Entity.class);
            widgetVariant = WidgetVariant.VARIANT_V3;
            map2.put(fVarA3, widgetVariant);
            fVarA = q.a(FilterUiType.class);
            filterUiType = eVar.u;
            r21 = th;
            if (filterUiType != null) {
                Intrinsics.l("filterUiType");
                throw r21;
            }
            if (filterUiType == FilterUiType.New) {
                widgetVariant2 = WidgetVariant.VARIANT_NEW_FILTERS;
            } else {
                widgetVariant2 = WidgetVariant.VARIANT_FOOD;
            }
            map2.put(fVarA, widgetVariant2);
            if (gridEntity instanceof GridEntity) {
                map2.put(q.a(GridEntity.class), widgetVariant);
            } else if (gridEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                map2.put(q.a(in.swiggy.android.tejas.feature.menu.reorder.model.b.class), widgetVariant);
            } else if (gridEntity instanceof RestaurantEntity) {
                if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
                    map2.put(q.a(RestaurantEntity.class), WidgetVariant.VARIANT_V3_BRAND_PAGES);
                } else {
                    map2.put(q.a(RestaurantEntity.class), widgetVariant);
                }
            } else if (gridEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
                if (Intrinsics.e(observableField.b, Boolean.TRUE)) {
                    map2.put(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class), WidgetVariant.VARIANT_V3_BRAND_PAGES);
                } else {
                    map2.put(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class), widgetVariant);
                }
            } else if (gridEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
                map2.put(q.a(in.swiggy.android.tejas.feature.menu.carousel.model.c.class), widgetVariant);
            }
            i4 = i2;
            ArrayList arrayList10 = arrayList;
            aVarB = in.swiggy.android.viewmodelfactoryutils.e.b(lVar, size, gridEntity, arrayList10, map2, null, null, null, 112);
            arrayList2 = arrayList10;
            if (aVarB != null) {
                if (aVarB instanceof in.swiggy.android.menu.category.k) {
                    kVar2 = (in.swiggy.android.menu.category.k) aVarB;
                    ref$ObjectRef = new Ref$ObjectRef();
                    if (((Boolean) this.T1.getF87262a()).booleanValue()) {
                        n.w(d0Var, r21, r21, new MenuVMProvider$setItemCategory$3(arrayList2, kVar2, ref$ObjectRef, this, null), 3);
                    } else {
                        n.w(d0Var, r21, r21, new MenuVMProvider$setItemCategory$3(arrayList2, kVar2, ref$ObjectRef, this, null), 3);
                    }
                } else {
                    arrayList2 = arrayList2;
                    if (aVarB instanceof in.swiggy.android.mxn.grid.basevm.d) {
                        this.X1 = i4;
                        arrayList2.add(aVarB);
                        gridEntity2 = ((in.swiggy.android.mxn.grid.basevm.d) aVarB).f59351a;
                        data4 = gridEntity2.getData();
                        data4.getClass();
                        if (data4.getWidgetItem() instanceof GridSimilarRestaurantSection) {
                            GridWidgetItem widgetItem9 = gridEntity2.getData().getWidgetItem();
                            widgetItem9.getClass();
                            ((GridSimilarRestaurantSection) widgetItem9).setAnchorRestId(str);
                            GridWidgetItem widgetItem10 = gridEntity2.getData().getWidgetItem();
                            widgetItem10.getClass();
                            this.V = ((GridSimilarRestaurantSection) widgetItem10).getCollectionId();
                            GridWidgetItem widgetItem11 = gridEntity2.getData().getWidgetItem();
                            widgetItem11.getClass();
                            this.W = ((GridSimilarRestaurantSection) widgetItem11).getTheme();
                        } else {
                            if (gridEntity2.getData().getWidgetItem() instanceof GridDishFirstSection) {
                                widgetItem = gridEntity2.getData().getWidgetItem();
                                widgetItem.getClass();
                                if (Intrinsics.e(((GridDishFirstSection) widgetItem).getDishCollectionType(), DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE)) {
                                    z2 = false;
                                    k().f56068f = false;
                                }
                            }
                            e().a(aVarB, true);
                        }
                        z2 = false;
                        e().a(aVarB, true);
                    } else {
                        z2 = false;
                        z3 = aVarB instanceof h0;
                        map3 = this.P;
                        if (z3) {
                            map3.put(Integer.valueOf(((h0) aVarB).f55877e.hashCode()), Integer.valueOf(i4));
                            arrayList2.add(aVarB);
                        } else if (aVarB instanceof l0) {
                            map3.put(Integer.valueOf(((l0) aVarB).f55920k.hashCode()), Integer.valueOf(i4));
                            arrayList2.add(aVarB);
                        } else if (aVarB instanceof k) {
                            arrayList2.add(aVarB);
                            kVar = (k) aVarB;
                            this.C0 = kVar;
                            if (this.p1 == -1) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            z4 = z9;
                            function1 = this.y1;
                            if (function1 == null) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            z5 = z8;
                            function0 = this.A1;
                            if (function0 == null) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z4) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            strArr = this.W1;
                            if (strArr != null) {
                                arrayList3 = kotlin.collections.x.T(strArr);
                            } else {
                                arrayList3 = new ArrayList();
                            }
                            kVar.P = arrayList3;
                            kVar.Q = CollectionsKt.H0(linkedHashSet);
                            if (linkedHashSet.contains(MenuItem.VEG)) {
                                kVar.Q.add(MenuItem.NON_VEG);
                            }
                            if (linkedHashSet.contains(MenuItem.NON_VEG)) {
                                kVar.Q.add(MenuItem.VEG);
                            }
                            if (linkedHashSet.contains(MenuItem.EGG)) {
                                kVar.Q.add(MenuItem.VEG);
                                kVar.Q.add(MenuItem.NON_VEG);
                            }
                            kVar.T = z7;
                            it = kVar.f57031e.a().b().iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next).getFilterType().isImageViewEnlarged());
                            cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) next;
                            if (cVar == null) {
                            }
                        } else {
                            c2 = 2;
                            if (aVarB instanceof in.swiggy.android.dish.crosssell.d) {
                                dVar2 = (in.swiggy.android.dish.crosssell.d) aVarB;
                                iCartService2 = this.G;
                                if (iCartService2 != null) {
                                    Intrinsics.l("cartService");
                                    throw null;
                                }
                                dVar2.D = iCartService2;
                                arrayList2.add(aVarB);
                            } else if (aVarB instanceof in.swiggy.android.menucommons.viewmodel.d) {
                                dVar = (in.swiggy.android.menucommons.viewmodel.d) aVarB;
                                iCartService = this.G;
                                if (iCartService != null) {
                                    Intrinsics.l("cartService");
                                    throw null;
                                }
                                dVar.f56172e = iCartService;
                                this.c1 = dVar;
                                arrayList2.add(aVarB);
                            } else if (aVarB instanceof in.swiggy.android.dish.toppicks.a) {
                                e().a(aVarB, true);
                                arrayList2.add(aVarB);
                            } else {
                                arrayList2.add(aVarB);
                            }
                        }
                    }
                    c2 = 2;
                }
                aVar = this.y;
                if (aVar != null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                Object obj10 = aVar.get();
                obj10.getClass();
                dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj10, i4, listingCardEntity, null, null, null, null, 60);
                if (dVarB == null) {
                    if (dVarB instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                        if (!this.U1) {
                            this.V1 = ((Boolean) n.z(EmptyCoroutineContext.f87364a, new MenuVMProvider$transformEntityToViewModel$1$3$1(this, dVarB, null))).booleanValue();
                            this.U1 = true;
                        }
                        if (this.V1) {
                            arrayList2.add(dVarB);
                        }
                    } else {
                        arrayList2.add(dVarB);
                    }
                }
                arrayList = arrayList2;
                eVar = this;
                i2 = i3;
                th = null;
            } else {
                arrayList2 = arrayList2;
            }
            c2 = 2;
            z2 = false;
            aVar = this.y;
            if (aVar != null) {
                Intrinsics.l("widgetRegistry");
                throw null;
            }
            Object obj11 = aVar.get();
            obj11.getClass();
            dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj11, i4, listingCardEntity, null, null, null, null, 60);
            if (dVarB == null) {
                if (dVarB instanceof in.swiggy.android.menupage.widgetviewmodel.c) {
                    if (!this.U1) {
                        this.V1 = ((Boolean) n.z(EmptyCoroutineContext.f87364a, new MenuVMProvider$transformEntityToViewModel$1$3$1(this, dVarB, null))).booleanValue();
                        this.U1 = true;
                    }
                    if (this.V1) {
                        arrayList2.add(dVarB);
                    }
                } else {
                    arrayList2.add(dVarB);
                }
            }
            arrayList = arrayList2;
            eVar = this;
            i2 = i3;
            th = null;
        }
        return arrayList;
    }
}

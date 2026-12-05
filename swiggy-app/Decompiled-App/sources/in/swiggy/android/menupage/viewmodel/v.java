package in.swiggy.android.menupage.viewmodel;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends in.swiggy.android.mvvm.aarch.a {
    public boolean R;
    public LatLng S;
    public String T;
    public u1 V;
    public Restaurant Z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f56932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f56933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f56934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h1 f56935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.menu.f f56936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f56937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f56938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IFeatureFlags f56939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.menupage.service.b f56940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f56941m;
    public in.swiggy.android.analytics.interfaces.a n;
    public ICartService o;
    public SharedPreferences p;
    public in.swiggy.localsearch.text.d p0;
    public in.swiggy.grouporder.a q;
    public in.swiggy.android.commons.utils.a r;
    public in.swiggy.android.dish.crosssell.d s;
    public c0 t;
    public in.swiggy.android.menupage.provider.e v;
    public FlowContext w;
    public PostableMenuRequest x;
    public final in.swiggy.android.listingkit.c u = new in.swiggy.android.listingkit.c();
    public final ObservableField y = new ObservableField();
    public final ObservableArrayList z = new ObservableArrayList();
    public final ObservableField A = new ObservableField();
    public final ObservableBoolean B = new ObservableBoolean(false);
    public final ObservableField C = new ObservableField();
    public final ObservableField D = new ObservableField();
    public final ObservableField E = new ObservableField();
    public final ObservableBoolean F = new ObservableBoolean(false);
    public final ObservableInt G = new ObservableInt();
    public final ObservableField H = new ObservableField();
    public final ObservableBoolean I = new ObservableBoolean(false);
    public final ObservableBoolean J = new ObservableBoolean(false);
    public final ArrayList K = new ArrayList();
    public final ObservableInt L = new ObservableInt(0);
    public final Lazy M = LazyKt.lazy(new t(this, 0));
    public final Lazy N = LazyKt.lazy(new t(this, 1));
    public final Lazy O = LazyKt.lazy(new t(this, 2));
    public final Lazy P = LazyKt.lazy(new t(this, 3));
    public final Lazy Q = LazyKt.lazy(new t(this, 4));
    public String U = androidx.compose.ui.unit.a.g();
    public final HashMap W = new HashMap();
    public final t X = new t(this, 5);
    public final t Y = new t(this, 6);
    public final Lazy c0 = LazyKt.lazy(new t(this, 7));
    public final androidx.databinding.b A0 = new androidx.databinding.b(this, 29);

    public v(i iVar) {
        this.f56932d = iVar;
    }

    public static Object a4(v vVar, String str, Integer num, int i2, kotlin.coroutines.d dVar, int i3) {
        if ((i3 & 2) != 0) {
            num = 200;
        }
        Integer num2 = num;
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        vVar.getClass();
        return kotlinx.coroutines.n.D(o0.f88175a, new MenuSearchViewModel$localSearch$2(vVar, str, num2, i2, null), dVar);
    }

    public final void R3(int i2, c0 c0Var) {
        if (c0Var != null) {
            MenuItemV2Entity menuItemV2Entity = c0Var.L;
            this.L.f(i2);
            this.t = c0Var;
            in.swiggy.android.dish.crosssell.d dVar = this.s;
            if (dVar != null) {
                dVar.f43361i = i2;
                dVar.f43360h = menuItemV2Entity.getData().getMenuItem();
                dVar.f43362j = true;
                dVar.f43363k = 7;
                in.swiggy.android.menupage.widgetviewmodel.k kVar = V3().C0;
                dVar.f43364l = kVar != null ? kVar.d4() : null;
                Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
                restaurant.getClass();
                dVar.f43365m = restaurant;
                dVar.n = c0Var.T3();
                dVar.y1.f(false);
                c0Var.C1.f(false);
                this.z.add(i2 + 1, dVar);
                dVar.b4(null);
                dVar.Z1.f(false);
            }
        }
    }

    public final void S3(in.swiggy.android.mvvm.base.a aVar, ArrayList arrayList) {
        if (aVar instanceof c0) {
            c0 c0Var = (c0) aVar;
            if (c0Var.f43693k.b) {
                if (c0Var.d4() || c0Var.c4()) {
                    arrayList.add(c0Var.f43692j.mId);
                    MenuItemV2Entity menuItemV2Entity = c0Var.L;
                    in.swiggy.android.mvvm.services.k kVarW3 = W3();
                    ICartService iCartService = this.o;
                    if (iCartService == null) {
                        Intrinsics.l("cartService");
                        throw null;
                    }
                    io.reactivex.internal.disposables.a aVar2 = this.f56934f;
                    if (aVar2 == null) {
                        Intrinsics.l("disposableContainer");
                        throw null;
                    }
                    in.swiggy.android.commons.utils.contextservice.c cVarT3 = T3();
                    SharedPreferences sharedPreferences = this.p;
                    if (sharedPreferences == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    this.K.add(new in.swiggy.android.dish.search.b(menuItemV2Entity, kVarW3, iCartService, aVar2, cVarT3, sharedPreferences, V3(), X3()));
                }
            }
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c T3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f56941m;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final IFeatureFlags U3() {
        IFeatureFlags iFeatureFlags = this.f56939k;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.menupage.provider.e V3() {
        in.swiggy.android.menupage.provider.e eVar = this.v;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("menuVmProvider");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k W3() {
        in.swiggy.android.mvvm.services.k kVar = this.f56933e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a X3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object Y3(String str, in.swiggy.android.tejas.f fVar, ContinuationImpl continuationImpl) {
        MenuSearchViewModel$handleResponse$1 menuSearchViewModel$handleResponse$1;
        List list;
        Object obj;
        in.swiggy.android.tejas.f fVar2;
        String str2;
        List list2;
        String str3 = str;
        in.swiggy.android.tejas.f fVar3 = fVar;
        if (continuationImpl instanceof MenuSearchViewModel$handleResponse$1) {
            menuSearchViewModel$handleResponse$1 = (MenuSearchViewModel$handleResponse$1) continuationImpl;
            int i2 = menuSearchViewModel$handleResponse$1.f56899e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuSearchViewModel$handleResponse$1.f56899e = i2 - Integer.MIN_VALUE;
            } else {
                menuSearchViewModel$handleResponse$1 = new MenuSearchViewModel$handleResponse$1(this, continuationImpl);
            }
        } else {
            menuSearchViewModel$handleResponse$1 = new MenuSearchViewModel$handleResponse$1(this, continuationImpl);
        }
        MenuSearchViewModel$handleResponse$1 menuSearchViewModel$handleResponse$2 = menuSearchViewModel$handleResponse$1;
        Object obj2 = menuSearchViewModel$handleResponse$2.f56897c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuSearchViewModel$handleResponse$2.f56899e;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            boolean z = fVar3 instanceof in.swiggy.android.tejas.h;
            Lazy lazy = this.c0;
            if (z) {
                ArrayList arrayListA = in.swiggy.android.menupage.provider.e.A(V3(), ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar3).c()).i(), null, 6);
                int size = arrayListA.size();
                list2 = arrayListA;
                if (size < 2) {
                    list2 = arrayListA;
                    if (((Boolean) lazy.getF87262a()).booleanValue()) {
                        int size2 = arrayListA.size();
                        menuSearchViewModel$handleResponse$2.f56896a = str3;
                        menuSearchViewModel$handleResponse$2.b = fVar3;
                        menuSearchViewModel$handleResponse$2.f56899e = 1;
                        Object objA4 = a4(this, str3, null, size2, menuSearchViewModel$handleResponse$2, 2);
                        if (objA4 != coroutineSingletons) {
                            obj2 = objA4;
                            list2 = (List) obj2;
                        }
                    }
                }
                list = list2;
            } else if ((fVar3 instanceof in.swiggy.android.tejas.g) && ((Boolean) lazy.getF87262a()).booleanValue()) {
                Integer numC = ((in.swiggy.android.tejas.g) fVar3).c();
                menuSearchViewModel$handleResponse$2.f56896a = str3;
                menuSearchViewModel$handleResponse$2.b = fVar3;
                menuSearchViewModel$handleResponse$2.f56899e = 2;
                Object objA5 = a4(this, str3, numC, 0, menuSearchViewModel$handleResponse$2, 4);
                if (objA5 != coroutineSingletons) {
                    obj = objA5;
                    fVar2 = fVar3;
                    str2 = str;
                    fVar3 = fVar2;
                    str3 = str2;
                    list = (List) obj;
                }
            } else {
                list = EmptyList.f87280a;
                str3 = str;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            in.swiggy.android.tejas.f fVar4 = menuSearchViewModel$handleResponse$2.b;
            String str4 = menuSearchViewModel$handleResponse$2.f56896a;
            kotlin.l.b(obj2);
            fVar3 = fVar4;
            str3 = str4;
            list2 = (List) obj2;
            list = list2;
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar2 = menuSearchViewModel$handleResponse$2.b;
            str2 = menuSearchViewModel$handleResponse$2.f56896a;
            kotlin.l.b(obj2);
            obj = obj2;
            fVar3 = fVar2;
            str3 = str2;
            list = (List) obj;
        }
        int i4 = 0;
        for (Object obj3 : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj3;
            if ((aVar instanceof c0) && i5 < list.size() && !(list.get(i5) instanceof c0)) {
                c0 c0Var = (c0) aVar;
                c0Var.C1.f(false);
                c0Var.T1.f(false);
            }
            i4 = i5;
        }
        e4(list);
        ObservableArrayList observableArrayList = this.z;
        observableArrayList.addAll(list);
        boolean zIsEmpty = observableArrayList.isEmpty();
        ObservableBoolean observableBoolean = this.F;
        if (zIsEmpty) {
            this.E.f(W3().d(in.swiggy.android.searchcommons.l.search_no_match_found, this.y.b));
            observableBoolean.f(true);
            String strH = fVar3 instanceof in.swiggy.android.tejas.h ? ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar3).c()).h() : "";
            String str5 = this.U;
            in.swiggy.android.analytics.interfaces.a aVarX3 = X3();
            com.moengage.core.internal.utils.f fVar5 = new com.moengage.core.internal.utils.f(8);
            Restaurant restaurant = this.Z;
            String str6 = restaurant != null ? restaurant.mId : null;
            if (str6 == null) {
                str6 = "";
            }
            in.swiggy.android.feature.logout.a.S(fVar5, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str6);
            in.swiggy.android.feature.logout.a.S(fVar5, "query", str3);
            in.swiggy.android.feature.logout.a.S(fVar5, "tid", str5);
            in.swiggy.android.feature.logout.a.S(fVar5, "grid", strH != null ? strH : "");
            X3().a(aVarX3.q("menu-search", "null-search-impression", "", "", fVar5.b().toString()));
        } else {
            observableBoolean.f(false);
        }
        return Unit.f87273a;
    }

    public final boolean Z3(int i2) {
        return i2 + 2 < this.K.size();
    }

    public final void b4() {
        X3().d(X3().q("menu-search", "click-voice-search-mic", "menu_toolbar", "", ""));
        in.swiggy.android.menupage.service.b bVar = this.f56940l;
        if (bVar != null) {
            bVar.k("menu-search", W3(), X3(), new MenuSearchViewModel$onMicroPhoneClick$1(2, this, v.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0));
        } else {
            Intrinsics.l("menuService");
            throw null;
        }
    }

    public final void c4(String str) {
        str.getClass();
        this.K.clear();
        this.z.clear();
        this.B.f(false);
        this.y.f(str);
        this.I.f(true);
        new Handler(Looper.getMainLooper()).postDelayed(new k(this, 1), 400L);
    }

    public final void d4() {
        ObservableArrayList observableArrayList = this.z;
        observableArrayList.clear();
        boolean z = true;
        boolean z2 = true;
        int i2 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList = this.K;
            if (i2 >= arrayList.size()) {
                return;
            }
            if (z) {
                if (Z3(i2)) {
                    int i3 = i2 + 3;
                    List listSubList = arrayList.subList(i2, i3);
                    listSubList.getClass();
                    observableArrayList.add(new in.swiggy.android.dish.search.c(z2, listSubList, T3(), W3()));
                    z2 = !z2;
                    i2 = i3;
                    z3 = true;
                } else {
                    z4 = true;
                }
                z = false;
            } else if (z3) {
                if (Z3(i2)) {
                    int i4 = i2 + 3;
                    List listSubList2 = arrayList.subList(i2, i4);
                    listSubList2.getClass();
                    observableArrayList.add(new in.swiggy.android.dish.search.d(listSubList2, T3(), W3()));
                    i2 = i4;
                }
                z4 = true;
                z3 = false;
            } else if (z4) {
                if (z5 || !Z3(i2)) {
                    int i5 = i2 + 1;
                    List listSubList3 = arrayList.subList(i2, i5);
                    listSubList3.getClass();
                    observableArrayList.add(new in.swiggy.android.dish.search.e(listSubList3, T3(), W3()));
                    if (Z3(i5)) {
                        z = true;
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    i2 = i5;
                } else {
                    z = true;
                    z4 = false;
                }
                z5 = !z5;
            }
        }
    }

    public final void e4(List list) {
        HashMap map = this.W;
        map.clear();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar instanceof c0) {
                c0 c0Var = (c0) aVar;
                c0Var.Z3("menu_search");
                map.put(Integer.valueOf(c0Var.L.hashCode()), Integer.valueOf(i2));
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0115  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String str;
        String str2;
        boolean z;
        String str3;
        String str4;
        String strO;
        String strO2;
        h1 h1Var = this.f56935g;
        if (h1Var == null) {
            Intrinsics.l("menuItemRestData");
            throw null;
        }
        Restaurant restaurantA = h1Var.a();
        this.Z = restaurantA;
        String str5 = "";
        if (restaurantA == null || (str = restaurantA.mId) == null) {
            str = "";
        }
        this.T = str;
        if (restaurantA != null) {
            boolean zQ = restaurantA.q();
            ObservableField observableField = this.A;
            if (!zQ || (strO2 = restaurantA.o()) == null || strO2.length() == 0) {
                observableField.f(String.format(W3().getString(in.swiggy.android.menupage.k.restaurant_menu_search_title_closed), Arrays.copyOf(new Object[]{restaurantA.mName}, 1)));
            } else {
                observableField.f(String.format(W3().getString(in.swiggy.android.menupage.k.restaurant_menu_search_title), Arrays.copyOf(new Object[]{restaurantA.mName, restaurantA.o()}, 2)));
            }
        }
        Restaurant restaurant = this.Z;
        if (restaurant == null || (str2 = restaurant.mName) == null) {
            str2 = "";
        }
        this.C.f(str2);
        Restaurant restaurant2 = this.Z;
        if (restaurant2 != null && restaurant2.q()) {
            Restaurant restaurant3 = this.Z;
            String strO3 = restaurant3 != null ? restaurant3.o() : null;
            if (strO3 != null && strO3.length() != 0) {
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f56937i;
                if (bVar == null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                Restaurant restaurant4 = this.Z;
                if (restaurant4 == null || (str4 = restaurant4.mId) == null) {
                    str4 = "";
                }
                String strF = ((in.swiggy.android.discovery.datamanager.c) bVar).f(str4);
                ObservableField observableField2 = this.D;
                if (strF == null || strF.length() == 0) {
                    Restaurant restaurant5 = this.Z;
                    if (restaurant5 == null || (strO = restaurant5.o()) == null) {
                        strO = "";
                    }
                    observableField2.f(strO);
                } else {
                    observableField2.f(strF);
                }
            }
        }
        in.swiggy.android.repositories.interfaces.b bVar2 = this.f56938j;
        if (bVar2 == null) {
            Intrinsics.l("xExperimentContext");
            throw null;
        }
        if (((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("enable_menu_voice_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true")) {
            in.swiggy.android.commons.utils.a aVar = this.r;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            z = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a()) ? false : true;
        }
        this.J.f(z);
        String string = W3().getString(in.swiggy.android.menupage.k.search_in);
        this.G.f(W3().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
        Restaurant restaurant6 = this.Z;
        if (restaurant6 != null && (str3 = restaurant6.mName) != null) {
            str5 = str3;
        }
        this.H.f(string + " " + str5);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        in.swiggy.localsearch.text.d dVar = this.p0;
        if (dVar != null) {
            dVar.b();
        }
    }
}

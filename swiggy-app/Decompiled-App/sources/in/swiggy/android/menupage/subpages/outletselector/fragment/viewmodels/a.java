package in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.apputils.configurablerating.b;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantChain;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f56626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f56627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f56628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Restaurant f56629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f56630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f56631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f56632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.menupage.subpages.outletselector.viewmodels.a f56633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f56634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.menu.outletselector.a f56635m;
    public c n;
    public in.swiggy.android.mvvm.services.k o;
    public in.swiggy.android.analytics.interfaces.a p;
    public in.swiggy.android.commons.utils.a q;
    public b r;
    public in.swiggy.grouporder.a s;
    public final MutableLiveData t;
    public final MutableLiveData u;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(a.class, "bundle", "getBundle()Lin/swiggy/android/tejas/feature/menu/outletselector/model/OutletSelectorBundle;", 0);
        q.f87457a.getClass();
        v = new k[]{mutablePropertyReference1Impl};
    }

    public a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f56626d = iFeatureFlags;
        this.f56627e = new e(28);
        this.f56628f = "";
        this.f56630h = new ObservableArrayList();
        this.f56631i = new ObservableBoolean();
        this.f56632j = new ObservableInt();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.t = mutableLiveData;
        this.u = mutableLiveData;
    }

    public final String R3(int i2, int i3, int i4, boolean z) {
        String str;
        Restaurant restaurant = this.f56629g;
        if (restaurant == null) {
            return "{}";
        }
        RestaurantSla restaurantSla = restaurant.sla;
        if (restaurantSla == null || (str = restaurantSla.serviceability) == null) {
            str = "-";
        }
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "restaurant_serviceability", str), "restaurant_availability", String.valueOf(restaurant.q()));
        return z ? in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strD, "count_of_restaurant_shown", String.valueOf(i2)), "serviceable_outlet_count", String.valueOf(i3)), "available_outlet_count", String.valueOf(i4)) : strD;
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.p;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("gtmEventHandler");
        throw null;
    }

    public final MutableLiveData T3() {
        return this.u;
    }

    public final in.swiggy.android.mvvm.services.k U3() {
        in.swiggy.android.mvvm.services.k kVar = this.o;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0110  */
    /* JADX WARN: Code duplicated, block: B:49:0x0118  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void V3(List list, String str, int i2, String str2, HashMap map) throws Throwable {
        ObservableArrayList observableArrayList;
        Throwable th;
        boolean z;
        int size;
        int i3;
        int i4;
        in.swiggy.android.analytics.gtm.c cVarI;
        Throwable th2;
        int i5;
        RestaurantChain restaurantChain;
        str.getClass();
        str2.getClass();
        Restaurant restaurant = this.f56629g;
        Throwable th3 = null;
        MutableLiveData mutableLiveData = this.t;
        ObservableArrayList observableArrayList2 = this.f56630h;
        if (restaurant != null) {
            observableArrayList2.add(new in.swiggy.android.menupage.subpages.outletselector.viewmodels.b(U3().getString(in.swiggy.android.menupage.k.current_outlet), mutableLiveData));
            RestaurantChain restaurantChainB = RestaurantChain.b(restaurant);
            restaurantChainB.getClass();
            in.swiggy.android.mvvm.services.k kVarU3 = U3();
            in.swiggy.android.analytics.interfaces.a aVarS3 = S3();
            String str3 = restaurant.mId;
            String str4 = this.f56628f;
            b bVar = this.r;
            if (bVar == null) {
                Intrinsics.l("configurableRatingUtil");
                throw null;
            }
            in.swiggy.android.commons.utils.a aVar = this.q;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            observableArrayList = observableArrayList2;
            observableArrayList.add(new in.swiggy.android.menupage.subpages.outletselector.viewmodels.c(restaurantChainB, 0, false, mutableLiveData, kVarU3, false, aVarS3, str3, str4, bVar, ((d) aVar).a(), map));
        } else {
            observableArrayList = observableArrayList2;
        }
        observableArrayList.add(new in.swiggy.android.menucommons.viewmodel.e(str, 12));
        int i6 = 1;
        if (list != null) {
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            for (Object obj : list) {
                int i10 = i7 + 1;
                if (i7 < 0) {
                    Throwable th4 = th3;
                    a0.p();
                    throw th4;
                }
                RestaurantChain restaurantChain2 = (RestaurantChain) obj;
                if (i7 < i2) {
                    boolean z2 = i7 == list.size() - i6 ? i6 : 0;
                    in.swiggy.android.mvvm.services.k kVarU4 = U3();
                    boolean z3 = this.f56634l;
                    in.swiggy.android.analytics.interfaces.a aVarS4 = S3();
                    Restaurant restaurant2 = this.f56629g;
                    String str5 = restaurant2 != null ? restaurant2.mId : th3;
                    b bVar2 = this.r;
                    th2 = th3;
                    if (bVar2 == null) {
                        Intrinsics.l("configurableRatingUtil");
                        throw th2;
                    }
                    in.swiggy.android.commons.utils.a aVar2 = this.q;
                    if (aVar2 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw th2;
                    }
                    AppType appTypeA = ((d) aVar2).a();
                    i5 = i6;
                    restaurantChain = restaurantChain2;
                    observableArrayList.add(new in.swiggy.android.menupage.subpages.outletselector.viewmodels.c(restaurantChain2, i10, z2, mutableLiveData, kVarU4, z3, aVarS4, str5, bVar2, appTypeA, map));
                } else {
                    th2 = th3;
                    i5 = i6;
                    restaurantChain = restaurantChain2;
                    if (this.f56633k == null) {
                        in.swiggy.android.menupage.subpages.outletselector.viewmodels.a aVar3 = new in.swiggy.android.menupage.subpages.outletselector.viewmodels.a(str2, list.subList(i7, list.size()), mutableLiveData, map);
                        this.f56633k = aVar3;
                        observableArrayList.add(aVar3);
                    }
                    if (restaurantChain.e()) {
                        i8++;
                    }
                    if (restaurantChain.d()) {
                        i9++;
                    }
                    i6 = i5;
                    i7 = i10;
                    th3 = th2;
                }
                if (restaurantChain.e()) {
                    i8++;
                }
                if (restaurantChain.d()) {
                    i9++;
                }
                i6 = i5;
                i7 = i10;
                th3 = th2;
            }
            th = th3;
            z = i6;
            size = list.size();
            i3 = i8;
            i4 = i9;
        } else {
            th = null;
            z = 1;
            size = 0;
            i3 = 0;
            i4 = 0;
        }
        if (map.isEmpty()) {
            in.swiggy.android.analytics.interfaces.a aVarS5 = S3();
            String str6 = this.f56628f;
            Restaurant restaurant3 = this.f56629g;
            cVarI = aVarS5.q(str6, "impression-multi-outlet-selector", restaurant3 != null ? restaurant3.mId : th, "", R3(size, i3, i4, z));
        } else {
            in.swiggy.android.analytics.interfaces.a aVarS6 = S3();
            String str7 = this.f56628f;
            Restaurant restaurant4 = this.f56629g;
            cVarI = aVarS6.i(str7, "impression-multi-outlet-selector", restaurant4 != null ? restaurant4.mId : th, "", R3(size, i3, i4, z), map);
        }
        S3().a(cVarI);
    }

    public final void W3() {
        c cVar = this.n;
        if (cVar != null) {
            this.t.setValue(new l(new in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.e(((in.swiggy.android.commons.utils.contextservice.b) cVar).J() ? U3().getString(in.swiggy.android.menupage.k.something_went_wrong) : U3().getString(in.swiggy.android.menupage.k.network_not_available_message))));
        } else {
            Intrinsics.l("contextService");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        double dDoubleValue;
        Double lng;
        Double lat;
        String value = this.f56626d.getValue("enable_outlet_selector_v2");
        if (value == null) {
            value = "true";
        }
        this.f56634l = !j.O(value, j.O("enable_outlet_selector_v2", false));
        c cVar = this.n;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.f56632j.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()) * 0.2d));
        OutletSelectorBundle outletSelectorBundle = (OutletSelectorBundle) this.f56627e.getValue(this, v[0]);
        if (outletSelectorBundle != null) {
            this.f56629g = outletSelectorBundle.getRestaurant();
            this.f56628f = outletSelectorBundle.getScreenName();
            in.swiggy.grouporder.a aVar = this.s;
            if (aVar == null) {
                Intrinsics.l("groupCartMenuSessionHandler");
                throw null;
            }
            boolean z = aVar.b.b;
            double dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!z) {
                Double lat2 = outletSelectorBundle.getLat();
                if (lat2 != null) {
                    dDoubleValue = lat2.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
            } else {
                if (aVar == null) {
                    Intrinsics.l("groupCartMenuSessionHandler");
                    throw null;
                }
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar = aVar.f84375d;
                if ((eVar == null || (lat = eVar.getLatitude()) == null) && (lat = outletSelectorBundle.getLat()) == null) {
                    dDoubleValue = 0.0d;
                } else {
                    dDoubleValue = lat.doubleValue();
                }
            }
            in.swiggy.grouporder.a aVar2 = this.s;
            if (aVar2 == null) {
                Intrinsics.l("groupCartMenuSessionHandler");
                throw null;
            }
            if (!aVar2.b.b) {
                Double lng2 = outletSelectorBundle.getLng();
                if (lng2 != null) {
                    dDoubleValue2 = lng2.doubleValue();
                }
            } else {
                if (aVar2 == null) {
                    Intrinsics.l("groupCartMenuSessionHandler");
                    throw null;
                }
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2 = aVar2.f84375d;
                if ((eVar2 != null && (lng = eVar2.getLongitude()) != null) || (lng = outletSelectorBundle.getLng()) != null) {
                    dDoubleValue2 = lng.doubleValue();
                }
            }
            double d2 = dDoubleValue2;
            this.f56631i.f(true);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuOutletSelectorFragmentViewModel$fetchOutlets$1$1(this, outletSelectorBundle, dDoubleValue, d2, null), 3);
        }
    }
}

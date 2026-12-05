package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.location.Location;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.feature.search.presearchquery.j;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.track.addressUpdate.handlers.APIFailureCase;
import in.swiggy.android.track.addressUpdate.handlers.AddressChangeDeclineBottomFragment;
import in.swiggy.android.widget.compose.kit.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58515a;

    public /* synthetic */ f(int i2) {
        this.f58515a = i2;
    }

    public static void O(FragmentManager fragmentManager, String str, String str2, APIFailureCase aPIFailureCase, Function1 function1, String str3, String str4) {
        fragmentManager.getClass();
        str.getClass();
        str2.getClass();
        aPIFailureCase.getClass();
        str4.getClass();
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("AddressChangeDeclineBottomFragment");
        AddressChangeDeclineBottomFragment addressChangeDeclineBottomFragment = fragmentFindFragmentByTag instanceof AddressChangeDeclineBottomFragment ? (AddressChangeDeclineBottomFragment) fragmentFindFragmentByTag : null;
        if (addressChangeDeclineBottomFragment == null) {
            addressChangeDeclineBottomFragment = new AddressChangeDeclineBottomFragment();
            k[] kVarArr = AddressChangeDeclineBottomFragment.h2;
            addressChangeDeclineBottomFragment.a2.C(addressChangeDeclineBottomFragment, kVarArr[1], str);
            addressChangeDeclineBottomFragment.c2.C(addressChangeDeclineBottomFragment, kVarArr[3], str2);
            addressChangeDeclineBottomFragment.Z1.C(addressChangeDeclineBottomFragment, kVarArr[0], aPIFailureCase);
            addressChangeDeclineBottomFragment.e2 = function1;
            addressChangeDeclineBottomFragment.b2.C(addressChangeDeclineBottomFragment, kVarArr[2], str3);
            addressChangeDeclineBottomFragment.d2.C(addressChangeDeclineBottomFragment, kVarArr[4], str4);
        }
        if (addressChangeDeclineBottomFragment.isAdded()) {
            return;
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(addressChangeDeclineBottomFragment, fragmentManager, "AddressChangeDeclineBottomFragment", false);
    }

    public static boolean P(List list, boolean z) {
        boolean z2;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof j) {
                arrayList.add(obj);
            }
        }
        j jVar = (j) CollectionsKt.firstOrNull(arrayList);
        boolean z3 = false;
        if (jVar == null || (z2 = jVar.R) == z) {
            return false;
        }
        if (z2 == z) {
            return true;
        }
        jVar.R = z;
        ObservableBoolean observableBoolean = jVar.P;
        if (jVar.Y3() && !z) {
            z3 = true;
        }
        observableBoolean.f(z3);
        ObservableInt observableInt = jVar.Q;
        in.swiggy.android.mvvm.services.k kVar = jVar.f50476g;
        ObservableInt observableInt2 = jVar.v;
        observableInt.f(kVar.n(z ? observableInt2.b == 2 ? in.swiggy.android.commonsui.ui.g.dimen_15dp : in.swiggy.android.commonsui.ui.g.dimen_9dp : observableInt2.b == 2 ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_12dp));
        return true;
    }

    public static AnalyticsData a(f fVar, RIGEntity rIGEntity, h hVar, String str, int i2) {
        String sectionTitle;
        String str2;
        boolean z = (i2 & 4) == 0;
        String str3 = (i2 & 8) != 0 ? null : str;
        HashMap map = hVar.f69881f;
        AnalyticsData restaurantAnalyticsData = rIGEntity.getData().getRestaurantAnalyticsData();
        if (restaurantAnalyticsData == null) {
            restaurantAnalyticsData = str3 != null ? new AnalyticsData(str3, null, null, null, null, null, null, null, 254, null) : null;
            if (restaurantAnalyticsData == null) {
                return null;
            }
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = rIGEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = rIGEntity.getWidgetId();
        FeaturedSection featuredSection = rIGEntity.getData().getRestaurant().featuredSectionInfo;
        if (featuredSection == null || (sectionTitle = featuredSection.getSectionTitle()) == null) {
            sectionTitle = "null";
        }
        aVar.getClass();
        HashMap mapM = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.m(requestId, widgetId, sectionTitle);
        coil3.svg.internal.a.g(rIGEntity.getData().getRestaurant(), mapM);
        mapM.putAll(map == null ? p0.c() : map);
        if (z) {
            mapM.put("display_type", "BIG_CARD");
        }
        Map<String, String> extraData = restaurantAnalyticsData.getExtraData();
        if (extraData != null) {
            mapM.putAll(extraData);
        }
        if (map != null && (str2 = (String) map.get("smart_facet_enabled")) != null) {
            mapM.put("smart_facet_enabled", str2);
        }
        AnalyticsData analyticsDataCopyWithExtraParams = restaurantAnalyticsData.copyWithExtraParams(mapM);
        analyticsDataCopyWithExtraParams.setPosition(Integer.valueOf(hVar.b));
        return analyticsDataCopyWithExtraParams;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f58515a;
    }

    public double b(in.swiggy.koordinates.core.e eVar, in.swiggy.koordinates.core.e eVar2) {
        eVar.getClass();
        eVar2.getClass();
        Location location = new Location("");
        location.setLatitude(eVar.f85061a);
        location.setLongitude(eVar.b);
        Location location2 = new Location("");
        location2.setLatitude(eVar2.f85061a);
        location2.setLongitude(eVar2.b);
        return location.distanceTo(location2);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f58515a;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void C() {
    }

    private final void D() {
    }

    private final void E() {
    }

    private final void F() {
    }

    private final void G() {
    }

    private final void H() {
    }

    private final void I() {
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void L() {
    }

    private final void N() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void t() {
    }

    private final void u() {
    }

    private final void v() {
    }

    private final void w() {
    }

    private final void x() {
    }

    private final void y() {
    }

    private final void z() {
    }
}

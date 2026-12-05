package in.swiggy.address.v5.ui.map;

import android.location.Location;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.address.v5.analytics.AddressFlowType;
import in.swiggy.address.v5.analytics.GpsState;
import in.swiggy.address.v5.ui.SnapMode;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.compass.reverseGeocode.w;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import kotlinx.coroutines.z;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public u1 A;
    public u1 B;
    public u1 C;
    public String D;
    public long E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f29141a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compass.reverseGeocode.q f29142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f29143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f29144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.c f29145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Address f29146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f29147h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AddressPageMetaData f29148i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p0 f29149j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f29150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f29151l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.concurrent.futures.q f29152m;
    public final in.swiggy.address.v5.data.c n;
    public String o;
    public final boolean p;
    public LatLng q;
    public float r;
    public in.swiggy.koordinates.core.e s;
    public double t;
    public boolean u;
    public int v;
    public in.swiggy.address.v5.ui.m w;
    public u1 x;
    public u1 y;
    public u1 z;

    public b(d0 d0Var, in.swiggy.android.compass.reverseGeocode.q qVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.tejas.feature.address.v2.usecase.c cVar, Address address, in.swiggy.koordinates.core.e eVar, AddressPageMetaData addressPageMetaData, p0 p0Var, IFeatureFlags iFeatureFlags, PoiLabellingXpVariant poiLabellingXpVariant, Map map) {
        in.swiggy.address.v5.data.c cVar2;
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
        d0Var.getClass();
        dVar.getClass();
        dVar2.getClass();
        qVar.getClass();
        bVar.getClass();
        aVar.getClass();
        cVar.getClass();
        address.getClass();
        eVar.getClass();
        p0Var.getClass();
        iFeatureFlags.getClass();
        poiLabellingXpVariant.getClass();
        this.f29141a = dVar;
        this.b = dVar2;
        this.f29142c = qVar;
        this.f29143d = bVar;
        this.f29144e = aVar;
        this.f29145f = cVar;
        this.f29146g = address;
        this.f29147h = eVar;
        this.f29148i = addressPageMetaData;
        this.f29149j = p0Var;
        this.f29150k = iFeatureFlags;
        this.f29151l = map;
        this.f29152m = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(new w1((g1) d0Var.getCoroutineContext().get(a0.b)), dVar).plus(in.swiggy.android.commons.utils.f.c()));
        String value = iFeatureFlags.getValue("android_pin_page_config");
        value = value == null ? "default" : value;
        if (value.equals("default")) {
            cVar2 = new in.swiggy.address.v5.data.c();
        } else {
            try {
                r rVar = t.f32023a;
                rVar.getClass();
                cVar2 = (in.swiggy.address.v5.data.c) rVar.b(value, in.swiggy.address.v5.data.c.Companion.serializer());
            } catch (Exception unused) {
                cVar2 = new in.swiggy.address.v5.data.c();
            }
        }
        this.n = cVar2;
        boolean z = poiLabellingXpVariant != PoiLabellingXpVariant.CONTROL;
        this.p = z;
        float f2 = cVar2.b;
        this.r = f2;
        in.swiggy.koordinates.core.e eVar3 = this.f29147h;
        this.s = eVar3;
        this.u = true;
        this.w = new in.swiggy.address.v5.ui.m(eVar3, cVar2.f28972a, null, SnapMode.ENTER_POI, new in.swiggy.address.v5.ui.map.data.a(false, new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), this.t, null), f2, new in.swiggy.address.v5.ui.k("", "", false, false, in.swiggy.address.v5.ui.i.f29056a, new in.swiggy.address.v5.ui.g(false), EmptyList.f87280a, null, false, false, false), false, in.swiggy.address.v5.ui.o.f29200a, true, cVar2.f28981k, z);
    }

    public static void n(b bVar, in.swiggy.koordinates.core.e eVar, boolean z, Function1 function1, boolean z2, String str, Function0 function0, int i2) {
        boolean z3 = (i2 & 8) != 0 ? true : z2;
        String str2 = (i2 & 16) != 0 ? null : str;
        boolean z4 = (i2 & 32) != 0;
        function1.getClass();
        bVar.a();
        bVar.s = eVar;
        if (str2 == null) {
            bVar.D = null;
        }
        long j2 = bVar.E + 1;
        bVar.E = j2;
        if (z3) {
            bVar.r(function1, true, false);
        } else {
            bVar.r(function1, false, true);
        }
        bVar.x = kotlinx.coroutines.n.w(bVar.f29152m, bVar.f29141a, null, new AddressMapManager$makeRgCall$1(z4, bVar, j2, function0, function1, eVar, z, str2, z3, null), 2);
    }

    public static in.swiggy.koordinates.core.e o(in.swiggy.address.ui.map.data.a aVar) {
        ArrayList<in.swiggy.koordinates.core.e> arrayList = aVar.f28920a;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (in.swiggy.koordinates.core.e eVar : arrayList) {
            eVar.getClass();
            arrayList2.add(new LatLng(eVar.f85061a, eVar.b));
        }
        com.google.android.gms.maps.model.d dVar = new com.google.android.gms.maps.model.d();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            dVar.b((LatLng) it.next());
        }
        LatLng latLngA = dVar.a().a();
        return new in.swiggy.koordinates.core.e(latLngA.f21233a, latLngA.b);
    }

    public final void a() {
        this.E++;
        u1 u1Var = this.A;
        if (u1Var != null) {
            u1Var.y(new CancellationException());
        }
        u1 u1Var2 = this.z;
        if (u1Var2 != null) {
            u1Var2.y(new CancellationException());
        }
        u1 u1Var3 = this.x;
        if (u1Var3 != null) {
            u1Var3.y(new CancellationException());
        }
        u1 u1Var4 = this.y;
        if (u1Var4 != null) {
            u1Var4.y(new CancellationException());
        }
    }

    public final void b(String str, Function0 function0, in.swiggy.address.v5.a aVar) {
        aVar.getClass();
        r(aVar, true, true);
        in.swiggy.address.v5.ui.m mVarA = in.swiggy.address.v5.ui.m.a(this.w, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, null, 3583);
        this.w = mVarA;
        aVar.invoke(mVarA);
        a();
        u1 u1Var = this.C;
        if (u1Var != null) {
            u1Var.y(new CancellationException());
        }
        this.C = kotlinx.coroutines.n.w(this.f29152m, this.f29141a, null, new AddressMapManager$fetchAddressFromApi$1(this, str, aVar, function0, null), 2);
    }

    public final String c() {
        String str;
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "rg_title", this.w.f29074g.f29058a);
        in.swiggy.android.feature.logout.a.S(fVar, "rg_subtitle", this.w.f29074g.b);
        in.swiggy.address.v5.ui.l lVar = this.w.f29074g.f29061e;
        if (lVar instanceof in.swiggy.address.v5.ui.h) {
            str = FeeDetail.FEE_TYPE_LONG_DISTANCE;
        } else if (lVar.equals(in.swiggy.address.v5.ui.p.f29201a)) {
            str = "zoom_in";
        } else {
            if (!lVar.equals(in.swiggy.address.v5.ui.i.f29056a)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str = null;
        }
        in.swiggy.android.feature.logout.a.S(fVar, "info_nudge", str);
        in.swiggy.android.feature.logout.a.R(fVar, "select_from_map_flag", Integer.valueOf(this.w.f29074g.f29065i ? 1 : 0));
        in.swiggy.address.ui.map.data.a aVarF = f();
        in.swiggy.android.feature.logout.a.S(fVar, "poi_title", aVarF != null ? aVarF.b : null);
        return fVar.b().toString();
    }

    public final String d(Map map) {
        int i2;
        in.swiggy.address.v5.analytics.c cVar;
        Double d2;
        in.swiggy.address.v5.analytics.c cVar2;
        Double d3;
        Float f2;
        List list;
        AddressFlowType addressFlowType;
        map.getClass();
        LatLng latLng = this.q;
        float f3 = -1.0f;
        if (latLng != null) {
            in.swiggy.koordinates.core.e eVar = this.w.f29069a;
            eVar.getClass();
            LatLng latLng2 = new LatLng(eVar.f85061a, eVar.b);
            float[] fArr = {-1.0f};
            Location.distanceBetween(latLng2.f21233a, latLng2.b, latLng.f21233a, latLng.b, fArr);
            f3 = fArr[0];
        }
        in.swiggy.address.v5.analytics.c cVarW = in.swiggy.android.orderdetails.utils.b.w(this.f29143d);
        String id = this.f29146g.getId();
        if (id == null || id.length() == 0) {
            id = null;
        }
        in.swiggy.address.v5.analytics.c cVar3 = new in.swiggy.address.v5.analytics.c(id, Double.valueOf(this.f29146g.getLatitude()), Double.valueOf(this.f29146g.getLongitude()));
        Double dValueOf = Double.valueOf(this.w.f29072e.b.f85061a);
        Double dValueOf2 = Double.valueOf(this.w.f29072e.b.b);
        Double dValueOf3 = Double.valueOf(this.w.f29072e.f29156c);
        Float fValueOf = Float.valueOf(f3);
        Double dValueOf4 = Double.valueOf(this.w.f29069a.f85061a);
        Double dValueOf5 = Double.valueOf(this.w.f29069a.b);
        GpsState gpsStateY = in.swiggy.android.orderdetails.utils.b.y((in.swiggy.address.ui.addAddress.b) this.f29149j.getValue());
        Boolean boolValueOf = Boolean.valueOf(this.u);
        int i3 = this.v;
        in.swiggy.address.ui.map.data.b bVar = this.w.f29070c;
        boolean z = (bVar != null ? bVar.b : null) != null;
        if (bVar != null) {
            List list2 = bVar.f28923a;
            int i4 = 10;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                in.swiggy.address.ui.map.data.a aVar = (in.swiggy.address.ui.map.data.a) it.next();
                aVar.getClass();
                Iterator it2 = it;
                ArrayList<in.swiggy.koordinates.core.e> arrayList2 = aVar.f28920a;
                int i5 = i3;
                in.swiggy.address.v5.analytics.c cVar4 = cVarW;
                ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, i4));
                for (in.swiggy.koordinates.core.e eVar2 : arrayList2) {
                    eVar2.getClass();
                    arrayList3.add(new LatLng(eVar2.f85061a, eVar2.b));
                    cVar3 = cVar3;
                    dValueOf = dValueOf;
                    dValueOf3 = dValueOf3;
                    fValueOf = fValueOf;
                }
                Double d4 = dValueOf;
                in.swiggy.address.v5.analytics.c cVar5 = cVar3;
                Double d5 = dValueOf3;
                Float f4 = fValueOf;
                com.google.android.gms.maps.model.d dVar = new com.google.android.gms.maps.model.d();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    dVar.b((LatLng) it3.next());
                }
                LatLng latLngA = dVar.a().a();
                arrayList.add(new in.swiggy.address.v5.analytics.n(latLngA.f21233a, latLngA.b, aVar.b));
                it = it2;
                i3 = i5;
                cVarW = cVar4;
                cVar3 = cVar5;
                dValueOf = d4;
                dValueOf3 = d5;
                fValueOf = f4;
                i4 = 10;
            }
            i2 = i3;
            cVar = cVarW;
            d2 = dValueOf;
            cVar2 = cVar3;
            d3 = dValueOf3;
            f2 = fValueOf;
            list = arrayList;
        } else {
            i2 = i3;
            cVar = cVarW;
            d2 = dValueOf;
            cVar2 = cVar3;
            d3 = dValueOf3;
            f2 = fValueOf;
            list = EmptyList.f87280a;
        }
        in.swiggy.address.v5.analytics.k kVar = new in.swiggy.address.v5.analytics.k(z, list);
        Float fValueOf2 = Float.valueOf(this.r);
        AddressPageMetaData addressPageMetaData = this.f29148i;
        addressPageMetaData.getClass();
        String addressId = addressPageMetaData.getAddressId();
        if ((addressId == null || addressId.length() == 0) && !addressPageMetaData.isEditMode()) {
            String googlePlaceId = addressPageMetaData.getGooglePlaceId();
            if (googlePlaceId != null && googlePlaceId.length() != 0) {
                addressFlowType = AddressFlowType.PICK_SEARCH_LOCATION;
            } else if (addressPageMetaData.isSelectMode()) {
                addressFlowType = AddressFlowType.PICK_CURRENT_LOCATION;
            } else {
                addressFlowType = addressPageMetaData.isModifyMode() ? AddressFlowType.MODIFY_ADDRESS : AddressFlowType.ADD;
            }
        } else {
            addressFlowType = AddressFlowType.EDIT;
        }
        return new kotlinx.serialization.json.z(kotlin.collections.p0.k(kotlinx.serialization.json.m.j(t.f32023a.c(in.swiggy.address.v5.analytics.g.Companion.serializer(), new in.swiggy.address.v5.analytics.g(cVar, cVar2, d2, dValueOf2, d3, f2, dValueOf4, dValueOf5, gpsStateY, boolValueOf, i2, kVar, fValueOf2, addressFlowType))), map)).toString();
    }

    public final in.swiggy.address.ui.map.data.a f() {
        in.swiggy.address.ui.map.data.b bVar = this.w.f29070c;
        if (bVar == null) {
            return null;
        }
        List list = bVar.f28923a;
        Integer num = bVar.b;
        return (in.swiggy.address.ui.map.data.a) CollectionsKt.W(num != null ? num.intValue() : -1, list);
    }

    public final void g(String str, boolean z) {
        String strD = d(z ? kotlin.collections.p0.g(new Pair("selected_label_id", p()), new Pair("map_label_select", kotlinx.serialization.json.m.b(Integer.valueOf(this.w.f29074g.f29067k ? 1 : 0)))) : kotlin.collections.p0.c());
        String strC = c();
        Map map = this.f29151l;
        in.swiggy.android.analytics.interfaces.a aVar = this.f29144e;
        aVar.d(aVar.s("pin-selection-screen", str, strD, 9999, strC, map));
    }

    public final void h() {
        String strD = d(kotlin.collections.o0.b(new Pair("selected_label_id", p())));
        String strC = c();
        Map map = this.f29151l;
        in.swiggy.android.analytics.interfaces.a aVar = this.f29144e;
        aVar.a(aVar.s("pin-selection-screen", "impression-floaty-info-card", strD, 9999, strC, map));
    }

    public final void i(in.swiggy.address.v5.a aVar, Function0 function0) {
        aVar.getClass();
        a();
        u1 u1Var = this.B;
        if (u1Var != null) {
            u1Var.y(new CancellationException());
        }
        r(aVar, true, true);
        this.A = kotlinx.coroutines.n.w(this.f29152m, this.f29141a, null, new AddressMapManager$handleLocateMeClick$1(this, aVar, function0, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f9  */
    public final void j(Function1 function1, in.swiggy.koordinates.core.e eVar, in.swiggy.android.compass.reverseGeocode.p pVar, boolean z, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str) {
        String str2;
        String str3;
        w wVar;
        w wVar2;
        w wVar3;
        String str4;
        w wVar4;
        w wVar5;
        in.swiggy.koordinates.core.e eVar2;
        float fR;
        String str5;
        List<w> list;
        in.swiggy.android.compass.reverseGeocode.c cVar;
        in.swiggy.android.compass.reverseGeocode.z zVar;
        Double d2;
        in.swiggy.android.compass.reverseGeocode.c cVar2;
        in.swiggy.android.compass.reverseGeocode.z zVar2;
        Double d3;
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        LatLng latLng = new LatLng((pVar == null || (cVar2 = pVar.f33096c) == null || (zVar2 = cVar2.f33081a) == null || (d3 = zVar2.f33112a) == null) ? 0.0d : d3.doubleValue(), (pVar == null || (cVar = pVar.f33096c) == null || (zVar = cVar.f33081a) == null || (d2 = zVar.b) == null) ? 0.0d : d2.doubleValue());
        MapBuilder mapBuilder = new MapBuilder();
        if (pVar != null && (list = pVar.f33095a) != null) {
            for (w wVar6 : list) {
                Iterator it = wVar6.f33108d.iterator();
                while (it.hasNext()) {
                    mapBuilder.put((String) it.next(), wVar6);
                }
            }
        }
        MapBuilder mapBuilderB = mapBuilder.b();
        if (pVar == null || (str2 = pVar.b) == null) {
            str2 = "";
        }
        w wVar7 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
        if (wVar7 == null || (str3 = wVar7.f33107c) == null) {
            str3 = "";
        }
        w wVar8 = (w) mapBuilderB.get("premise");
        Object obj = null;
        if (wVar8 == null || (str4 = wVar8.f33107c) == null) {
            wVar = (w) mapBuilderB.get("sublocality");
            if (wVar != null || (str4 = wVar.f33107c) == null) {
                wVar2 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                if (wVar2 != null) {
                    str4 = wVar2.f33107c;
                } else {
                    wVar3 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
                    if (wVar3 != null) {
                        str4 = wVar3.f33107c;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        wVar4 = (w) mapBuilderB.get("district");
                        if (wVar4 != null) {
                            str4 = wVar4.f33107c;
                        } else {
                            str4 = null;
                        }
                        if (str4 == null) {
                            wVar5 = (w) mapBuilderB.get("state");
                            if (wVar5 != null) {
                                str4 = wVar5.f33107c;
                            } else {
                                str4 = null;
                            }
                            if (str4 == null) {
                                str4 = "";
                            }
                        }
                    }
                }
            }
        } else {
            w wVar9 = (w) mapBuilderB.get("premise");
            List list2 = wVar9 != null ? wVar9.f33106a : null;
            if (list2 == null || list2.isEmpty()) {
                wVar = (w) mapBuilderB.get("sublocality");
                if (wVar != null) {
                    wVar2 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                    if (wVar2 != null) {
                        str4 = wVar2.f33107c;
                    } else {
                        wVar3 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
                        if (wVar3 != null) {
                            str4 = wVar3.f33107c;
                        } else {
                            str4 = null;
                        }
                        if (str4 == null) {
                            wVar4 = (w) mapBuilderB.get("district");
                            if (wVar4 != null) {
                                str4 = wVar4.f33107c;
                            } else {
                                str4 = null;
                            }
                            if (str4 == null) {
                                wVar5 = (w) mapBuilderB.get("state");
                                if (wVar5 != null) {
                                    str4 = wVar5.f33107c;
                                } else {
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    str4 = "";
                                }
                            }
                        }
                    }
                } else {
                    wVar2 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY);
                    if (wVar2 != null) {
                        str4 = wVar2.f33107c;
                    } else {
                        wVar3 = (w) mapBuilderB.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
                        if (wVar3 != null) {
                            str4 = wVar3.f33107c;
                        } else {
                            str4 = null;
                        }
                        if (str4 == null) {
                            wVar4 = (w) mapBuilderB.get("district");
                            if (wVar4 != null) {
                                str4 = wVar4.f33107c;
                            } else {
                                str4 = null;
                            }
                            if (str4 == null) {
                                wVar5 = (w) mapBuilderB.get("state");
                                if (wVar5 != null) {
                                    str4 = wVar5.f33107c;
                                } else {
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    str4 = "";
                                }
                            }
                        }
                    }
                }
            }
        }
        w wVar10 = (w) mapBuilderB.get("postal_code");
        GeocodedAddress geocodedAddress = new GeocodedAddress(latLng, str2, str3, str4, (wVar10 == null || (str5 = wVar10.f33107c) == null) ? "" : str5);
        this.o = pVar != null ? pVar.f33098e : null;
        if (pVar != null) {
            in.swiggy.android.compass.reverseGeocode.c cVar3 = pVar.f33096c;
            if (eVar == null) {
                Double d4 = cVar3.f33081a.f33112a;
                double dDoubleValue2 = d4 != null ? d4.doubleValue() : 0.0d;
                Double d5 = cVar3.f33081a.b;
                if (d5 != null) {
                    dDoubleValue = d5.doubleValue();
                }
                eVar2 = new in.swiggy.koordinates.core.e(dDoubleValue2, dDoubleValue);
            } else {
                eVar2 = eVar;
            }
            this.s = eVar2;
            in.swiggy.address.ui.map.data.b bVarT = com.google.common.util.concurrent.c.t(eVar2, pVar, this.p);
            List listW = com.google.common.util.concurrent.c.w(bVarT);
            int i2 = a.f29140a[this.w.f29071d.ordinal()];
            if (i2 == 1) {
                fR = Float.POSITIVE_INFINITY;
            } else if (i2 == 2) {
                IFeatureFlags iFeatureFlags = this.f29150k;
                iFeatureFlags.getClass();
                String value = iFeatureFlags.getValue("poi_labelling_snap_threshold_metres");
                if (value == null) {
                    value = "25.0";
                }
                fR = com.facebook.appevents.j.R(-1.0f, value);
            } else {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                fR = 2.0f;
            }
            Pair pairT = in.swiggy.android.widget.grid.rxcards.view.di.b.T(eVar2, listW);
            Address.Companion companion = Address.INSTANCE;
            Address address = this.f29146g;
            companion.getClass();
            Address.Companion.a(address, geocodedAddress);
            address.T0(eVar2.f85061a);
            address.U0(eVar2.b);
            this.f29146g = address;
            this.f29148i = AddressPageMetaData.copy$default(this.f29148i, null, null, null, null, searchedLocationUiDataConfiguration, null, null, null, 239, null);
            if (str == null) {
                if (pairT == null || ((Number) pairT.f87263a).floatValue() > fR) {
                    t(eVar2, searchedLocationUiDataConfiguration, bVarT, z, function1, null);
                    return;
                } else {
                    in.swiggy.address.ui.map.data.c cVar4 = (in.swiggy.address.ui.map.data.c) pairT.b;
                    t(cVar4.f28925c, searchedLocationUiDataConfiguration, bVarT, true, function1, cVar4);
                    return;
                }
            }
            for (Object obj2 : listW) {
                if (Intrinsics.e(((in.swiggy.address.ui.map.data.c) obj2).f28924a, str)) {
                    obj = obj2;
                    break;
                }
            }
            in.swiggy.address.ui.map.data.c cVar5 = (in.swiggy.address.ui.map.data.c) obj;
            if (cVar5 != null) {
                eVar2 = cVar5.f28925c;
            }
            t(eVar2, searchedLocationUiDataConfiguration, bVarT, true, function1, cVar5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0130  */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    public final in.swiggy.address.v5.ui.m k(in.swiggy.koordinates.core.e eVar, boolean z) {
        String str;
        boolean z2;
        in.swiggy.address.v5.ui.g gVar;
        boolean z3;
        boolean z4;
        boolean z5;
        double d2 = this.t;
        in.swiggy.address.v5.data.c cVar = this.n;
        if (d2 > cVar.f28977g) {
            this.r = cVar.b;
        } else if (z) {
            this.r = cVar.f28973c;
        }
        this.w = in.swiggy.address.v5.ui.m.a(this.w, eVar, null, null, null, this.r, null, z, null, 3934);
        LatLng latLng = this.q;
        float f2 = -1.0f;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(eVar.f85061a, eVar.b);
            float[] fArr = {-1.0f};
            Location.distanceBetween(latLng2.f21233a, latLng2.b, latLng.f21233a, latLng.b, fArr);
            f2 = fArr[0];
        }
        in.swiggy.address.v5.ui.m mVar = this.w;
        float f3 = this.r;
        mVar.getClass();
        in.swiggy.address.v5.ui.k kVar = mVar.f29074g;
        in.swiggy.address.v5.ui.map.data.a aVar = mVar.f29072e;
        double d3 = aVar.f29156c;
        double d4 = cVar.f28977g;
        int i2 = cVar.f28980j;
        float f4 = cVar.f28978h;
        in.swiggy.address.v5.ui.l hVar = in.swiggy.address.v5.ui.p.f29201a;
        if ((d3 <= d4 || f3 >= f4) && f3 >= f4) {
            if (f2 < i2 || !aVar.f29155a) {
                hVar = in.swiggy.address.v5.ui.i.f29056a;
            } else {
                if (f2 < 1000.0f) {
                    str = ((int) f2) + " m";
                } else {
                    str = String.format("%.1f km", Arrays.copyOf(new Object[]{Double.valueOf(((double) f2) / 1000.0d)}, 1));
                }
                hVar = new in.swiggy.address.v5.ui.h(str);
            }
        }
        in.swiggy.address.ui.map.data.b bVar = mVar.f29070c;
        in.swiggy.android.atlas.map.a aVar2 = null;
        if (bVar == null) {
            bVar = null;
        } else {
            List list = bVar.f28923a;
            Integer numS = com.google.common.util.concurrent.c.s(eVar, list);
            if (!Intrinsics.e(numS, bVar.b)) {
                bVar = new in.swiggy.address.ui.map.data.b(list, numS);
            }
        }
        if (f2 >= cVar.f28979i && f2 < i2 && !(hVar instanceof in.swiggy.address.v5.ui.p)) {
            in.swiggy.koordinates.core.e eVar2 = aVar.b;
            aVar2 = new in.swiggy.android.atlas.map.a(eVar2.f85061a, eVar2.b, eVar.f85061a, eVar.b);
        }
        in.swiggy.android.swiggylynx.utils.f fVar = mVar.f29076i;
        if (hVar instanceof in.swiggy.address.v5.ui.p) {
            z2 = false;
            gVar = new in.swiggy.address.v5.ui.g(false);
        } else {
            z2 = false;
            gVar = kVar.f29062f;
        }
        in.swiggy.address.v5.ui.g gVar2 = gVar;
        List listW = com.google.common.util.concurrent.c.w(bVar);
        if (bVar != null) {
            List list2 = bVar.f28923a;
            Integer num = bVar.b;
            in.swiggy.address.ui.map.data.a aVar3 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(num != null ? num.intValue() : -1, list2);
            if (aVar3 != null) {
                z3 = aVar3.f28922d;
            } else {
                z3 = z2;
            }
        } else {
            z3 = z2;
        }
        if (kVar.f29066j) {
            if (bVar != null) {
                List list3 = bVar.f28923a;
                Integer num2 = bVar.b;
                in.swiggy.address.ui.map.data.a aVar4 = (in.swiggy.address.ui.map.data.a) CollectionsKt.W(num2 != null ? num2.intValue() : -1, list3);
                if (aVar4 != null) {
                    z5 = aVar4.f28922d;
                } else {
                    z5 = z2;
                }
            } else {
                z5 = z2;
            }
            if (z5) {
                z4 = true;
            } else {
                z4 = z2;
            }
        } else {
            z4 = z2;
        }
        in.swiggy.address.v5.ui.m mVar2 = new in.swiggy.address.v5.ui.m(mVar.f29069a, cVar.f28972a, bVar, mVar.f29071d, in.swiggy.address.v5.ui.map.data.a.a(aVar, aVar2), mVar.f29073f, in.swiggy.address.v5.ui.k.a(kVar, null, null, false, false, hVar, gVar2, listW, null, z3, z4, false, 1039), mVar.f29075h, fVar, true, mVar.f29078k, mVar.f29079l);
        this.w = mVar2;
        this.t = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        return mVar2;
    }

    public final void l(in.swiggy.koordinates.core.e eVar, in.swiggy.address.v5.a aVar, in.swiggy.address.v5.c cVar) {
        aVar.getClass();
        a();
        r(aVar, true, true);
        this.y = kotlinx.coroutines.n.w(this.f29152m, this.f29141a, null, new AddressMapManager$makeRGCallForEditAddress$1(this, cVar, aVar, eVar, null), 2);
    }

    public final void m(String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, in.swiggy.address.v5.a aVar, androidx.compose.foundation.gestures.h hVar) {
        aVar.getClass();
        a();
        r(aVar, true, true);
        this.z = kotlinx.coroutines.n.w(this.f29152m, this.f29141a, null, new AddressMapManager$makeRGCallForPlaceID$1(this, hVar, aVar, searchedLocationUiDataConfiguration, str, null), 2);
    }

    public final kotlinx.serialization.json.d0 p() {
        String str;
        kotlinx.serialization.json.d0 d0VarC;
        in.swiggy.address.ui.map.data.c cVar = this.w.f29074g.f29064h;
        return (cVar == null || (str = cVar.f28924a) == null || (d0VarC = kotlinx.serialization.json.m.c(str)) == null) ? kotlinx.serialization.json.w.INSTANCE : d0VarC;
    }

    public final void q(String str, String str2, boolean z) {
        List list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.address.ui.map.data.a aVarF = f();
        String str3 = null;
        ArrayList arrayList = new ArrayList();
        in.swiggy.address.ui.map.data.a aVarF2 = f();
        if (aVarF2 != null && (list = aVarF2.f28921c) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                kotlinx.serialization.json.d0 d0VarC = kotlinx.serialization.json.m.c(((in.swiggy.address.ui.map.data.c) it.next()).f28924a);
                d0VarC.getClass();
                arrayList.add(d0VarC);
            }
        }
        if (z) {
            in.swiggy.address.v5.ui.l lVar = this.w.f29074g.f29061e;
            if (lVar instanceof in.swiggy.address.v5.ui.h) {
                str3 = FeeDetail.FEE_TYPE_LONG_DISTANCE;
            } else if (lVar.equals(in.swiggy.address.v5.ui.p.f29201a)) {
                str3 = "zoom_in";
            } else if (!lVar.equals(in.swiggy.address.v5.ui.i.f29056a)) {
                androidx.work.impl.model.p.j();
                return;
            }
        }
        String strR = com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
        Map map = this.f29151l;
        in.swiggy.android.analytics.interfaces.a aVar = this.f29144e;
        aVar.d(aVar.s("pin-selection-screen", str, str2, 9999, strR, map));
    }

    public final void r(Function1 function1, boolean z, boolean z2) {
        boolean z3;
        function1.getClass();
        in.swiggy.address.v5.ui.m mVar = this.w;
        in.swiggy.address.v5.ui.k kVar = mVar.f29074g;
        if (kVar.f29059c == z) {
            z3 = z2;
            if (kVar.f29060d == z3) {
                return;
            }
        } else {
            z3 = z2;
        }
        in.swiggy.address.v5.ui.m mVarA = in.swiggy.address.v5.ui.m.a(mVar, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(kVar, null, null, z, z3, null, null, null, null, false, false, false, 2035), false, null, 4031);
        this.w = mVarA;
        function1.invoke(mVarA);
    }

    public final void s(in.swiggy.koordinates.core.e eVar) {
        this.f29146g.T0(eVar.f85061a);
        this.f29146g.U0(eVar.b);
        this.s = eVar;
    }

    public final void t(in.swiggy.koordinates.core.e eVar, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, in.swiggy.address.ui.map.data.b bVar, boolean z, Function1 function1, in.swiggy.address.ui.map.data.c cVar) {
        String placeSearchTitle;
        String str;
        String strConcat = (cVar == null || (str = cVar.b) == null) ? "" : str.concat(", ");
        in.swiggy.address.v5.ui.k kVar = this.w.f29074g;
        Address address = this.f29146g;
        address.getClass();
        String placeSearchTitle2 = searchedLocationUiDataConfiguration != null ? searchedLocationUiDataConfiguration.getPlaceSearchTitle() : null;
        if (placeSearchTitle2 == null || placeSearchTitle2.length() == 0) {
            placeSearchTitle2 = address.getArea();
        }
        String str2 = placeSearchTitle2 == null ? "" : placeSearchTitle2;
        Address address2 = this.f29146g;
        address2.getClass();
        String placeSearchSubTitle = searchedLocationUiDataConfiguration != null ? searchedLocationUiDataConfiguration.getPlaceSearchSubTitle() : null;
        if (placeSearchSubTitle == null || placeSearchSubTitle.length() == 0) {
            placeSearchSubTitle = address2.getAddressString();
        }
        in.swiggy.address.v5.ui.k kVarA = in.swiggy.address.v5.ui.k.a(kVar, str2, strConcat.concat(placeSearchSubTitle != null ? placeSearchSubTitle : ""), false, false, null, new in.swiggy.address.v5.ui.g(true), null, null, false, false, false, 2000);
        if (searchedLocationUiDataConfiguration == null || (placeSearchTitle = searchedLocationUiDataConfiguration.getPlaceSearchTitle()) == null || placeSearchTitle.length() <= 0) {
            placeSearchTitle = null;
        }
        this.w = in.swiggy.address.v5.ui.m.a(this.w, null, bVar, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVarA, false, placeSearchTitle != null ? new in.swiggy.address.v5.ui.n(placeSearchTitle) : in.swiggy.address.v5.ui.o.f29200a, 3771);
        s(eVar);
        in.swiggy.address.v5.ui.m mVarK = k(eVar, z);
        in.swiggy.address.v5.ui.k kVar2 = mVarK.f29074g;
        this.w = in.swiggy.address.v5.ui.m.a(mVarK, null, null, kVar2.f29066j ? SnapMode.SELECT_FROM_MAP : SnapMode.ENTER_POI, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(kVar2, null, null, false, false, null, null, null, cVar, false, kVar2.f29066j && cVar == null, false, 1407), false, null, 4023);
        this.D = null;
        h();
        function1.invoke(this.w);
    }

    public final void u(in.swiggy.address.v5.a aVar) {
        aVar.getClass();
        u1 u1Var = this.B;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.B = kotlinx.coroutines.n.w(this.f29152m, this.f29141a, null, new AddressMapManager$updateGpsLocationOnly$1(this, aVar, null), 2);
    }
}

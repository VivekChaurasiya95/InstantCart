package in.swiggy.android.swiggylynx.headers;

import android.content.SharedPreferences;
import android.os.Build;
import androidx.work.impl.model.z;
import com.facebook.appevents.codeless.i;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.repositories.cart.interfaces.f;
import in.swiggy.android.swiggylynx.ui.w;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f64836a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f64837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.ozone.a f64839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f64840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f64841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f64842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f64843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f64844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.repositories.address.a f64845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.c f64846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f64847m;

    public b(in.swiggy.koordinates.compass.core.b bVar, c cVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.feature.ozone.a aVar3, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, k kVar, in.swiggy.android.commons.utils.gson.c cVar2, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3, in.swiggy.android.repositories.address.a aVar4, in.swiggy.android.repositories.cart.interfaces.c cVar3, f fVar) {
        bVar.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        bVar3.getClass();
        aVar4.getClass();
        cVar3.getClass();
        fVar.getClass();
        this.f64836a = bVar;
        this.b = cVar;
        this.f64837c = aVar;
        this.f64838d = aVar2;
        this.f64839e = aVar3;
        this.f64840f = bVar2;
        this.f64841g = sharedPreferences;
        this.f64842h = iFeatureFlags;
        this.f64843i = kVar;
        this.f64844j = bVar3;
        this.f64845k = aVar4;
        this.f64846l = cVar3;
        this.f64847m = fVar;
    }

    public static HashMap a(b bVar, String str, String str2, String str3, int i2) {
        String value;
        String str4;
        Object next;
        String str5 = (i2 & 2) != 0 ? null : str2;
        String str6 = (i2 & 4) != 0 ? null : str3;
        k kVar = bVar.f64843i;
        in.swiggy.android.repositories.interfaces.b bVar2 = bVar.f64840f;
        in.swiggy.android.feature.ozone.a aVar = bVar.f64839e;
        c cVar = bVar.b;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = bVar.f64844j;
        in.swiggy.android.commons.utils.a aVar2 = bVar.f64838d;
        IFeatureFlags iFeatureFlags = bVar.f64842h;
        in.swiggy.android.repositories.interfaces.a aVar3 = bVar.f64837c;
        in.swiggy.koordinates.compass.core.b bVar4 = bVar.f64836a;
        in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) bVar4;
        e eVar = ((j) cVar2.f85010f.getValue()).f84864a;
        in.swiggy.koordinates.compass.core.dataModels.a aVar4 = (in.swiggy.koordinates.compass.core.dataModels.a) cVar2.f85012h.getValue();
        e eVar2 = aVar4 != null ? aVar4.f84847a : null;
        String str7 = str5;
        HashMap map = new HashMap();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar3;
        map.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, fVar.L());
        String strK = fVar.K();
        map.put("tid", strK == null ? "" : strK);
        map.put("sid", fVar.G());
        String strA = fVar.A();
        if (strA == null) {
            strA = "";
        }
        map.put("jid", strA);
        if (fVar.T()) {
            map.put(AnalyticsAttribute.USER_ID_ATTRIBUTE, fVar.t());
        } else {
            map.put(AnalyticsAttribute.USER_ID_ATTRIBUTE, "");
            map.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "");
        }
        map.put("lat", String.valueOf(eVar.f85061a));
        map.put("lng", String.valueOf(eVar.b));
        String strValueOf = String.valueOf(eVar2 != null ? Double.valueOf(eVar2.f85061a) : null);
        String strValueOf2 = String.valueOf(eVar2 != null ? Double.valueOf(eVar2.b) : null);
        if (!strValueOf.equals("null") && !strValueOf2.equals("null")) {
            map.put("currentLocation", strValueOf + "," + strValueOf2);
        }
        q qVar = ((j) cVar2.f85010f.getValue()).b;
        l lVar = qVar instanceof l ? (l) qVar : null;
        if (lVar != null && (str4 = lVar.f84868a) != null) {
            List listP = fVar.p();
            listP.getClass();
            Iterator it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!x.q(((Address) next).getId(), str4, false));
            Address address = (Address) next;
            if (address != null) {
                map.put("addressId", str4);
                map.put("addressLabel", address.t());
                String postalCode = address.getPostalCode();
                if (postalCode == null) {
                    postalCode = "";
                }
                map.put("postalCode", postalCode);
            }
        }
        map.put("swuid", fVar.J());
        map.put(CLConstants.SALT_FIELD_DEVICE_ID, fVar.u());
        in.swiggy.android.commons.utils.contextservice.b bVar5 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        bVar5.u();
        map.put("manufacturer", Build.MANUFACTURER.toUpperCase());
        bVar5.u();
        map.put("model-name", z.s());
        d dVar = (d) aVar2;
        map.put("version-code", String.valueOf(dVar.b()));
        map.put("platform", "Swiggy-Android");
        AppType appTypeA = dVar.a();
        map.put("analyticsPlatform", com.google.android.gms.dynamite.f.Y(appTypeA));
        map.put("application_name", com.google.android.gms.dynamite.f.Z(appTypeA));
        String strI0 = com.google.android.gms.dynamite.f.i0(appTypeA);
        if (strI0 != null) {
            map.put("x-channel", strI0);
        }
        map.put("appVersion", "4.122.0");
        map.put("accessibility-enabled", String.valueOf(bVar5.H()));
        String str8 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        map.put("hideBackButton", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        map.put("referrer", in.swiggy.android.analytics.gtm.b.f30011c);
        map.put("cartPagePrefetch", String.valueOf(((in.swiggy.android.menupage.utils.cart.k) bVar.f64847m).a(str6) || bVar.f64846l.a(str6)));
        iFeatureFlags.getClass();
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_feature_flag_segmented_asset_aggregator_instamart"), true)) {
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_feature_flag_segmented_asset_aggregator_instamart"), true)) {
                value = iFeatureFlags.getValue("android_segmented_asset_aggregator_instamart");
                if (value == null) {
                    value = "true";
                }
            } else {
                value = null;
            }
            if (value == null) {
                value = "";
            }
            map.put("segmentedImAggregator", value);
        }
        if (aVar.e()) {
            String strB = aVar.b();
            if (strB == null) {
                strB = "";
            }
            map.put("x-oztok", strB);
        }
        map.put("isImBottomBarXpEnabled", String.valueOf(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.o(iFeatureFlags, bVar2)));
        if (str != null) {
            map.put("appsflyerId", str);
        }
        if (str7 != null) {
            str8 = str7;
        }
        map.put("openInstamartHomePageOnExit", str8);
        String strF = kVar.f(StoreType.PRIMARY);
        if (strF != null) {
            map.put("storeId", strF);
        }
        in.swiggy.android.discovery.datamanager.c cVar3 = (in.swiggy.android.discovery.datamanager.c) bVar3;
        map.put("isNativeInstamart", String.valueOf(cVar3.w()));
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_city_id"), true)) {
            String string = bVar.f64841g.getString("current_city_id", "");
            if (string == null) {
                string = "";
            }
            map.put("cityId", string);
        }
        if (cVar3.C()) {
            map.put("im_native_migration_search", "true");
        }
        if (cVar3.z()) {
            String strC = cVar3.b.c(cVar3.p());
            strC.getClass();
            map.put("im_native_migration_l2", strC);
        }
        AppType appTypeA2 = dVar.a();
        String strI1 = com.google.android.gms.dynamite.f.i0(appTypeA2);
        if (strI1 != null && !StringsKt.T(strI1)) {
            String strI2 = com.google.android.gms.dynamite.f.i0(dVar.a());
            if (strI2 == null) {
                strI2 = "";
            }
            map.put("x-channel", strI2);
        }
        map.put("application_name", com.google.android.gms.dynamite.f.Z(appTypeA2));
        String strA0 = com.google.android.gms.dynamite.f.a0(appTypeA2);
        if (strA0 != null && !StringsKt.T(strA0)) {
            String strA1 = com.google.android.gms.dynamite.f.a0(appTypeA2);
            map.put("category", strA1 != null ? strA1 : "");
        }
        String strC2 = w.c(iFeatureFlags, bVar4, bVar.f64845k);
        if (strC2 != null) {
            map.put("location_context", strC2);
        }
        map.put("x-theme", com.google.android.gms.dynamite.f.s0(dVar.a()));
        Pair pairU = i.u(iFeatureFlags, aVar2);
        if (pairU != null) {
            map.put((String) pairU.f87263a, (String) pairU.b);
        }
        String strF2 = w.f(iFeatureFlags, bVar2);
        if (strF2 != null) {
            map.put("heroinlinexpconfig", strF2);
        }
        map.put("assortment_3_enabled", String.valueOf(kVar.f54094d));
        return map;
    }
}

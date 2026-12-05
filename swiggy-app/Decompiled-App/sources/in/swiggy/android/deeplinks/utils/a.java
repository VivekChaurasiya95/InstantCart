package in.swiggy.android.deeplinks.utils;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.repositories.saveablecontexts.g;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.k;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.m;
import in.swiggy.koordinates.compass.core.dataModels.n;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.compass.impl.c;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f41455a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f41456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.reverseGeocode.a f41457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f41458e;

    public a(in.swiggy.android.repositories.interfaces.a aVar, b bVar, g gVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar2, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        bVar.getClass();
        gVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f41455a = aVar;
        this.b = bVar;
        this.f41456c = gVar;
        this.f41457d = aVar2;
        this.f41458e = iFeatureFlags;
    }

    public static String a(List list) {
        list.getClass();
        return (list.size() < 2 || !x.q((String) list.get(0), in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, true)) ? "" : (String) list.get(1);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0033 A[PHI: r3
  0x0033: PHI (r3v3 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:18:0x006e, B:7:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean b(String str) {
        String strA;
        str.getClass();
        String strA2 = in.swiggy.android.apps.swiggy.a.a(str);
        c cVar = (c) this.b;
        q qVar = ((j) cVar.f85010f.getValue()).b;
        String strB = "";
        if (qVar instanceof l) {
            Address addressN = ((f) this.f41455a).n(((l) qVar).a());
            strA = addressN != null ? addressN.getCity() : null;
            if (strA != null) {
                strB = strA;
            }
        } else if (qVar instanceof m) {
            strB = ((m) qVar).a().b();
        } else if (qVar instanceof n) {
            e eVar = ((j) cVar.f85010f.getValue()).f84864a;
            LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
            in.swiggy.android.swiggylocation.reverseGeocode.a aVar = this.f41457d;
            aVar.getClass();
            in.swiggy.koordinates.core.c cVar2 = (in.swiggy.koordinates.core.c) aVar.f64813e.get(latLng);
            strA = cVar2 != null ? cVar2.a() : null;
            if (strA != null) {
                strB = strA;
            }
        }
        String strA3 = in.swiggy.android.apps.swiggy.a.a(strB);
        return strA3.length() != 0 && (StringsKt.K(strA3, strA2, false) || StringsKt.K(strA2, strA3, false));
    }

    public final boolean c() {
        return Intrinsics.e(this.f41458e.getValue("android_enable_update_seo_intent_location"), "true");
    }

    public final Address d(String str) {
        String strA = in.swiggy.android.apps.swiggy.a.a(str);
        List listP = ((f) this.f41455a).p();
        if (listP == null) {
            listP = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listP.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String city = ((Address) next).getCity();
            String strA2 = in.swiggy.android.apps.swiggy.a.a(city != null ? city : "");
            if (strA2.length() > 0 && (StringsKt.K(strA2, strA, false) || StringsKt.K(strA, strA2, false))) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        c cVar = (c) this.b;
        e eVar = ((j) cVar.f85010f.getValue()).f84864a;
        g gVar = this.f41456c;
        Address address = (Address) CollectionsKt.firstOrNull(gVar.b(eVar, arrayList, ((f) gVar.f62852a).o()));
        if (address == null) {
            return null;
        }
        e eVar2 = new e(address.getLatitude(), address.getLongitude());
        String annotationString = address.getAnnotationString();
        if (annotationString == null) {
            annotationString = "";
        }
        String addressString = address.getAddressString();
        if (addressString == null) {
            addressString = "";
        }
        String city2 = address.getCity();
        if (city2 == null) {
            city2 = "";
        }
        String area = address.getArea();
        cVar.h(eVar2, new k(annotationString, addressString, city2, area != null ? area : ""));
        return address;
    }
}

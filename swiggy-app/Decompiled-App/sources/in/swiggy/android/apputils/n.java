package in.swiggy.android.apputils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.r f30370a = kotlinx.serialization.json.s.a(new in.swiggy.android.analytics.thirdparty.moengage.a(10));

    public static void a(in.swiggy.koordinates.addressDefaulting.models.i iVar, List list, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar) {
        List list2;
        Address addressL;
        Address addressL2;
        String str;
        list.getClass();
        aVar.getClass();
        in.swiggy.koordinates.compass.analytics.i iVar2 = new in.swiggy.koordinates.compass.analytics.i();
        String str2 = null;
        list = null;
        List list3 = null;
        iVar2.f84833a = null;
        iVar2.b = null;
        if ((iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.h) || iVar == null) {
            list2 = null;
        } else {
            if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                str = (String) ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).b.b;
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) {
                str = (String) ((in.swiggy.koordinates.addressDefaulting.models.e) iVar).b.b;
            } else if (!(iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                in.swiggy.koordinates.addressDefaulting.models.f fVar = (in.swiggy.koordinates.addressDefaulting.models.f) iVar;
                list3 = fVar.b;
                str = (String) fVar.f84791c.b;
            }
            List list4 = list3;
            str2 = str;
            list2 = list4;
        }
        iVar2.f84833a = str2;
        List list5 = list2;
        if (list5 != null && !list5.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (!list5.isEmpty() && (addressL2 = in.swiggy.android.dish.dishviewmodels.s.l(list, (in.swiggy.koordinates.core.a) list2.get(0))) != null) {
                arrayList.add(b(addressL2, 1));
            }
            if (list2.size() > 1 && (addressL = in.swiggy.android.dish.dishviewmodels.s.l(list, (in.swiggy.koordinates.core.a) list2.get(1))) != null) {
                arrayList.add(b(addressL, 2));
            }
            iVar2.b = arrayList;
        }
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).b = iVar2;
    }

    public static in.swiggy.koordinates.compass.analytics.c b(Address address, Integer num) {
        in.swiggy.koordinates.compass.analytics.c cVar = new in.swiggy.koordinates.compass.analytics.c((String) null, (Double) null, (Double) null, (Double) null, (Integer) null, 63);
        cVar.f84821a = address.getId();
        cVar.b = Double.valueOf(address.getLatitude());
        cVar.f84822c = Double.valueOf(address.getLongitude());
        Integer sortScore = address.getSortScore();
        cVar.f84823d = Double.valueOf(sortScore != null ? sortScore.intValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        cVar.f84824e = num;
        cVar.f84825f = null;
        return cVar;
    }

    public static final void c(String str, Address address, Address address2, in.swiggy.koordinates.core.e eVar, in.swiggy.android.repositories.saveablecontexts.g gVar, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, String str2) {
        address2.getClass();
        eVar.getClass();
        gVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        com.bumptech.glide.f.O(new m(address, address2, gVar, eVar, aVar, aVar2, str, str2, 0));
    }

    public static final void d(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.compass.defaulting.e eVar, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar2, boolean z) {
        aVar.getClass();
        aVar2.getClass();
        kotlinx.serialization.json.r rVar = f30370a;
        aVar.a(aVar.s("nux", "defaulting-logic", eVar != null ? eVar.f33070a : "-", 9999, rVar.d(okio.b0.b(rVar.b, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar2), p0.g(new Pair("address-defaulting-version", z ? "v2" : "v1"), new Pair("from-pn", String.valueOf(eVar != null ? eVar.f33074f : false)), new Pair("address-redefaulted", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT))));
        e(aVar);
    }

    public static void e(in.swiggy.android.analytics.interfaces.a aVar) {
        in.swiggy.android.tejas.feature.location.model.b.Companion.getClass();
        ArrayList arrayList = new ArrayList();
        if (arrayList.isEmpty()) {
            return;
        }
        aVar.a(aVar.t("nux", "impression-discard-location", kotlin.jvm.internal.m.t().c(arrayList), 9999));
    }

    public static final void f(String str, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, boolean z) {
        in.swiggy.koordinates.compass.analytics.l lVar = ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).f64820a;
        if (lVar != null) {
            lVar.s = String.valueOf(System.currentTimeMillis());
        }
        kotlinx.serialization.json.r rVar = f30370a;
        aVar2.a(aVar2.v(9999, str, "defaulting-logic", rVar.d(okio.b0.b(rVar.b, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar), p0.g(new Pair("address-defaulting-version", z ? "v2" : "v1"), new Pair("address-redefaulted", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT))));
    }

    public static final void g(in.swiggy.koordinates.core.e eVar, Address address, in.swiggy.android.repositories.saveablecontexts.g gVar, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar) {
        eVar.getClass();
        gVar.getClass();
        aVar.getClass();
        ArrayList arrayListB = gVar.b(eVar, null, null);
        in.swiggy.koordinates.compass.analytics.c cVar = ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).f64821c;
        if (cVar != null) {
            cVar.f84824e = Integer.valueOf(in.swiggy.android.discovery.viewmodels.l.s(arrayListB, address));
        }
        if (cVar != null) {
            cVar.f84823d = Double.valueOf(in.swiggy.android.repositories.saveablecontexts.g.a(address, eVar, ((in.swiggy.android.repositories.saveablecontexts.f) gVar.f62852a).o()));
        }
    }
}

package in.swiggy.address.requestAddress;

import androidx.appcompat.view.f;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.address.requestAddress.data.c;
import in.swiggy.address.requestAddress.data.e;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.repositories.saveablecontexts.g;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.l;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.w;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28373a;
    public final in.swiggy.address.searchLocation.service.shareAddress.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f28374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f28375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f28376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f28377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f28378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f28379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f28380i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f28381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f28382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f28383l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f28384m;
    public final e0 n;
    public final q0 o;
    public final e0 p;

    public b(f fVar, in.swiggy.address.searchLocation.service.shareAddress.a aVar, in.swiggy.android.commons.utils.a aVar2, f fVar2) {
        aVar2.getClass();
        this.f28373a = fVar;
        this.b = aVar;
        this.f28374c = aVar2;
        this.f28375d = fVar2;
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f28376e = j0VarB;
        this.f28377f = i.c(j0VarB);
        j0 j0VarB2 = k.b(0, 0, null, 7);
        this.f28378g = j0VarB2;
        this.f28379h = i.c(j0VarB2);
        q0 q0VarA = i.a(EmptyList.f87280a);
        this.f28380i = q0VarA;
        this.f28381j = i.d(q0VarA);
        q0 q0VarA2 = i.a(null);
        this.f28382k = q0VarA2;
        this.f28383l = i.d(q0VarA2);
        Boolean bool = Boolean.FALSE;
        q0 q0VarA3 = i.a(bool);
        this.f28384m = q0VarA3;
        this.n = i.d(q0VarA3);
        q0 q0VarA4 = i.a(bool);
        this.o = q0VarA4;
        this.p = i.d(q0VarA4);
    }

    public final void J3() {
        ArrayList arrayList = new ArrayList();
        AppType appTypeA = ((d) this.f28374c).a();
        appTypeA.getClass();
        arrayList.add(new c(com.bumptech.glide.d.c0(appTypeA) ? "android/static-assets/images/address/im_header_address_v3.png" : "android/static-assets/images/address/super_header_address_v3.png", "Request Image Header"));
        arrayList.add(new e());
        arrayList.add(in.swiggy.address.requestAddress.data.a.f28385c);
        f fVar = this.f28373a;
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) fVar.f369c;
        in.swiggy.android.swiggylocation.base.a aVar = (in.swiggy.android.swiggylocation.base.a) fVar.f371e;
        String strO = com.bumptech.glide.e.o(bVar);
        Address addressN = strO != null ? ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) fVar.b)).n(strO) : null;
        ArrayList arrayList2 = new ArrayList(((g) fVar.f370d).b(((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a, null, null));
        if (addressN != null) {
            arrayList2.remove(addressN);
            arrayList2.add(0, addressN);
        }
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        int i2 = 0;
        for (Object obj : arrayList2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            Address address = (Address) obj;
            ItemBackground itemBackgroundO = in.swiggy.android.feature.egregiouscart.d.O(i2, arrayList2.size());
            String id = address.getId();
            ((in.swiggy.address.utils.c) aVar).getClass();
            arrayList3.add(new in.swiggy.address.requestAddress.data.f(id, address.x(), address.J(), ((in.swiggy.address.utils.c) aVar).f(address, AddressIconSize.size16, true), itemBackgroundO, itemBackgroundO == ItemBackground.TOP_ROUNDED || itemBackgroundO == ItemBackground.CENTER));
            i2 = i3;
        }
        if (arrayList3.isEmpty()) {
            arrayList.add(new in.swiggy.address.requestAddress.data.b());
        } else {
            arrayList.addAll(arrayList3);
        }
        com.airbnb.lottie.compose.a.B(!arrayList3.isEmpty(), this.o, null);
        String str = (String) this.f28382k.getValue();
        f fVar2 = this.f28375d;
        fVar2.getClass();
        String strC = fVar2.C();
        in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) fVar2.b;
        Address addressN2 = str != null ? ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) ((f) fVar2.f370d).b)).n(str) : null;
        bVar2.getClass();
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f;
        q qVar = ((j) q0Var.getValue()).b;
        String str2 = qVar instanceof l ? ((l) qVar).f84868a : null;
        ArrayList arrayListB = ((g) fVar2.f369c).b(((j) q0Var.getValue()).f84864a, null, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (addressN2 != null) {
            com.moengage.core.internal.utils.f fVar3 = new com.moengage.core.internal.utils.f(8);
            in.swiggy.android.feature.logout.a.S(fVar3, "id", addressN2.getId());
            in.swiggy.android.feature.logout.a.R(fVar3, "lat", Double.valueOf(addressN2.getLatitude()));
            in.swiggy.android.feature.logout.a.R(fVar3, "lng", Double.valueOf(addressN2.getLongitude()));
        } else {
            w wVar = w.INSTANCE;
            wVar.getClass();
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayListB) {
            if (!Intrinsics.e(((Address) obj2).getId(), str2)) {
                arrayList4.add(obj2);
            }
        }
        List listW0 = CollectionsKt.w0(arrayList4, 5);
        if (listW0 != null) {
            int i4 = 0;
            for (Object obj3 : listW0) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                Address address2 = (Address) obj3;
                String strI = androidx.camera.camera2.internal.l.i(i5, "Rank");
                com.moengage.core.internal.utils.f fVar4 = new com.moengage.core.internal.utils.f(8);
                in.swiggy.android.feature.logout.a.S(fVar4, EditReceiverDetailsProcessor.KEY_ADDRESS_ID, address2.getId());
                in.swiggy.android.feature.logout.a.R(fVar4, "lat", Double.valueOf(address2.getLatitude()));
                in.swiggy.android.feature.logout.a.R(fVar4, "lng", Double.valueOf(address2.getLongitude()));
                in.swiggy.android.feature.logout.a.R(fVar4, "ars", address2.getSortScore());
                i4 = i5;
            }
        }
        String strR = h.r(linkedHashMap);
        Map mapQ = androidx.compose.ui.unit.a.q("message", "Share your address for a\nhassle free delivery");
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) fVar2.f371e;
        aVar2.a(aVar2.s("share-address-screen", "address-list-view", strC, 9999, strR, mapQ));
        q0 q0Var2 = this.f28380i;
        q0Var2.getClass();
        q0Var2.l(null, arrayList);
    }

    public final void K3(in.swiggy.address.requestAddress.navigation.e eVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new RequestAddressViewModel$setNavigationState$1(this, eVar, null), 3);
    }

    public final void init() {
        J3();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new RequestAddressViewModel$initServiceListener$1(this, null), 3);
    }
}

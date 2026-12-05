package androidx.compose.foundation.lazy.staggeredgrid;

import android.location.Location;
import androidx.compose.foundation.lazy.layout.w0;
import com.swiggy.assure.v1.x0;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.search.result.h0;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4233a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f4237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f4239h;

    public t(int[] iArr, int[] iArr2, Function2 function2) {
        Integer numValueOf;
        this.b = function2;
        this.f4234c = iArr;
        this.f4236e = androidx.compose.runtime.j.p(b(iArr));
        this.f4235d = iArr2;
        this.f4237f = androidx.compose.runtime.j.p(c(iArr, iArr2));
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i2 = iArr[0];
            int i3 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i4 = iArr[i3];
                    i2 = i2 > i4 ? i4 : i2;
                    if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            numValueOf = Integer.valueOf(i2);
        }
        this.f4239h = new w0(numValueOf != null ? numValueOf.intValue() : 0, 90, 200);
    }

    public static String a(in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar, String... strArr) {
        String str;
        Object next;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        Iterator it = cVar.f33384d.iterator();
        loop0: while (true) {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            in.swiggy.android.compose.instamart.giftcard.orders.data.h hVar = (in.swiggy.android.compose.instamart.giftcard.orders.data.h) next;
            for (String str2 : strArr2) {
                if (kotlin.text.x.q(str2, StringsKt.u0(hVar.f33396a).toString(), true)) {
                    break loop0;
                }
            }
        }
        in.swiggy.android.compose.instamart.giftcard.orders.data.h hVar2 = (in.swiggy.android.compose.instamart.giftcard.orders.data.h) next;
        if (hVar2 != null) {
            String str3 = hVar2.b;
            if (!StringsKt.T(str3)) {
                str = str3;
            }
        }
        if (str == null) {
            str = "";
        }
        return StringsKt.T(str) ? "-" : str;
    }

    public static int b(int[] iArr) {
        int i2 = Integer.MAX_VALUE;
        for (int i3 : iArr) {
            if (i3 <= 0) {
                return 0;
            }
            if (i2 > i3) {
                i2 = i3;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            return 0;
        }
        return i2;
    }

    public static int c(int[] iArr, int[] iArr2) {
        int iB = b(iArr);
        int length = iArr2.length;
        int iMin = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < length; i2++) {
            if (iArr[i2] == iB) {
                iMin = Math.min(iMin, iArr2[i2]);
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            return 0;
        }
        return iMin;
    }

    public static String m(in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar) {
        AnalyticsData analyticsData = cVar.f33387g;
        String str = null;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (screenName != null && !StringsKt.T(screenName)) {
            str = screenName;
        }
        return str == null ? "store-egift-order-details-instamart" : str;
    }

    public String d(in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar) {
        AnalyticsData analyticsData = cVar.f33387g;
        String str = null;
        String context = analyticsData != null ? analyticsData.getContext() : null;
        if (context != null && !StringsKt.T(context)) {
            str = context;
        }
        if (str != null) {
            return str;
        }
        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
        String strF = ((in.swiggy.android.instamart.repository.k) this.f4234c).f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "-";
        }
        return x0.l("storeId", strF, dVarA);
    }

    public HashMap e(in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar) {
        HashMap mapP = androidx.compose.ui.unit.a.p("bl", "IM");
        mapP.put("source", !StringsKt.T(((GiftCardOrdersRoute) this.f4235d).f33928a) ? "track" : CLConstants.LABEL_ACCOUNT);
        mapP.put("swiggyOrderId", n(cVar));
        mapP.put("gyftrOrderId", a(cVar, "Gyftr ID"));
        mapP.put("cardAmount", a(cVar, "Card Value"));
        mapP.put("validTill", a(cVar, "Valid Till"));
        mapP.put("orderStatus", a(cVar, "Order Status", "Status"));
        mapP.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(cVar.f33388h));
        AnalyticsData analyticsData = cVar.f33387g;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        if (extraData == null) {
            extraData = p0.c();
        }
        for (Map.Entry<String, String> entry : extraData.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!Intrinsics.e(key, "bl")) {
                mapP.put(key, value);
            }
        }
        return mapP;
    }

    public Address f(String str) {
        str.getClass();
        return ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.b)).n(str);
    }

    public in.swiggy.address.searchLocation.sources.data.f g(Address address, ItemBackground itemBackground) {
        String id = address.getId();
        boolean zE = Intrinsics.e(address.getId(), com.bumptech.glide.e.o((in.swiggy.koordinates.compass.core.b) this.f4234c));
        in.swiggy.android.swiggylocation.base.a aVar = (in.swiggy.android.swiggylocation.base.a) this.f4238g;
        ((in.swiggy.address.utils.c) aVar).getClass();
        String strX = address.x();
        String strJ = address.J();
        Location locationY = address.Y();
        in.swiggy.android.dls.icon.compose.b bVarF = ((in.swiggy.address.utils.c) aVar).f(address, AddressIconSize.size16, true);
        boolean z = itemBackground == ItemBackground.TOP_ROUNDED || itemBackground == ItemBackground.CENTER;
        ((in.swiggy.android.differentialapps.b) this.f4237f).getClass();
        return new in.swiggy.address.searchLocation.sources.data.f(id, zE, strX, strJ, locationY, bVarF, itemBackground, z, new in.swiggy.address.searchLocation.sources.data.a(5), address.p());
    }

    public ArrayList h() {
        ArrayList arrayListI = i();
        ArrayList arrayList = new ArrayList(b0.q(arrayListI, 10));
        int i2 = 0;
        for (Object obj : arrayListI) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            arrayList.add(g((Address) obj, in.swiggy.android.feature.egregiouscart.d.O(i2, arrayListI.size())));
            i2 = i3;
        }
        return arrayList;
    }

    public ArrayList i() {
        in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) this.f4234c;
        String strO = com.bumptech.glide.e.o(bVar);
        Address addressN = strO != null ? ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.b)).n(strO) : null;
        ArrayList arrayList = new ArrayList(((in.swiggy.android.repositories.saveablecontexts.g) this.f4235d).b(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a, null, null));
        if (addressN != null) {
            arrayList.remove(addressN);
            arrayList.add(0, addressN);
        }
        return arrayList;
    }

    public List j() {
        return (ArrayList) this.b;
    }

    public void k(String str, String str2, Map map) {
        Map mapQ = androidx.compose.ui.unit.a.q("sub_type", str2);
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.b;
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        aVar.d(aVar.s("pin-selection-screen", "click-permission-half-card", str, 9999, rVar.d(new r0(z1Var, z1Var), mapQ), map));
    }

    public void l(String str, String str2, Map map) {
        Map mapQ = androidx.compose.ui.unit.a.q("sub_type", str2);
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) this.b;
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        z1 z1Var = z1.f88597a;
        aVar.d(aVar.s("pin-selection-screen", "click-location-permission-dialog", str, 9999, rVar.d(new r0(z1Var, z1Var), mapQ), map));
    }

    public String n(in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar) {
        Map<String, String> extraData;
        AnalyticsData analyticsData = cVar.f33387g;
        String str = null;
        String value = analyticsData != null ? analyticsData.getValue() : null;
        if (value == null) {
            value = "";
        }
        if (StringsKt.T(value)) {
            AnalyticsData analyticsData2 = cVar.f33387g;
            if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
                str = extraData.get("swiggyOrderId");
            }
            value = str != null ? str : "";
        }
        if (!StringsKt.T(value)) {
            return value;
        }
        String str2 = ((GiftCardOrdersRoute) this.f4235d).f33928a;
        return StringsKt.T(str2) ? "-" : str2;
    }

    public t o(String str) {
        String str2;
        str.getClass();
        ArrayList arrayList = (ArrayList) this.b;
        boolean z = this.f4233a;
        Map map = (Map) this.f4237f;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str2 = null;
                    break;
                }
                if (Intrinsics.e(((h0) it.next()).f36880a, str)) {
                    str2 = str;
                    break;
                }
            }
        } else {
            str2 = null;
            break;
        }
        if (str2 == null) {
            str2 = "";
        }
        return new t(arrayList, str, z, null, null, map, str, str2);
    }

    public t(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.b = aVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(in.swiggy.address.ui.addAddress.f.f28866a);
        this.f4234c = q0VarA;
        this.f4235d = kotlinx.coroutines.flow.i.d(q0VarA);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(in.swiggy.address.v5.ui.permissionCard.a.f29202a);
        this.f4236e = q0VarA2;
        this.f4237f = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.f4238g = q0VarA3;
        this.f4239h = kotlinx.coroutines.flow.i.d(q0VarA3);
        this.f4233a = true;
    }

    public t(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.saveablecontexts.g gVar, in.swiggy.address.searchLocation.service.nuxService.a aVar2, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.swiggylocation.base.a aVar3, in.swiggy.android.repositories.address.a aVar4) {
        aVar.getClass();
        bVar.getClass();
        gVar.getClass();
        bVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.b = aVar;
        this.f4234c = bVar;
        this.f4235d = gVar;
        this.f4236e = aVar2;
        this.f4237f = bVar2;
        this.f4238g = aVar3;
        this.f4239h = aVar4.f62731e;
    }

    public t(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.k kVar, GiftCardOrdersRoute giftCardOrdersRoute) {
        aVar.getClass();
        kVar.getClass();
        giftCardOrdersRoute.getClass();
        this.b = aVar;
        this.f4234c = kVar;
        this.f4235d = giftCardOrdersRoute;
        this.f4236e = new LinkedHashSet();
        this.f4237f = new LinkedHashSet();
        this.f4238g = new LinkedHashSet();
        this.f4239h = new LinkedHashSet();
    }

    public t(ArrayList arrayList, String str, boolean z, String str2, String str3, Map map, String str4, String str5) {
        str.getClass();
        map.getClass();
        str4.getClass();
        this.b = arrayList;
        this.f4234c = str;
        this.f4233a = z;
        this.f4235d = str2;
        this.f4236e = str3;
        this.f4237f = map;
        this.f4238g = str4;
        this.f4239h = str5;
    }
}

package in.swiggy.address.formV2.analytics;

import com.facebook.appevents.ml.g;
import com.moengage.core.internal.utils.f;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.address.formV2.statemanagers.i;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.p0;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f27834a;
    public final in.swiggy.koordinates.compass.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f27835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f27836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.b f27837e;

    public b(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, p0 p0Var, in.swiggy.address.formV2.statemanagers.b bVar2) {
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        p0Var.getClass();
        bVar2.getClass();
        this.f27834a = aVar;
        this.b = bVar;
        this.f27835c = aVar2;
        this.f27836d = p0Var;
        this.f27837e = bVar2;
    }

    public static String a(g gVar) {
        return gVar instanceof x ? ((x) gVar).f27997a : "-";
    }

    public static String b(String str, String str2, String str3, boolean z) {
        f fVar = new f(8);
        if (str == null) {
            str = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "rg_title", str);
        if (str2 == null) {
            str2 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "rg_subtitle", str2);
        in.swiggy.android.feature.logout.a.S(fVar, "is_edit", z ? "yes" : "no");
        if (str3 != null) {
            in.swiggy.android.feature.logout.a.S(fVar, "disabled_fields", str3);
        }
        return fVar.b().toString();
    }

    public static String d(String str, String str2, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Double d2, Double d3, Double d4, Double d5, String str10, String str11, String str12, Double d6, Double d7, Map map, int i2) {
        String strValueOf;
        String strValueOf2;
        f fVar = new f(8);
        f fVar2 = new f(8);
        if (str == null) {
            str = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar2, "receiver_name", str);
        if (str2 == null) {
            str2 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar2, "receiver_ph", str2);
        in.swiggy.android.feature.logout.a.S(fVar2, "checkbox", String.valueOf(z));
        fVar.f("receiver_details", fVar2.b());
        f fVar3 = new f(8);
        if (str3 == null) {
            str3 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar3, "tag", str3);
        if (str4 == null) {
            str4 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar3, "add_line1", str4);
        if (str5 == null) {
            str5 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar3, "add_line2", str5);
        if (str6 == null) {
            str6 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar3, "floor_number", str6);
        in.swiggy.android.feature.logout.a.S(fVar3, "save_address_as", str7 == null ? "-" : str7);
        fVar.f("location_details", fVar3.b());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        fVar.f("delivery_instruction", new z(linkedHashMap));
        if (d2 == null || (strValueOf = String.valueOf(d2.doubleValue())) == null) {
            strValueOf = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "gps_lat", strValueOf);
        if (d3 == null || (strValueOf2 = String.valueOf(d3.doubleValue())) == null) {
            strValueOf2 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "gps_lng", strValueOf2);
        String strValueOf3 = String.valueOf(d4.doubleValue());
        if (strValueOf3 == null) {
            strValueOf3 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "pin_lat", strValueOf3);
        String strValueOf4 = String.valueOf(d5.doubleValue());
        if (strValueOf4 == null) {
            strValueOf4 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "pin_lng", strValueOf4);
        in.swiggy.android.feature.logout.a.S(fVar, "poi_type", str10 == null ? "-" : str10);
        f fVar4 = new f(8);
        in.swiggy.android.feature.logout.a.S(fVar4, "id", str11 == null ? "-" : str11);
        String strValueOf5 = String.valueOf(d4.doubleValue());
        if (strValueOf5 == null) {
            strValueOf5 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar4, "lat", strValueOf5);
        String strValueOf6 = String.valueOf(d5.doubleValue());
        if (strValueOf6 == null) {
            strValueOf6 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar4, "lng", strValueOf6);
        fVar.f("address_info", fVar4.b());
        f fVar5 = new f(8);
        in.swiggy.android.feature.logout.a.S(fVar5, "id", str12 == null ? "-" : str12);
        String strValueOf7 = String.valueOf(d6.doubleValue());
        if (strValueOf7 == null) {
            strValueOf7 = "-";
        }
        in.swiggy.android.feature.logout.a.S(fVar5, "lat", strValueOf7);
        String strValueOf8 = String.valueOf(d7.doubleValue());
        in.swiggy.android.feature.logout.a.S(fVar5, "lng", strValueOf8 != null ? strValueOf8 : "-");
        fVar.f("selected_address_info", fVar5.b());
        in.swiggy.android.feature.logout.a.S(fVar, "num_image", String.valueOf(i2));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                in.swiggy.android.feature.logout.a.S(fVar, (String) entry.getKey(), (String) entry.getValue());
            }
        }
        return fVar.b().toString();
    }

    public static String e(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return h.r(linkedHashMap);
    }

    public static void h(b bVar) {
        bVar.getClass();
        i(bVar, "click-receiver-chcekbox", null, null, 12);
    }

    public static void i(b bVar, String str, String str2, String str3, int i2) {
        String str4 = (i2 & 2) != 0 ? null : str2;
        String str5 = (i2 & 4) != 0 ? null : str3;
        LinkedHashMap linkedHashMapC = bVar.c();
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f27835c;
        aVar.d(aVar.s("address-form-page", str, str4, 9999, str5, linkedHashMapC));
    }

    public static void j(b bVar, String str, String str2, String str3, int i2) {
        String str4 = (i2 & 2) != 0 ? null : str2;
        String str5 = (i2 & 4) != 0 ? null : str3;
        LinkedHashMap linkedHashMapC = bVar.c();
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f27835c;
        aVar.a(aVar.s("address-form-page", str, str4, 9999, str5, linkedHashMapC));
    }

    public static String k(String str) {
        return (str == null || str.length() == 0) ? "no" : "yes";
    }

    public final LinkedHashMap c() {
        p0 p0Var = this.f27836d;
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(((AddressFormConfig) p0Var.getValue()).getExtraParams());
        linkedHashMapS.remove("screen_name");
        linkedHashMapS.put("uuid", ((AddressFormConfig) p0Var.getValue()).getUuid());
        linkedHashMapS.put("screen-source", ((AddressFormConfig) p0Var.getValue()).getSource());
        linkedHashMapS.put("is_edit", String.valueOf(((AddressFormConfig) p0Var.getValue()).isEditMode()));
        linkedHashMapS.put("is_international", String.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) this.f27834a).S()));
        return linkedHashMapS;
    }

    public final String f(i iVar) {
        boolean zBooleanValue = ((Boolean) iVar.f28033d.f87960a.getValue()).booleanValue();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f27834a;
        boolean zS = fVar.S();
        if (zBooleanValue || !zS) {
            return ((in.swiggy.address.formV2.statemanagers.common.a) iVar.f28032c.f87960a.getValue()).f27961a;
        }
        String strZ = fVar.z();
        strZ.getClass();
        return strZ;
    }

    public final void g(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        j(this, "impression-photo-api-failure", new z(linkedHashMap).toString(), "", 8);
    }
}

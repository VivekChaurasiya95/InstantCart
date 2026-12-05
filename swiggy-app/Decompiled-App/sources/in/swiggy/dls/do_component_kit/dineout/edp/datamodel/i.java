package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import defpackage.w;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82728a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f82730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f82731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f82732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f82733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.c f82734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f82735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f82736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f82737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f82738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f82739m;
    public final String n;
    public final b o;
    public final Map p;

    public i(String str, String str2, String str3, j jVar, e eVar, c cVar, d dVar, in.swiggy.dls.common_component_kit.model.c cVar2, boolean z, String str4, List list, String str5, String str6, String str7, b bVar, Map map) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        map.getClass();
        this.f82728a = str;
        this.b = str2;
        this.f82729c = str3;
        this.f82730d = jVar;
        this.f82731e = eVar;
        this.f82732f = cVar;
        this.f82733g = dVar;
        this.f82734h = cVar2;
        this.f82735i = z;
        this.f82736j = str4;
        this.f82737k = list;
        this.f82738l = str5;
        this.f82739m = str6;
        this.n = str7;
        this.o = bVar;
        this.p = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f82728a, iVar.f82728a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f82729c, iVar.f82729c) && this.f82730d.equals(iVar.f82730d) && this.f82731e.equals(iVar.f82731e) && this.f82732f.equals(iVar.f82732f) && this.f82733g.equals(iVar.f82733g) && this.f82734h.equals(iVar.f82734h) && this.f82735i == iVar.f82735i && Intrinsics.e(this.f82736j, iVar.f82736j) && Intrinsics.e(this.f82737k, iVar.f82737k) && Intrinsics.e(this.f82738l, iVar.f82738l) && Intrinsics.e(this.f82739m, iVar.f82739m) && Intrinsics.e(this.n, iVar.n) && this.o.equals(iVar.o) && Intrinsics.e(this.p, iVar.p);
    }

    public final int hashCode() {
        int iB = w.b(w.c((this.f82734h.hashCode() + ((this.f82733g.hashCode() + ((this.f82732f.hashCode() + ((this.f82731e.hashCode() + ((this.f82730d.hashCode() + w.b(w.b(this.f82728a.hashCode() * 31, 31, this.b), 31, this.f82729c)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f82735i), 31, this.f82736j);
        List list = this.f82737k;
        return androidx.activity.a.d(this.p, (this.o.hashCode() + w.b(w.b(w.b((iB + (list == null ? 0 : list.hashCode())) * 31, 31, this.f82738l), 31, this.f82739m), 31, this.n)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TicketPurchaseWidgetItemDataModel(type=", this.f82728a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f82729c);
        sbW.append(", tnc=");
        sbW.append(this.f82730d);
        sbW.append(", offerDetails=");
        sbW.append(this.f82731e);
        sbW.append(", inventoryDetails=");
        sbW.append(this.f82732f);
        sbW.append(", coupon=");
        sbW.append(this.f82733g);
        sbW.append(", cta=");
        sbW.append(this.f82734h);
        sbW.append(", isSuper=");
        androidx.compose.ui.unit.a.B(sbW, this.f82735i, ", offerId=", this.f82736j, ", tags=");
        androidx.activity.a.B(sbW, this.f82737k, ", expiryText=", this.f82738l, ", expiryTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f82739m, ", description=", this.n, ", inclusions=");
        sbW.append(this.o);
        sbW.append(", availability=");
        sbW.append(this.p);
        sbW.append(", analytics=null)");
        return sbW.toString();
    }
}

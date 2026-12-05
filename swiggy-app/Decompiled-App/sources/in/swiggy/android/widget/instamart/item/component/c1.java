package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.android.compose.screen.host.o6;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73898a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f73899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f73905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.addbutton.g f73906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.e f73907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.items.productRating.b f73908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f73909m;

    public c1(String str, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2, String str2, String str3, String str4, String str5, String str6, String str7, in.swiggy.android.dls.addbutton.g gVar, in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar3, in.swiggy.dls.im.componentkit.items.productRating.b bVar, HashMap map) {
        str.getClass();
        str6.getClass();
        this.f73898a = str;
        this.b = eVar;
        this.f73899c = eVar2;
        this.f73900d = str2;
        this.f73901e = str3;
        this.f73902f = str4;
        this.f73903g = str5;
        this.f73904h = str6;
        this.f73905i = str7;
        this.f73906j = gVar;
        this.f73907k = eVar3;
        this.f73908l = bVar;
        this.f73909m = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            c1 c1Var = (c1) obj;
            if (Intrinsics.e(this.f73898a, c1Var.f73898a) && this.b.equals(c1Var.b) && this.f73899c.equals(c1Var.f73899c) && this.f73900d.equals(c1Var.f73900d) && this.f73901e.equals(c1Var.f73901e) && this.f73902f.equals(c1Var.f73902f) && this.f73903g.equals(c1Var.f73903g) && Intrinsics.e(this.f73904h, c1Var.f73904h) && this.f73905i.equals(c1Var.f73905i) && this.f73906j.equals(c1Var.f73906j) && this.f73907k == c1Var.f73907k && Intrinsics.e(this.f73908l, c1Var.f73908l) && Intrinsics.e(this.f73909m, c1Var.f73909m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f73907k.hashCode() + ((this.f73906j.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(o6.a(o6.a(this.f73898a.hashCode() * 31, 31, this.b), 31, this.f73899c), 31, this.f73900d), 31, this.f73901e), 31, this.f73902f), 31, this.f73903g), 31, this.f73904h), 31, this.f73905i)) * 31)) * 31;
        in.swiggy.dls.im.componentkit.items.productRating.b bVar = this.f73908l;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 961;
        HashMap map = this.f73909m;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ValuePerceptionItemDataModel(title=");
        sb.append(this.f73898a);
        sb.append(", productImageData=");
        sb.append(this.b);
        sb.append(", bgImageData=");
        sb.append(this.f73899c);
        sb.append(", price=");
        sb.append(this.f73900d);
        sb.append(", strikeThroughPrice=");
        androidx.compose.ui.unit.a.z(sb, this.f73901e, ", offerHeading=", this.f73902f, ", offerSubtitle=");
        androidx.compose.ui.unit.a.z(sb, this.f73903g, ", priceIcon=", this.f73904h, ", productProportion=");
        sb.append(this.f73905i);
        sb.append(", addButtonDataModel=");
        sb.append(this.f73906j);
        sb.append(", onItemClick=");
        sb.append(this.f73907k);
        sb.append(", productRating=");
        sb.append(this.f73908l);
        sb.append(", favoriteInfo=null, metaData=");
        sb.append(this.f73909m);
        sb.append(")");
        return sb.toString();
    }
}

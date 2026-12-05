package in.swiggy.dls.componentkit.ticket.datamodels;

import defpackage.w;
import in.swiggy.android.widget_item_ticket_info.d;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82193a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f82199h;

    public a(String str, String str2, String str3, String str4, String str5, boolean z, String str6, d dVar) {
        str6.getClass();
        this.f82193a = str;
        this.b = str2;
        this.f82194c = str3;
        this.f82195d = str4;
        this.f82196e = str5;
        this.f82197f = z;
        this.f82198g = str6;
        this.f82199h = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f82193a.equals(aVar.f82193a) && this.b.equals(aVar.b) && this.f82194c.equals(aVar.f82194c) && this.f82195d.equals(aVar.f82195d) && this.f82196e.equals(aVar.f82196e) && this.f82197f == aVar.f82197f && Intrinsics.e(this.f82198g, aVar.f82198g) && this.f82199h == aVar.f82199h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82199h.hashCode() + w.b(w.c(w.b(w.b(w.b(w.b(this.f82193a.hashCode() * 31, 31, this.b), 31, this.f82194c), 31, this.f82195d), 31, this.f82196e), 31, this.f82197f), 31, this.f82198g);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestaurantInfo(restaurantName=", this.f82193a, ", rating=", this.b, ", locality=");
        androidx.compose.ui.unit.a.z(sbW, this.f82194c, ", distance=", this.f82195d, ", cuisineString=");
        androidx.compose.ui.unit.a.A(sbW, this.f82196e, ", isPromoted=", this.f82197f, ", accesibilityDescription=");
        sbW.append(this.f82198g);
        sbW.append(", onRestaurantClick=");
        sbW.append(this.f82199h);
        sbW.append(")");
        return sbW.toString();
    }
}

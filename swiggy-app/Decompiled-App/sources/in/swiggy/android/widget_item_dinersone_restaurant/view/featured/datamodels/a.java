package in.swiggy.android.widget_item_dinersone_restaurant.view.featured.datamodels;

import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.widget_item_dinersone_restaurant.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79346a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f79348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f79349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.a f79350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f79351g;

    public a(String str, String str2, String str3, Boolean bool, e eVar, in.swiggy.android.dls.a aVar, h hVar) {
        eVar.getClass();
        this.f79346a = str;
        this.b = str2;
        this.f79347c = str3;
        this.f79348d = bool;
        this.f79349e = eVar;
        this.f79350f = aVar;
        this.f79351g = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f79346a, aVar.f79346a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f79347c, aVar.f79347c) && Intrinsics.e(this.f79348d, aVar.f79348d) && Intrinsics.e(this.f79349e, aVar.f79349e) && this.f79350f.equals(aVar.f79350f) && this.f79351g == aVar.f79351g;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f79346a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f79347c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f79348d;
        return this.f79351g.hashCode() + ((this.f79350f.hashCode() + o6.a((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.f79349e)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FeaturedDineoutRXDataModel(offerTitle=", this.f79346a, ", restaurantTitle=", this.b, ", locality=");
        k.B(sbW, this.f79347c, ", isPromoted=", this.f79348d, ", imageData=");
        sbW.append(this.f79349e);
        sbW.append(", accessibility=");
        sbW.append(this.f79350f);
        sbW.append(", onClick=");
        sbW.append(this.f79351g);
        sbW.append(")");
        return sbW.toString();
    }
}

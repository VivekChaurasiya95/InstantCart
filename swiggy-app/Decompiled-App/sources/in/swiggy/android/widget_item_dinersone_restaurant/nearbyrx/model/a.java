package in.swiggy.android.widget_item_dinersone_restaurant.nearbyrx.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.c;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79311a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RatingAssetBracket f79312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f79313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f79315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f79316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f79317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f79318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f79319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f79320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e f79321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CTA f79322m;
    public final CTA n;
    public final in.swiggy.android.dls.a o;
    public final CTA p;
    public final Map q;

    public a(String str, String str2, RatingAssetBracket ratingAssetBracket, String str3, String str4, String str5, String str6, ArrayList arrayList, String str7, c cVar, boolean z, e eVar, CTA cta, CTA cta2, in.swiggy.android.dls.a aVar, CTA cta3, Map map) {
        ratingAssetBracket.getClass();
        str3.getClass();
        cVar.getClass();
        eVar.getClass();
        map.getClass();
        this.f79311a = str;
        this.b = str2;
        this.f79312c = ratingAssetBracket;
        this.f79313d = str3;
        this.f79314e = str4;
        this.f79315f = str5;
        this.f79316g = str6;
        this.f79317h = arrayList;
        this.f79318i = str7;
        this.f79319j = cVar;
        this.f79320k = z;
        this.f79321l = eVar;
        this.f79322m = cta;
        this.n = cta2;
        this.o = aVar;
        this.p = cta3;
        this.q = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f79311a, aVar.f79311a) && Intrinsics.e(this.b, aVar.b) && this.f79312c == aVar.f79312c && Intrinsics.e(this.f79313d, aVar.f79313d) && Intrinsics.e(this.f79314e, aVar.f79314e) && Intrinsics.e(this.f79315f, aVar.f79315f) && Intrinsics.e(this.f79316g, aVar.f79316g) && this.f79317h.equals(aVar.f79317h) && Intrinsics.e(this.f79318i, aVar.f79318i) && Intrinsics.e(this.f79319j, aVar.f79319j) && this.f79320k == aVar.f79320k && Intrinsics.e(this.f79321l, aVar.f79321l) && this.f79322m.equals(aVar.f79322m) && Intrinsics.e(this.n, aVar.n) && this.o.equals(aVar.o) && Intrinsics.e(this.p, aVar.p) && Intrinsics.e(this.q, aVar.q);
    }

    public final int hashCode() {
        String str = this.f79311a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iB = w.b((this.f79312c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f79313d);
        String str3 = this.f79314e;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f79315f;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f79316g;
        int iC = androidx.activity.a.c(this.f79317h, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f79318i;
        int iHashCode4 = (this.f79322m.hashCode() + o6.a(w.c((this.f79319j.hashCode() + ((iC + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31, 31, this.f79320k), 31, this.f79321l)) * 31;
        CTA cta = this.n;
        int iHashCode5 = (this.o.hashCode() + ((iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31)) * 31;
        CTA cta2 = this.p;
        return this.q.hashCode() + ((iHashCode5 + (cta2 != null ? cta2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NearbyRxCardDataModel(title=", this.f79311a, ", rating=", this.b, ", ratingAssetBracket=");
        sbW.append(this.f79312c);
        sbW.append(", cuisine=");
        sbW.append(this.f79313d);
        sbW.append(", distance=");
        androidx.compose.ui.unit.a.z(sbW, this.f79314e, ", locationInfo=", this.f79315f, ", costForTwo=");
        sbW.append(this.f79316g);
        sbW.append(", offerModelList=");
        sbW.append(this.f79317h);
        sbW.append(", offerTitle=");
        sbW.append(this.f79318i);
        sbW.append(", favouriteInfo=");
        sbW.append(this.f79319j);
        sbW.append(", isPromoted=");
        sbW.append(this.f79320k);
        sbW.append(", rxImageData=");
        sbW.append(this.f79321l);
        sbW.append(", primaryCTA=");
        sbW.append(this.f79322m);
        sbW.append(", secondaryCTA=");
        sbW.append(this.n);
        sbW.append(", accessibility=");
        sbW.append(this.o);
        sbW.append(", viewAllCTA=");
        sbW.append(this.p);
        sbW.append(", xpMetaData=");
        return a1.n(sbW, this.q, ")");
    }
}

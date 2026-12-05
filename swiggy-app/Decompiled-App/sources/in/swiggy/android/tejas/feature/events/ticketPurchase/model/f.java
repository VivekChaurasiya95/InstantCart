package in.swiggy.android.tejas.feature.events.ticketPurchase.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private final AnalyticsData analytics;

    @NotNull
    private final Map<String, String> availability;
    private final d coupon;
    private final CTA cta;

    @NotNull
    private final String description;

    @NotNull
    private final String expiryText;

    @NotNull
    private final String expiryTextColor;

    @NotNull
    private final b inclusions;
    private final c inventoryDetails;
    private final boolean isSuper;
    private final e offerDetails;

    @NotNull
    private final String offerId;

    @NotNull
    private final String subtitle;
    private final List<j> tags;

    @NotNull
    private final String title;
    private final g tnc;

    @NotNull
    private final String type;

    public f(String str, String str2, String str3, g gVar, e eVar, c cVar, d dVar, CTA cta, boolean z, String str4, ArrayList arrayList, String str5, String str6, String str7, b bVar, Map map, AnalyticsData analyticsData) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        map.getClass();
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.tnc = gVar;
        this.offerDetails = eVar;
        this.inventoryDetails = cVar;
        this.coupon = dVar;
        this.cta = cta;
        this.isSuper = z;
        this.offerId = str4;
        this.tags = arrayList;
        this.expiryText = str5;
        this.expiryTextColor = str6;
        this.description = str7;
        this.inclusions = bVar;
        this.availability = map;
        this.analytics = analyticsData;
    }

    public final Map a() {
        return this.availability;
    }

    public final d b() {
        return this.coupon;
    }

    public final CTA c() {
        return this.cta;
    }

    public final String d() {
        return this.description;
    }

    public final String e() {
        return this.expiryText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.type, fVar.type) && Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.subtitle, fVar.subtitle) && Intrinsics.e(this.tnc, fVar.tnc) && Intrinsics.e(this.offerDetails, fVar.offerDetails) && Intrinsics.e(this.inventoryDetails, fVar.inventoryDetails) && Intrinsics.e(this.coupon, fVar.coupon) && Intrinsics.e(this.cta, fVar.cta) && this.isSuper == fVar.isSuper && Intrinsics.e(this.offerId, fVar.offerId) && Intrinsics.e(this.tags, fVar.tags) && Intrinsics.e(this.expiryText, fVar.expiryText) && Intrinsics.e(this.expiryTextColor, fVar.expiryTextColor) && Intrinsics.e(this.description, fVar.description) && Intrinsics.e(this.inclusions, fVar.inclusions) && Intrinsics.e(this.availability, fVar.availability) && Intrinsics.e(this.analytics, fVar.analytics);
    }

    public final String f() {
        return this.expiryTextColor;
    }

    public final b g() {
        return this.inclusions;
    }

    public final c h() {
        return this.inventoryDetails;
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.type.hashCode() * 31, 31, this.title), 31, this.subtitle);
        g gVar = this.tnc;
        int iHashCode = (iB + (gVar == null ? 0 : gVar.hashCode())) * 31;
        e eVar = this.offerDetails;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        c cVar = this.inventoryDetails;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        d dVar = this.coupon;
        int iHashCode4 = (iHashCode3 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        CTA cta = this.cta;
        int iB2 = w.b(w.c((iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.isSuper), 31, this.offerId);
        List<j> list = this.tags;
        int iD = androidx.activity.a.d(this.availability, (this.inclusions.hashCode() + w.b(w.b(w.b((iB2 + (list == null ? 0 : list.hashCode())) * 31, 31, this.expiryText), 31, this.expiryTextColor), 31, this.description)) * 31, 31);
        AnalyticsData analyticsData = this.analytics;
        return iD + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    public final e i() {
        return this.offerDetails;
    }

    public final String j() {
        return this.offerId;
    }

    public final String k() {
        return this.subtitle;
    }

    public final List l() {
        return this.tags;
    }

    public final String m() {
        return this.title;
    }

    public final g n() {
        return this.tnc;
    }

    public final String o() {
        return this.type;
    }

    public final boolean p() {
        return this.isSuper;
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.title;
        String str3 = this.subtitle;
        g gVar = this.tnc;
        e eVar = this.offerDetails;
        c cVar = this.inventoryDetails;
        d dVar = this.coupon;
        CTA cta = this.cta;
        boolean z = this.isSuper;
        String str4 = this.offerId;
        List<j> list = this.tags;
        String str5 = this.expiryText;
        String str6 = this.expiryTextColor;
        String str7 = this.description;
        b bVar = this.inclusions;
        Map<String, String> map = this.availability;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sbW = w.w("OfferInfoV2(type=", str, ", title=", str2, ", subtitle=");
        sbW.append(str3);
        sbW.append(", tnc=");
        sbW.append(gVar);
        sbW.append(", offerDetails=");
        sbW.append(eVar);
        sbW.append(", inventoryDetails=");
        sbW.append(cVar);
        sbW.append(", coupon=");
        sbW.append(dVar);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", isSuper=");
        androidx.compose.ui.unit.a.B(sbW, z, ", offerId=", str4, ", tags=");
        androidx.activity.a.B(sbW, list, ", expiryText=", str5, ", expiryTextColor=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", description=", str7, ", inclusions=");
        sbW.append(bVar);
        sbW.append(", availability=");
        sbW.append(map);
        sbW.append(", analytics=");
        return x0.m(sbW, analyticsData, ")");
    }
}

package in.swiggy.android.imCart.data;

import defpackage.w;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f52249a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.models.discount.e f52250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f52251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f52255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OfferToastInfo f52256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f52257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CartSyncSource f52258k;

    public e(List list, boolean z, in.swiggy.android.imCart.models.discount.e eVar, Map map, String str, String str2, String str3, Integer num, OfferToastInfo offerToastInfo, List list2, CartSyncSource cartSyncSource, int i2) {
        eVar = (i2 & 4) != 0 ? null : eVar;
        map = (i2 & 8) != 0 ? null : map;
        str = (i2 & 16) != 0 ? "INSTANT" : str;
        str2 = (i2 & 32) != 0 ? null : str2;
        str3 = (i2 & 64) != 0 ? null : str3;
        num = (i2 & 128) != 0 ? null : num;
        offerToastInfo = (i2 & 256) != 0 ? null : offerToastInfo;
        list2 = (i2 & 512) != 0 ? null : list2;
        cartSyncSource = (i2 & 1024) != 0 ? null : cartSyncSource;
        list.getClass();
        this.f52249a = list;
        this.b = z;
        this.f52250c = eVar;
        this.f52251d = map;
        this.f52252e = str;
        this.f52253f = str2;
        this.f52254g = str3;
        this.f52255h = num;
        this.f52256i = offerToastInfo;
        this.f52257j = list2;
        this.f52258k = cartSyncSource;
    }

    public final String a() {
        return this.f52254g;
    }

    public final String b() {
        return this.f52252e;
    }

    public final boolean c() {
        return this.b;
    }

    public final OfferToastInfo d() {
        return this.f52256i;
    }

    public final List e() {
        return this.f52249a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f52249a, eVar.f52249a) && this.b == eVar.b && Intrinsics.e(this.f52250c, eVar.f52250c) && Intrinsics.e(this.f52251d, eVar.f52251d) && this.f52252e.equals(eVar.f52252e) && Intrinsics.e(this.f52253f, eVar.f52253f) && Intrinsics.e(this.f52254g, eVar.f52254g) && Intrinsics.e(this.f52255h, eVar.f52255h) && Intrinsics.e(this.f52256i, eVar.f52256i) && Intrinsics.e(this.f52257j, eVar.f52257j) && this.f52258k == eVar.f52258k;
    }

    public final List f() {
        return this.f52257j;
    }

    public final CartSyncSource g() {
        return this.f52258k;
    }

    public final in.swiggy.android.imCart.models.discount.e h() {
        return this.f52250c;
    }

    public final int hashCode() {
        int iC = w.c(this.f52249a.hashCode() * 31, 31, this.b);
        in.swiggy.android.imCart.models.discount.e eVar = this.f52250c;
        int iHashCode = (iC + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Map map = this.f52251d;
        int iB = w.b((iHashCode + (map == null ? 0 : map.hashCode())) * 31, 31, this.f52252e);
        String str = this.f52253f;
        int iHashCode2 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f52254g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f52255h;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        OfferToastInfo offerToastInfo = this.f52256i;
        int iHashCode5 = (iHashCode4 + (offerToastInfo == null ? 0 : offerToastInfo.hashCode())) * 31;
        List list = this.f52257j;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        CartSyncSource cartSyncSource = this.f52258k;
        return iHashCode6 + (cartSyncSource != null ? cartSyncSource.hashCode() : 0);
    }

    public final String i() {
        return this.f52253f;
    }

    public final Integer j() {
        return this.f52255h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(ops=");
        sb.append(this.f52249a);
        sb.append(", maxSaverUnlocked=");
        sb.append(this.b);
        sb.append(", stealDealOffer=");
        sb.append(this.f52250c);
        sb.append(", bxGyOffers=");
        sb.append(this.f52251d);
        sb.append(", deliveryType=");
        androidx.compose.ui.unit.a.z(sb, this.f52252e, ", subscriptionPlanId=", this.f52253f, ", couponCode=");
        androidx.activity.a.y(this.f52255h, this.f52254g, ", totalItemCount=", ", offerToastInfo=", sb);
        sb.append(this.f52256i);
        sb.append(", preSelectedSpins=");
        sb.append(this.f52257j);
        sb.append(", source=");
        sb.append(this.f52258k);
        sb.append(")");
        return sb.toString();
    }
}

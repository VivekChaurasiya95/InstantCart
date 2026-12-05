package in.swiggy.android.imCart.data.network;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.imCart.data.i;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f52308a;
    public final in.swiggy.dls.im.componentkit.croutons.cart.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.models.discount.d f52309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CouponLessCroutonData f52310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.imCart.models.discount.e f52312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f52313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OfferToastInfo f52314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f52315i;

    public /* synthetic */ h(i iVar, in.swiggy.dls.im.componentkit.croutons.cart.a aVar, in.swiggy.android.imCart.models.discount.d dVar, CouponLessCroutonData couponLessCroutonData, boolean z, LinkedHashMap linkedHashMap, List list, int i2) {
        this((i2 & 1) != 0 ? null : iVar, (i2 & 2) != 0 ? null : aVar, (i2 & 4) != 0 ? null : dVar, (i2 & 8) != 0 ? null : couponLessCroutonData, (i2 & 16) != 0 ? false : z, null, (i2 & 64) != 0 ? null : linkedHashMap, null, (i2 & 256) != 0 ? null : list);
    }

    public final Map a() {
        return this.f52313g;
    }

    public final i b() {
        return this.f52308a;
    }

    public final CouponLessCroutonData c() {
        return this.f52310d;
    }

    public final in.swiggy.android.imCart.models.discount.d d() {
        return this.f52309c;
    }

    public final in.swiggy.dls.im.componentkit.croutons.cart.a e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f52308a, hVar.f52308a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f52309c, hVar.f52309c) && Intrinsics.e(this.f52310d, hVar.f52310d) && this.f52311e == hVar.f52311e && Intrinsics.e(this.f52312f, hVar.f52312f) && Intrinsics.e(this.f52313g, hVar.f52313g) && Intrinsics.e(this.f52314h, hVar.f52314h) && Intrinsics.e(this.f52315i, hVar.f52315i);
    }

    public final boolean f() {
        return this.f52311e;
    }

    public final OfferToastInfo g() {
        return this.f52314h;
    }

    public final List h() {
        return this.f52315i;
    }

    public final int hashCode() {
        i iVar = this.f52308a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.imCart.models.discount.d dVar = this.f52309c;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.f52404a.hashCode())) * 31;
        CouponLessCroutonData couponLessCroutonData = this.f52310d;
        int iC = w.c((iHashCode3 + (couponLessCroutonData == null ? 0 : couponLessCroutonData.hashCode())) * 31, 31, this.f52311e);
        in.swiggy.android.imCart.models.discount.e eVar = this.f52312f;
        int iHashCode4 = (iC + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Map map = this.f52313g;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        OfferToastInfo offerToastInfo = this.f52314h;
        int iHashCode6 = (iHashCode5 + (offerToastInfo == null ? 0 : offerToastInfo.hashCode())) * 31;
        List list = this.f52315i;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final in.swiggy.android.imCart.models.discount.e i() {
        return this.f52312f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteInstamartCart(cartData=");
        sb.append(this.f52308a);
        sb.append(", croutonOffers=");
        sb.append(this.b);
        sb.append(", couponLessOffers=");
        sb.append(this.f52309c);
        sb.append(", couponLessCroutonData=");
        sb.append(this.f52310d);
        sb.append(", maxSaverUnlocked=");
        sb.append(this.f52311e);
        sb.append(", stealDealOffer=");
        sb.append(this.f52312f);
        sb.append(", bxGyOffers=");
        sb.append(this.f52313g);
        sb.append(", offerToastInfo=");
        sb.append(this.f52314h);
        sb.append(", preSelectedSpins=");
        return a1.m(sb, this.f52315i, ")");
    }

    public h(i iVar, in.swiggy.dls.im.componentkit.croutons.cart.a aVar, in.swiggy.android.imCart.models.discount.d dVar, CouponLessCroutonData couponLessCroutonData, boolean z, in.swiggy.android.imCart.models.discount.e eVar, Map map, OfferToastInfo offerToastInfo, List list) {
        this.f52308a = iVar;
        this.b = aVar;
        this.f52309c = dVar;
        this.f52310d = couponLessCroutonData;
        this.f52311e = z;
        this.f52312f = eVar;
        this.f52313g = map;
        this.f52314h = offerToastInfo;
        this.f52315i = list;
    }
}

package in.swiggy.android.imCart.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import defpackage.w;
import in.swiggy.android.instamart_base.product.AdditionalInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();
    public static final Lazy[] q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52273a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Variation f52274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f52275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GiftBagType f52277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f52279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f52280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f52281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f52282k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AdditionalInfo f52283l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f52284m;
    public final QuantityThresholdHalfCard n;
    public final String o;
    public final List p;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        q = new Lazy[]{null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.food.pmm.g(26)), null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.food.pmm.g(27))};
    }

    public l(int i2, String str, int i3, Variation variation, boolean z, String str2, GiftBagType giftBagType, String str3, String str4, int i4, String str5, String str6, AdditionalInfo additionalInfo, String str7, QuantityThresholdHalfCard quantityThresholdHalfCard, String str8, List list) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, j.f52272a.getDescriptor());
            throw null;
        }
        this.f52273a = str;
        this.b = i3;
        this.f52274c = variation;
        this.f52275d = z;
        this.f52276e = str2;
        if ((i2 & 32) == 0) {
            this.f52277f = null;
        } else {
            this.f52277f = giftBagType;
        }
        if ((i2 & 64) == 0) {
            this.f52278g = null;
        } else {
            this.f52278g = str3;
        }
        if ((i2 & 128) == 0) {
            this.f52279h = null;
        } else {
            this.f52279h = str4;
        }
        if ((i2 & 256) == 0) {
            this.f52280i = 0;
        } else {
            this.f52280i = i4;
        }
        if ((i2 & 512) == 0) {
            this.f52281j = null;
        } else {
            this.f52281j = str5;
        }
        if ((i2 & 1024) == 0) {
            this.f52282k = null;
        } else {
            this.f52282k = str6;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f52283l = null;
        } else {
            this.f52283l = additionalInfo;
        }
        if ((i2 & 4096) == 0) {
            this.f52284m = null;
        } else {
            this.f52284m = str7;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = quantityThresholdHalfCard;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str8;
        }
        this.p = (i2 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? EmptyList.f87280a : list;
    }

    public static l a(l lVar, int i2, Variation variation, GiftBagType giftBagType, String str, int i3, AdditionalInfo additionalInfo, String str2, QuantityThresholdHalfCard quantityThresholdHalfCard, String str3, List list, int i4) {
        String str4 = lVar.f52273a;
        int i5 = (i4 & 2) != 0 ? lVar.b : i2;
        Variation variation2 = (i4 & 4) != 0 ? lVar.f52274c : variation;
        boolean z = lVar.f52275d;
        int i6 = i5;
        Variation variation3 = variation2;
        String str5 = lVar.f52276e;
        GiftBagType giftBagType2 = (i4 & 32) != 0 ? lVar.f52277f : giftBagType;
        String str6 = (i4 & 64) != 0 ? lVar.f52278g : str;
        String str7 = lVar.f52279h;
        int i7 = (i4 & 256) != 0 ? lVar.f52280i : i3;
        String str8 = lVar.f52281j;
        GiftBagType giftBagType3 = giftBagType2;
        String str9 = str6;
        int i8 = i7;
        String str10 = lVar.f52282k;
        AdditionalInfo additionalInfo2 = (i4 & Barcode.FORMAT_PDF417) != 0 ? lVar.f52283l : additionalInfo;
        String str11 = (i4 & 4096) != 0 ? lVar.f52284m : str2;
        QuantityThresholdHalfCard quantityThresholdHalfCard2 = (i4 & 8192) != 0 ? lVar.n : quantityThresholdHalfCard;
        String str12 = (i4 & 16384) != 0 ? lVar.o : str3;
        List list2 = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? lVar.p : list;
        lVar.getClass();
        str4.getClass();
        variation3.getClass();
        str5.getClass();
        list2.getClass();
        return new l(str4, i6, variation3, z, str5, giftBagType3, str9, str7, i8, str8, str10, additionalInfo2, str11, quantityThresholdHalfCard2, str12, list2);
    }

    public final boolean b() {
        return this.f52275d;
    }

    public final GiftBagType c() {
        return this.f52277f;
    }

    public final String d() {
        return this.f52278g;
    }

    public final String e() {
        return this.f52273a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f52273a, lVar.f52273a) && this.b == lVar.b && Intrinsics.e(this.f52274c, lVar.f52274c) && this.f52275d == lVar.f52275d && Intrinsics.e(this.f52276e, lVar.f52276e) && this.f52277f == lVar.f52277f && Intrinsics.e(this.f52278g, lVar.f52278g) && Intrinsics.e(this.f52279h, lVar.f52279h) && this.f52280i == lVar.f52280i && Intrinsics.e(this.f52281j, lVar.f52281j) && Intrinsics.e(this.f52282k, lVar.f52282k) && Intrinsics.e(this.f52283l, lVar.f52283l) && Intrinsics.e(this.f52284m, lVar.f52284m) && Intrinsics.e(this.n, lVar.n) && Intrinsics.e(this.o, lVar.o) && Intrinsics.e(this.p, lVar.p);
    }

    public final int f() {
        return this.b;
    }

    public final QuantityThresholdHalfCard g() {
        return this.n;
    }

    public final String h() {
        return this.f52276e;
    }

    public final int hashCode() {
        int iB = w.b(w.c((this.f52274c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f52273a.hashCode() * 31, 31)) * 31, 31, this.f52275d), 31, this.f52276e);
        GiftBagType giftBagType = this.f52277f;
        int iHashCode = (iB + (giftBagType == null ? 0 : giftBagType.hashCode())) * 31;
        String str = this.f52278g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f52279h;
        int iB2 = androidx.camera.camera2.internal.l.b(this.f52280i, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f52281j;
        int iHashCode3 = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f52282k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AdditionalInfo additionalInfo = this.f52283l;
        int iHashCode5 = (iHashCode4 + (additionalInfo == null ? 0 : additionalInfo.hashCode())) * 31;
        String str5 = this.f52284m;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        QuantityThresholdHalfCard quantityThresholdHalfCard = this.n;
        int iHashCode7 = (iHashCode6 + (quantityThresholdHalfCard == null ? 0 : quantityThresholdHalfCard.hashCode())) * 31;
        String str6 = this.o;
        return this.p.hashCode() + ((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final Variation i() {
        return this.f52274c;
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "InstamartCartItem(productId=", this.f52273a, ", quantity=", ", variantData=");
        sbR.append(this.f52274c);
        sbR.append(", freebie=");
        sbR.append(this.f52275d);
        sbR.append(", storeId=");
        sbR.append(this.f52276e);
        sbR.append(", giftBagType=");
        sbR.append(this.f52277f);
        sbR.append(", itemType=");
        androidx.compose.ui.unit.a.z(sbR, this.f52278g, ", unavailableErrorMsg=", this.f52279h, ", itemTotalCost=");
        androidx.compose.ui.unit.a.x(sbR, this.f52280i, ", parentProductId=", this.f52281j, ", flashSaleItemSubText=");
        sbR.append(this.f52282k);
        sbR.append(", reviewCartItemBanner=");
        sbR.append(this.f52283l);
        sbR.append(", adTrackingId=");
        sbR.append(this.f52284m);
        sbR.append(", quantityThresholdHalfCard=");
        sbR.append(this.n);
        sbR.append(", freebieType=");
        return com.swiggy.gandalf.widgets.v2.h.q(sbR, this.o, ", recipientDetails=", this.p, ")");
    }

    public l(String str, int i2, Variation variation, boolean z, String str2, GiftBagType giftBagType, String str3, String str4, int i3, String str5, String str6, AdditionalInfo additionalInfo, String str7, QuantityThresholdHalfCard quantityThresholdHalfCard, String str8, List list) {
        str.getClass();
        variation.getClass();
        str2.getClass();
        list.getClass();
        this.f52273a = str;
        this.b = i2;
        this.f52274c = variation;
        this.f52275d = z;
        this.f52276e = str2;
        this.f52277f = giftBagType;
        this.f52278g = str3;
        this.f52279h = str4;
        this.f52280i = i3;
        this.f52281j = str5;
        this.f52282k = str6;
        this.f52283l = additionalInfo;
        this.f52284m = str7;
        this.n = quantityThresholdHalfCard;
        this.o = str8;
        this.p = list;
    }

    public l(String str, int i2, Variation variation, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i3) {
        this(str, i2, variation, z, str2, null, str3, (i3 & 128) != 0 ? null : str4, 0, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? null : str6, null, (i3 & 4096) != 0 ? null : str7, null, null, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? EmptyList.f87280a : list);
    }
}

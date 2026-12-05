package in.swiggy.android.imCart.data;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();
    public static final Lazy[] o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f52260a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f52263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f52264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f52266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f52267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Boolean f52268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f52269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Boolean f52270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f52271m;
    public final List n;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        o = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.food.pmm.g(23)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.food.pmm.g(24)), null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.food.pmm.g(25))};
    }

    public i(int i2, List list, List list2, String str, String str2, Boolean bool, String str3, String str4, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num, List list3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, g.f52259a.getDescriptor());
            throw null;
        }
        this.f52260a = list;
        this.b = list2;
        if ((i2 & 4) == 0) {
            this.f52261c = null;
        } else {
            this.f52261c = str;
        }
        if ((i2 & 8) == 0) {
            this.f52262d = null;
        } else {
            this.f52262d = str2;
        }
        if ((i2 & 16) == 0) {
            this.f52263e = null;
        } else {
            this.f52263e = bool;
        }
        if ((i2 & 32) == 0) {
            this.f52264f = null;
        } else {
            this.f52264f = str3;
        }
        if ((i2 & 64) == 0) {
            this.f52265g = null;
        } else {
            this.f52265g = str4;
        }
        if ((i2 & 128) == 0) {
            this.f52266h = null;
        } else {
            this.f52266h = str5;
        }
        if ((i2 & 256) == 0) {
            this.f52267i = null;
        } else {
            this.f52267i = bool2;
        }
        if ((i2 & 512) == 0) {
            this.f52268j = null;
        } else {
            this.f52268j = bool3;
        }
        if ((i2 & 1024) == 0) {
            this.f52269k = null;
        } else {
            this.f52269k = bool4;
        }
        this.f52270l = (i2 & Barcode.FORMAT_PDF417) == 0 ? Boolean.FALSE : bool5;
        if ((i2 & 4096) == 0) {
            this.f52271m = null;
        } else {
            this.f52271m = num;
        }
        this.n = (i2 & 8192) == 0 ? EmptyList.f87280a : list3;
    }

    public static i a(i iVar, List list, String str, int i2) {
        List list2 = iVar.f52260a;
        List list3 = (i2 & 2) != 0 ? iVar.b : list;
        String str2 = iVar.f52261c;
        String str3 = iVar.f52262d;
        Boolean bool = iVar.f52263e;
        String str4 = (i2 & 32) != 0 ? iVar.f52264f : str;
        String str5 = iVar.f52265g;
        String str6 = iVar.f52266h;
        Boolean bool2 = iVar.f52267i;
        Boolean bool3 = iVar.f52268j;
        Boolean bool4 = iVar.f52269k;
        Boolean bool5 = iVar.f52270l;
        Integer num = iVar.f52271m;
        List list4 = iVar.n;
        list2.getClass();
        list3.getClass();
        list4.getClass();
        return new i(list2, list3, str2, str3, bool, str4, str5, str6, bool2, bool3, bool4, bool5, num, list4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f52260a, iVar.f52260a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f52261c, iVar.f52261c) && Intrinsics.e(this.f52262d, iVar.f52262d) && Intrinsics.e(this.f52263e, iVar.f52263e) && Intrinsics.e(this.f52264f, iVar.f52264f) && Intrinsics.e(this.f52265g, iVar.f52265g) && Intrinsics.e(this.f52266h, iVar.f52266h) && Intrinsics.e(this.f52267i, iVar.f52267i) && Intrinsics.e(this.f52268j, iVar.f52268j) && Intrinsics.e(this.f52269k, iVar.f52269k) && Intrinsics.e(this.f52270l, iVar.f52270l) && Intrinsics.e(this.f52271m, iVar.f52271m) && Intrinsics.e(this.n, iVar.n);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(this.f52260a.hashCode() * 31, 31, this.b);
        String str = this.f52261c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f52262d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f52263e;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.f52264f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f52265g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f52266h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.f52267i;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f52268j;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f52269k;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.f52270l;
        int iHashCode10 = (iHashCode9 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num = this.f52271m;
        return this.n.hashCode() + ((iHashCode10 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f52260a, this.b, "InstamartCartData(storeInfo=", ", items=", ", couponCode=");
        androidx.compose.ui.unit.a.z(sbN, this.f52261c, ", subscriptionPlanId=", this.f52262d, ", contactlessDelivery=");
        com.appsflyer.internal.k.A(sbN, this.f52263e, ", preferredAddressId=", this.f52264f, ", deliveryType=");
        androidx.compose.ui.unit.a.z(sbN, this.f52265g, ", preferredSlotId=", this.f52266h, ", ageConsentProvided=");
        a1.z(sbN, this.f52267i, ", reusablePackaging=", this.f52268j, ", useGiftBagPackaging=");
        a1.z(sbN, this.f52269k, ", msUnlocked=", this.f52270l, ", totalItemCount=");
        sbN.append(this.f52271m);
        sbN.append(", removedSlashedDealSpins=");
        sbN.append(this.n);
        sbN.append(")");
        return sbN.toString();
    }

    public i(List list, List list2, String str, String str2, Boolean bool, String str3, String str4, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f52260a = list;
        this.b = list2;
        this.f52261c = str;
        this.f52262d = str2;
        this.f52263e = bool;
        this.f52264f = str3;
        this.f52265g = str4;
        this.f52266h = str5;
        this.f52267i = bool2;
        this.f52268j = bool3;
        this.f52269k = bool4;
        this.f52270l = bool5;
        this.f52271m = num;
        this.n = list3;
    }

    public i(List list, List list2, String str, String str2, Boolean bool, String str3, String str4, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num, List list3, int i2) {
        this(list, list2, str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : bool, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : bool2, (i2 & 512) != 0 ? null : bool3, (i2 & 1024) != 0 ? null : bool4, (i2 & Barcode.FORMAT_PDF417) != 0 ? Boolean.FALSE : bool5, (i2 & 4096) != 0 ? null : num, (i2 & 8192) != 0 ? EmptyList.f87280a : list3);
    }
}

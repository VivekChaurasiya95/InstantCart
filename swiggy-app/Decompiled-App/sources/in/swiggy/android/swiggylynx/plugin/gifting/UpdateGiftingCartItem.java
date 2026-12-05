package in.swiggy.android.swiggylynx.plugin.gifting;

import com.appsflyer.internal.k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.tejas.oldapi.models.cart.c;
import in.swiggy.android.tejas.oldapi.models.cart.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class UpdateGiftingCartItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65339a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f65340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f65341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f65342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f65343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f65344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.tejas.oldapi.models.cart.detip.b f65345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f65346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Double f65347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Double f65348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f65349l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f65350m;
    public final Integer n;
    public final String o;
    public final Map p;
    public final Boolean q;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/gifting/UpdateGiftingCartItem;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return UpdateGiftingCartItem$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        r = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(20)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(21)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(22)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(23)), null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(24)), null};
    }

    public /* synthetic */ UpdateGiftingCartItem(int i2, String str, String str2, c cVar, List list, List list2, List list3, ArrayList arrayList, in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar, e eVar, Double d2, Double d3, String str3, String str4, Integer num, String str5, Map map, Boolean bool) {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if ((i2 & 1) == 0) {
            this.f65339a = "";
        } else {
            this.f65339a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65340c = new c(0);
        } else {
            this.f65340c = cVar;
        }
        if ((i2 & 8) == 0) {
            this.f65341d = new ArrayList();
        } else {
            this.f65341d = list;
        }
        if ((i2 & 16) == 0) {
            this.f65342e = new ArrayList();
        } else {
            this.f65342e = list2;
        }
        if ((i2 & 32) == 0) {
            this.f65343f = new ArrayList();
        } else {
            this.f65343f = list3;
        }
        if ((i2 & 64) == 0) {
            this.f65344g = new ArrayList();
        } else {
            this.f65344g = arrayList;
        }
        if ((i2 & 128) == 0) {
            this.f65345h = null;
        } else {
            this.f65345h = bVar;
        }
        if ((i2 & 256) == 0) {
            this.f65346i = new e();
        } else {
            this.f65346i = eVar;
        }
        if ((i2 & 512) == 0) {
            this.f65347j = dValueOf;
        } else {
            this.f65347j = d2;
        }
        if ((i2 & 1024) == 0) {
            this.f65348k = dValueOf;
        } else {
            this.f65348k = d3;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65349l = "";
        } else {
            this.f65349l = str3;
        }
        if ((i2 & 4096) == 0) {
            this.f65350m = "";
        } else {
            this.f65350m = str4;
        }
        this.n = (i2 & 8192) == 0 ? 0 : num;
        this.o = (i2 & 16384) == 0 ? "GIFTING" : str5;
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = map;
        }
        this.q = (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? Boolean.FALSE : bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateGiftingCartItem)) {
            return false;
        }
        UpdateGiftingCartItem updateGiftingCartItem = (UpdateGiftingCartItem) obj;
        return Intrinsics.e(this.f65339a, updateGiftingCartItem.f65339a) && Intrinsics.e(this.b, updateGiftingCartItem.b) && Intrinsics.e(this.f65340c, updateGiftingCartItem.f65340c) && Intrinsics.e(this.f65341d, updateGiftingCartItem.f65341d) && Intrinsics.e(this.f65342e, updateGiftingCartItem.f65342e) && Intrinsics.e(this.f65343f, updateGiftingCartItem.f65343f) && Intrinsics.e(this.f65344g, updateGiftingCartItem.f65344g) && Intrinsics.e(this.f65345h, updateGiftingCartItem.f65345h) && Intrinsics.e(this.f65346i, updateGiftingCartItem.f65346i) && Intrinsics.e(this.f65347j, updateGiftingCartItem.f65347j) && Intrinsics.e(this.f65348k, updateGiftingCartItem.f65348k) && Intrinsics.e(this.f65349l, updateGiftingCartItem.f65349l) && Intrinsics.e(this.f65350m, updateGiftingCartItem.f65350m) && Intrinsics.e(this.n, updateGiftingCartItem.n) && Intrinsics.e(this.o, updateGiftingCartItem.o) && Intrinsics.e(this.p, updateGiftingCartItem.p) && Intrinsics.e(this.q, updateGiftingCartItem.q);
    }

    public final int hashCode() {
        String str = this.f65339a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        c cVar = this.f65340c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        List list = this.f65341d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f65342e;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.f65343f;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ArrayList arrayList = this.f65344g;
        int iHashCode7 = (iHashCode6 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar = this.f65345h;
        int iHashCode8 = (iHashCode7 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        e eVar = this.f65346i;
        int iHashCode9 = (iHashCode8 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Double d2 = this.f65347j;
        int iHashCode10 = (iHashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f65348k;
        int iHashCode11 = (iHashCode10 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str3 = this.f65349l;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65350m;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.n;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map map = this.p;
        int iHashCode16 = (iHashCode15 + (map == null ? 0 : map.hashCode())) * 31;
        Boolean bool = this.q;
        return iHashCode16 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("UpdateGiftingCartItem(addressId=", this.f65339a, ", restaurantId=", this.b, ", cartJourneyCtx=");
        sbW.append(this.f65340c);
        sbW.append(", foodCartItems=");
        sbW.append(this.f65341d);
        sbW.append(", imCartItems=");
        com.google.android.gms.internal.ads.a.y(sbW, this.f65342e, ", subscriptionItems=", this.f65343f, ", couponCodes=");
        sbW.append(this.f65344g);
        sbW.append(", tipDetails=");
        sbW.append(this.f65345h);
        sbW.append(", cartLatLong=");
        sbW.append(this.f65346i);
        sbW.append(", userLiveLat=");
        sbW.append(this.f65347j);
        sbW.append(", userLiveLng=");
        sbW.append(this.f65348k);
        sbW.append(", orderComment=");
        sbW.append(this.f65349l);
        sbW.append(", cutleryComments=");
        androidx.activity.a.y(this.n, this.f65350m, ", sld=", ", cartType=", sbW);
        sbW.append(this.o);
        sbW.append(", cartSavedPreferences=");
        sbW.append(this.p);
        sbW.append(", useGiftBagPackaging=");
        return k.j(sbW, this.q, ")");
    }
}

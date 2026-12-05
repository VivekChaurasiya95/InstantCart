package in.swiggy.android.swiggylynx.plugin.dash.instamart;

import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartGetLocalCartPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final Lazy[] n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f65193a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f65196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f65200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final NudgeComms f65201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f65202k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f65203l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Boolean f65204m;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dash/instamart/InstamartGetLocalCartPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return InstamartGetLocalCartPayload$$serializer.INSTANCE;
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        n = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(17)), null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new a(18)), null, null, null, null};
    }

    public /* synthetic */ InstamartGetLocalCartPayload(int i2, List list, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, List list2, NudgeComms nudgeComms, Boolean bool2, String str7, Boolean bool3) {
        if (2 != (i2 & 2)) {
            a2.b(i2, 2, InstamartGetLocalCartPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f65193a = null;
        } else {
            this.f65193a = list;
        }
        this.b = str;
        if ((i2 & 4) == 0) {
            this.f65194c = null;
        } else {
            this.f65194c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f65195d = null;
        } else {
            this.f65195d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f65196e = null;
        } else {
            this.f65196e = bool;
        }
        if ((i2 & 32) == 0) {
            this.f65197f = null;
        } else {
            this.f65197f = str4;
        }
        if ((i2 & 64) == 0) {
            this.f65198g = null;
        } else {
            this.f65198g = str5;
        }
        if ((i2 & 128) == 0) {
            this.f65199h = null;
        } else {
            this.f65199h = str6;
        }
        if ((i2 & 256) == 0) {
            this.f65200i = null;
        } else {
            this.f65200i = list2;
        }
        if ((i2 & 512) == 0) {
            this.f65201j = null;
        } else {
            this.f65201j = nudgeComms;
        }
        if ((i2 & 1024) == 0) {
            this.f65202k = null;
        } else {
            this.f65202k = bool2;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65203l = null;
        } else {
            this.f65203l = str7;
        }
        if ((i2 & 4096) == 0) {
            this.f65204m = null;
        } else {
            this.f65204m = bool3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstamartGetLocalCartPayload)) {
            return false;
        }
        InstamartGetLocalCartPayload instamartGetLocalCartPayload = (InstamartGetLocalCartPayload) obj;
        return Intrinsics.e(this.f65193a, instamartGetLocalCartPayload.f65193a) && Intrinsics.e(this.b, instamartGetLocalCartPayload.b) && Intrinsics.e(this.f65194c, instamartGetLocalCartPayload.f65194c) && Intrinsics.e(this.f65195d, instamartGetLocalCartPayload.f65195d) && Intrinsics.e(this.f65196e, instamartGetLocalCartPayload.f65196e) && Intrinsics.e(this.f65197f, instamartGetLocalCartPayload.f65197f) && Intrinsics.e(this.f65198g, instamartGetLocalCartPayload.f65198g) && Intrinsics.e(this.f65199h, instamartGetLocalCartPayload.f65199h) && Intrinsics.e(this.f65200i, instamartGetLocalCartPayload.f65200i) && Intrinsics.e(this.f65201j, instamartGetLocalCartPayload.f65201j) && Intrinsics.e(this.f65202k, instamartGetLocalCartPayload.f65202k) && Intrinsics.e(this.f65203l, instamartGetLocalCartPayload.f65203l) && Intrinsics.e(this.f65204m, instamartGetLocalCartPayload.f65204m);
    }

    public final int hashCode() {
        List list = this.f65193a;
        int iB = w.b((list == null ? 0 : list.hashCode()) * 31, 31, this.b);
        String str = this.f65194c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65195d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f65196e;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.f65197f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65198g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65199h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List list2 = this.f65200i;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        NudgeComms nudgeComms = this.f65201j;
        int iHashCode8 = (iHashCode7 + (nudgeComms == null ? 0 : nudgeComms.hashCode())) * 31;
        Boolean bool2 = this.f65202k;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.f65203l;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool3 = this.f65204m;
        return iHashCode10 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("InstamartGetLocalCartPayload(items=", ", storeId=", this.b, this.f65193a, ", couponCode=");
        androidx.compose.ui.unit.a.z(sbK, this.f65194c, ", subscriptionPlanId=", this.f65195d, ", contactlessDelivery=");
        k.A(sbK, this.f65196e, ", preferredAddressId=", this.f65197f, ", deliveryType=");
        androidx.compose.ui.unit.a.z(sbK, this.f65198g, ", preferredSlotId=", this.f65199h, ", storesInfo=");
        sbK.append(this.f65200i);
        sbK.append(", nudgeComms=");
        sbK.append(this.f65201j);
        sbK.append(", msUnlocked=");
        k.A(sbK, this.f65202k, ", unavailableErrorMsg=", this.f65203l, ", incognitoCart=");
        return k.j(sbK, this.f65204m, ")");
    }

    public InstamartGetLocalCartPayload(List list, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, ArrayList arrayList, NudgeComms nudgeComms, Boolean bool2, Boolean bool3, int i2) {
        list = (i2 & 1) != 0 ? null : list;
        str2 = (i2 & 4) != 0 ? null : str2;
        str3 = (i2 & 8) != 0 ? null : str3;
        bool = (i2 & 16) != 0 ? null : bool;
        str4 = (i2 & 32) != 0 ? null : str4;
        str6 = (i2 & 128) != 0 ? null : str6;
        arrayList = (i2 & 256) != 0 ? null : arrayList;
        nudgeComms = (i2 & 512) != 0 ? null : nudgeComms;
        bool2 = (i2 & 1024) != 0 ? null : bool2;
        bool3 = (i2 & 4096) != 0 ? null : bool3;
        str.getClass();
        this.f65193a = list;
        this.b = str;
        this.f65194c = str2;
        this.f65195d = str3;
        this.f65196e = bool;
        this.f65197f = str4;
        this.f65198g = str5;
        this.f65199h = str6;
        this.f65200i = arrayList;
        this.f65201j = nudgeComms;
        this.f65202k = bool2;
        this.f65203l = null;
        this.f65204m = bool3;
    }
}

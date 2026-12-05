package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/InstamartDiscoveryLandingEntity;", "Landroid/os/Parcelable;", "Companion", "in/swiggy/android/compose/screen/host/w4", "in/swiggy/android/compose/screen/host/x4", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class InstamartDiscoveryLandingEntity implements Parcelable {
    public static final Lazy[] u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33939a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f33946i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f33947j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f33948k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f33949l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f33950m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final Map r;
    public final Map s;
    public final List t;

    @NotNull
    public static final x4 Companion = new x4();

    @NotNull
    public static final Parcelable.Creator<InstamartDiscoveryLandingEntity> CREATOR = new a(9);

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        u = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(4)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(5)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(6))};
    }

    public InstamartDiscoveryLandingEntity(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Map map, Map map2, List list) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, w4.f35823a.getDescriptor());
            throw null;
        }
        this.f33939a = str;
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f33940c = null;
        } else {
            this.f33940c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f33941d = null;
        } else {
            this.f33941d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f33942e = null;
        } else {
            this.f33942e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f33943f = null;
        } else {
            this.f33943f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f33944g = null;
        } else {
            this.f33944g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f33945h = "store-menu-items-instamart";
        } else {
            this.f33945h = str8;
        }
        if ((i2 & 256) == 0) {
            this.f33946i = null;
        } else {
            this.f33946i = str9;
        }
        if ((i2 & 512) == 0) {
            this.f33947j = null;
        } else {
            this.f33947j = str10;
        }
        if ((i2 & 1024) == 0) {
            this.f33948k = null;
        } else {
            this.f33948k = str11;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f33949l = null;
        } else {
            this.f33949l = str12;
        }
        if ((i2 & 4096) == 0) {
            this.f33950m = null;
        } else {
            this.f33950m = str13;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str14;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str15;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = str16;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = str17;
        }
        this.r = (131072 & i2) == 0 ? kotlin.collections.p0.c() : map;
        this.s = (262144 & i2) == 0 ? kotlin.collections.p0.c() : map2;
        this.t = (i2 & 524288) == 0 ? EmptyList.f87280a : list;
    }

    public static InstamartDiscoveryLandingEntity a(InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity, String str, String str2, LinkedHashMap linkedHashMap, ArrayList arrayList, int i2) {
        String str3 = instamartDiscoveryLandingEntity.f33939a;
        String str4 = (i2 & 2) != 0 ? instamartDiscoveryLandingEntity.b : "";
        String str5 = (i2 & 4) != 0 ? instamartDiscoveryLandingEntity.f33940c : null;
        String str6 = (i2 & 8) != 0 ? instamartDiscoveryLandingEntity.f33941d : null;
        String str7 = (i2 & 16) != 0 ? instamartDiscoveryLandingEntity.f33942e : str;
        String str8 = instamartDiscoveryLandingEntity.f33943f;
        String str9 = str4;
        String str10 = str5;
        String str11 = str6;
        String str12 = str7;
        String str13 = instamartDiscoveryLandingEntity.f33944g;
        String str14 = (i2 & 128) != 0 ? instamartDiscoveryLandingEntity.f33945h : str2;
        String str15 = instamartDiscoveryLandingEntity.f33946i;
        String str16 = str14;
        String str17 = instamartDiscoveryLandingEntity.f33947j;
        String str18 = instamartDiscoveryLandingEntity.f33948k;
        String str19 = instamartDiscoveryLandingEntity.f33949l;
        String str20 = instamartDiscoveryLandingEntity.f33950m;
        String str21 = instamartDiscoveryLandingEntity.n;
        String str22 = instamartDiscoveryLandingEntity.o;
        String str23 = instamartDiscoveryLandingEntity.p;
        String str24 = instamartDiscoveryLandingEntity.q;
        Map map = (i2 & 131072) != 0 ? instamartDiscoveryLandingEntity.r : linkedHashMap;
        Map map2 = instamartDiscoveryLandingEntity.s;
        List list = (i2 & 524288) != 0 ? instamartDiscoveryLandingEntity.t : arrayList;
        instamartDiscoveryLandingEntity.getClass();
        str3.getClass();
        str9.getClass();
        str16.getClass();
        map.getClass();
        map2.getClass();
        list.getClass();
        return new InstamartDiscoveryLandingEntity(str3, str9, str10, str11, str12, str8, str13, str16, str15, str17, str18, str19, str20, str21, str22, str23, str24, map, map2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InstamartDiscoveryLandingEntity)) {
            return false;
        }
        InstamartDiscoveryLandingEntity instamartDiscoveryLandingEntity = (InstamartDiscoveryLandingEntity) obj;
        return Intrinsics.e(this.f33939a, instamartDiscoveryLandingEntity.f33939a) && Intrinsics.e(this.b, instamartDiscoveryLandingEntity.b) && Intrinsics.e(this.f33940c, instamartDiscoveryLandingEntity.f33940c) && Intrinsics.e(this.f33941d, instamartDiscoveryLandingEntity.f33941d) && Intrinsics.e(this.f33942e, instamartDiscoveryLandingEntity.f33942e) && Intrinsics.e(this.f33943f, instamartDiscoveryLandingEntity.f33943f) && Intrinsics.e(this.f33944g, instamartDiscoveryLandingEntity.f33944g) && Intrinsics.e(this.f33945h, instamartDiscoveryLandingEntity.f33945h) && Intrinsics.e(this.f33946i, instamartDiscoveryLandingEntity.f33946i) && Intrinsics.e(this.f33947j, instamartDiscoveryLandingEntity.f33947j) && Intrinsics.e(this.f33948k, instamartDiscoveryLandingEntity.f33948k) && Intrinsics.e(this.f33949l, instamartDiscoveryLandingEntity.f33949l) && Intrinsics.e(this.f33950m, instamartDiscoveryLandingEntity.f33950m) && Intrinsics.e(this.n, instamartDiscoveryLandingEntity.n) && Intrinsics.e(this.o, instamartDiscoveryLandingEntity.o) && Intrinsics.e(this.p, instamartDiscoveryLandingEntity.p) && Intrinsics.e(this.q, instamartDiscoveryLandingEntity.q) && Intrinsics.e(this.r, instamartDiscoveryLandingEntity.r) && Intrinsics.e(this.s, instamartDiscoveryLandingEntity.s) && Intrinsics.e(this.t, instamartDiscoveryLandingEntity.t);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f33939a.hashCode() * 31, 31, this.b);
        String str = this.f33940c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33941d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33942e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f33943f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f33944g;
        int iB2 = defpackage.w.b((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f33945h);
        String str6 = this.f33946i;
        int iHashCode5 = (iB2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f33947j;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f33948k;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f33949l;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f33950m;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.n;
        int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.o;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.p;
        int iHashCode12 = (iHashCode11 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.q;
        return this.t.hashCode() + androidx.activity.a.d(this.s, androidx.activity.a.d(this.r, (iHashCode12 + (str14 != null ? str14.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("InstamartDiscoveryLandingEntity(deeplink=", this.f33939a, ", collectionId=", this.b, ", storeId=");
        androidx.compose.ui.unit.a.z(sbW, this.f33940c, ", secondaryStoreId=", this.f33941d, ", customerPage=");
        androidx.compose.ui.unit.a.z(sbW, this.f33942e, ", layoutId=", this.f33943f, ", pageType=");
        androidx.compose.ui.unit.a.z(sbW, this.f33944g, ", screenName=", this.f33945h, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f33946i, ", tags=", this.f33947j, ", subPage=");
        androidx.compose.ui.unit.a.z(sbW, this.f33948k, ", sourcePage=", this.f33949l, ", entryId=");
        androidx.compose.ui.unit.a.z(sbW, this.f33950m, ", entryName=", this.n, ", entryContext=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", verticalPosition=", this.p, ", horizontalPosition=");
        sbW.append(this.q);
        sbW.append(", extraQueryParams=");
        sbW.append(this.r);
        sbW.append(", queryParameters=");
        sbW.append(this.s);
        sbW.append(", parentData=");
        sbW.append(this.t);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f33939a);
        parcel.writeString(this.b);
        parcel.writeString(this.f33940c);
        parcel.writeString(this.f33941d);
        parcel.writeString(this.f33942e);
        parcel.writeString(this.f33943f);
        parcel.writeString(this.f33944g);
        parcel.writeString(this.f33945h);
        parcel.writeString(this.f33946i);
        parcel.writeString(this.f33947j);
        parcel.writeString(this.f33948k);
        parcel.writeString(this.f33949l);
        parcel.writeString(this.f33950m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        Map map = this.r;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
        Map map2 = this.s;
        parcel.writeInt(map2.size());
        for (Map.Entry entry2 : map2.entrySet()) {
            parcel.writeString((String) entry2.getKey());
            parcel.writeString((String) entry2.getValue());
        }
        Iterator itR = com.swiggy.assure.v1.x0.r(this.t, parcel);
        while (itR.hasNext()) {
            Map map3 = (Map) itR.next();
            parcel.writeInt(map3.size());
            for (Map.Entry entry3 : map3.entrySet()) {
                parcel.writeString((String) entry3.getKey());
                parcel.writeString((String) entry3.getValue());
            }
        }
    }

    public InstamartDiscoveryLandingEntity(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Map map, Map map2, List list) {
        str.getClass();
        str2.getClass();
        str8.getClass();
        list.getClass();
        this.f33939a = str;
        this.b = str2;
        this.f33940c = str3;
        this.f33941d = str4;
        this.f33942e = str5;
        this.f33943f = str6;
        this.f33944g = str7;
        this.f33945h = str8;
        this.f33946i = str9;
        this.f33947j = str10;
        this.f33948k = str11;
        this.f33949l = str12;
        this.f33950m = str13;
        this.n = str14;
        this.o = str15;
        this.p = str16;
        this.q = str17;
        this.r = map;
        this.s = map2;
        this.t = list;
    }
}

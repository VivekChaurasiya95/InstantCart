package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/LandingCollectionRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/p6", "in/swiggy/android/compose/screen/host/q6", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class LandingCollectionRoute implements ComposeHostRoute {
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final boolean E;
    public final String F;
    public final boolean G;
    public final String H;
    public final Long I;
    public final Long J;
    public final Long K;
    public final String L;
    public final String M;
    public final String N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34039a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f34045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f34046i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f34047j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f34048k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f34049l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f34050m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    @NotNull
    public static final q6 Companion = new q6();

    @NotNull
    public static final Parcelable.Creator<LandingCollectionRoute> CREATOR = new a(13);

    public /* synthetic */ LandingCollectionRoute(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4, String str7, String str8, boolean z5, String str9, String str10, String str11, boolean z6, boolean z7, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z8, String str24, boolean z9, String str25, Long l2, Long l3, Long l4, String str26, String str27, String str28) {
        if ((i2 & 1) == 0) {
            this.f34039a = null;
        } else {
            this.f34039a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f34040c = null;
        } else {
            this.f34040c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f34041d = null;
        } else {
            this.f34041d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f34042e = null;
        } else {
            this.f34042e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f34043f = null;
        } else {
            this.f34043f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f34044g = false;
        } else {
            this.f34044g = z;
        }
        if ((i2 & 128) == 0) {
            this.f34045h = false;
        } else {
            this.f34045h = z2;
        }
        if ((i2 & 256) == 0) {
            this.f34046i = false;
        } else {
            this.f34046i = z3;
        }
        if ((i2 & 512) == 0) {
            this.f34047j = false;
        } else {
            this.f34047j = z4;
        }
        if ((i2 & 1024) == 0) {
            this.f34048k = null;
        } else {
            this.f34048k = str7;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f34049l = null;
        } else {
            this.f34049l = str8;
        }
        if ((i2 & 4096) == 0) {
            this.f34050m = false;
        } else {
            this.f34050m = z5;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str9;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str10;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = str11;
        }
        if ((65536 & i2) == 0) {
            this.q = false;
        } else {
            this.q = z6;
        }
        if ((131072 & i2) == 0) {
            this.r = false;
        } else {
            this.r = z7;
        }
        if ((262144 & i2) == 0) {
            this.s = null;
        } else {
            this.s = str12;
        }
        if ((524288 & i2) == 0) {
            this.t = null;
        } else {
            this.t = str13;
        }
        if ((1048576 & i2) == 0) {
            this.u = null;
        } else {
            this.u = str14;
        }
        if ((2097152 & i2) == 0) {
            this.v = null;
        } else {
            this.v = str15;
        }
        if ((4194304 & i2) == 0) {
            this.w = null;
        } else {
            this.w = str16;
        }
        if ((8388608 & i2) == 0) {
            this.x = null;
        } else {
            this.x = str17;
        }
        if ((16777216 & i2) == 0) {
            this.y = null;
        } else {
            this.y = str18;
        }
        if ((33554432 & i2) == 0) {
            this.z = null;
        } else {
            this.z = str19;
        }
        if ((67108864 & i2) == 0) {
            this.A = null;
        } else {
            this.A = str20;
        }
        if ((134217728 & i2) == 0) {
            this.B = null;
        } else {
            this.B = str21;
        }
        if ((268435456 & i2) == 0) {
            this.C = null;
        } else {
            this.C = str22;
        }
        if ((536870912 & i2) == 0) {
            this.D = null;
        } else {
            this.D = str23;
        }
        this.E = (1073741824 & i2) == 0 ? true : z8;
        if ((i2 & Integer.MIN_VALUE) == 0) {
            this.F = null;
        } else {
            this.F = str24;
        }
        if ((i3 & 1) == 0) {
            this.G = false;
        } else {
            this.G = z9;
        }
        if ((i3 & 2) == 0) {
            this.H = null;
        } else {
            this.H = str25;
        }
        if ((i3 & 4) == 0) {
            this.I = null;
        } else {
            this.I = l2;
        }
        if ((i3 & 8) == 0) {
            this.J = null;
        } else {
            this.J = l3;
        }
        if ((i3 & 16) == 0) {
            this.K = null;
        } else {
            this.K = l4;
        }
        if ((i3 & 32) == 0) {
            this.L = null;
        } else {
            this.L = str26;
        }
        if ((i3 & 64) == 0) {
            this.M = null;
        } else {
            this.M = str27;
        }
        this.N = (i3 & 128) == 0 ? androidx.compose.ui.unit.a.g() : str28;
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF33965g() {
        return this.N;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LandingCollectionRoute)) {
            return false;
        }
        LandingCollectionRoute landingCollectionRoute = (LandingCollectionRoute) obj;
        return Intrinsics.e(this.f34039a, landingCollectionRoute.f34039a) && Intrinsics.e(this.b, landingCollectionRoute.b) && Intrinsics.e(this.f34040c, landingCollectionRoute.f34040c) && Intrinsics.e(this.f34041d, landingCollectionRoute.f34041d) && Intrinsics.e(this.f34042e, landingCollectionRoute.f34042e) && Intrinsics.e(this.f34043f, landingCollectionRoute.f34043f) && this.f34044g == landingCollectionRoute.f34044g && this.f34045h == landingCollectionRoute.f34045h && this.f34046i == landingCollectionRoute.f34046i && this.f34047j == landingCollectionRoute.f34047j && Intrinsics.e(this.f34048k, landingCollectionRoute.f34048k) && Intrinsics.e(this.f34049l, landingCollectionRoute.f34049l) && this.f34050m == landingCollectionRoute.f34050m && Intrinsics.e(this.n, landingCollectionRoute.n) && Intrinsics.e(this.o, landingCollectionRoute.o) && Intrinsics.e(this.p, landingCollectionRoute.p) && this.q == landingCollectionRoute.q && this.r == landingCollectionRoute.r && Intrinsics.e(this.s, landingCollectionRoute.s) && Intrinsics.e(this.t, landingCollectionRoute.t) && Intrinsics.e(this.u, landingCollectionRoute.u) && Intrinsics.e(this.v, landingCollectionRoute.v) && Intrinsics.e(this.w, landingCollectionRoute.w) && Intrinsics.e(this.x, landingCollectionRoute.x) && Intrinsics.e(this.y, landingCollectionRoute.y) && Intrinsics.e(this.z, landingCollectionRoute.z) && Intrinsics.e(this.A, landingCollectionRoute.A) && Intrinsics.e(this.B, landingCollectionRoute.B) && Intrinsics.e(this.C, landingCollectionRoute.C) && Intrinsics.e(this.D, landingCollectionRoute.D) && this.E == landingCollectionRoute.E && Intrinsics.e(this.F, landingCollectionRoute.F) && this.G == landingCollectionRoute.G && Intrinsics.e(this.H, landingCollectionRoute.H) && Intrinsics.e(this.I, landingCollectionRoute.I) && Intrinsics.e(this.J, landingCollectionRoute.J) && Intrinsics.e(this.K, landingCollectionRoute.K) && Intrinsics.e(this.L, landingCollectionRoute.L) && Intrinsics.e(this.M, landingCollectionRoute.M) && Intrinsics.e(this.N, landingCollectionRoute.N);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getF33964f() {
        return this.M;
    }

    public final int hashCode() {
        String str = this.f34039a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34040c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34041d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f34042e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f34043f;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c(defpackage.w.c((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.f34044g), 31, this.f34045h), 31, this.f34046i), 31, this.f34047j);
        String str7 = this.f34048k;
        int iHashCode6 = (iC + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f34049l;
        int iC2 = defpackage.w.c((iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.f34050m);
        String str9 = this.n;
        int iHashCode7 = (iC2 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.o;
        int iHashCode8 = (iHashCode7 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.p;
        int iC3 = defpackage.w.c(defpackage.w.c((iHashCode8 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.q), 31, this.r);
        String str12 = this.s;
        int iHashCode9 = (iC3 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.t;
        int iHashCode10 = (iHashCode9 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.u;
        int iHashCode11 = (iHashCode10 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.v;
        int iHashCode12 = (iHashCode11 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.w;
        int iHashCode13 = (iHashCode12 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.x;
        int iHashCode14 = (iHashCode13 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.y;
        int iHashCode15 = (iHashCode14 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.z;
        int iHashCode16 = (iHashCode15 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.A;
        int iHashCode17 = (iHashCode16 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.B;
        int iHashCode18 = (iHashCode17 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.C;
        int iHashCode19 = (iHashCode18 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.D;
        int iC4 = defpackage.w.c((iHashCode19 + (str23 == null ? 0 : str23.hashCode())) * 31, 31, this.E);
        String str24 = this.F;
        int iC5 = defpackage.w.c((iC4 + (str24 == null ? 0 : str24.hashCode())) * 31, 31, this.G);
        String str25 = this.H;
        int iHashCode20 = (iC5 + (str25 == null ? 0 : str25.hashCode())) * 31;
        Long l2 = this.I;
        int iHashCode21 = (iHashCode20 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.J;
        int iHashCode22 = (iHashCode21 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.K;
        int iHashCode23 = (iHashCode22 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str26 = this.L;
        int iHashCode24 = (iHashCode23 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.M;
        return this.N.hashCode() + ((iHashCode24 + (str27 != null ? str27.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        String str2 = this.N;
        str2.getClass();
        return new LandingCollectionRoute(this.f34039a, this.b, this.f34040c, this.f34041d, this.f34042e, this.f34043f, this.f34044g, this.f34045h, this.f34046i, this.f34047j, this.f34048k, this.f34049l, this.f34050m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, str, str2);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("LandingCollectionRoute(showLocation=", this.f34039a, ", pageType=", this.b, ", headerTitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f34040c, ", sourcePage=", this.f34041d, ", collectionName=");
        androidx.compose.ui.unit.a.z(sbW, this.f34042e, ", collectionId=", this.f34043f, ", isCollectionDeeplink=");
        com.airbnb.lottie.compose.a.A(sbW, this.f34044g, ", isLandingPage=", this.f34045h, ", isFavourites=");
        com.airbnb.lottie.compose.a.A(sbW, this.f34046i, ", isHidden=", this.f34047j, ", collectionLayout=");
        androidx.compose.ui.unit.a.z(sbW, this.f34048k, ", theme=", this.f34049l, ", launchedFromDeeplinkActivity=");
        androidx.compose.ui.unit.a.B(sbW, this.f34050m, ", launchSource=", this.n, ", sourceWidgetType=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", sourceBannerId=", this.p, ", isLaunchedFromHome=");
        com.airbnb.lottie.compose.a.A(sbW, this.q, ", showAsRootController=", this.r, ", dineoutRedirectionDeeplink=");
        androidx.compose.ui.unit.a.z(sbW, this.s, ", isHalfCardOpen=", this.t, ", viewType=");
        androidx.compose.ui.unit.a.z(sbW, this.u, ", landingDeeplinkTags=", this.v, ", restId=");
        androidx.compose.ui.unit.a.z(sbW, this.w, ", menuItemId=", this.x, ", menuScrollIdentifierId=");
        androidx.compose.ui.unit.a.z(sbW, this.y, ", deliveryDate=", this.z, ", swiggyOnePlanPurchasePageBgColor=");
        androidx.compose.ui.unit.a.z(sbW, this.A, ", blId=", this.B, ", aan=");
        androidx.compose.ui.unit.a.z(sbW, this.C, ", category=", this.D, ", showChrome=");
        androidx.compose.ui.unit.a.B(sbW, this.E, ", deeplink=", this.F, ", disableScreenshot=");
        androidx.compose.ui.unit.a.B(sbW, this.G, ", flow=", this.H, ", flowStartTime=");
        sbW.append(this.I);
        sbW.append(", flowEndTime=");
        sbW.append(this.J);
        sbW.append(", flowOffsetTime=");
        sbW.append(this.K);
        sbW.append(", cartScope=");
        sbW.append(this.L);
        sbW.append(", requestId=");
        return androidx.camera.camera2.internal.l.w(sbW, this.M, ", contentKey=", this.N, ")");
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getL() {
        return this.L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34039a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34040c);
        parcel.writeString(this.f34041d);
        parcel.writeString(this.f34042e);
        parcel.writeString(this.f34043f);
        parcel.writeInt(this.f34044g ? 1 : 0);
        parcel.writeInt(this.f34045h ? 1 : 0);
        parcel.writeInt(this.f34046i ? 1 : 0);
        parcel.writeInt(this.f34047j ? 1 : 0);
        parcel.writeString(this.f34048k);
        parcel.writeString(this.f34049l);
        parcel.writeInt(this.f34050m ? 1 : 0);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeInt(this.q ? 1 : 0);
        parcel.writeInt(this.r ? 1 : 0);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeInt(this.E ? 1 : 0);
        parcel.writeString(this.F);
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeString(this.H);
        Long l2 = this.I;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        Long l3 = this.J;
        if (l3 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l3);
        }
        Long l4 = this.K;
        if (l4 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l4);
        }
        parcel.writeString(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
    }

    public /* synthetic */ LandingCollectionRoute(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, String str7, String str8, boolean z4, String str9, String str10, String str11, boolean z5, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z6, String str24, boolean z7, String str25, Long l2, Long l3, Long l4, String str26, int i2) {
        this(str, str2, str3, str4, str5, str6, (i2 & 64) != 0 ? false : z, (i2 & 128) == 0, (i2 & 256) != 0 ? false : z2, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? null : str7, str8, z4, str9, str10, str11, false, z5, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, z6, str24, z7, str25, l2, l3, l4, str26, null, androidx.compose.ui.unit.a.g());
    }

    public LandingCollectionRoute(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4, String str7, String str8, boolean z5, String str9, String str10, String str11, boolean z6, boolean z7, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, boolean z8, String str24, boolean z9, String str25, Long l2, Long l3, Long l4, String str26, String str27, String str28) {
        str28.getClass();
        this.f34039a = str;
        this.b = str2;
        this.f34040c = str3;
        this.f34041d = str4;
        this.f34042e = str5;
        this.f34043f = str6;
        this.f34044g = z;
        this.f34045h = z2;
        this.f34046i = z3;
        this.f34047j = z4;
        this.f34048k = str7;
        this.f34049l = str8;
        this.f34050m = z5;
        this.n = str9;
        this.o = str10;
        this.p = str11;
        this.q = z6;
        this.r = z7;
        this.s = str12;
        this.t = str13;
        this.u = str14;
        this.v = str15;
        this.w = str16;
        this.x = str17;
        this.y = str18;
        this.z = str19;
        this.A = str20;
        this.B = str21;
        this.C = str22;
        this.D = str23;
        this.E = z8;
        this.F = str24;
        this.G = z9;
        this.H = str25;
        this.I = l2;
        this.J = l3;
        this.K = l4;
        this.L = str26;
        this.M = str27;
        this.N = str28;
    }
}

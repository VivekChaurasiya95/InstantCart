package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/compose/screen/host/MenuRoute;", "Lin/swiggy/android/compose/screen/host/ComposeHostRoute;", "Companion", "in/swiggy/android/compose/screen/host/kf", "in/swiggy/android/compose/screen/host/lf", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class MenuRoute implements ComposeHostRoute {
    public static final Lazy[] g1;
    public final Long A;
    public final String A0;
    public final Long B;
    public final Long C;
    public final String C0;
    public final Long D;
    public final Long E;
    public final String F;
    public final String G;
    public final String H;
    public final List I;
    public final boolean J;
    public final Boolean K;
    public final boolean L;
    public final String M;
    public final int N;
    public final String O;
    public final Map P;
    public final boolean Q;
    public final boolean R;
    public final String S;
    public final String T;
    public final String U;
    public final String V;
    public final Long W;
    public final boolean X;
    public final String Y;
    public final String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34496a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34497c;
    public final String c0;
    public final String c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34499e;
    public final String e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f34504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f34505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f34506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f34507m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean p0;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final List x;
    public final String y;
    public final Long z;

    @NotNull
    public static final lf Companion = new lf();

    @NotNull
    public static final Parcelable.Creator<MenuRoute> CREATOR = new a(14);

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        g1 = new Lazy[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(20)), null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(21)), null, null, null, null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new r1(22)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }

    public MenuRoute(int i2, int i3, String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, List list, String str23, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str24, String str25, String str26, List list2, boolean z2, Boolean bool, boolean z3, String str27, int i4, String str28, Map map, boolean z4, boolean z5, String str29, String str30, String str31, String str32, Long l8, boolean z6, String str33, String str34, String str35, boolean z7, String str36, String str37, String str38, String str39) {
        if ((i2 & 1) == 0) {
            this.f34496a = null;
        } else {
            this.f34496a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f34497c = null;
        } else {
            this.f34497c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f34498d = null;
        } else {
            this.f34498d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f34499e = false;
        } else {
            this.f34499e = z;
        }
        if ((i2 & 32) == 0) {
            this.f34500f = null;
        } else {
            this.f34500f = str5;
        }
        if ((i2 & 64) == 0) {
            this.f34501g = null;
        } else {
            this.f34501g = str6;
        }
        if ((i2 & 128) == 0) {
            this.f34502h = null;
        } else {
            this.f34502h = str7;
        }
        if ((i2 & 256) == 0) {
            this.f34503i = null;
        } else {
            this.f34503i = str8;
        }
        if ((i2 & 512) == 0) {
            this.f34504j = null;
        } else {
            this.f34504j = str9;
        }
        if ((i2 & 1024) == 0) {
            this.f34505k = null;
        } else {
            this.f34505k = str10;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f34506l = null;
        } else {
            this.f34506l = str11;
        }
        if ((i2 & 4096) == 0) {
            this.f34507m = null;
        } else {
            this.f34507m = str12;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str13;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str14;
        }
        if ((i2 & MessageValidator.MAX_MESSAGE_LEN) == 0) {
            this.p = null;
        } else {
            this.p = str15;
        }
        if ((i2 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
            this.q = null;
        } else {
            this.q = str16;
        }
        if ((i2 & 131072) == 0) {
            this.r = null;
        } else {
            this.r = str17;
        }
        if ((i2 & 262144) == 0) {
            this.s = null;
        } else {
            this.s = str18;
        }
        if ((i2 & 524288) == 0) {
            this.t = null;
        } else {
            this.t = str19;
        }
        if ((i2 & 1048576) == 0) {
            this.u = null;
        } else {
            this.u = str20;
        }
        if ((i2 & 2097152) == 0) {
            this.v = null;
        } else {
            this.v = str21;
        }
        if ((i2 & 4194304) == 0) {
            this.w = null;
        } else {
            this.w = str22;
        }
        this.x = (i2 & 8388608) == 0 ? EmptyList.f87280a : list;
        if ((i2 & 16777216) == 0) {
            this.y = null;
        } else {
            this.y = str23;
        }
        if ((i2 & 33554432) == 0) {
            this.z = null;
        } else {
            this.z = l2;
        }
        if ((67108864 & i2) == 0) {
            this.A = null;
        } else {
            this.A = l3;
        }
        if ((134217728 & i2) == 0) {
            this.B = null;
        } else {
            this.B = l4;
        }
        if ((268435456 & i2) == 0) {
            this.C = null;
        } else {
            this.C = l5;
        }
        if ((536870912 & i2) == 0) {
            this.D = null;
        } else {
            this.D = l6;
        }
        if ((1073741824 & i2) == 0) {
            this.E = null;
        } else {
            this.E = l7;
        }
        if ((i2 & Integer.MIN_VALUE) == 0) {
            this.F = null;
        } else {
            this.F = str24;
        }
        if ((i3 & 1) == 0) {
            this.G = null;
        } else {
            this.G = str25;
        }
        if ((i3 & 2) == 0) {
            this.H = null;
        } else {
            this.H = str26;
        }
        this.I = (i3 & 4) == 0 ? EmptyList.f87280a : list2;
        if ((i3 & 8) == 0) {
            this.J = false;
        } else {
            this.J = z2;
        }
        if ((i3 & 16) == 0) {
            this.K = null;
        } else {
            this.K = bool;
        }
        if ((i3 & 32) == 0) {
            this.L = false;
        } else {
            this.L = z3;
        }
        if ((i3 & 64) == 0) {
            this.M = null;
        } else {
            this.M = str27;
        }
        if ((i3 & 128) == 0) {
            this.N = 0;
        } else {
            this.N = i4;
        }
        if ((i3 & 256) == 0) {
            this.O = null;
        } else {
            this.O = str28;
        }
        this.P = (i3 & 512) == 0 ? kotlin.collections.p0.c() : map;
        if ((i3 & 1024) == 0) {
            this.Q = false;
        } else {
            this.Q = z4;
        }
        if ((i3 & Barcode.FORMAT_PDF417) == 0) {
            this.R = false;
        } else {
            this.R = z5;
        }
        if ((i3 & 4096) == 0) {
            this.S = null;
        } else {
            this.S = str29;
        }
        if ((i3 & 8192) == 0) {
            this.T = null;
        } else {
            this.T = str30;
        }
        if ((i3 & 16384) == 0) {
            this.U = null;
        } else {
            this.U = str31;
        }
        if ((i3 & MessageValidator.MAX_MESSAGE_LEN) == 0) {
            this.V = null;
        } else {
            this.V = str32;
        }
        if ((i3 & Streams.DEFAULT_BUFFER_SIZE) == 0) {
            this.W = null;
        } else {
            this.W = l8;
        }
        this.X = (i3 & 131072) == 0 ? true : z6;
        if ((i3 & 262144) == 0) {
            this.Y = null;
        } else {
            this.Y = str33;
        }
        if ((i3 & 524288) == 0) {
            this.Z = null;
        } else {
            this.Z = str34;
        }
        if ((i3 & 1048576) == 0) {
            this.c0 = null;
        } else {
            this.c0 = str35;
        }
        if ((i3 & 2097152) == 0) {
            this.p0 = false;
        } else {
            this.p0 = z7;
        }
        if ((i3 & 4194304) == 0) {
            this.A0 = null;
        } else {
            this.A0 = str36;
        }
        this.C0 = (i3 & 8388608) == 0 ? androidx.compose.ui.unit.a.g() : str37;
        this.c1 = (i3 & 16777216) == 0 ? androidx.compose.ui.unit.a.g() : str38;
        if ((i3 & 33554432) == 0) {
            this.e1 = null;
        } else {
            this.e1 = str39;
        }
    }

    public static MenuRoute a(MenuRoute menuRoute, String str, String str2, String str3, int i2) {
        String str4 = menuRoute.f34496a;
        String str5 = menuRoute.b;
        String str6 = menuRoute.f34497c;
        String str7 = menuRoute.f34498d;
        boolean z = menuRoute.f34499e;
        String str8 = menuRoute.f34500f;
        String str9 = menuRoute.f34501g;
        String str10 = menuRoute.f34502h;
        String str11 = menuRoute.f34503i;
        String str12 = menuRoute.f34504j;
        String str13 = menuRoute.f34505k;
        String str14 = menuRoute.f34506l;
        String str15 = menuRoute.f34507m;
        String str16 = menuRoute.n;
        String str17 = menuRoute.o;
        String str18 = menuRoute.p;
        String str19 = menuRoute.q;
        String str20 = menuRoute.r;
        String str21 = menuRoute.s;
        String str22 = menuRoute.t;
        String str23 = menuRoute.u;
        String str24 = menuRoute.v;
        String str25 = menuRoute.w;
        List list = menuRoute.x;
        String str26 = menuRoute.y;
        Long l2 = menuRoute.z;
        Long l3 = menuRoute.A;
        Long l4 = menuRoute.B;
        Long l5 = menuRoute.C;
        Long l6 = menuRoute.D;
        Long l7 = menuRoute.E;
        String str27 = menuRoute.F;
        String str28 = menuRoute.G;
        String str29 = menuRoute.H;
        List list2 = menuRoute.I;
        boolean z2 = menuRoute.J;
        Boolean bool = menuRoute.K;
        boolean z3 = menuRoute.L;
        String str30 = menuRoute.M;
        int i3 = menuRoute.N;
        String str31 = menuRoute.O;
        Map map = menuRoute.P;
        boolean z4 = menuRoute.Q;
        boolean z5 = menuRoute.R;
        String str32 = menuRoute.S;
        String str33 = menuRoute.T;
        String str34 = menuRoute.U;
        String str35 = menuRoute.V;
        Long l8 = menuRoute.W;
        boolean z6 = menuRoute.X;
        String str36 = menuRoute.Y;
        String str37 = menuRoute.Z;
        String str38 = menuRoute.c0;
        boolean z7 = menuRoute.p0;
        String str39 = (i2 & 4194304) != 0 ? menuRoute.A0 : str;
        String str40 = (i2 & 8388608) != 0 ? menuRoute.C0 : str2;
        String str41 = menuRoute.c1;
        String str42 = (i2 & 33554432) != 0 ? menuRoute.e1 : str3;
        list.getClass();
        list2.getClass();
        map.getClass();
        str40.getClass();
        str41.getClass();
        return new MenuRoute(str4, str5, str6, str7, z, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, list, str26, l2, l3, l4, l5, l6, l7, str27, str28, str29, list2, z2, bool, z3, str30, i3, str31, map, z4, z5, str32, str33, str34, str35, l8, z6, str36, str37, str38, z7, str39, str40, str41, str42);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final String getF33952c() {
        return this.C0;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getU() {
        return this.u;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getY() {
        return this.y;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getE1() {
        return this.e1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuRoute)) {
            return false;
        }
        MenuRoute menuRoute = (MenuRoute) obj;
        return Intrinsics.e(this.f34496a, menuRoute.f34496a) && Intrinsics.e(this.b, menuRoute.b) && Intrinsics.e(this.f34497c, menuRoute.f34497c) && Intrinsics.e(this.f34498d, menuRoute.f34498d) && this.f34499e == menuRoute.f34499e && Intrinsics.e(this.f34500f, menuRoute.f34500f) && Intrinsics.e(this.f34501g, menuRoute.f34501g) && Intrinsics.e(this.f34502h, menuRoute.f34502h) && Intrinsics.e(this.f34503i, menuRoute.f34503i) && Intrinsics.e(this.f34504j, menuRoute.f34504j) && Intrinsics.e(this.f34505k, menuRoute.f34505k) && Intrinsics.e(this.f34506l, menuRoute.f34506l) && Intrinsics.e(this.f34507m, menuRoute.f34507m) && Intrinsics.e(this.n, menuRoute.n) && Intrinsics.e(this.o, menuRoute.o) && Intrinsics.e(this.p, menuRoute.p) && Intrinsics.e(this.q, menuRoute.q) && Intrinsics.e(this.r, menuRoute.r) && Intrinsics.e(this.s, menuRoute.s) && Intrinsics.e(this.t, menuRoute.t) && Intrinsics.e(this.u, menuRoute.u) && Intrinsics.e(this.v, menuRoute.v) && Intrinsics.e(this.w, menuRoute.w) && Intrinsics.e(this.x, menuRoute.x) && Intrinsics.e(this.y, menuRoute.y) && Intrinsics.e(this.z, menuRoute.z) && Intrinsics.e(this.A, menuRoute.A) && Intrinsics.e(this.B, menuRoute.B) && Intrinsics.e(this.C, menuRoute.C) && Intrinsics.e(this.D, menuRoute.D) && Intrinsics.e(this.E, menuRoute.E) && Intrinsics.e(this.F, menuRoute.F) && Intrinsics.e(this.G, menuRoute.G) && Intrinsics.e(this.H, menuRoute.H) && Intrinsics.e(this.I, menuRoute.I) && this.J == menuRoute.J && Intrinsics.e(this.K, menuRoute.K) && this.L == menuRoute.L && Intrinsics.e(this.M, menuRoute.M) && this.N == menuRoute.N && Intrinsics.e(this.O, menuRoute.O) && Intrinsics.e(this.P, menuRoute.P) && this.Q == menuRoute.Q && this.R == menuRoute.R && Intrinsics.e(this.S, menuRoute.S) && Intrinsics.e(this.T, menuRoute.T) && Intrinsics.e(this.U, menuRoute.U) && Intrinsics.e(this.V, menuRoute.V) && Intrinsics.e(this.W, menuRoute.W) && this.X == menuRoute.X && Intrinsics.e(this.Y, menuRoute.Y) && Intrinsics.e(this.Z, menuRoute.Z) && Intrinsics.e(this.c0, menuRoute.c0) && this.p0 == menuRoute.p0 && Intrinsics.e(this.A0, menuRoute.A0) && Intrinsics.e(this.C0, menuRoute.C0) && Intrinsics.e(this.c1, menuRoute.c1) && Intrinsics.e(this.e1, menuRoute.e1);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getF34496a() {
        return this.f34496a;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF34500f() {
        return this.f34500f;
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: getRequestId, reason: from getter */
    public final String getB() {
        return this.A0;
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute h0(String str, String str2) {
        str.getClass();
        return a(this, str2, str, null, 54525951);
    }

    public final int hashCode() {
        String str = this.f34496a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34497c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34498d;
        int iC = defpackage.w.c((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f34499e);
        String str5 = this.f34500f;
        int iHashCode4 = (iC + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f34501g;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f34502h;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f34503i;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f34504j;
        int iHashCode8 = (iHashCode7 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f34505k;
        int iHashCode9 = (iHashCode8 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f34506l;
        int iHashCode10 = (iHashCode9 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f34507m;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.n;
        int iHashCode12 = (iHashCode11 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.o;
        int iHashCode13 = (iHashCode12 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.p;
        int iHashCode14 = (iHashCode13 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.q;
        int iHashCode15 = (iHashCode14 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.r;
        int iHashCode16 = (iHashCode15 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.s;
        int iHashCode17 = (iHashCode16 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.t;
        int iHashCode18 = (iHashCode17 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.u;
        int iHashCode19 = (iHashCode18 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.v;
        int iHashCode20 = (iHashCode19 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.w;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode20 + (str22 == null ? 0 : str22.hashCode())) * 31, 31, this.x);
        String str23 = this.y;
        int iHashCode21 = (iD + (str23 == null ? 0 : str23.hashCode())) * 31;
        Long l2 = this.z;
        int iHashCode22 = (iHashCode21 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.A;
        int iHashCode23 = (iHashCode22 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.B;
        int iHashCode24 = (iHashCode23 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.C;
        int iHashCode25 = (iHashCode24 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.D;
        int iHashCode26 = (iHashCode25 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.E;
        int iHashCode27 = (iHashCode26 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str24 = this.F;
        int iHashCode28 = (iHashCode27 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.G;
        int iHashCode29 = (iHashCode28 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.H;
        int iC2 = defpackage.w.c(androidx.camera.camera2.internal.l.d((iHashCode29 + (str26 == null ? 0 : str26.hashCode())) * 31, 31, this.I), 31, this.J);
        Boolean bool = this.K;
        int iC3 = defpackage.w.c((iC2 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.L);
        String str27 = this.M;
        int iB = androidx.camera.camera2.internal.l.b(this.N, (iC3 + (str27 == null ? 0 : str27.hashCode())) * 31, 31);
        String str28 = this.O;
        int iC4 = defpackage.w.c(defpackage.w.c(androidx.activity.a.d(this.P, (iB + (str28 == null ? 0 : str28.hashCode())) * 31, 31), 31, this.Q), 31, this.R);
        String str29 = this.S;
        int iHashCode30 = (iC4 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.T;
        int iHashCode31 = (iHashCode30 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.U;
        int iHashCode32 = (iHashCode31 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.V;
        int iHashCode33 = (iHashCode32 + (str32 == null ? 0 : str32.hashCode())) * 31;
        Long l8 = this.W;
        int iC5 = defpackage.w.c((iHashCode33 + (l8 == null ? 0 : l8.hashCode())) * 31, 31, this.X);
        String str33 = this.Y;
        int iHashCode34 = (iC5 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.Z;
        int iHashCode35 = (iHashCode34 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.c0;
        int iC6 = defpackage.w.c((iHashCode35 + (str35 == null ? 0 : str35.hashCode())) * 31, 31, this.p0);
        String str36 = this.A0;
        int iB2 = defpackage.w.b(defpackage.w.b((iC6 + (str36 == null ? 0 : str36.hashCode())) * 31, 31, this.C0), 31, this.c1);
        String str37 = this.e1;
        return iB2 + (str37 != null ? str37.hashCode() : 0);
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    public final ComposeHostRoute r0(String str) {
        str.getClass();
        return a(this, str, null, null, 62914559);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuRoute(restaurantId=", this.f34496a, ", deeplinkRestId=", this.b, ", brandId=");
        androidx.compose.ui.unit.a.z(sbW, this.f34497c, ", slug=", this.f34498d, ", isSld=");
        androidx.compose.ui.unit.a.B(sbW, this.f34499e, ", source=", this.f34500f, ", sourceRequestId=");
        androidx.compose.ui.unit.a.z(sbW, this.f34501g, ", sourceSessionId=", this.f34502h, ", subSource=");
        androidx.compose.ui.unit.a.z(sbW, this.f34503i, ", query=", this.f34504j, ", submitAction=");
        androidx.compose.ui.unit.a.z(sbW, this.f34505k, ", suggestType=", this.f34506l, ", metaData=");
        androidx.compose.ui.unit.a.z(sbW, this.f34507m, ", sessionRef=", this.n, ", suggestionTitle=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", offerIds=", this.p, ", collectionId=");
        androidx.compose.ui.unit.a.z(sbW, this.q, ", menuItemId=", this.r, ", menuScrollIdentifierId=");
        androidx.compose.ui.unit.a.z(sbW, this.s, ", qrEnabled=", this.t, ", ctx=");
        androidx.compose.ui.unit.a.z(sbW, this.u, ", groupCartId=", this.v, ", groupCartHost=");
        androidx.activity.a.A(sbW, this.w, ", requestContexts=", this.x, ", flow=");
        sbW.append(this.y);
        sbW.append(", flowStartTime=");
        sbW.append(this.z);
        sbW.append(", flowEndTime=");
        sbW.append(this.A);
        sbW.append(", flowOffsetTime=");
        sbW.append(this.B);
        sbW.append(", startTime=");
        sbW.append(this.C);
        sbW.append(", endTime=");
        sbW.append(this.D);
        sbW.append(", offsetTime=");
        sbW.append(this.E);
        sbW.append(", launchSource=");
        sbW.append(this.F);
        sbW.append(", sourcePackage=");
        androidx.compose.ui.unit.a.z(sbW, this.G, ", deliveryDate=", this.H, ", tabs=");
        sbW.append(this.I);
        sbW.append(", isPromoted=");
        sbW.append(this.J);
        sbW.append(", isFromReorderWidget=");
        sbW.append(this.K);
        sbW.append(", launchedFromMagicCart=");
        sbW.append(this.L);
        sbW.append(", restaurantMetaData=");
        androidx.compose.ui.unit.a.y(sbW, this.M, ", kidsCategoryFrequencyCapping=", this.N, ", landingActivity=");
        sbW.append(this.O);
        sbW.append(", navigationSearchMetaMap=");
        sbW.append(this.P);
        sbW.append(", isIrctcFlow=");
        com.airbnb.lottie.compose.a.A(sbW, this.Q, ", isSeoFlow=", this.R, ", resolveMenuRestaurantName=");
        androidx.compose.ui.unit.a.z(sbW, this.S, ", comparisonFixtureFile=", this.T, ", comparisonCrossSellFixtureFile=");
        androidx.compose.ui.unit.a.z(sbW, this.U, ", comparisonFixtureId=", this.V, ", comparisonFixtureDelayMs=");
        sbW.append(this.W);
        sbW.append(", showChrome=");
        sbW.append(this.X);
        sbW.append(", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, this.Y, ", cartScope=", this.Z, ", sourceWidgetId=");
        androidx.compose.ui.unit.a.A(sbW, this.c0, ", sourceWidgetCached=", this.p0, ", requestId=");
        androidx.compose.ui.unit.a.z(sbW, this.A0, ", contentKey=", this.C0, ", launchId=");
        return androidx.camera.camera2.internal.l.w(sbW, this.c1, ", prefetchKey=", this.e1, ")");
    }

    @Override // in.swiggy.android.compose.screen.host.ComposeHostRoute
    /* JADX INFO: renamed from: u */
    public final String getL() {
        String str = this.Z;
        if (str != null) {
            return str;
        }
        boolean z = this.Q;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return "irctc";
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f34496a);
        parcel.writeString(this.b);
        parcel.writeString(this.f34497c);
        parcel.writeString(this.f34498d);
        parcel.writeInt(this.f34499e ? 1 : 0);
        parcel.writeString(this.f34500f);
        parcel.writeString(this.f34501g);
        parcel.writeString(this.f34502h);
        parcel.writeString(this.f34503i);
        parcel.writeString(this.f34504j);
        parcel.writeString(this.f34505k);
        parcel.writeString(this.f34506l);
        parcel.writeString(this.f34507m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeStringList(this.x);
        parcel.writeString(this.y);
        Long l2 = this.z;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l2);
        }
        Long l3 = this.A;
        if (l3 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l3);
        }
        Long l4 = this.B;
        if (l4 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l4);
        }
        Long l5 = this.C;
        if (l5 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l5);
        }
        Long l6 = this.D;
        if (l6 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l6);
        }
        Long l7 = this.E;
        if (l7 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l7);
        }
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeStringList(this.I);
        parcel.writeInt(this.J ? 1 : 0);
        Boolean bool = this.K;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            com.swiggy.assure.v1.x0.s(parcel, 1, bool);
        }
        parcel.writeInt(this.L ? 1 : 0);
        parcel.writeString(this.M);
        parcel.writeInt(this.N);
        parcel.writeString(this.O);
        Map map = this.P;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
        parcel.writeInt(this.Q ? 1 : 0);
        parcel.writeInt(this.R ? 1 : 0);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        Long l8 = this.W;
        if (l8 == null) {
            parcel.writeInt(0);
        } else {
            o6.t(parcel, 1, l8);
        }
        parcel.writeInt(this.X ? 1 : 0);
        parcel.writeString(this.Y);
        parcel.writeString(this.Z);
        parcel.writeString(this.c0);
        parcel.writeInt(this.p0 ? 1 : 0);
        parcel.writeString(this.A0);
        parcel.writeString(this.C0);
        parcel.writeString(this.c1);
        parcel.writeString(this.e1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MenuRoute(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, List list, String str23, Long l2, Long l3, Long l4, String str24, String str25, String str26, List list2, boolean z2, Boolean bool, boolean z3, String str27, int i2, String str28, Map map, boolean z4, String str29, String str30, String str31, String str32, Long l5, boolean z5, String str33, String str34, String str35, boolean z6, int i3, int i4) {
        String str36 = (i3 & 1) != 0 ? null : str;
        String str37 = (i3 & 2) != 0 ? null : str2;
        String str38 = (i3 & 4) != 0 ? null : str3;
        String str39 = (i3 & 8) != 0 ? null : str4;
        boolean z7 = (i3 & 16) != 0 ? false : z;
        String str40 = (i3 & 32) != 0 ? null : str5;
        String str41 = (i3 & 64) != 0 ? null : str6;
        String str42 = (i3 & 128) != 0 ? null : str7;
        String str43 = (i3 & 256) != 0 ? null : str8;
        String str44 = (i3 & 512) != 0 ? null : str9;
        String str45 = (i3 & 1024) != 0 ? null : str10;
        String str46 = (i3 & Barcode.FORMAT_PDF417) != 0 ? null : str11;
        String str47 = (i3 & 4096) != 0 ? null : str12;
        String str48 = (i3 & 8192) != 0 ? null : str13;
        String str49 = (i3 & 16384) != 0 ? null : str14;
        String str50 = (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : str15;
        String str51 = (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : str16;
        String str52 = (i3 & 131072) != 0 ? null : str17;
        String str53 = (i3 & 262144) != 0 ? null : str18;
        String str54 = (i3 & 524288) != 0 ? null : str19;
        String str55 = (i3 & 1048576) != 0 ? null : str20;
        this(str36, str37, str38, str39, z7, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, (i3 & 2097152) != 0 ? null : str21, (i3 & 4194304) != 0 ? null : str22, (i3 & 8388608) != 0 ? EmptyList.f87280a : list, (i3 & 16777216) != 0 ? null : str23, null, null, null, (i3 & 268435456) != 0 ? null : l2, (i3 & 536870912) != 0 ? null : l3, (i3 & 1073741824) != 0 ? null : l4, str24, (i4 & 1) != 0 ? null : str25, (i4 & 2) != 0 ? null : str26, (i4 & 4) != 0 ? EmptyList.f87280a : list2, (i4 & 8) != 0 ? false : z2, (i4 & 16) != 0 ? null : bool, (i4 & 32) != 0 ? false : z3, (i4 & 64) != 0 ? null : str27, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? null : str28, (i4 & 512) != 0 ? kotlin.collections.p0.c() : map, (i4 & 1024) != 0 ? false : z4, (i4 & Barcode.FORMAT_PDF417) == 0, (i4 & 4096) != 0 ? null : str29, (i4 & 8192) != 0 ? null : str30, (i4 & 16384) != 0 ? null : str31, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : str32, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : l5, (i4 & 131072) != 0 ? true : z5, str33, str34, (i4 & 1048576) != 0 ? null : str35, (i4 & 2097152) != 0 ? false : z6, null, androidx.compose.ui.unit.a.g(), androidx.compose.ui.unit.a.g(), null);
    }

    public MenuRoute(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, List list, String str23, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str24, String str25, String str26, List list2, boolean z2, Boolean bool, boolean z3, String str27, int i2, String str28, Map map, boolean z4, boolean z5, String str29, String str30, String str31, String str32, Long l8, boolean z6, String str33, String str34, String str35, boolean z7, String str36, String str37, String str38, String str39) {
        list.getClass();
        list2.getClass();
        map.getClass();
        str37.getClass();
        str38.getClass();
        this.f34496a = str;
        this.b = str2;
        this.f34497c = str3;
        this.f34498d = str4;
        this.f34499e = z;
        this.f34500f = str5;
        this.f34501g = str6;
        this.f34502h = str7;
        this.f34503i = str8;
        this.f34504j = str9;
        this.f34505k = str10;
        this.f34506l = str11;
        this.f34507m = str12;
        this.n = str13;
        this.o = str14;
        this.p = str15;
        this.q = str16;
        this.r = str17;
        this.s = str18;
        this.t = str19;
        this.u = str20;
        this.v = str21;
        this.w = str22;
        this.x = list;
        this.y = str23;
        this.z = l2;
        this.A = l3;
        this.B = l4;
        this.C = l5;
        this.D = l6;
        this.E = l7;
        this.F = str24;
        this.G = str25;
        this.H = str26;
        this.I = list2;
        this.J = z2;
        this.K = bool;
        this.L = z3;
        this.M = str27;
        this.N = i2;
        this.O = str28;
        this.P = map;
        this.Q = z4;
        this.R = z5;
        this.S = str29;
        this.T = str30;
        this.U = str31;
        this.V = str32;
        this.W = l8;
        this.X = z6;
        this.Y = str33;
        this.Z = str34;
        this.c0 = str35;
        this.p0 = z7;
        this.A0 = str36;
        this.C0 = str37;
        this.c1 = str38;
        this.e1 = str39;
    }
}

package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders;

import android.os.Build;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GetSwiggyHeaderResponsePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final String I;
    public final String J;
    public final String K;
    public final String L;
    public final String M;
    public final String N;
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final String T;
    public final String U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65738a;
    public final String a0;
    public String b;
    public final String b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f65739c;
    public final String c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65740d;
    public final String d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65741e;
    public final String e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65742f;
    public final String f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65743g;
    public final String g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f65744h;
    public final String h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f65745i;
    public final String i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f65746j;
    public final String j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f65747k;
    public final String k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f65748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f65749m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/getSwiggyHeaders/GetSwiggyHeaderResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GetSwiggyHeaderResponsePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetSwiggyHeaderResponsePayload(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, String str56, String str57, String str58, String str59, String str60, String str61, String str62, String str63) {
        if ((3917792 != (i2 & 3917792)) || (3235840 != (i3 & 3235840))) {
            a2.a(new int[]{i2, i3}, new int[]{3917792, 3235840}, GetSwiggyHeaderResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f65738a = null;
        } else {
            this.f65738a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65739c = null;
        } else {
            this.f65739c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65740d = null;
        } else {
            this.f65740d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65741e = null;
        } else {
            this.f65741e = str5;
        }
        this.f65742f = str6;
        this.f65743g = str7;
        this.f65744h = str8;
        this.f65745i = str9;
        this.f65746j = str10;
        this.f65747k = str11;
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f65748l = null;
        } else {
            this.f65748l = str12;
        }
        if ((i2 & 4096) == 0) {
            this.f65749m = null;
        } else {
            this.f65749m = str13;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str14;
        }
        this.o = str15;
        this.p = str16;
        this.q = str17;
        this.r = str18;
        if ((i2 & 262144) == 0) {
            this.s = null;
        } else {
            this.s = str19;
        }
        this.t = str20;
        this.u = str21;
        this.v = str22;
        if ((i2 & 4194304) == 0) {
            this.w = null;
        } else {
            this.w = str23;
        }
        if ((i2 & 8388608) == 0) {
            this.x = null;
        } else {
            this.x = str24;
        }
        if ((i2 & 16777216) == 0) {
            this.y = null;
        } else {
            this.y = str25;
        }
        if ((i2 & 33554432) == 0) {
            this.z = null;
        } else {
            this.z = str26;
        }
        if ((i2 & 67108864) == 0) {
            this.A = null;
        } else {
            this.A = str27;
        }
        if ((i2 & 134217728) == 0) {
            this.B = null;
        } else {
            this.B = str28;
        }
        if ((i2 & 268435456) == 0) {
            this.C = null;
        } else {
            this.C = str29;
        }
        if ((i2 & 536870912) == 0) {
            this.D = null;
        } else {
            this.D = str30;
        }
        if ((i2 & 1073741824) == 0) {
            this.E = null;
        } else {
            this.E = str31;
        }
        if ((i2 & Integer.MIN_VALUE) == 0) {
            this.F = null;
        } else {
            this.F = str32;
        }
        if ((i3 & 1) == 0) {
            this.G = null;
        } else {
            this.G = str33;
        }
        if ((i3 & 2) == 0) {
            this.H = null;
        } else {
            this.H = str34;
        }
        if ((i3 & 4) == 0) {
            this.I = null;
        } else {
            this.I = str35;
        }
        if ((i3 & 8) == 0) {
            this.J = null;
        } else {
            this.J = str36;
        }
        if ((i3 & 16) == 0) {
            this.K = null;
        } else {
            this.K = str37;
        }
        this.L = (i3 & 32) == 0 ? v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT : str38;
        if ((i3 & 64) == 0) {
            this.M = null;
        } else {
            this.M = str39;
        }
        if ((i3 & 128) == 0) {
            this.N = null;
        } else {
            this.N = str40;
        }
        if ((i3 & 256) == 0) {
            this.O = null;
        } else {
            this.O = str41;
        }
        if ((i3 & 512) == 0) {
            this.P = null;
        } else {
            this.P = str42;
        }
        if ((i3 & 1024) == 0) {
            this.Q = null;
        } else {
            this.Q = str43;
        }
        if ((i3 & Barcode.FORMAT_PDF417) == 0) {
            this.R = null;
        } else {
            this.R = str44;
        }
        if ((i3 & 4096) == 0) {
            this.S = null;
        } else {
            this.S = str45;
        }
        this.T = str46;
        this.U = str47;
        if ((32768 & i3) == 0) {
            this.V = null;
        } else {
            this.V = str48;
        }
        this.W = str49;
        if ((131072 & i3) == 0) {
            this.X = null;
        } else {
            this.X = str50;
        }
        if ((i3 & 262144) == 0) {
            this.Y = null;
        } else {
            this.Y = str51;
        }
        if ((524288 & i3) == 0) {
            this.Z = null;
        } else {
            this.Z = str52;
        }
        this.a0 = str53;
        this.b0 = str54;
        if ((i3 & 4194304) == 0) {
            this.c0 = null;
        } else {
            this.c0 = str55;
        }
        if ((i3 & 8388608) == 0) {
            this.d0 = null;
        } else {
            this.d0 = str56;
        }
        if ((i3 & 16777216) == 0) {
            this.e0 = null;
        } else {
            this.e0 = str57;
        }
        if ((i3 & 33554432) == 0) {
            this.f0 = null;
        } else {
            this.f0 = str58;
        }
        if ((i3 & 67108864) == 0) {
            this.g0 = null;
        } else {
            this.g0 = str59;
        }
        if ((i3 & 134217728) == 0) {
            this.h0 = null;
        } else {
            this.h0 = str60;
        }
        if ((i3 & 268435456) == 0) {
            this.i0 = null;
        } else {
            this.i0 = str61;
        }
        if ((i3 & 536870912) == 0) {
            this.j0 = null;
        } else {
            this.j0 = str62;
        }
        if ((i3 & 1073741824) == 0) {
            this.k0 = null;
        } else {
            this.k0 = str63;
        }
    }

    public static GetSwiggyHeaderResponsePayload a(GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayload, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, int i3) {
        String str10 = getSwiggyHeaderResponsePayload.f65738a;
        String str11 = getSwiggyHeaderResponsePayload.b;
        String str12 = getSwiggyHeaderResponsePayload.f65739c;
        String str13 = getSwiggyHeaderResponsePayload.f65740d;
        String str14 = (i2 & 16) != 0 ? getSwiggyHeaderResponsePayload.f65741e : str;
        String str15 = getSwiggyHeaderResponsePayload.f65742f;
        String str16 = getSwiggyHeaderResponsePayload.f65743g;
        String str17 = getSwiggyHeaderResponsePayload.f65744h;
        String str18 = getSwiggyHeaderResponsePayload.f65745i;
        String str19 = getSwiggyHeaderResponsePayload.f65746j;
        String str20 = getSwiggyHeaderResponsePayload.f65747k;
        String str21 = getSwiggyHeaderResponsePayload.f65748l;
        String str22 = getSwiggyHeaderResponsePayload.f65749m;
        String str23 = getSwiggyHeaderResponsePayload.n;
        String str24 = getSwiggyHeaderResponsePayload.o;
        String str25 = getSwiggyHeaderResponsePayload.p;
        String str26 = getSwiggyHeaderResponsePayload.q;
        String str27 = getSwiggyHeaderResponsePayload.r;
        String str28 = getSwiggyHeaderResponsePayload.s;
        String str29 = (i2 & 524288) != 0 ? getSwiggyHeaderResponsePayload.t : str2;
        String str30 = str14;
        String str31 = getSwiggyHeaderResponsePayload.u;
        String str32 = getSwiggyHeaderResponsePayload.v;
        String str33 = getSwiggyHeaderResponsePayload.w;
        String str34 = getSwiggyHeaderResponsePayload.x;
        String str35 = getSwiggyHeaderResponsePayload.y;
        String str36 = getSwiggyHeaderResponsePayload.z;
        String str37 = getSwiggyHeaderResponsePayload.A;
        String str38 = getSwiggyHeaderResponsePayload.B;
        String str39 = getSwiggyHeaderResponsePayload.C;
        String str40 = (i2 & 536870912) != 0 ? getSwiggyHeaderResponsePayload.D : str3;
        String str41 = getSwiggyHeaderResponsePayload.E;
        String str42 = getSwiggyHeaderResponsePayload.F;
        String str43 = getSwiggyHeaderResponsePayload.G;
        String str44 = getSwiggyHeaderResponsePayload.H;
        String str45 = getSwiggyHeaderResponsePayload.I;
        String str46 = getSwiggyHeaderResponsePayload.J;
        String str47 = (i3 & 16) != 0 ? getSwiggyHeaderResponsePayload.K : str4;
        String str48 = (i3 & 32) != 0 ? getSwiggyHeaderResponsePayload.L : str5;
        String str49 = getSwiggyHeaderResponsePayload.M;
        String str50 = getSwiggyHeaderResponsePayload.N;
        String str51 = getSwiggyHeaderResponsePayload.O;
        String str52 = getSwiggyHeaderResponsePayload.P;
        String str53 = getSwiggyHeaderResponsePayload.Q;
        String str54 = getSwiggyHeaderResponsePayload.R;
        String str55 = getSwiggyHeaderResponsePayload.S;
        String str56 = getSwiggyHeaderResponsePayload.T;
        String str57 = getSwiggyHeaderResponsePayload.U;
        String str58 = str29;
        String str59 = getSwiggyHeaderResponsePayload.V;
        String str60 = getSwiggyHeaderResponsePayload.W;
        String str61 = getSwiggyHeaderResponsePayload.X;
        String str62 = getSwiggyHeaderResponsePayload.Y;
        String str63 = getSwiggyHeaderResponsePayload.Z;
        String str64 = getSwiggyHeaderResponsePayload.a0;
        String str65 = getSwiggyHeaderResponsePayload.b0;
        String str66 = getSwiggyHeaderResponsePayload.c0;
        String str67 = getSwiggyHeaderResponsePayload.d0;
        String str68 = getSwiggyHeaderResponsePayload.e0;
        String str69 = (i3 & 33554432) != 0 ? getSwiggyHeaderResponsePayload.f0 : str6;
        String str70 = (i3 & 67108864) != 0 ? getSwiggyHeaderResponsePayload.g0 : str7;
        String str71 = getSwiggyHeaderResponsePayload.h0;
        String str72 = (i3 & 268435456) != 0 ? getSwiggyHeaderResponsePayload.i0 : str8;
        String str73 = getSwiggyHeaderResponsePayload.j0;
        String str74 = (i3 & 1073741824) != 0 ? getSwiggyHeaderResponsePayload.k0 : str9;
        a.w(str15, str16, str17, str18, str19);
        a.w(str20, str24, str25, str26, str27);
        a.w(str58, str31, str32, str56, str57);
        str60.getClass();
        str65.getClass();
        return new GetSwiggyHeaderResponsePayload(str10, str11, str12, str13, str30, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str58, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str59, str60, str61, str62, str63, str64, str65, str66, str67, str68, str69, str70, str71, str72, str73, str74);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetSwiggyHeaderResponsePayload)) {
            return false;
        }
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayload = (GetSwiggyHeaderResponsePayload) obj;
        return Intrinsics.e(this.f65738a, getSwiggyHeaderResponsePayload.f65738a) && Intrinsics.e(this.b, getSwiggyHeaderResponsePayload.b) && Intrinsics.e(this.f65739c, getSwiggyHeaderResponsePayload.f65739c) && Intrinsics.e(this.f65740d, getSwiggyHeaderResponsePayload.f65740d) && Intrinsics.e(this.f65741e, getSwiggyHeaderResponsePayload.f65741e) && Intrinsics.e(this.f65742f, getSwiggyHeaderResponsePayload.f65742f) && Intrinsics.e(this.f65743g, getSwiggyHeaderResponsePayload.f65743g) && Intrinsics.e(this.f65744h, getSwiggyHeaderResponsePayload.f65744h) && Intrinsics.e(this.f65745i, getSwiggyHeaderResponsePayload.f65745i) && Intrinsics.e(this.f65746j, getSwiggyHeaderResponsePayload.f65746j) && Intrinsics.e(this.f65747k, getSwiggyHeaderResponsePayload.f65747k) && Intrinsics.e(this.f65748l, getSwiggyHeaderResponsePayload.f65748l) && Intrinsics.e(this.f65749m, getSwiggyHeaderResponsePayload.f65749m) && Intrinsics.e(this.n, getSwiggyHeaderResponsePayload.n) && Intrinsics.e(this.o, getSwiggyHeaderResponsePayload.o) && Intrinsics.e(this.p, getSwiggyHeaderResponsePayload.p) && Intrinsics.e(this.q, getSwiggyHeaderResponsePayload.q) && Intrinsics.e(this.r, getSwiggyHeaderResponsePayload.r) && Intrinsics.e(this.s, getSwiggyHeaderResponsePayload.s) && Intrinsics.e(this.t, getSwiggyHeaderResponsePayload.t) && Intrinsics.e(this.u, getSwiggyHeaderResponsePayload.u) && Intrinsics.e(this.v, getSwiggyHeaderResponsePayload.v) && Intrinsics.e(this.w, getSwiggyHeaderResponsePayload.w) && Intrinsics.e(this.x, getSwiggyHeaderResponsePayload.x) && Intrinsics.e(this.y, getSwiggyHeaderResponsePayload.y) && Intrinsics.e(this.z, getSwiggyHeaderResponsePayload.z) && Intrinsics.e(this.A, getSwiggyHeaderResponsePayload.A) && Intrinsics.e(this.B, getSwiggyHeaderResponsePayload.B) && Intrinsics.e(this.C, getSwiggyHeaderResponsePayload.C) && Intrinsics.e(this.D, getSwiggyHeaderResponsePayload.D) && Intrinsics.e(this.E, getSwiggyHeaderResponsePayload.E) && Intrinsics.e(this.F, getSwiggyHeaderResponsePayload.F) && Intrinsics.e(this.G, getSwiggyHeaderResponsePayload.G) && Intrinsics.e(this.H, getSwiggyHeaderResponsePayload.H) && Intrinsics.e(this.I, getSwiggyHeaderResponsePayload.I) && Intrinsics.e(this.J, getSwiggyHeaderResponsePayload.J) && Intrinsics.e(this.K, getSwiggyHeaderResponsePayload.K) && Intrinsics.e(this.L, getSwiggyHeaderResponsePayload.L) && Intrinsics.e(this.M, getSwiggyHeaderResponsePayload.M) && Intrinsics.e(this.N, getSwiggyHeaderResponsePayload.N) && Intrinsics.e(this.O, getSwiggyHeaderResponsePayload.O) && Intrinsics.e(this.P, getSwiggyHeaderResponsePayload.P) && Intrinsics.e(this.Q, getSwiggyHeaderResponsePayload.Q) && Intrinsics.e(this.R, getSwiggyHeaderResponsePayload.R) && Intrinsics.e(this.S, getSwiggyHeaderResponsePayload.S) && Intrinsics.e(this.T, getSwiggyHeaderResponsePayload.T) && Intrinsics.e(this.U, getSwiggyHeaderResponsePayload.U) && Intrinsics.e(this.V, getSwiggyHeaderResponsePayload.V) && Intrinsics.e(this.W, getSwiggyHeaderResponsePayload.W) && Intrinsics.e(this.X, getSwiggyHeaderResponsePayload.X) && Intrinsics.e(this.Y, getSwiggyHeaderResponsePayload.Y) && Intrinsics.e(this.Z, getSwiggyHeaderResponsePayload.Z) && Intrinsics.e(this.a0, getSwiggyHeaderResponsePayload.a0) && Intrinsics.e(this.b0, getSwiggyHeaderResponsePayload.b0) && Intrinsics.e(this.c0, getSwiggyHeaderResponsePayload.c0) && Intrinsics.e(this.d0, getSwiggyHeaderResponsePayload.d0) && Intrinsics.e(this.e0, getSwiggyHeaderResponsePayload.e0) && Intrinsics.e(this.f0, getSwiggyHeaderResponsePayload.f0) && Intrinsics.e(this.g0, getSwiggyHeaderResponsePayload.g0) && Intrinsics.e(this.h0, getSwiggyHeaderResponsePayload.h0) && Intrinsics.e(this.i0, getSwiggyHeaderResponsePayload.i0) && Intrinsics.e(this.j0, getSwiggyHeaderResponsePayload.j0) && Intrinsics.e(this.k0, getSwiggyHeaderResponsePayload.k0);
    }

    public final int hashCode() {
        String str = this.f65738a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65739c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65740d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65741e;
        int iB = w.b(w.b(w.b(w.b(w.b(w.b((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f65742f), 31, this.f65743g), 31, this.f65744h), 31, this.f65745i), 31, this.f65746j), 31, this.f65747k);
        String str6 = this.f65748l;
        int iHashCode5 = (iB + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f65749m;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iB2 = w.b(w.b(w.b(w.b((iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31, 31, this.o), 31, this.p), 31, this.q), 31, this.r);
        String str9 = this.s;
        int iB3 = w.b(w.b(w.b((iB2 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.t), 31, this.u), 31, this.v);
        String str10 = this.w;
        int iHashCode7 = (iB3 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.x;
        int iHashCode8 = (iHashCode7 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.y;
        int iHashCode9 = (iHashCode8 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.z;
        int iHashCode10 = (iHashCode9 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.A;
        int iHashCode11 = (iHashCode10 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.B;
        int iHashCode12 = (iHashCode11 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.C;
        int iHashCode13 = (iHashCode12 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.D;
        int iHashCode14 = (iHashCode13 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.E;
        int iHashCode15 = (iHashCode14 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.F;
        int iHashCode16 = (iHashCode15 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.G;
        int iHashCode17 = (iHashCode16 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.H;
        int iHashCode18 = (iHashCode17 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.I;
        int iHashCode19 = (iHashCode18 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.J;
        int iHashCode20 = (iHashCode19 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.K;
        int iHashCode21 = (iHashCode20 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.L;
        int iHashCode22 = (iHashCode21 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.M;
        int iHashCode23 = (iHashCode22 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.N;
        int iHashCode24 = (iHashCode23 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.O;
        int iHashCode25 = (iHashCode24 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.P;
        int iHashCode26 = (iHashCode25 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.Q;
        int iHashCode27 = (iHashCode26 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.R;
        int iHashCode28 = (iHashCode27 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.S;
        int iB4 = w.b(w.b((iHashCode28 + (str32 == null ? 0 : str32.hashCode())) * 31, 31, this.T), 31, this.U);
        String str33 = this.V;
        int iB5 = w.b((iB4 + (str33 == null ? 0 : str33.hashCode())) * 31, 31, this.W);
        String str34 = this.X;
        int iHashCode29 = (iB5 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.Y;
        int iHashCode30 = (iHashCode29 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.Z;
        int iHashCode31 = (iHashCode30 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.a0;
        int iB6 = w.b((iHashCode31 + (str37 == null ? 0 : str37.hashCode())) * 31, 31, this.b0);
        String str38 = this.c0;
        int iHashCode32 = (iB6 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.d0;
        int iHashCode33 = (iHashCode32 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.e0;
        int iHashCode34 = (iHashCode33 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.f0;
        int iHashCode35 = (iHashCode34 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.g0;
        int iHashCode36 = (iHashCode35 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.h0;
        int iHashCode37 = (iHashCode36 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.i0;
        int iHashCode38 = (iHashCode37 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.j0;
        int iHashCode39 = (iHashCode38 + (str45 == null ? 0 : str45.hashCode())) * 31;
        String str46 = this.k0;
        return iHashCode39 + (str46 != null ? str46.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f65738a;
        String str2 = this.b;
        String str3 = this.f65739c;
        StringBuilder sbW = w.w("GetSwiggyHeaderResponsePayload(tid=", str, ", sid=", str2, ", deviceId=");
        a.z(sbW, str3, ", userId=", this.f65740d, ", currentLocation=");
        a.z(sbW, this.f65741e, ", token=", this.f65742f, ", versionCode=");
        a.z(sbW, this.f65743g, ", swuid=", this.f65744h, ", address=");
        a.z(sbW, this.f65745i, ", platform=", this.f65746j, ", analyticsPlatform=");
        a.z(sbW, this.f65747k, ", appVersion=", this.f65748l, ", osVersion=");
        a.z(sbW, this.f65749m, ", deviceModel=", this.n, ", cartAddressId=");
        a.z(sbW, this.o, ", marketplaceId=", this.p, ", marketplaceCategory=");
        a.z(sbW, this.q, ", marketplaceBusinessLine=", this.r, ", serviceLine=");
        a.z(sbW, this.s, ", isFromBottomBar=", this.t, ", webCheckoutFlow=");
        a.z(sbW, this.u, ", paymentSecretKey=", this.v, ", mainText=");
        a.z(sbW, this.w, ", addressId=", this.x, ", lat=");
        a.z(sbW, this.y, ", lng=", this.z, ", name=");
        a.z(sbW, this.A, ", contactNumber=", this.B, ", annotationTag=");
        a.z(sbW, this.C, ", isux4=", this.D, ", userAgent=");
        a.z(sbW, this.E, ", accessibilityEnabled=", this.F, ", referrer=");
        a.z(sbW, this.G, ", cityId=", this.H, ", accessToken=");
        a.z(sbW, this.I, ", isImBottomBarXpEnabled=", this.J, ", isQuicks=");
        a.z(sbW, this.K, ", hideBackButton=", this.L, ", retainedCartOrderId=");
        a.z(sbW, this.M, ", cartSource=", this.N, ", cartEntry=");
        a.z(sbW, this.O, ", cartPagePrefetch=", this.P, ", storeId=");
        a.z(sbW, this.Q, ", jid=", this.R, ", appsflyerId=");
        a.z(sbW, this.S, ", openInstamartHomePageOnExit=", this.T, ", isNativeInstamart=");
        a.z(sbW, this.U, ", segmentedImAggregator=", this.V, ", imNativeMigrationSearch=");
        a.z(sbW, this.W, ", xChannel=", this.X, ", analyticsAppName=");
        a.z(sbW, this.Y, ", analyticsCategory=", this.Z, ", plVersion=");
        a.z(sbW, this.a0, ", imNativeMigrationL2=", this.b0, ", isR1FA=");
        a.z(sbW, this.c0, ", locationContext=", this.d0, ", xDeploymentType=");
        a.z(sbW, this.e0, ", fullscreenStatusbarHeight=", this.f0, ", fullscreenBottomOffset=");
        a.z(sbW, this.g0, ", xTheme=", this.h0, ", heroInlineXpConfig=");
        a.z(sbW, this.i0, ", assortmentThreeEnabled=", this.j0, ", foodCartHeaders=");
        return l.v(sbW, this.k0, ")");
    }

    public GetSwiggyHeaderResponsePayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, String str56, String str57, String str58, String str59, String str60, String str61, String str62, String str63) {
        a.w(str6, str7, str8, str21, str22);
        str54.getClass();
        this.f65738a = str;
        this.b = str2;
        this.f65739c = str3;
        this.f65740d = str4;
        this.f65741e = str5;
        this.f65742f = str6;
        this.f65743g = str7;
        this.f65744h = str8;
        this.f65745i = str9;
        this.f65746j = str10;
        this.f65747k = str11;
        this.f65748l = str12;
        this.f65749m = str13;
        this.n = str14;
        this.o = str15;
        this.p = str16;
        this.q = str17;
        this.r = str18;
        this.s = str19;
        this.t = str20;
        this.u = str21;
        this.v = str22;
        this.w = str23;
        this.x = str24;
        this.y = str25;
        this.z = str26;
        this.A = str27;
        this.B = str28;
        this.C = str29;
        this.D = str30;
        this.E = str31;
        this.F = str32;
        this.G = str33;
        this.H = str34;
        this.I = str35;
        this.J = str36;
        this.K = str37;
        this.L = str38;
        this.M = str39;
        this.N = str40;
        this.O = str41;
        this.P = str42;
        this.Q = str43;
        this.R = str44;
        this.S = str45;
        this.T = str46;
        this.U = str47;
        this.V = str48;
        this.W = str49;
        this.X = str50;
        this.Y = str51;
        this.Z = str52;
        this.a0 = str53;
        this.b0 = str54;
        this.c0 = str55;
        this.d0 = str56;
        this.e0 = str57;
        this.f0 = str58;
        this.g0 = str59;
        this.h0 = str60;
        this.i0 = str61;
        this.j0 = str62;
        this.k0 = str63;
    }

    public /* synthetic */ GetSwiggyHeaderResponsePayload(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, int i2) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, "Swiggy-Android", str10, "4.122.0", Build.VERSION.RELEASE, str11, str12, str13, str14, "Regular", null, v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, (i2 & 2) != 0 ? null : str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, (i2 & 8388608) != 0 ? null : str50, str51, null, null, str52, null, str53, null);
    }
}

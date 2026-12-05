package in.swiggy.koordinates.compass.analytics;

import android.os.Build;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f84835a;
    public Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Double f84836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Double f84837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f84838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f84839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f84840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f84841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f84842i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f84843j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f84844k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f84845l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f84846m;
    public final Boolean n;
    public final String o;
    public final String p;
    public final String q;
    public String r;
    public String s;

    public /* synthetic */ l(int i2, Boolean bool, Double d2, Double d3, Double d4, Long l2, Boolean bool2, String str, String str2, String str3, int i3, String str4, String str5, String str6, Boolean bool3, String str7, String str8, String str9, String str10, String str11) {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if ((i2 & 1) == 0) {
            this.f84835a = null;
        } else {
            this.f84835a = bool;
        }
        if ((i2 & 2) == 0) {
            this.b = dValueOf;
        } else {
            this.b = d2;
        }
        if ((i2 & 4) == 0) {
            this.f84836c = dValueOf;
        } else {
            this.f84836c = d3;
        }
        if ((i2 & 8) == 0) {
            this.f84837d = dValueOf;
        } else {
            this.f84837d = d4;
        }
        if ((i2 & 16) == 0) {
            this.f84838e = 0L;
        } else {
            this.f84838e = l2;
        }
        if ((i2 & 32) == 0) {
            this.f84839f = null;
        } else {
            this.f84839f = bool2;
        }
        if ((i2 & 64) == 0) {
            this.f84840g = null;
        } else {
            this.f84840g = str;
        }
        if ((i2 & 128) == 0) {
            this.f84841h = null;
        } else {
            this.f84841h = str2;
        }
        if ((i2 & 256) == 0) {
            this.f84842i = null;
        } else {
            this.f84842i = str3;
        }
        if ((i2 & 512) == 0) {
            this.f84843j = Build.VERSION.SDK_INT;
        } else {
            this.f84843j = i3;
        }
        if ((i2 & 1024) == 0) {
            this.f84844k = null;
        } else {
            this.f84844k = str4;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.f84845l = null;
        } else {
            this.f84845l = str5;
        }
        if ((i2 & 4096) == 0) {
            this.f84846m = null;
        } else {
            this.f84846m = str6;
        }
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = bool3;
        }
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str7;
        }
        if ((32768 & i2) == 0) {
            this.p = null;
        } else {
            this.p = str8;
        }
        if ((65536 & i2) == 0) {
            this.q = null;
        } else {
            this.q = str9;
        }
        if ((131072 & i2) == 0) {
            this.r = null;
        } else {
            this.r = str10;
        }
        if ((i2 & 262144) == 0) {
            this.s = null;
        } else {
            this.s = str11;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f84835a, lVar.f84835a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f84836c, lVar.f84836c) && Intrinsics.e(this.f84837d, lVar.f84837d) && Intrinsics.e(this.f84838e, lVar.f84838e) && Intrinsics.e(this.f84839f, lVar.f84839f) && Intrinsics.e(this.f84840g, lVar.f84840g) && Intrinsics.e(this.f84841h, lVar.f84841h) && Intrinsics.e(this.f84842i, lVar.f84842i) && this.f84843j == lVar.f84843j && Intrinsics.e(this.f84844k, lVar.f84844k) && Intrinsics.e(this.f84845l, lVar.f84845l) && Intrinsics.e(this.f84846m, lVar.f84846m) && Intrinsics.e(this.n, lVar.n) && Intrinsics.e(this.o, lVar.o) && Intrinsics.e(this.p, lVar.p) && Intrinsics.e(this.q, lVar.q) && Intrinsics.e(this.r, lVar.r) && Intrinsics.e(this.s, lVar.s);
    }

    public final int hashCode() {
        Boolean bool = this.f84835a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f84836c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.f84837d;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Long l2 = this.f84838e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool2 = this.f84839f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.f84840g;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f84841h;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f84842i;
        int iB = androidx.camera.camera2.internal.l.b(this.f84843j, (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.f84844k;
        int iHashCode9 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f84845l;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f84846m;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool3 = this.n;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str7 = this.o;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.p;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.q;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.r;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.s;
        return iHashCode16 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationCommonAttributes(gpsEnabled=");
        sb.append(this.f84835a);
        sb.append(", gpsLat=");
        sb.append(this.b);
        sb.append(", gpsLng=");
        sb.append(this.f84836c);
        sb.append(", gpsInaccuracy=");
        sb.append(this.f84837d);
        sb.append(", gpsStaleInMillis=");
        sb.append(this.f84838e);
        sb.append(", addressLocationExperiment=");
        sb.append(this.f84839f);
        sb.append(", defaultAddressLogic=");
        sb.append(this.f84840g);
        sb.append(", appSessionId=");
        sb.append(this.f84841h);
        sb.append(", instanceId=");
        sb.append(this.f84842i);
        sb.append(", osVersion=");
        sb.append(this.f84843j);
        sb.append(", splashSource=");
        sb.append(this.f84844k);
        sb.append(", prevInstanceId=");
        sb.append(this.f84845l);
        sb.append(", timeElapsedInMins=");
        sb.append(this.f84846m);
        sb.append(", locationDifferent=");
        sb.append(this.n);
        sb.append(", XpFlagDsModelGpsOn=");
        sb.append(this.o);
        sb.append(", xpVariant=");
        sb.append(this.p);
        sb.append(", traceId=");
        sb.append(this.q);
        sb.append(", defaultingTimeInMillis=");
        sb.append(this.r);
        sb.append(", homeScreenLoadTime=");
        return androidx.camera.camera2.internal.l.t(sb, this.s, ')');
    }

    public l() {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int i2 = Build.VERSION.SDK_INT;
        this.f84835a = null;
        this.b = dValueOf;
        this.f84836c = dValueOf;
        this.f84837d = dValueOf;
        this.f84838e = 0L;
        this.f84839f = null;
        this.f84840g = null;
        this.f84841h = null;
        this.f84842i = null;
        this.f84843j = i2;
        this.f84844k = null;
        this.f84845l = null;
        this.f84846m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
    }
}

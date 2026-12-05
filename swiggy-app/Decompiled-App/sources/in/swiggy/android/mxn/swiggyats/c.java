package in.swiggy.android.mxn.swiggyats;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60059a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f60064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f60066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f60067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f60068k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f60069l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f60070m;
    public final String n;
    public final String o;

    public /* synthetic */ c(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, double d2, double d3, String str9, String str10, String str11, String str12, String str13) {
        if ((i2 & 1) == 0) {
            this.f60059a = null;
        } else {
            this.f60059a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f60060c = null;
        } else {
            this.f60060c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f60061d = null;
        } else {
            this.f60061d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f60062e = null;
        } else {
            this.f60062e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f60063f = null;
        } else {
            this.f60063f = str6;
        }
        if ((i2 & 64) == 0) {
            this.f60064g = null;
        } else {
            this.f60064g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f60065h = "";
        } else {
            this.f60065h = str8;
        }
        if ((i2 & 256) == 0) {
            this.f60066i = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f60066i = d2;
        }
        if ((i2 & 512) == 0) {
            this.f60067j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.f60067j = d3;
        }
        this.f60068k = (i2 & 1024) == 0 ? "Test Location" : str9;
        this.f60069l = (i2 & Barcode.FORMAT_PDF417) == 0 ? "Test City" : str10;
        this.f60070m = (i2 & 4096) == 0 ? "Test Area" : str11;
        this.n = (i2 & 8192) == 0 ? "800001" : str12;
        if ((i2 & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str13;
        }
    }

    public final String a() {
        return this.f60070m;
    }

    public final String b() {
        return this.f60069l;
    }

    public final String c() {
        return this.o;
    }

    public final String d() {
        return this.f60068k;
    }

    public final String e() {
        return this.f60064g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f60059a, cVar.f60059a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f60060c, cVar.f60060c) && Intrinsics.e(this.f60061d, cVar.f60061d) && Intrinsics.e(this.f60062e, cVar.f60062e) && Intrinsics.e(this.f60063f, cVar.f60063f) && Intrinsics.e(this.f60064g, cVar.f60064g) && Intrinsics.e(this.f60065h, cVar.f60065h) && Double.compare(this.f60066i, cVar.f60066i) == 0 && Double.compare(this.f60067j, cVar.f60067j) == 0 && Intrinsics.e(this.f60068k, cVar.f60068k) && Intrinsics.e(this.f60069l, cVar.f60069l) && Intrinsics.e(this.f60070m, cVar.f60070m) && Intrinsics.e(this.n, cVar.n) && Intrinsics.e(this.o, cVar.o);
    }

    public final double f() {
        return this.f60066i;
    }

    public final double g() {
        return this.f60067j;
    }

    public final String h() {
        return this.f60065h;
    }

    public final int hashCode() {
        String str = this.f60059a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f60060c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f60061d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f60062e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f60063f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f60064g;
        int iB = w.b(w.b(w.b(w.b(a1.b(this.f60067j, a1.b(this.f60066i, w.b((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.f60065h), 31), 31), 31, this.f60068k), 31, this.f60069l), 31, this.f60070m), 31, this.n);
        String str8 = this.o;
        return iB + (str8 != null ? str8.hashCode() : 0);
    }

    public final String i() {
        return this.f60063f;
    }

    public final String j() {
        return this.n;
    }

    public final String k() {
        return this.b;
    }

    public final String l() {
        return this.f60060c;
    }

    public final String m() {
        return this.f60059a;
    }

    public final String n() {
        return this.f60062e;
    }

    public final String o() {
        return this.f60061d;
    }

    public final String toString() {
        StringBuilder sbW = w.w("LaunchArgumentParam(tid=", this.f60059a, ", sid=", this.b, ", swuid=");
        androidx.compose.ui.unit.a.z(sbW, this.f60060c, ", userId=", this.f60061d, ", token=");
        androidx.compose.ui.unit.a.z(sbW, this.f60062e, ", phoneNumber=", this.f60063f, ", email=");
        androidx.compose.ui.unit.a.z(sbW, this.f60064g, ", name=", this.f60065h, ", lat=");
        sbW.append(this.f60066i);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", lng=", this.f60067j, ", displayableAddress=");
        androidx.compose.ui.unit.a.z(sbW, this.f60068k, ", city=", this.f60069l, ", area=");
        androidx.compose.ui.unit.a.z(sbW, this.f60070m, ", postalCode=", this.n, ", deeplink=");
        return l.v(sbW, this.o, ")");
    }
}

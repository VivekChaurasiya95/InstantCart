package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35881a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f35886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f35889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f35890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y9 f35891l;

    public x9(String str, String str2, String str3, long j2, long j3, long j4, long j5, boolean z, boolean z2, String str4, Function0 function0, y9 y9Var) {
        function0.getClass();
        this.f35881a = str;
        this.b = str2;
        this.f35882c = str3;
        this.f35883d = j2;
        this.f35884e = j3;
        this.f35885f = j4;
        this.f35886g = j5;
        this.f35887h = z;
        this.f35888i = z2;
        this.f35889j = str4;
        this.f35890k = function0;
        this.f35891l = y9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9)) {
            return false;
        }
        x9 x9Var = (x9) obj;
        return this.f35881a.equals(x9Var.f35881a) && this.b.equals(x9Var.b) && this.f35882c.equals(x9Var.f35882c) && this.f35883d == x9Var.f35883d && this.f35884e == x9Var.f35884e && this.f35885f == x9Var.f35885f && this.f35886g == x9Var.f35886g && this.f35887h == x9Var.f35887h && this.f35888i == x9Var.f35888i && this.f35889j.equals(x9Var.f35889j) && Intrinsics.e(this.f35890k, x9Var.f35890k) && Intrinsics.e(this.f35891l, x9Var.f35891l);
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f35890k, defpackage.w.b(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.b(this.f35881a.hashCode() * 31, 31, this.b), 31, this.f35882c), 31, this.f35883d), 31, this.f35884e), 31, this.f35885f), 31, this.f35886g), 31, this.f35887h), 31, this.f35888i), 31, this.f35889j), 31);
        y9 y9Var = this.f35891l;
        return iE + (y9Var == null ? 0 : y9Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ActiveTimer(key=", this.f35881a, ", restaurantId=", this.b, ", requestId=");
        com.appsflyer.internal.k.r(this.f35883d, this.f35882c, ", closeEpochSeconds=", sbW);
        androidx.camera.camera2.internal.l.C(this.f35884e, ", epochAtConfiguration=", ", elapsedRealtimeAtConfiguration=", sbW);
        sbW.append(this.f35885f);
        androidx.camera.camera2.internal.l.C(this.f35886g, ", warningMinutes=", ", isIrctcFlow=", sbW);
        com.airbnb.lottie.compose.a.A(sbW, this.f35887h, ", suppressModernHeaderMessage=", this.f35888i, ", analyticsType=");
        sbW.append(this.f35889j);
        sbW.append(", elapsedRealtimeMillis=");
        sbW.append(this.f35890k);
        sbW.append(", matchHourContent=");
        sbW.append(this.f35891l);
        sbW.append(")");
        return sbW.toString();
    }
}

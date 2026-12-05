package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35988a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f35995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f35996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f35997k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f35998l;

    public z9(String str, String str2, long j2, long j3, long j4, long j5, boolean z, boolean z2, long j6, boolean z3, boolean z4, Function0 function0) {
        function0.getClass();
        this.f35988a = str;
        this.b = str2;
        this.f35989c = j2;
        this.f35990d = j3;
        this.f35991e = j4;
        this.f35992f = j5;
        this.f35993g = z;
        this.f35994h = z2;
        this.f35995i = j6;
        this.f35996j = z3;
        this.f35997k = z4;
        this.f35998l = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9)) {
            return false;
        }
        z9 z9Var = (z9) obj;
        return this.f35988a.equals(z9Var.f35988a) && this.b.equals(z9Var.b) && this.f35989c == z9Var.f35989c && this.f35990d == z9Var.f35990d && this.f35991e == z9Var.f35991e && this.f35992f == z9Var.f35992f && this.f35993g == z9Var.f35993g && this.f35994h == z9Var.f35994h && this.f35995i == z9Var.f35995i && this.f35996j == z9Var.f35996j && this.f35997k == z9Var.f35997k && Intrinsics.e(this.f35998l, z9Var.f35998l);
    }

    public final int hashCode() {
        return this.f35998l.hashCode() + defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(this.f35988a.hashCode() * 31, 31, this.b), 31, this.f35989c), 31, this.f35990d), 31, this.f35991e), 31, this.f35992f), 31, this.f35993g), 31, this.f35994h), 31, this.f35995i), 31, this.f35996j), 31, this.f35997k);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OutletContext(restaurantId=", this.f35988a, ", requestId=", this.b, ", closeEpochSeconds=");
        sbW.append(this.f35989c);
        androidx.camera.camera2.internal.l.C(this.f35990d, ", serverEpochAtConfiguration=", ", systemEpochAtConfiguration=", sbW);
        sbW.append(this.f35991e);
        androidx.camera.camera2.internal.l.C(this.f35992f, ", elapsedRealtimeAtConfiguration=", ", isOpen=", sbW);
        com.airbnb.lottie.compose.a.A(sbW, this.f35993g, ", isClosingTimerEnabled=", this.f35994h, ", warningMinutes=");
        sbW.append(this.f35995i);
        sbW.append(", isIrctcFlow=");
        sbW.append(this.f35996j);
        sbW.append(", suppressModernHeaderMessage=");
        sbW.append(this.f35997k);
        sbW.append(", elapsedRealtimeMillis=");
        sbW.append(this.f35998l);
        sbW.append(")");
        return sbW.toString();
    }
}

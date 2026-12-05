package in.swiggy.android.perfkit.startup.internal.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62093a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f62094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f62096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f62097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f62098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f62099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f62100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f62101j;

    public b(String str, boolean z, boolean z2, String str2, boolean z3, boolean z4, long j2, Long l2, String str3, boolean z5) {
        this.f62093a = str;
        this.b = z;
        this.f62094c = z2;
        this.f62095d = str2;
        this.f62096e = z3;
        this.f62097f = z4;
        this.f62098g = j2;
        this.f62099h = l2;
        this.f62100i = str3;
        this.f62101j = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f62093a.equals(bVar.f62093a) && this.b == bVar.b && this.f62094c == bVar.f62094c && this.f62095d.equals(bVar.f62095d) && this.f62096e == bVar.f62096e && this.f62097f == bVar.f62097f && this.f62098g == bVar.f62098g && Intrinsics.e(this.f62099h, bVar.f62099h) && this.f62100i.equals(bVar.f62100i) && this.f62101j == bVar.f62101j;
    }

    public final int hashCode() {
        int iC = l.c(w.c(w.c(w.b(w.c(w.c(this.f62093a.hashCode() * 31, 31, this.b), 31, this.f62094c), 31, this.f62095d), 31, this.f62096e), 31, this.f62097f), 31, this.f62098g);
        Long l2 = this.f62099h;
        return Boolean.hashCode(this.f62101j) + w.b((iC + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.f62100i);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("ExitInfoSnapshot(lastExitReason=", this.f62093a, ", lastExitLikelyLmk=", this.b, ", lastExitMemoryLimiterHit=");
        androidx.compose.ui.unit.a.B(sbR, this.f62094c, ", lastExitMemoryLimiterType=", this.f62095d, ", lastExitWasBackground=");
        com.airbnb.lottie.compose.a.A(sbR, this.f62096e, ", lastExitIsNew=", this.f62097f, ", lastExitAgeMs=");
        sbR.append(this.f62098g);
        sbR.append(", lastExitPssMb=");
        sbR.append(this.f62099h);
        sbR.append(", lastExitImportance=");
        sbR.append(this.f62100i);
        sbR.append(", lowMemoryKillReportSupported=");
        sbR.append(this.f62101j);
        sbR.append(")");
        return sbR.toString();
    }
}

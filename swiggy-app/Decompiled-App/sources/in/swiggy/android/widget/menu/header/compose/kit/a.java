package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f75476a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuClosingTimerSeverity f75480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f75481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f75482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f75483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o1 f75484j;

    public /* synthetic */ a(String str, String str2, String str3, MenuClosingTimerSeverity menuClosingTimerSeverity, long j2, long j3, boolean z, int i2) {
        this((i2 & 1) == 0, (i2 & 2) == 0, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? MenuClosingTimerSeverity.Warning : menuClosingTimerSeverity, (i2 & 64) != 0 ? 0L : j2, (i2 & 128) != 0 ? 0L : j3, (i2 & 256) != 0 ? false : z, null);
    }

    public static a a(a aVar, boolean z, String str, String str2, MenuClosingTimerSeverity menuClosingTimerSeverity, long j2, long j3, o1 o1Var, int i2) {
        boolean z2 = aVar.f75476a;
        String str3 = aVar.f75477c;
        MenuClosingTimerSeverity menuClosingTimerSeverity2 = (i2 & 32) != 0 ? aVar.f75480f : menuClosingTimerSeverity;
        long j4 = (i2 & 64) != 0 ? aVar.f75481g : j2;
        long j5 = (i2 & 128) != 0 ? aVar.f75482h : j3;
        boolean z3 = aVar.f75483i;
        str3.getClass();
        menuClosingTimerSeverity2.getClass();
        return new a(z2, z, str3, str, str2, menuClosingTimerSeverity2, j4, j5, z3, o1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f75476a == aVar.f75476a && this.b == aVar.b && Intrinsics.e(this.f75477c, aVar.f75477c) && Intrinsics.e(this.f75478d, aVar.f75478d) && Intrinsics.e(this.f75479e, aVar.f75479e) && this.f75480f == aVar.f75480f && this.f75481g == aVar.f75481g && this.f75482h == aVar.f75482h && this.f75483i == aVar.f75483i && Intrinsics.e(this.f75484j, aVar.f75484j);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((this.f75480f.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(Boolean.hashCode(this.f75476a) * 31, 31, this.b), 31, this.f75477c), 31, this.f75478d), 31, this.f75479e)) * 31, 31, this.f75481g), 31, this.f75482h), 31, this.f75483i);
        o1 o1Var = this.f75484j;
        return iC + (o1Var == null ? 0 : o1Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbQ = com.swiggy.assure.v1.x0.q("MenuClosingTimerUiState(showHeaderMessage=", ", showStickyTimer=", ", headerMessage=", this.f75476a, this.b);
        androidx.compose.ui.unit.a.z(sbQ, this.f75477c, ", stickyMessage=", this.f75478d, ", timerText=");
        sbQ.append(this.f75479e);
        sbQ.append(", severity=");
        sbQ.append(this.f75480f);
        sbQ.append(", shakeAnimationKey=");
        sbQ.append(this.f75481g);
        androidx.camera.camera2.internal.l.C(this.f75482h, ", shakeAnimationIssuedAtMillis=", ", suppressModernHeaderMessage=", sbQ);
        sbQ.append(this.f75483i);
        sbQ.append(", matchHour=");
        sbQ.append(this.f75484j);
        sbQ.append(")");
        return sbQ.toString();
    }

    public a(boolean z, boolean z2, String str, String str2, String str3, MenuClosingTimerSeverity menuClosingTimerSeverity, long j2, long j3, boolean z3, o1 o1Var) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        menuClosingTimerSeverity.getClass();
        this.f75476a = z;
        this.b = z2;
        this.f75477c = str;
        this.f75478d = str2;
        this.f75479e = str3;
        this.f75480f = menuClosingTimerSeverity;
        this.f75481g = j2;
        this.f75482h = j3;
        this.f75483i = z3;
        this.f75484j = o1Var;
    }
}

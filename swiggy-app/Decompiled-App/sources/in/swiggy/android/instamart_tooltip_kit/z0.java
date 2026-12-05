package in.swiggy.android.instamart_tooltip_kit;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f54474a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f54477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f54478f;

    public z0(String str, String str2, int i2, String str3, String str4, boolean z) {
        this.f54474a = z;
        this.b = str;
        this.f54475c = i2;
        this.f54476d = str2;
        this.f54477e = str3;
        this.f54478f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return this.f54474a == z0Var.f54474a && this.b.equals(z0Var.b) && this.f54475c == z0Var.f54475c && this.f54476d.equals(z0Var.f54476d) && this.f54477e.equals(z0Var.f54477e) && this.f54478f.equals(z0Var.f54478f);
    }

    public final int hashCode() {
        return this.f54478f.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f54475c, defpackage.w.b(Boolean.hashCode(this.f54474a) * 31, 31, this.b), 31), 31, this.f54476d), 31, this.f54477e);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("SwitchTooltipCpConfig(isEnabled=", ", description=", this.b, this.f54474a, ", maxDisplaySessions=");
        androidx.compose.ui.unit.a.x(sbH, this.f54475c, ", leftArrowColor=", this.f54476d, ", middleArrowColor=");
        return androidx.camera.camera2.internal.l.w(sbH, this.f54477e, ", rightArrowColor=", this.f54478f, ")");
    }
}

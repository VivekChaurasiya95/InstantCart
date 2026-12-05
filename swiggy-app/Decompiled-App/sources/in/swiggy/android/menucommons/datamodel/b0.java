package in.swiggy.android.menucommons.datamodel;

import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Banner f56043a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56044c;

    public b0(Banner banner, String str, String str2) {
        this.f56043a = banner;
        this.b = str;
        this.f56044c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f56043a.equals(b0Var.f56043a) && this.b.equals(b0Var.b) && this.f56044c.equals(b0Var.f56044c);
    }

    public final int hashCode() {
        return this.f56044c.hashCode() + defpackage.w.b(this.f56043a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchProgressiveProfilingHalfCard(banner=");
        sb.append(this.f56043a);
        sb.append(", widgetId=");
        sb.append(this.b);
        sb.append(", identifier=");
        return androidx.camera.camera2.internal.l.v(sb, this.f56044c, ")");
    }
}

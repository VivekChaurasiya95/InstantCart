package in.swiggy.android.widget.rig.compose.kit;

import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f77632a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77636f;

    public a0(List list, int i2, float f2, boolean z, boolean z2, boolean z3) {
        this.f77632a = list;
        this.b = i2;
        this.f77633c = f2;
        this.f77634d = z;
        this.f77635e = z2;
        this.f77636f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f77632a.equals(a0Var.f77632a) && this.b == a0Var.b && Float.compare(this.f77633c, a0Var.f77633c) == 0 && this.f77634d == a0Var.f77634d && this.f77635e == a0Var.f77635e && this.f77636f == a0Var.f77636f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f77636f) + defpackage.w.c(defpackage.w.c(androidx.appcompat.widget.a1.c(this.f77633c, androidx.camera.camera2.internal.l.b(this.b, this.f77632a.hashCode() * 31, 31), 31), 31, this.f77634d), 31, this.f77635e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigRestaurantCardCarouselUiModel(media=");
        sb.append(this.f77632a);
        sb.append(", selectedIndex=");
        sb.append(this.b);
        sb.append(", imageAspectRatio=");
        com.appsflyer.internal.k.z(sb, this.f77633c, ", parallaxEnabled=", this.f77634d, ", isVisibleForAutoScroll=");
        return com.appsflyer.internal.k.k(sb, this.f77635e, ", isFullyVisible=", this.f77636f, ")");
    }
}

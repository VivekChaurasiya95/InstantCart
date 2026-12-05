package in.swiggy.android.widget.staggered.grid.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78700a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78702d;

    public f(float f2, float f3, float f4, float f5) {
        this.f78700a = f2;
        this.b = f3;
        this.f78701c = f4;
        this.f78702d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f78700a, fVar.f78700a) == 0 && Float.compare(this.b, fVar.b) == 0 && Float.compare(this.f78701c, fVar.f78701c) == 0 && Float.compare(this.f78702d, fVar.f78702d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78702d) + a1.c(this.f78701c, a1.c(this.b, Float.hashCode(this.f78700a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("StaggeredEdgeInsetsDp(left=", this.f78700a, ", top=", this.b, ", right="), this.f78701c, ", bottom=", this.f78702d, ")");
    }
}

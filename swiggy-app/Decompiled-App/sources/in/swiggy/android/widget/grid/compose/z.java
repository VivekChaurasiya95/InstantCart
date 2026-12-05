package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71792a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71794d;

    public z(float f2, float f3, float f4, float f5) {
        this.f71792a = f2;
        this.b = f3;
        this.f71793c = f4;
        this.f71794d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Float.compare(this.f71792a, zVar.f71792a) == 0 && Float.compare(this.b, zVar.b) == 0 && Float.compare(this.f71793c, zVar.f71793c) == 0 && Float.compare(this.f71794d, zVar.f71794d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f71794d) + androidx.appcompat.widget.a1.c(this.f71793c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f71792a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("GridCornerRadiusUiModel(topStartDp=", this.f71792a, ", topEndDp=", this.b, ", bottomStartDp="), this.f71793c, ", bottomEndDp=", this.f71794d, ")");
    }
}

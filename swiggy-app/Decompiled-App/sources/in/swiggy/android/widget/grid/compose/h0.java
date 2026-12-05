package in.swiggy.android.widget.grid.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71607a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f71609d;

    public /* synthetic */ h0(int i2) {
        this((i2 & 1) != 0 ? 0.0f : 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i2 & 4) != 0 ? 0.0f : 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Float.compare(this.f71607a, h0Var.f71607a) == 0 && Float.compare(this.b, h0Var.b) == 0 && Float.compare(this.f71608c, h0Var.f71608c) == 0 && Float.compare(this.f71609d, h0Var.f71609d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f71609d) + androidx.appcompat.widget.a1.c(this.f71608c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f71607a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("GridPadding(left=", this.f71607a, ", top=", this.b, ", right="), this.f71608c, ", bottom=", this.f71609d, ")");
    }

    public h0(float f2, float f3, float f4, float f5) {
        this.f71607a = f2;
        this.b = f3;
        this.f71608c = f4;
        this.f71609d = f5;
    }
}

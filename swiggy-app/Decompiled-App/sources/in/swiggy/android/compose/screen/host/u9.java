package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35701a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35704e;

    public u9(float f2, float f3, float f4, float f5, boolean z) {
        this.f35701a = f2;
        this.b = f3;
        this.f35702c = f4;
        this.f35703d = f5;
        this.f35704e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9)) {
            return false;
        }
        u9 u9Var = (u9) obj;
        return androidx.compose.ui.unit.g.c(this.f35701a, u9Var.f35701a) && androidx.compose.ui.unit.g.c(this.b, u9Var.b) && androidx.compose.ui.unit.g.c(this.f35702c, u9Var.f35702c) && androidx.compose.ui.unit.g.c(6.0f, 6.0f) && androidx.compose.ui.unit.g.c(6.0f, 6.0f) && androidx.compose.ui.unit.g.c(this.f35703d, u9Var.f35703d) && androidx.compose.ui.unit.g.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && this.f35704e == u9Var.f35704e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35704e) + androidx.appcompat.widget.a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.appcompat.widget.a1.c(this.f35703d, androidx.appcompat.widget.a1.c(6.0f, androidx.appcompat.widget.a1.c(6.0f, androidx.appcompat.widget.a1.c(this.f35702c, androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f35701a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strD = androidx.compose.ui.unit.g.d(this.f35701a);
        String strD2 = androidx.compose.ui.unit.g.d(this.b);
        String strD3 = androidx.compose.ui.unit.g.d(this.f35702c);
        String strD4 = androidx.compose.ui.unit.g.d(6.0f);
        String strD5 = androidx.compose.ui.unit.g.d(6.0f);
        String strD6 = androidx.compose.ui.unit.g.d(this.f35703d);
        String strD7 = androidx.compose.ui.unit.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        StringBuilder sbW = defpackage.w.w("MenuCartSurfaceTreatment(horizontalMargin=", strD, ", topMargin=", strD2, ", bottomMargin=");
        androidx.compose.ui.unit.a.z(sbW, strD3, ", parentContentTopPadding=", strD4, ", parentContentHorizontalPadding=");
        androidx.compose.ui.unit.a.z(sbW, strD5, ", parentElevation=", strD6, ", cartElevation=");
        return com.swiggy.assure.v1.x0.n(sbW, strD7, ", showTopGradient=", this.f35704e, ")");
    }
}

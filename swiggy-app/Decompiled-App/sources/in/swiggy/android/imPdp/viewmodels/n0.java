package in.swiggy.android.imPdp.viewmodels;

import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.ViewStyling;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52921a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BackgroundGradient f52924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewStyling f52925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52926g;

    public n0(boolean z, int i2, int i3, String str, BackgroundGradient backgroundGradient, ViewStyling viewStyling, String str2) {
        str.getClass();
        this.f52921a = z;
        this.b = i2;
        this.f52922c = i3;
        this.f52923d = str;
        this.f52924e = backgroundGradient;
        this.f52925f = viewStyling;
        this.f52926g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f52921a == n0Var.f52921a && this.b == n0Var.b && this.f52922c == n0Var.f52922c && Intrinsics.e(this.f52923d, n0Var.f52923d) && Intrinsics.e(this.f52924e, n0Var.f52924e) && Intrinsics.e(this.f52925f, n0Var.f52925f) && this.f52926g.equals(n0Var.f52926g);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f52922c, androidx.camera.camera2.internal.l.b(this.b, Boolean.hashCode(this.f52921a) * 31, 31), 31), 31, this.f52923d);
        BackgroundGradient backgroundGradient = this.f52924e;
        int iHashCode = (iB + (backgroundGradient == null ? 0 : backgroundGradient.hashCode())) * 31;
        ViewStyling viewStyling = this.f52925f;
        return this.f52926g.hashCode() + ((iHashCode + (viewStyling != null ? viewStyling.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("SwitchCalloutUiState(visible=", ", headerMarginTop=", this.b, ", cardMarginTop=", this.f52921a);
        androidx.compose.ui.unit.a.x(sbI, this.f52922c, ", text=", this.f52923d, ", gradient=");
        sbI.append(this.f52924e);
        sbI.append(", logoSize=");
        sbI.append(this.f52925f);
        sbI.append(", logoUrl=");
        return androidx.camera.camera2.internal.l.v(sbI, this.f52926g, ")");
    }
}

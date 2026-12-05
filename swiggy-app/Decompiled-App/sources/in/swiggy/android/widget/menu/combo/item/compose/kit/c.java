package in.swiggy.android.widget.menu.combo.item.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f74981a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f74982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f74983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f74984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f74985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f74986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f74987h;

    public /* synthetic */ c(int i2) {
        this((i2 & 1) != 0 ? 16.0f : 1.0f, (i2 & 2) != 0 ? 0.0f : 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i2 & 8) != 0 ? 0.0f : 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, TextColor.COLOR_SLATE_ALPHA_05, "#0D02060C", false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f74981a, cVar.f74981a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f74982c, cVar.f74982c) == 0 && Float.compare(this.f74983d, cVar.f74983d) == 0 && Float.compare(this.f74984e, cVar.f74984e) == 0 && this.f74985f == cVar.f74985f && Intrinsics.e(this.f74986g, cVar.f74986g) && this.f74987h == cVar.f74987h;
    }

    public final int hashCode() {
        int iC = x0.c(this.f74985f, a1.c(this.f74984e, a1.c(this.f74983d, a1.c(this.f74982c, a1.c(this.b, Float.hashCode(this.f74981a) * 31, 31), 31), 31), 31), 31);
        String str = this.f74986g;
        return Boolean.hashCode(this.f74987h) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("MenuComboHeaderSeparatorUiData(heightDp=", this.f74981a, ", paddingStartDp=", this.b, ", paddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f74982c, ", paddingEndDp=", this.f74983d, ", paddingBottomDp=");
        sbT.append(this.f74984e);
        sbT.append(", color=");
        sbT.append(this.f74985f);
        sbT.append(", serverColorHex=");
        return x0.n(sbT, this.f74986g, ", isDashed=", this.f74987h, ")");
    }

    public c(float f2, float f3, float f4, float f5, float f6, TextColor textColor, String str, boolean z) {
        textColor.getClass();
        this.f74981a = f2;
        this.b = f3;
        this.f74982c = f4;
        this.f74983d = f5;
        this.f74984e = f6;
        this.f74985f = textColor;
        this.f74986g = str;
        this.f74987h = z;
    }
}

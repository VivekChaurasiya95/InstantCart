package in.swiggy.android.dls.compose.inputfield.model;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyle f44406a;
    public final TextStyle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyle f44407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f44408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f44409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f44410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f44411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f44412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f44413i;

    public m(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextColor textColor, float f2, float f3, float f4, float f5, int i2) {
        textStyle.getClass();
        textStyle2.getClass();
        textStyle3.getClass();
        textColor.getClass();
        this.f44406a = textStyle;
        this.b = textStyle2;
        this.f44407c = textStyle3;
        this.f44408d = textColor;
        this.f44409e = f2;
        this.f44410f = f3;
        this.f44411g = f4;
        this.f44412h = f5;
        this.f44413i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f44406a == mVar.f44406a && this.b == mVar.b && this.f44407c == mVar.f44407c && this.f44408d == mVar.f44408d && androidx.compose.ui.unit.g.c(this.f44409e, mVar.f44409e) && androidx.compose.ui.unit.g.c(this.f44410f, mVar.f44410f) && androidx.compose.ui.unit.g.c(this.f44411g, mVar.f44411g) && androidx.compose.ui.unit.g.c(this.f44412h, mVar.f44412h) && this.f44413i == mVar.f44413i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44413i) + a1.c(this.f44412h, a1.c(this.f44411g, a1.c(this.f44410f, a1.c(this.f44409e, x0.c(this.f44408d, (this.f44407c.hashCode() + ((this.b.hashCode() + (this.f44406a.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String strD = androidx.compose.ui.unit.g.d(this.f44409e);
        String strD2 = androidx.compose.ui.unit.g.d(this.f44410f);
        String strD3 = androidx.compose.ui.unit.g.d(this.f44411g);
        String strD4 = androidx.compose.ui.unit.g.d(this.f44412h);
        StringBuilder sb = new StringBuilder("DlsInputFieldSpec(initialTextStyle=");
        sb.append(this.f44406a);
        sb.append(", middleTextStyle=");
        sb.append(this.b);
        sb.append(", targetedTextStyle=");
        sb.append(this.f44407c);
        sb.append(", textColor=");
        sb.append(this.f44408d);
        sb.append(", topMargin=");
        androidx.compose.ui.unit.a.z(sb, strD, ", horizontalMargin=", strD2, ", verticalPadding=");
        androidx.compose.ui.unit.a.z(sb, strD3, ", horizontalPadding=", strD4, ", maxLines=");
        return androidx.camera.camera2.internal.l.r(sb, this.f44413i, ")");
    }
}

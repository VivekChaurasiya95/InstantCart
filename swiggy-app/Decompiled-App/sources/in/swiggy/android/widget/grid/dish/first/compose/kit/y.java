package in.swiggy.android.widget.grid.dish.first.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72274a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f72275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f72277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f72278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final GridDishFirstGradientOrientation f72279g;

    public y(String str, String str2, TextColor textColor, TextColor textColor2, TextColor textColor3, List list, GridDishFirstGradientOrientation gridDishFirstGradientOrientation) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        list.getClass();
        gridDishFirstGradientOrientation.getClass();
        this.f72274a = str;
        this.b = str2;
        this.f72275c = textColor;
        this.f72276d = textColor2;
        this.f72277e = textColor3;
        this.f72278f = list;
        this.f72279g = gridDishFirstGradientOrientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f72274a.equals(yVar.f72274a) && Intrinsics.e(this.b, yVar.b) && this.f72275c == yVar.f72275c && this.f72276d == yVar.f72276d && this.f72277e == yVar.f72277e && Intrinsics.e(this.f72278f, yVar.f72278f) && this.f72279g == yVar.f72279g;
    }

    public final int hashCode() {
        int iHashCode = this.f72274a.hashCode() * 31;
        String str = this.b;
        return this.f72279g.hashCode() + androidx.camera.camera2.internal.l.d(x0.c(this.f72277e, x0.c(this.f72276d, x0.c(this.f72275c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.f72278f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GridDishFirstToingBoldV2RatingUi(valueText=", this.f72274a, ", countText=", this.b, ", iconColor=");
        x0.B(sbW, this.f72275c, ", valueColor=", this.f72276d, ", countColor=");
        sbW.append(this.f72277e);
        sbW.append(", backgroundGradientColors=");
        sbW.append(this.f72278f);
        sbW.append(", backgroundGradientOrientation=");
        sbW.append(this.f72279g);
        sbW.append(")");
        return sbW.toString();
    }
}

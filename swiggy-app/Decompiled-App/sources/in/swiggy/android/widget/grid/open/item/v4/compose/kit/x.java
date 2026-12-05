package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72712a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f72713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f72715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f72716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f72717g;

    public x(String str, String str2, TextStyleV2 textStyleV2, TextColor textColor, Integer num, Integer num2, boolean z) {
        textStyleV2.getClass();
        textColor.getClass();
        this.f72712a = str;
        this.b = str2;
        this.f72713c = textStyleV2;
        this.f72714d = textColor;
        this.f72715e = num;
        this.f72716f = num2;
        this.f72717g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f72712a.equals(xVar.f72712a) && this.b.equals(xVar.b) && this.f72713c == xVar.f72713c && this.f72714d == xVar.f72714d && Intrinsics.e(this.f72715e, xVar.f72715e) && Intrinsics.e(this.f72716f, xVar.f72716f) && this.f72717g == xVar.f72717g;
    }

    public final int hashCode() {
        int iC = x0.c(this.f72714d, com.swiggy.gandalf.widgets.v2.h.b(this.f72713c, defpackage.w.b(this.f72712a.hashCode() * 31, 31, this.b), 31), 31);
        Integer num = this.f72715e;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f72716f;
        return Boolean.hashCode(this.f72717g) + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4PriceFirstTagUiModel(id=", this.f72712a, ", label=", this.b, ", textStyle=");
        j4.s(this.f72714d, this.f72713c, ", textColor=", ", backgroundColorArgb=", sbW);
        a1.A(sbW, this.f72715e, ", strokeColorArgb=", this.f72716f, ", isSwitchStyled=");
        return defpackage.w.q(sbW, this.f72717g, ")");
    }
}

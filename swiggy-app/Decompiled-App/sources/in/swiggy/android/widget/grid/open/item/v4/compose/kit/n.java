package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72667a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f72668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f72670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f72671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OpenItemV4BadgeType f72672g;

    public n(String str, TextColor textColor, Integer num, String str2, Float f2, Float f3, OpenItemV4BadgeType openItemV4BadgeType) {
        str.getClass();
        textColor.getClass();
        openItemV4BadgeType.getClass();
        this.f72667a = str;
        this.b = textColor;
        this.f72668c = num;
        this.f72669d = str2;
        this.f72670e = f2;
        this.f72671f = f3;
        this.f72672g = openItemV4BadgeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f72667a, nVar.f72667a) && this.b == nVar.b && Intrinsics.e(this.f72668c, nVar.f72668c) && Intrinsics.e(this.f72669d, nVar.f72669d) && Intrinsics.e(this.f72670e, nVar.f72670e) && Intrinsics.e(this.f72671f, nVar.f72671f) && this.f72672g == nVar.f72672g;
    }

    public final int hashCode() {
        int iC = x0.c(this.b, this.f72667a.hashCode() * 31, 31);
        Integer num = this.f72668c;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f72669d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.f72670e;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f72671f;
        return this.f72672g.hashCode() + ((iHashCode3 + (f3 != null ? f3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("OpenItemV4BadgeUiModel(text=", this.f72667a, ", textColor=", this.b, ", backgroundColorArgb=");
        a1.y(this.f72668c, ", imageUrl=", this.f72669d, ", imageWidthDp=", sbS);
        sbS.append(this.f72670e);
        sbS.append(", imageHeightDp=");
        sbS.append(this.f72671f);
        sbS.append(", badgeType=");
        sbS.append(this.f72672g);
        sbS.append(")");
        return sbS.toString();
    }
}

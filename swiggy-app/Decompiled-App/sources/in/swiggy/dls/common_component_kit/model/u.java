package in.swiggy.dls.common_component_kit.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79713a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CardThemeColor f79714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f79715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f79716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f79717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f79718g;

    public u(String str, TextColor textColor, CardThemeColor cardThemeColor, TextStyleV2 textStyleV2, Integer num, Integer num2, in.swiggy.android.dls.imageloading.e eVar) {
        cardThemeColor.getClass();
        textStyleV2.getClass();
        this.f79713a = str;
        this.b = textColor;
        this.f79714c = cardThemeColor;
        this.f79715d = textStyleV2;
        this.f79716e = num;
        this.f79717f = num2;
        this.f79718g = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f79713a, uVar.f79713a) && this.b == uVar.b && this.f79714c == uVar.f79714c && this.f79715d == uVar.f79715d && Intrinsics.e(this.f79716e, uVar.f79716e) && Intrinsics.e(this.f79717f, uVar.f79717f) && Intrinsics.e(this.f79718g, uVar.f79718g);
    }

    public final int hashCode() {
        String str = this.f79713a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextColor textColor = this.b;
        int iB = com.swiggy.gandalf.widgets.v2.h.b(this.f79715d, (this.f79714c.hashCode() + ((iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31)) * 31, 31);
        Integer num = this.f79716e;
        int iHashCode2 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f79717f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f79718g;
        return iHashCode3 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("Tooltip(text=", this.f79713a, ", textColor=", this.b, ", backgroundColor=");
        sbS.append(this.f79714c);
        sbS.append(", textFontName=");
        sbS.append(this.f79715d);
        sbS.append(", frequency=");
        a1.A(sbS, this.f79716e, ", duration=", this.f79717f, ", iconData=");
        sbS.append(this.f79718g);
        sbS.append(")");
        return sbS.toString();
    }
}

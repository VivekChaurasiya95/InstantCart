package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83924a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f83925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f83926d;

    public o(String str, TextColor textColor, TextStyleV2 textStyleV2, Integer num) {
        str.getClass();
        textColor.getClass();
        this.f83924a = str;
        this.b = textColor;
        this.f83925c = textStyleV2;
        this.f83926d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f83924a, oVar.f83924a) && this.b == oVar.b && this.f83925c == oVar.f83925c && Intrinsics.e(this.f83926d, oVar.f83926d);
    }

    public final int hashCode() {
        int iC = com.swiggy.assure.v1.x0.c(this.b, this.f83924a.hashCode() * 31, 31);
        TextStyleV2 textStyleV2 = this.f83925c;
        int iHashCode = (iC + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        Integer num = this.f83926d;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("FlippingTexts(text=", this.f83924a, ", color=", this.b, ", textStyleV2=");
        sbS.append(this.f83925c);
        sbS.append(", customColor=");
        sbS.append(this.f83926d);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ o(int i2, TextColor textColor, TextStyleV2 textStyleV2, String str) {
        this(str, textColor, (i2 & 4) != 0 ? null : textStyleV2, (Integer) null);
    }
}

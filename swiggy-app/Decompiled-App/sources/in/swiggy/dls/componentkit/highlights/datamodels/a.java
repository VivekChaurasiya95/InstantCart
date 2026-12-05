package in.swiggy.dls.componentkit.highlights.datamodels;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80903a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f80904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f80905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f80906e;

    public a(String str, TextColor textColor, TextColor textColor2, e eVar, TextStyleV2 textStyleV2) {
        str.getClass();
        this.f80903a = str;
        this.b = textColor;
        this.f80904c = textColor2;
        this.f80905d = eVar;
        this.f80906e = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f80903a, aVar.f80903a) && this.b == aVar.b && this.f80904c == aVar.f80904c && Intrinsics.e(this.f80905d, aVar.f80905d) && this.f80906e == aVar.f80906e;
    }

    public final int hashCode() {
        int iHashCode = this.f80903a.hashCode() * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextColor textColor2 = this.f80904c;
        int iHashCode3 = (iHashCode2 + (textColor2 == null ? 0 : textColor2.hashCode())) * 31;
        e eVar = this.f80905d;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f80906e;
        return iHashCode4 + (textStyleV2 != null ? textStyleV2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = h.s("HighlightItem(title=", this.f80903a, ", textColour=", this.b, ", bgColour=");
        sbS.append(this.f80904c);
        sbS.append(", logo=");
        sbS.append(this.f80905d);
        sbS.append(", textStyle=");
        sbS.append(this.f80906e);
        sbS.append(")");
        return sbS.toString();
    }
}

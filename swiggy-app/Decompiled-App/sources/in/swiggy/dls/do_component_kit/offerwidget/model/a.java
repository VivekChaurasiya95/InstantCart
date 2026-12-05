package in.swiggy.dls.do_component_kit.offerwidget.model;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82949a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f82950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82951d;

    public a(String str, TextColor textColor, TextStyleV2 textStyleV2, in.swiggy.android.dls.imageloading.e eVar) {
        this.f82949a = str;
        this.b = textColor;
        this.f82950c = textStyleV2;
        this.f82951d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82949a, aVar.f82949a) && this.b == aVar.b && this.f82950c == aVar.f82950c && Intrinsics.e(this.f82951d, aVar.f82951d);
    }

    public final int hashCode() {
        String str = this.f82949a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f82950c;
        int iHashCode3 = (iHashCode2 + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f82951d;
        return iHashCode3 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("DisplayState(text=", this.f82949a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f82950c);
        sbS.append(", logo=");
        sbS.append(this.f82951d);
        sbS.append(")");
        return sbS.toString();
    }
}

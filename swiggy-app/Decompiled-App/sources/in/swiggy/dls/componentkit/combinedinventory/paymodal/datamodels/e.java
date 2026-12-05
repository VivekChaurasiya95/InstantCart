package in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels;

import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80278a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f80279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f80280d;

    public e(String str, TextColor textColor, TextStyleV2 textStyleV2, boolean z) {
        this.f80278a = str;
        this.b = textColor;
        this.f80279c = textStyleV2;
        this.f80280d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f80278a.equals(eVar.f80278a) && this.b == eVar.b && this.f80279c == eVar.f80279c && this.f80280d == eVar.f80280d;
    }

    public final int hashCode() {
        int iHashCode = this.f80278a.hashCode() * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f80279c;
        return Boolean.hashCode(this.f80280d) + ((iHashCode2 + (textStyleV2 != null ? textStyleV2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("SubTextDisplayState(text=", this.f80278a, ", color=", this.b, ", style=");
        sbS.append(this.f80279c);
        sbS.append(", shouldDesaturateImage=");
        sbS.append(this.f80280d);
        sbS.append(")");
        return sbS.toString();
    }
}

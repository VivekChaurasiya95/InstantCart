package in.swiggy.android.widget.didyoumean.v3.compose.kit;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70257a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f70258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f70259d;

    public a(int i2, TextColor textColor, TextStyleV2 textStyleV2, String str) {
        textStyleV2 = (i2 & 2) != 0 ? null : textStyleV2;
        textColor = (i2 & 4) != 0 ? null : textColor;
        boolean z = (i2 & 8) == 0;
        str.getClass();
        this.f70257a = str;
        this.b = textStyleV2;
        this.f70258c = textColor;
        this.f70259d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f70257a, aVar.f70257a) && this.b == aVar.b && this.f70258c == aVar.f70258c && this.f70259d == aVar.f70259d;
    }

    public final int hashCode() {
        int iHashCode = this.f70257a.hashCode() * 31;
        TextStyleV2 textStyleV2 = this.b;
        int iHashCode2 = (iHashCode + (textStyleV2 == null ? 0 : textStyleV2.hashCode())) * 31;
        TextColor textColor = this.f70258c;
        return Boolean.hashCode(this.f70259d) + ((iHashCode2 + (textColor != null ? textColor.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "DidYouMeanV3TextSegment(text=" + this.f70257a + ", textStyle=" + this.b + ", textColor=" + this.f70258c + ", isUnderlined=" + this.f70259d + ")";
    }
}

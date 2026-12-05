package in.swiggy.android.blpathways.tutorial;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30644a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f30645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f30646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f30647e;

    public i(String str) {
        TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f30644a = str;
        this.b = textStyleV2;
        this.f30645c = textColor;
        this.f30646d = 16.0f;
        this.f30647e = 40.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f30644a, iVar.f30644a) && this.b == iVar.b && this.f30645c == iVar.f30645c && Float.compare(this.f30646d, iVar.f30646d) == 0 && Float.compare(this.f30647e, iVar.f30647e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f30647e) + a1.c(this.f30646d, x0.c(this.f30645c, com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f30644a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TutorialLabelData(text=");
        sb.append(this.f30644a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textColor=");
        sb.append(this.f30645c);
        sb.append(", marginStartDp=");
        sb.append(this.f30646d);
        sb.append(", marginBottomDp=");
        return androidx.activity.a.h(this.f30647e, ")", sb);
    }
}

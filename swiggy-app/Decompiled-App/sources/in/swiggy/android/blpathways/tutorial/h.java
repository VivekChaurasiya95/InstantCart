package in.swiggy.android.blpathways.tutorial;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30641a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f30642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f30643d;

    public h(String str) {
        TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        this.f30641a = str;
        this.b = textStyleV2;
        this.f30642c = textColor;
        this.f30643d = 55.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f30641a, hVar.f30641a) && this.b == hVar.b && this.f30642c == hVar.f30642c && Float.compare(this.f30643d, hVar.f30643d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f30643d) + x0.c(this.f30642c, com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f30641a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "TutorialContinueData(text=" + this.f30641a + ", textStyle=" + this.b + ", textColor=" + this.f30642c + ", marginTopDp=" + this.f30643d + ")";
    }
}

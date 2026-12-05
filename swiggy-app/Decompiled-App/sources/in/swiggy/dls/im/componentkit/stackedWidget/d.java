package in.swiggy.dls.im.componentkit.stackedWidget;

import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f84295a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f84296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f84297d;

    public d(TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextStyleV2 textStyleV4, TextStyleV2 textStyleV5) {
        textStyleV2.getClass();
        textStyleV3.getClass();
        textStyleV4.getClass();
        textStyleV5.getClass();
        this.f84295a = textStyleV2;
        this.b = textStyleV3;
        this.f84296c = textStyleV4;
        this.f84297d = textStyleV5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f84295a == dVar.f84295a && this.b == dVar.b && this.f84296c == dVar.f84296c && this.f84297d == dVar.f84297d;
    }

    public final int hashCode() {
        return this.f84297d.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f84296c, com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f84295a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "TabFontStyles(selectedTitleStyle=" + this.f84295a + ", unselectedTitleStyle=" + this.b + ", selectedSubtitleStyle=" + this.f84296c + ", unselectedSubtitleStyle=" + this.f84297d + ")";
    }
}

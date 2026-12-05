package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77638a;
    public final TextStyleV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f77639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IconColor f77640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f77641e;

    public b(String str, TextStyleV2 textStyleV2, TextColor textColor, IconColor iconColor, float f2) {
        textStyleV2.getClass();
        textColor.getClass();
        iconColor.getClass();
        this.f77638a = str;
        this.b = textStyleV2;
        this.f77639c = textColor;
        this.f77640d = iconColor;
        this.f77641e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f77638a.equals(bVar.f77638a) && this.b == bVar.b && this.f77639c == bVar.f77639c && this.f77640d == bVar.f77640d && Float.compare(this.f77641e, bVar.f77641e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77641e) + ((this.f77640d.hashCode() + com.swiggy.assure.v1.x0.c(this.f77639c, com.swiggy.gandalf.widgets.v2.h.b(this.b, this.f77638a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigBaseHeaderActionUiModel(title=");
        sb.append(this.f77638a);
        sb.append(", textStyle=");
        sb.append(this.b);
        sb.append(", textColor=");
        sb.append(this.f77639c);
        sb.append(", chevronColor=");
        sb.append(this.f77640d);
        sb.append(", itemSpacingDp=");
        return androidx.activity.a.h(this.f77641e, ")", sb);
    }
}

package in.swiggy.android.instamart_widgets_kit.utils;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.h;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f55053a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f55054c;

    public b(Integer num, Integer num2, Integer num3) {
        this.f55053a = num;
        this.b = num2;
        this.f55054c = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f55053a.equals(bVar.f55053a) && this.b.equals(bVar.b) && this.f55054c.equals(bVar.f55054c);
    }

    public final int hashCode() {
        return this.f55054c.hashCode() + h.d(this.b, h.d(this.f55053a, Boolean.hashCode(false) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarginItemDecorationParams(vertical=false, firstItemSpacing=");
        sb.append(this.f55053a);
        sb.append(", lastItemSpacing=");
        sb.append(this.b);
        sb.append(", middleItemsSpacing=");
        return a1.l(sb, this.f55054c, ")");
    }
}

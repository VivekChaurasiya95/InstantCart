package in.swiggy.dls.common_component_kit.util;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.h;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f79765a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f79766c;

    public b(Integer num, Integer num2, Integer num3) {
        this.f79765a = num;
        this.b = num2;
        this.f79766c = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f79765a.equals(bVar.f79765a) && this.b.equals(bVar.b) && this.f79766c.equals(bVar.f79766c);
    }

    public final int hashCode() {
        return this.f79766c.hashCode() + h.d(this.b, h.d(this.f79765a, Boolean.hashCode(true) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarginItemDecorationParams(vertical=true, firstItemSpacing=");
        sb.append(this.f79765a);
        sb.append(", lastItemSpacing=");
        sb.append(this.b);
        sb.append(", middleItemsSpacing=");
        return a1.l(sb, this.f79766c, ")");
    }
}

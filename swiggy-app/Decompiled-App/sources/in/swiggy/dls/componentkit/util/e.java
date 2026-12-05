package in.swiggy.dls.componentkit.util;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f82239a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f82240c;

    public e(Integer num, Integer num2, Integer num3) {
        this.f82239a = num;
        this.b = num2;
        this.f82240c = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f82239a.equals(eVar.f82239a) && this.b.equals(eVar.b) && this.f82240c.equals(eVar.f82240c);
    }

    public final int hashCode() {
        return this.f82240c.hashCode() + com.swiggy.gandalf.widgets.v2.h.d(this.b, com.swiggy.gandalf.widgets.v2.h.d(this.f82239a, Boolean.hashCode(false) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarginItemDecorationParams(vertical=false, firstItemSpacing=");
        sb.append(this.f82239a);
        sb.append(", lastItemSpacing=");
        sb.append(this.b);
        sb.append(", middleItemsSpacing=");
        return a1.l(sb, this.f82240c, ")");
    }
}

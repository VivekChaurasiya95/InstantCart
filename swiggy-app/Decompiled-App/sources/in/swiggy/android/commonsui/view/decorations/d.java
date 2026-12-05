package in.swiggy.android.commonsui.view.decorations;

import com.swiggy.gandalf.widgets.v2.h;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32788a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f32789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f32790d;

    public d(boolean z, Integer num, Integer num2, Integer num3) {
        this.f32788a = z;
        this.b = num;
        this.f32789c = num2;
        this.f32790d = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f32788a == dVar.f32788a && this.b.equals(dVar.b) && this.f32789c.equals(dVar.f32789c) && this.f32790d.equals(dVar.f32790d);
    }

    public final int hashCode() {
        return this.f32790d.hashCode() + h.d(this.f32789c, h.d(this.b, Boolean.hashCode(this.f32788a) * 31, 31), 31);
    }

    public final String toString() {
        return "LinearLayoutMarginDecorationParams(vertical=" + this.f32788a + ", firstItemSpacing=" + this.b + ", lastItemSpacing=" + this.f32789c + ", middleItemsSpacing=" + this.f32790d + ")";
    }
}

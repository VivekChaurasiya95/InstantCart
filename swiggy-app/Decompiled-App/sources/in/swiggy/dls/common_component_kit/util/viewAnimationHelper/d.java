package in.swiggy.dls.common_component_kit.util.viewAnimationHelper;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f79790a;
    public final int b;

    public d(View view, int i2) {
        this.f79790a = view;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f79790a.equals(dVar.f79790a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f79790a.hashCode() * 31);
    }

    public final String toString() {
        return "LinkedHeightView(view=" + this.f79790a + ", initialHeight=" + this.b + ")";
    }
}

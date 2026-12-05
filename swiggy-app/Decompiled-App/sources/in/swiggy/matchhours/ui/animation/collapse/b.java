package in.swiggy.matchhours.ui.animation.collapse;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f85181a;
    public final View b;

    public b(View view, View view2) {
        this.f85181a = view;
        this.b = view2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f85181a.equals(bVar.f85181a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f85181a.hashCode() * 31);
    }

    public final String toString() {
        return "CollapseAnimationViews(offerMessagePrimary=" + this.f85181a + ", offerContainer=" + this.b + ")";
    }
}

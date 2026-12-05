package in.swiggy.matchhours.ui.animation.expand;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f85192a;
    public final TextView b;

    public c(View view, TextView textView) {
        this.f85192a = view;
        this.b = textView;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f85192a.equals(cVar.f85192a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f85192a.hashCode() * 31);
    }

    public final String toString() {
        return "ExpandAnimationViews(offerContainer=" + this.f85192a + ", offerMessagePrimary=" + this.b + ")";
    }
}

package in.swiggy.matchhours.ui.animation.message;

import android.widget.TextView;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f85216a;
    public final TextView b;

    public b(TextView textView, TextView textView2) {
        this.f85216a = textView;
        this.b = textView2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f85216a.equals(bVar.f85216a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f85216a.hashCode() * 31);
    }

    public final String toString() {
        return "OfferMessageViews(primaryText=" + this.f85216a + ", secondaryText=" + this.b + ")";
    }
}

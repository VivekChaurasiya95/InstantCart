package in.swiggy.android.dls.titleBar.state;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.widget.griddishfirst.view.di.a {
    public final TextColor b;

    public e(TextColor textColor) {
        textColor.getClass();
        this.b = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.b == ((e) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(8) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Circular(backgroundColor=" + this.b + ", padding=8)";
    }
}

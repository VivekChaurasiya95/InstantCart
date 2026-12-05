package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81868a;
    public final TextColor b;

    public f0(String str, TextColor textColor) {
        textColor.getClass();
        this.f81868a = str;
        this.b = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f81868a.equals(f0Var.f81868a) && this.b == f0Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81868a.hashCode() * 31);
    }

    public final String toString() {
        return "TextMessage(text=" + this.f81868a + ", color=" + this.b + ")";
    }
}

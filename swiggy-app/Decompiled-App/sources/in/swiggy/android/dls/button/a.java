package in.swiggy.android.dls.button;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f44023a;
    public final int b;

    public a(int i2, TextColor textColor) {
        textColor.getClass();
        this.f44023a = textColor;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f44023a == aVar.f44023a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f44023a.hashCode() * 31);
    }

    public final String toString() {
        return "ButtonStrokeConfig(strokeColor=" + this.f44023a + ", radius=" + this.b + ")";
    }
}

package in.swiggy.android.dls.textview;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f45206k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextColor f45207l;

    public b(TextColor textColor, TextColor textColor2) {
        textColor.getClass();
        textColor2.getClass();
        this.f45206k = textColor;
        this.f45207l = textColor2;
    }

    public final TextColor J0() {
        return this.f45207l;
    }

    public final TextColor K0() {
        return this.f45206k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f45206k == bVar.f45206k && this.f45207l == bVar.f45207l;
    }

    public final int hashCode() {
        return this.f45207l.hashCode() + (this.f45206k.hashCode() * 31);
    }

    public final String toString() {
        return "EnabledDisabled(enabledColor=" + this.f45206k + ", disabledColor=" + this.f45207l + ")";
    }
}

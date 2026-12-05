package in.swiggy.android.widget.restaurant.card.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends k.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77101d;

    public u(String str) {
        this.f77101d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && this.f77101d.equals(((u) obj).f77101d);
    }

    public final int hashCode() {
        return this.f77101d.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FreeDel(text=", this.f77101d, ")");
    }
}

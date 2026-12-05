package in.swiggy.android.widget.restaurant.card.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76818a;

    public b(String str) {
        this.f76818a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f76818a.equals(((b) obj).f76818a);
    }

    public final int hashCode() {
        return this.f76818a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Plain(text=", this.f76818a, ")");
    }
}

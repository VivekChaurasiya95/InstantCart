package in.swiggy.android.widget.restaurant.card.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77040a;

    public o(String str) {
        this.f77040a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f77040a.equals(((o) obj).f77040a);
    }

    public final int hashCode() {
        return this.f77040a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Store(imageId=", this.f77040a, ")");
    }
}

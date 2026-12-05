package in.swiggy.android.widget.restaurant.card.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77030a;

    public n(String str) {
        this.f77030a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f77030a.equals(((n) obj).f77030a);
    }

    public final int hashCode() {
        return this.f77030a.hashCode() * 31;
    }

    public final String toString() {
        return defpackage.w.D("Item(imageId=", this.f77030a, ", description=)");
    }
}

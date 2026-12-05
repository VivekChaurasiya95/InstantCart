package arrow.core;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget_item_large_dinersone_restaurant.di.a f12913a;

    public a(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar) {
        this.f12913a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof a) && this.f12913a.equals(((a) obj).f12913a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f12913a.hashCode();
    }

    public final String toString() {
        return "Left(a=" + this.f12913a + ")";
    }
}

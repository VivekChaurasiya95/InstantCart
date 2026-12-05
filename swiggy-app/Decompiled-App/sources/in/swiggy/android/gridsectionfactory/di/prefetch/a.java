package in.swiggy.android.gridsectionfactory.di.prefetch;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f51707a;
    public final in.swiggy.android.commonsui.model.a b;

    public a(int i2, in.swiggy.android.commonsui.model.a aVar) {
        this.f51707a = i2;
        this.b = aVar;
    }

    public final in.swiggy.android.commonsui.model.a a() {
        return this.b;
    }

    public final int b() {
        return this.f51707a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f51707a == aVar.f51707a && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f51707a) * 31);
    }

    public final String toString() {
        return "PreFetchItem(layoutResId=" + this.f51707a + ", info=" + this.b + ")";
    }
}

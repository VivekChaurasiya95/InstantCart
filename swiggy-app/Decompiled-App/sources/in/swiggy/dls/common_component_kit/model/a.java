package in.swiggy.dls.common_component_kit.model;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f79610a;
    public final int b;

    public a(boolean z, int i2) {
        this.f79610a = z;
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
        return this.f79610a == aVar.f79610a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f79610a) * 31);
    }

    public final String toString() {
        return "AutoHide(hide=" + this.f79610a + ", duration=" + this.b + ")";
    }
}

package in.swiggy.android.menupage;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56189a;
    public final DescriptionType b;

    public b(int i2, DescriptionType descriptionType) {
        descriptionType.getClass();
        this.f56189a = i2;
        this.b = descriptionType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f56189a == bVar.f56189a && this.b == bVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f56189a) * 31);
    }

    public final String toString() {
        return "DescriptionClickedMapper(lId=" + this.f56189a + ", descriptionType=" + this.b + ")";
    }
}

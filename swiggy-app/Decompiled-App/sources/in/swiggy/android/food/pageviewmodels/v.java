package in.swiggy.android.food.pageviewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f50959a;
    public final boolean b;

    public v(boolean z, boolean z2) {
        this.f50959a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f50959a == vVar.f50959a && this.b == vVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f50959a) * 31);
    }

    public final String toString() {
        return "BottomBarTranslationOverride(enabled=" + this.f50959a + ", prepareForBauAnimation=" + this.b + ")";
    }
}

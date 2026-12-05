package in.swiggy.android.mxn.feature.habitforming;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f58894a;

    public e(c cVar) {
        this.f58894a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f58894a.equals(((e) obj).f58894a);
    }

    public final int hashCode() {
        return this.f58894a.hashCode();
    }

    public final String toString() {
        return "ShowHabitFormationOnBoarding(data=" + this.f58894a + ")";
    }
}

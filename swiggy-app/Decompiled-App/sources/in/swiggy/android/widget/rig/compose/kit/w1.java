package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77843a;

    public w1(String str) {
        this.f77843a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1) && this.f77843a.equals(((w1) obj).f77843a);
    }

    public final int hashCode() {
        return this.f77843a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("RigToingOfferUiModel(text=", this.f77843a, ")");
    }
}

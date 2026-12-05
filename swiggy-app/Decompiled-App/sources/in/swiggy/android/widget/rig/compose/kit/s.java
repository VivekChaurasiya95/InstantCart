package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77799a;
    public final RigOptimisedOfferIcon b;

    public s(String str, RigOptimisedOfferIcon rigOptimisedOfferIcon) {
        rigOptimisedOfferIcon.getClass();
        this.f77799a = str;
        this.b = rigOptimisedOfferIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f77799a.equals(sVar.f77799a) && this.b == sVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f77799a.hashCode() * 31);
    }

    public final String toString() {
        return "RigOptimisedOfferUiModel(text=" + this.f77799a + ", icon=" + this.b + ")";
    }
}

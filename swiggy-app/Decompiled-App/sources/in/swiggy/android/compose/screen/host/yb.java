package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class yb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35945a;
    public final boolean b;

    public yb(boolean z, boolean z2) {
        this.f35945a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb)) {
            return false;
        }
        yb ybVar = (yb) obj;
        return this.f35945a == ybVar.f35945a && this.b == ybVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f35945a) * 31);
    }

    public final String toString() {
        return "MenuFilterDecorationState(hasFreebie=" + this.f35945a + ", hasFeedbackBanner=" + this.b + ")";
    }
}

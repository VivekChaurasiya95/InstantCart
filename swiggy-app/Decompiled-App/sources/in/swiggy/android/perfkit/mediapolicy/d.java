package in.swiggy.android.perfkit.mediapolicy;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaPolicyMode f61923a;

    public d(MediaPolicyMode mediaPolicyMode) {
        mediaPolicyMode.getClass();
        this.f61923a = mediaPolicyMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f61923a == ((d) obj).f61923a;
    }

    public final int hashCode() {
        return this.f61923a.hashCode();
    }

    public final String toString() {
        return "MediaPolicyConfig(mode=" + this.f61923a + ")";
    }
}

package in.swiggy.android.contextualtriggerkit.models;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39074a;

    public b(boolean z) {
        this.f39074a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f39074a == ((b) obj).f39074a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f39074a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("HideContextualTrigger(sendDismissEvent=", ")", this.f39074a);
    }
}

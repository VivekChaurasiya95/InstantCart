package in.swiggy.android.perfkit.memory;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61930a;

    public d(boolean z) {
        this.f61930a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f61930a == ((d) obj).f61930a;
    }

    public final int hashCode() {
        return Long.hashCode(300000L) + (Boolean.hashCode(this.f61930a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Config(enabled=", ", trimMaxAgeMs=300000)", this.f61930a);
    }
}

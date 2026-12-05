package in.swiggy.android.screenshotcapture.kit;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SkipReason f63333a;

    public d(SkipReason skipReason) {
        skipReason.getClass();
        this.f63333a = skipReason;
    }

    public final SkipReason a() {
        return this.f63333a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f63333a == ((d) obj).f63333a;
    }

    public final int hashCode() {
        return this.f63333a.hashCode();
    }

    public final String toString() {
        return "Skipped(reason=" + this.f63333a + ")";
    }
}

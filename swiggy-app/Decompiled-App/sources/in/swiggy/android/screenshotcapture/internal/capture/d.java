package in.swiggy.android.screenshotcapture.internal.capture;

import in.swiggy.android.screenshotcapture.kit.SkipReason;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SkipReason f63035a;

    public d(SkipReason skipReason) {
        skipReason.getClass();
        this.f63035a = skipReason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f63035a == ((d) obj).f63035a;
    }

    public final int hashCode() {
        return this.f63035a.hashCode();
    }

    public final String toString() {
        return "Skipped(reason=" + this.f63035a + ")";
    }
}

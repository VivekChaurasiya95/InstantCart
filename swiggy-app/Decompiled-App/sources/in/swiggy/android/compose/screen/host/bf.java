package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;

/* JADX INFO: loaded from: classes5.dex */
public final class bf implements cf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NudgeOfferDetails f34703a;

    public bf(NudgeOfferDetails nudgeOfferDetails) {
        this.f34703a = nudgeOfferDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bf) && this.f34703a.equals(((bf) obj).f34703a);
    }

    public final int hashCode() {
        return this.f34703a.hashCode();
    }

    public final String toString() {
        return "Progress(details=" + this.f34703a + ")";
    }
}

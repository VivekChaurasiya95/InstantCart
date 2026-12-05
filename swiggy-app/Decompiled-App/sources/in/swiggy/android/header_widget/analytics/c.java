package in.swiggy.android.header_widget.analytics;

import com.google.android.gms.ads.y;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PmmHeaderAnalyticsEvent$Interaction f51756d;

    public c(PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction) {
        pmmHeaderAnalyticsEvent$Interaction.getClass();
        this.f51756d = pmmHeaderAnalyticsEvent$Interaction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f51756d == ((c) obj).f51756d;
    }

    public final int hashCode() {
        return this.f51756d.hashCode();
    }

    public final String toString() {
        return "AccountEvent(interaction=" + this.f51756d + ")";
    }
}

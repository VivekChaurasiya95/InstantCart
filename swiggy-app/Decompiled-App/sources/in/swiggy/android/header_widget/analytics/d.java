package in.swiggy.android.header_widget.analytics;

import com.google.android.gms.ads.y;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PmmHeaderAnalyticsEvent$Interaction f51757d;

    public d(PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction) {
        pmmHeaderAnalyticsEvent$Interaction.getClass();
        this.f51757d = pmmHeaderAnalyticsEvent$Interaction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f51757d == ((d) obj).f51757d;
    }

    public final int hashCode() {
        return this.f51757d.hashCode();
    }

    public final String toString() {
        return "AddressEvent(interaction=" + this.f51757d + ")";
    }
}

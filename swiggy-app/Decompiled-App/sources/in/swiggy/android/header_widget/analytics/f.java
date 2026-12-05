package in.swiggy.android.header_widget.analytics;

import com.google.android.gms.ads.y;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.d f51758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.b f51759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PmmHeaderAnalyticsEvent$Interaction f51760f;

    public f(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.b bVar, PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction) {
        pmmHeaderAnalyticsEvent$Interaction.getClass();
        this.f51758d = dVar;
        this.f51759e = bVar;
        this.f51760f = pmmHeaderAnalyticsEvent$Interaction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f51758d.equals(fVar.f51758d) && this.f51759e.equals(fVar.f51759e) && this.f51760f == fVar.f51760f;
    }

    public final int hashCode() {
        return this.f51760f.hashCode() + ((this.f51759e.hashCode() + (this.f51758d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ElongatedEvent(pmm=" + this.f51758d + ", elongatedLogo=" + this.f51759e + ", interaction=" + this.f51760f + ")";
    }
}

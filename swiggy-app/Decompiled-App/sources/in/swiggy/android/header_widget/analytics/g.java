package in.swiggy.android.header_widget.analytics;

import com.google.android.gms.ads.y;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.d f51761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.b f51762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PmmHeaderAnalyticsEvent$Interaction f51763f;

    public g(in.swiggy.android.tejas.feature.header.model.d dVar, in.swiggy.android.tejas.feature.header.model.b bVar, PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction) {
        pmmHeaderAnalyticsEvent$Interaction.getClass();
        this.f51761d = dVar;
        this.f51762e = bVar;
        this.f51763f = pmmHeaderAnalyticsEvent$Interaction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f51761d.equals(gVar.f51761d) && this.f51762e.equals(gVar.f51762e) && this.f51763f == gVar.f51763f;
    }

    public final int hashCode() {
        return this.f51763f.hashCode() + ((this.f51762e.hashCode() + (this.f51761d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LogoEvent(pmm=" + this.f51761d + ", elongatedLogo=" + this.f51762e + ", interaction=" + this.f51763f + ")";
    }
}

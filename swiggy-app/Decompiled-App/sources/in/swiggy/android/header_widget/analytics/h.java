package in.swiggy.android.header_widget.analytics;

import com.google.android.gms.ads.y;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.d f51764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PmmHeaderAnalyticsEvent$Interaction f51765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f51766f;

    public h(in.swiggy.android.tejas.feature.header.model.d dVar, PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction, boolean z) {
        pmmHeaderAnalyticsEvent$Interaction.getClass();
        this.f51764d = dVar;
        this.f51765e = pmmHeaderAnalyticsEvent$Interaction;
        this.f51766f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f51764d.equals(hVar.f51764d) && this.f51765e == hVar.f51765e && this.f51766f == hVar.f51766f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f51766f) + ((this.f51765e.hashCode() + (this.f51764d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoryEvent(pmm=");
        sb.append(this.f51764d);
        sb.append(", interaction=");
        sb.append(this.f51765e);
        sb.append(", isClickCloseIconEvent=");
        return w.q(sb, this.f51766f, ")");
    }
}

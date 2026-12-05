package in.swiggy.android.header_widget.analytics;

import com.google.android.gms.ads.y;
import in.swiggy.android.tejas.feature.header.model.AnimationSequence;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.g f51767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnimationSequence f51768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PmmHeaderAnalyticsEvent$Interaction f51769f;

    public i(in.swiggy.android.tejas.feature.header.model.g gVar, AnimationSequence animationSequence, PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction) {
        gVar.getClass();
        pmmHeaderAnalyticsEvent$Interaction.getClass();
        this.f51767d = gVar;
        this.f51768e = animationSequence;
        this.f51769f = pmmHeaderAnalyticsEvent$Interaction;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f51767d, iVar.f51767d) && this.f51768e == iVar.f51768e && this.f51769f == iVar.f51769f;
    }

    public final int hashCode() {
        int iHashCode = this.f51767d.hashCode() * 31;
        AnimationSequence animationSequence = this.f51768e;
        return this.f51769f.hashCode() + ((iHashCode + (animationSequence == null ? 0 : animationSequence.hashCode())) * 31);
    }

    public final String toString() {
        return "SurgeEvent(surge=" + this.f51767d + ", animationSequence=" + this.f51768e + ", interaction=" + this.f51769f + ")";
    }
}

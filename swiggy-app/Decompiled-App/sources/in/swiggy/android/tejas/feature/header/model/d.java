package in.swiggy.android.tejas.feature.header.model;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final CTA action;

    @NotNull
    private final AnimationSequence animationSequence;
    private final b elongatedLogo;
    private final PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo;
    private final e storyWidget;

    @NotNull
    private final String widgetId;

    public d(String str, CTA cta, e eVar, b bVar, PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, AnimationSequence animationSequence) {
        str.getClass();
        animationSequence.getClass();
        this.widgetId = str;
        this.action = cta;
        this.storyWidget = eVar;
        this.elongatedLogo = bVar;
        this.periodicFrequencyCappingInfo = periodicFrequencyCappingInfo;
        this.animationSequence = animationSequence;
    }

    public final CTA a() {
        return this.action;
    }

    public final AnimationSequence b() {
        return this.animationSequence;
    }

    public final b c() {
        return this.elongatedLogo;
    }

    public final PeriodicFrequencyCappingInfo d() {
        return this.periodicFrequencyCappingInfo;
    }

    public final e e() {
        return this.storyWidget;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.widgetId, dVar.widgetId) && Intrinsics.e(this.action, dVar.action) && Intrinsics.e(this.storyWidget, dVar.storyWidget) && Intrinsics.e(this.elongatedLogo, dVar.elongatedLogo) && Intrinsics.e(this.periodicFrequencyCappingInfo, dVar.periodicFrequencyCappingInfo) && this.animationSequence == dVar.animationSequence;
    }

    public final String f() {
        return this.widgetId;
    }

    public final int hashCode() {
        int iHashCode = this.widgetId.hashCode() * 31;
        CTA cta = this.action;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        e eVar = this.storyWidget;
        int iHashCode3 = (iHashCode2 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        b bVar = this.elongatedLogo;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = this.periodicFrequencyCappingInfo;
        return this.animationSequence.hashCode() + ((iHashCode4 + (periodicFrequencyCappingInfo != null ? periodicFrequencyCappingInfo.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PmmWidgetData(widgetId=" + this.widgetId + ", action=" + this.action + ", storyWidget=" + this.storyWidget + ", elongatedLogo=" + this.elongatedLogo + ", periodicFrequencyCappingInfo=" + this.periodicFrequencyCappingInfo + ", animationSequence=" + this.animationSequence + ")";
    }
}

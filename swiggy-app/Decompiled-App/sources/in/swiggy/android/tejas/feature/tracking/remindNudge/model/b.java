package in.swiggy.android.tejas.feature.tracking.remindNudge.model;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomePopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c;
import in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends HomePopup implements c {
    private final /* synthetic */ d $$delegate_0;
    private final RemindNudgeCta cta;
    private final Long delayTimer;
    private final FrequencyCappingInfo frequencyCappingInfo;

    @NotNull
    private final HalfCardSectionInfo headerInfo;
    private String screenName;

    @NotNull
    private final SubHeaderInfo subHeaderInfo;

    public b(HalfCardSectionInfo halfCardSectionInfo, SubHeaderInfo subHeaderInfo, RemindNudgeCta remindNudgeCta, Long l2, FrequencyCappingInfo frequencyCappingInfo) {
        halfCardSectionInfo.getClass();
        subHeaderInfo.getClass();
        this.$$delegate_0 = new d();
        this.headerInfo = halfCardSectionInfo;
        this.subHeaderInfo = subHeaderInfo;
        this.cta = remindNudgeCta;
        this.delayTimer = l2;
        this.frequencyCappingInfo = frequencyCappingInfo;
    }

    public final RemindNudgeCta b() {
        return this.cta;
    }

    public final Long c() {
        return this.delayTimer;
    }

    public final FrequencyCappingInfo d() {
        return this.frequencyCappingInfo;
    }

    public final HalfCardSectionInfo e() {
        return this.headerInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.headerInfo, bVar.headerInfo) && Intrinsics.e(this.subHeaderInfo, bVar.subHeaderInfo) && Intrinsics.e(this.cta, bVar.cta) && Intrinsics.e(this.delayTimer, bVar.delayTimer) && Intrinsics.e(this.frequencyCappingInfo, bVar.frequencyCappingInfo);
    }

    public final SubHeaderInfo f() {
        return this.subHeaderInfo;
    }

    public final void g(String str) {
        this.screenName = str;
    }

    public final int hashCode() {
        int iHashCode = (this.subHeaderInfo.hashCode() + (this.headerInfo.hashCode() * 31)) * 31;
        RemindNudgeCta remindNudgeCta = this.cta;
        int iHashCode2 = (iHashCode + (remindNudgeCta == null ? 0 : remindNudgeCta.hashCode())) * 31;
        Long l2 = this.delayTimer;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        return iHashCode3 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
    }

    public final String toString() {
        return "TrackPageHalfCardInfoWidget(headerInfo=" + this.headerInfo + ", subHeaderInfo=" + this.subHeaderInfo + ", cta=" + this.cta + ", delayTimer=" + this.delayTimer + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ")";
    }
}

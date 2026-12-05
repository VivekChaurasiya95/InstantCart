package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final a analyticsData;
    private final String backgroundColor;
    private final String creativeId;
    private final MediaCreativeTypeInfo creativeType;

    @NotNull
    private final FrequencyCappingInfo frequencyCappingInfo;
    private final c header;
    private final CreativePositionInfo position;
    private final Timer timer;

    @NotNull
    private final ReminderWidgetV2DataInfo$ViewType viewType;

    public f(c cVar, String str, MediaCreativeTypeInfo mediaCreativeTypeInfo, CreativePositionInfo creativePositionInfo, String str2, a aVar, Timer timer, FrequencyCappingInfo frequencyCappingInfo, ReminderWidgetV2DataInfo$ViewType reminderWidgetV2DataInfo$ViewType) {
        reminderWidgetV2DataInfo$ViewType.getClass();
        this.header = cVar;
        this.creativeId = str;
        this.creativeType = mediaCreativeTypeInfo;
        this.position = creativePositionInfo;
        this.backgroundColor = str2;
        this.analyticsData = aVar;
        this.timer = timer;
        this.frequencyCappingInfo = frequencyCappingInfo;
        this.viewType = reminderWidgetV2DataInfo$ViewType;
    }

    public final a a() {
        return this.analyticsData;
    }

    public final String b() {
        return this.backgroundColor;
    }

    public final String c() {
        return this.creativeId;
    }

    public final MediaCreativeTypeInfo d() {
        return this.creativeType;
    }

    public final FrequencyCappingInfo e() {
        return this.frequencyCappingInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.header, fVar.header) && Intrinsics.e(this.creativeId, fVar.creativeId) && this.creativeType == fVar.creativeType && this.position == fVar.position && Intrinsics.e(this.backgroundColor, fVar.backgroundColor) && Intrinsics.e(this.analyticsData, fVar.analyticsData) && Intrinsics.e(this.timer, fVar.timer) && Intrinsics.e(this.frequencyCappingInfo, fVar.frequencyCappingInfo) && this.viewType == fVar.viewType;
    }

    public final c f() {
        return this.header;
    }

    public final CreativePositionInfo g() {
        return this.position;
    }

    public final Timer h() {
        return this.timer;
    }

    public final int hashCode() {
        c cVar = this.header;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        String str = this.creativeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        MediaCreativeTypeInfo mediaCreativeTypeInfo = this.creativeType;
        int iHashCode3 = (iHashCode2 + (mediaCreativeTypeInfo == null ? 0 : mediaCreativeTypeInfo.hashCode())) * 31;
        CreativePositionInfo creativePositionInfo = this.position;
        int iHashCode4 = (iHashCode3 + (creativePositionInfo == null ? 0 : creativePositionInfo.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode5 = (this.analyticsData.hashCode() + ((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Timer timer = this.timer;
        int iHashCode6 = timer != null ? timer.hashCode() : 0;
        return this.viewType.hashCode() + ((this.frequencyCappingInfo.hashCode() + ((iHashCode5 + iHashCode6) * 31)) * 31);
    }

    public final ReminderWidgetV2DataInfo$ViewType i() {
        return this.viewType;
    }

    public final String toString() {
        return "ReminderWidgetV2DataInfo(header=" + this.header + ", creativeId=" + this.creativeId + ", creativeType=" + this.creativeType + ", position=" + this.position + ", backgroundColor=" + this.backgroundColor + ", analyticsData=" + this.analyticsData + ", timer=" + this.timer + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ", viewType=" + this.viewType + ")";
    }
}

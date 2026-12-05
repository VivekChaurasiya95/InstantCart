package in.swiggy.android.tejas.commons.widgets.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.CreativePositionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevron;", "", "chevronType", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevronType;", "position", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/CreativePositionInfo;", "color", "", "<init>", "(Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevronType;Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/CreativePositionInfo;Ljava/lang/String;)V", "getChevronType", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeChevronType;", "getPosition", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/CreativePositionInfo;", "getColor", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeChevron {
    private final NudgeChevronType chevronType;
    private final String color;
    private final CreativePositionInfo position;

    public NudgeChevron(NudgeChevronType nudgeChevronType, CreativePositionInfo creativePositionInfo, String str) {
        this.chevronType = nudgeChevronType;
        this.position = creativePositionInfo;
        this.color = str;
    }

    public static /* synthetic */ NudgeChevron copy$default(NudgeChevron nudgeChevron, NudgeChevronType nudgeChevronType, CreativePositionInfo creativePositionInfo, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nudgeChevronType = nudgeChevron.chevronType;
        }
        if ((i2 & 2) != 0) {
            creativePositionInfo = nudgeChevron.position;
        }
        if ((i2 & 4) != 0) {
            str = nudgeChevron.color;
        }
        return nudgeChevron.copy(nudgeChevronType, creativePositionInfo, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NudgeChevronType getChevronType() {
        return this.chevronType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CreativePositionInfo getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final NudgeChevron copy(NudgeChevronType chevronType, CreativePositionInfo position, String color) {
        return new NudgeChevron(chevronType, position, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeChevron)) {
            return false;
        }
        NudgeChevron nudgeChevron = (NudgeChevron) other;
        return this.chevronType == nudgeChevron.chevronType && this.position == nudgeChevron.position && Intrinsics.e(this.color, nudgeChevron.color);
    }

    public final NudgeChevronType getChevronType() {
        return this.chevronType;
    }

    public final String getColor() {
        return this.color;
    }

    public final CreativePositionInfo getPosition() {
        return this.position;
    }

    public int hashCode() {
        NudgeChevronType nudgeChevronType = this.chevronType;
        int iHashCode = (nudgeChevronType == null ? 0 : nudgeChevronType.hashCode()) * 31;
        CreativePositionInfo creativePositionInfo = this.position;
        int iHashCode2 = (iHashCode + (creativePositionInfo == null ? 0 : creativePositionInfo.hashCode())) * 31;
        String str = this.color;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        NudgeChevronType nudgeChevronType = this.chevronType;
        CreativePositionInfo creativePositionInfo = this.position;
        String str = this.color;
        StringBuilder sb = new StringBuilder("NudgeChevron(chevronType=");
        sb.append(nudgeChevronType);
        sb.append(", position=");
        sb.append(creativePositionInfo);
        sb.append(", color=");
        return l.v(sb, str, ")");
    }
}

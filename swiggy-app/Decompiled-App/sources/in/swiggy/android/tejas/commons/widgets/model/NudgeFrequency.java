package in.swiggy.android.tejas.commons.widgets.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/widgets/model/NudgeFrequency;", "", "nudgeEntityId", "", "nudgeEntityType", "maxCount", "", "cappingInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;)V", "getNudgeEntityId", "()Ljava/lang/String;", "getNudgeEntityType", "getMaxCount", "()I", "getCappingInfo", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeFrequency {
    private final FrequencyCapping cappingInfo;
    private final int maxCount;

    @NotNull
    private final String nudgeEntityId;

    @NotNull
    private final String nudgeEntityType;

    public NudgeFrequency(@NotNull String str, @NotNull String str2, int i2, FrequencyCapping frequencyCapping) {
        str.getClass();
        str2.getClass();
        this.nudgeEntityId = str;
        this.nudgeEntityType = str2;
        this.maxCount = i2;
        this.cappingInfo = frequencyCapping;
    }

    public static /* synthetic */ NudgeFrequency copy$default(NudgeFrequency nudgeFrequency, String str, String str2, int i2, FrequencyCapping frequencyCapping, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = nudgeFrequency.nudgeEntityId;
        }
        if ((i3 & 2) != 0) {
            str2 = nudgeFrequency.nudgeEntityType;
        }
        if ((i3 & 4) != 0) {
            i2 = nudgeFrequency.maxCount;
        }
        if ((i3 & 8) != 0) {
            frequencyCapping = nudgeFrequency.cappingInfo;
        }
        return nudgeFrequency.copy(str, str2, i2, frequencyCapping);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNudgeEntityId() {
        return this.nudgeEntityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNudgeEntityType() {
        return this.nudgeEntityType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxCount() {
        return this.maxCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FrequencyCapping getCappingInfo() {
        return this.cappingInfo;
    }

    @NotNull
    public final NudgeFrequency copy(@NotNull String nudgeEntityId, @NotNull String nudgeEntityType, int maxCount, FrequencyCapping cappingInfo) {
        nudgeEntityId.getClass();
        nudgeEntityType.getClass();
        return new NudgeFrequency(nudgeEntityId, nudgeEntityType, maxCount, cappingInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeFrequency)) {
            return false;
        }
        NudgeFrequency nudgeFrequency = (NudgeFrequency) other;
        return Intrinsics.e(this.nudgeEntityId, nudgeFrequency.nudgeEntityId) && Intrinsics.e(this.nudgeEntityType, nudgeFrequency.nudgeEntityType) && this.maxCount == nudgeFrequency.maxCount && Intrinsics.e(this.cappingInfo, nudgeFrequency.cappingInfo);
    }

    public final FrequencyCapping getCappingInfo() {
        return this.cappingInfo;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    @NotNull
    public final String getNudgeEntityId() {
        return this.nudgeEntityId;
    }

    @NotNull
    public final String getNudgeEntityType() {
        return this.nudgeEntityType;
    }

    public int hashCode() {
        int iB = l.b(this.maxCount, w.b(this.nudgeEntityId.hashCode() * 31, 31, this.nudgeEntityType), 31);
        FrequencyCapping frequencyCapping = this.cappingInfo;
        return iB + (frequencyCapping == null ? 0 : frequencyCapping.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.nudgeEntityId;
        String str2 = this.nudgeEntityType;
        int i2 = this.maxCount;
        FrequencyCapping frequencyCapping = this.cappingInfo;
        StringBuilder sbW = w.w("NudgeFrequency(nudgeEntityId=", str, ", nudgeEntityType=", str2, ", maxCount=");
        sbW.append(i2);
        sbW.append(", cappingInfo=");
        sbW.append(frequencyCapping);
        sbW.append(")");
        return sbW.toString();
    }
}

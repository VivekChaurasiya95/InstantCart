package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/floatywidget/PeriodicFrequencyCappingInfo;", "", "periodicFrequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/floatywidget/PeriodicFrequencyCapping;", "frequencyCappingInfo", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/floatywidget/PeriodicFrequencyCapping;Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;)V", "getPeriodicFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/floatywidget/PeriodicFrequencyCapping;", "getFrequencyCappingInfo", "()Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PeriodicFrequencyCappingInfo {
    private final FrequencyCappingInfo frequencyCappingInfo;
    private final PeriodicFrequencyCapping periodicFrequencyCapping;

    public PeriodicFrequencyCappingInfo(PeriodicFrequencyCapping periodicFrequencyCapping, FrequencyCappingInfo frequencyCappingInfo) {
        this.periodicFrequencyCapping = periodicFrequencyCapping;
        this.frequencyCappingInfo = frequencyCappingInfo;
    }

    public static /* synthetic */ PeriodicFrequencyCappingInfo copy$default(PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo, PeriodicFrequencyCapping periodicFrequencyCapping, FrequencyCappingInfo frequencyCappingInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            periodicFrequencyCapping = periodicFrequencyCappingInfo.periodicFrequencyCapping;
        }
        if ((i2 & 2) != 0) {
            frequencyCappingInfo = periodicFrequencyCappingInfo.frequencyCappingInfo;
        }
        return periodicFrequencyCappingInfo.copy(periodicFrequencyCapping, frequencyCappingInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PeriodicFrequencyCapping getPeriodicFrequencyCapping() {
        return this.periodicFrequencyCapping;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FrequencyCappingInfo getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    @NotNull
    public final PeriodicFrequencyCappingInfo copy(PeriodicFrequencyCapping periodicFrequencyCapping, FrequencyCappingInfo frequencyCappingInfo) {
        return new PeriodicFrequencyCappingInfo(periodicFrequencyCapping, frequencyCappingInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PeriodicFrequencyCappingInfo)) {
            return false;
        }
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) other;
        return Intrinsics.e(this.periodicFrequencyCapping, periodicFrequencyCappingInfo.periodicFrequencyCapping) && Intrinsics.e(this.frequencyCappingInfo, periodicFrequencyCappingInfo.frequencyCappingInfo);
    }

    public final FrequencyCappingInfo getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    public final PeriodicFrequencyCapping getPeriodicFrequencyCapping() {
        return this.periodicFrequencyCapping;
    }

    public int hashCode() {
        PeriodicFrequencyCapping periodicFrequencyCapping = this.periodicFrequencyCapping;
        int iHashCode = (periodicFrequencyCapping == null ? 0 : periodicFrequencyCapping.hashCode()) * 31;
        FrequencyCappingInfo frequencyCappingInfo = this.frequencyCappingInfo;
        return iHashCode + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PeriodicFrequencyCappingInfo(periodicFrequencyCapping=" + this.periodicFrequencyCapping + ", frequencyCappingInfo=" + this.frequencyCappingInfo + ")";
    }
}

package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget;

import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/floatywidget/PeriodicFrequencyCapping;", "", "frequency", "", "durationDays", "<init>", "(II)V", "getFrequency", "()I", "getDurationDays", "toString", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PeriodicFrequencyCapping {
    private final int durationDays;
    private final int frequency;

    public PeriodicFrequencyCapping(int i2, int i3) {
        this.frequency = i2;
        this.durationDays = i3;
    }

    public static /* synthetic */ PeriodicFrequencyCapping copy$default(PeriodicFrequencyCapping periodicFrequencyCapping, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = periodicFrequencyCapping.frequency;
        }
        if ((i4 & 2) != 0) {
            i3 = periodicFrequencyCapping.durationDays;
        }
        return periodicFrequencyCapping.copy(i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDurationDays() {
        return this.durationDays;
    }

    @NotNull
    public final PeriodicFrequencyCapping copy(int frequency, int durationDays) {
        return new PeriodicFrequencyCapping(frequency, durationDays);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PeriodicFrequencyCapping)) {
            return false;
        }
        PeriodicFrequencyCapping periodicFrequencyCapping = (PeriodicFrequencyCapping) other;
        return this.frequency == periodicFrequencyCapping.frequency && this.durationDays == periodicFrequencyCapping.durationDays;
    }

    public final int getDurationDays() {
        return this.durationDays;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public int hashCode() {
        return Integer.hashCode(this.durationDays) + (Integer.hashCode(this.frequency) * 31);
    }

    @NotNull
    public String toString() {
        return w.g(this.frequency, this.durationDays, "frequency: ", ", durationDays: ");
    }
}

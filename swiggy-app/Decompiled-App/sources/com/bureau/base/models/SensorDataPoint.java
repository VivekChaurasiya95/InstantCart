package com.bureau.base.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/bureau/base/models/SensorDataPoint;", "", "min", "Lcom/bureau/base/models/SensorVector;", "max", "mean", "ts", "", "(Lcom/bureau/base/models/SensorVector;Lcom/bureau/base/models/SensorVector;Lcom/bureau/base/models/SensorVector;J)V", "getMax", "()Lcom/bureau/base/models/SensorVector;", "getMean", "getMin", "getTs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SensorDataPoint {

    @NotNull
    private final SensorVector max;

    @NotNull
    private final SensorVector mean;

    @NotNull
    private final SensorVector min;
    private final long ts;

    public SensorDataPoint(@NotNull SensorVector sensorVector, @NotNull SensorVector sensorVector2, @NotNull SensorVector sensorVector3, long j2) {
        sensorVector.getClass();
        sensorVector2.getClass();
        sensorVector3.getClass();
        this.min = sensorVector;
        this.max = sensorVector2;
        this.mean = sensorVector3;
        this.ts = j2;
    }

    public static /* synthetic */ SensorDataPoint copy$default(SensorDataPoint sensorDataPoint, SensorVector sensorVector, SensorVector sensorVector2, SensorVector sensorVector3, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            sensorVector = sensorDataPoint.min;
        }
        if ((i2 & 2) != 0) {
            sensorVector2 = sensorDataPoint.max;
        }
        if ((i2 & 4) != 0) {
            sensorVector3 = sensorDataPoint.mean;
        }
        if ((i2 & 8) != 0) {
            j2 = sensorDataPoint.ts;
        }
        SensorVector sensorVector4 = sensorVector3;
        return sensorDataPoint.copy(sensorVector, sensorVector2, sensorVector4, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SensorVector getMin() {
        return this.min;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SensorVector getMax() {
        return this.max;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SensorVector getMean() {
        return this.mean;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTs() {
        return this.ts;
    }

    @NotNull
    public final SensorDataPoint copy(@NotNull SensorVector min, @NotNull SensorVector max, @NotNull SensorVector mean, long ts) {
        min.getClass();
        max.getClass();
        mean.getClass();
        return new SensorDataPoint(min, max, mean, ts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorDataPoint)) {
            return false;
        }
        SensorDataPoint sensorDataPoint = (SensorDataPoint) other;
        return Intrinsics.e(this.min, sensorDataPoint.min) && Intrinsics.e(this.max, sensorDataPoint.max) && Intrinsics.e(this.mean, sensorDataPoint.mean) && this.ts == sensorDataPoint.ts;
    }

    @NotNull
    public final SensorVector getMax() {
        return this.max;
    }

    @NotNull
    public final SensorVector getMean() {
        return this.mean;
    }

    @NotNull
    public final SensorVector getMin() {
        return this.min;
    }

    public final long getTs() {
        return this.ts;
    }

    public int hashCode() {
        return Long.hashCode(this.ts) + ((this.mean.hashCode() + ((this.max.hashCode() + (this.min.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "SensorDataPoint(min=" + this.min + ", max=" + this.max + ", mean=" + this.mean + ", ts=" + this.ts + ")";
    }
}

package com.bureau.base.models;

import androidx.annotation.Keep;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/bureau/base/models/SensorVector;", "", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "", "y", "z", "(DDD)V", "getX", "()D", "getY", "getZ", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SensorVector {
    private final double x;
    private final double y;
    private final double z;

    public SensorVector(double d2, double d3, double d4) {
        this.x = d2;
        this.y = d3;
        this.z = d4;
    }

    public static /* synthetic */ SensorVector copy$default(SensorVector sensorVector, double d2, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = sensorVector.x;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = sensorVector.y;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = sensorVector.z;
        }
        return sensorVector.copy(d5, d6, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getZ() {
        return this.z;
    }

    @NotNull
    public final SensorVector copy(double x, double y, double z) {
        return new SensorVector(x, y, z);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorVector)) {
            return false;
        }
        SensorVector sensorVector = (SensorVector) other;
        return Double.valueOf(this.x).equals(Double.valueOf(sensorVector.x)) && Double.valueOf(this.y).equals(Double.valueOf(sensorVector.y)) && Double.valueOf(this.z).equals(Double.valueOf(sensorVector.z));
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final double getZ() {
        return this.z;
    }

    public int hashCode() {
        return Double.hashCode(this.z) + a1.b(this.y, Double.hashCode(this.x) * 31, 31);
    }

    @NotNull
    public String toString() {
        double d2 = this.x;
        double d3 = this.y;
        double d4 = this.z;
        StringBuilder sbP = a1.p("SensorVector(x=", ", y=", d2);
        sbP.append(d3);
        sbP.append(", z=");
        sbP.append(d4);
        sbP.append(")");
        return sbP.toString();
    }
}

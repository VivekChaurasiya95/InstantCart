package com.bureau.base.models;

import androidx.annotation.Keep;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/bureau/base/models/BehavioralBiometricsSubmissionData;", "", "gyroscopeData", "", "Lcom/bureau/base/models/SensorDataPoint;", "accelerometerData", "appLifecycleEvents", "Lcom/bureau/base/models/AppLifecycleEvent;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAccelerometerData", "()Ljava/util/List;", "getAppLifecycleEvents", "getGyroscopeData", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BehavioralBiometricsSubmissionData {

    @NotNull
    private final List<SensorDataPoint> accelerometerData;

    @NotNull
    private final List<AppLifecycleEvent> appLifecycleEvents;

    @NotNull
    private final List<SensorDataPoint> gyroscopeData;

    public BehavioralBiometricsSubmissionData(@NotNull List<SensorDataPoint> list, @NotNull List<SensorDataPoint> list2, @NotNull List<AppLifecycleEvent> list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.gyroscopeData = list;
        this.accelerometerData = list2;
        this.appLifecycleEvents = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BehavioralBiometricsSubmissionData copy$default(BehavioralBiometricsSubmissionData behavioralBiometricsSubmissionData, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = behavioralBiometricsSubmissionData.gyroscopeData;
        }
        if ((i2 & 2) != 0) {
            list2 = behavioralBiometricsSubmissionData.accelerometerData;
        }
        if ((i2 & 4) != 0) {
            list3 = behavioralBiometricsSubmissionData.appLifecycleEvents;
        }
        return behavioralBiometricsSubmissionData.copy(list, list2, list3);
    }

    @NotNull
    public final List<SensorDataPoint> component1() {
        return this.gyroscopeData;
    }

    @NotNull
    public final List<SensorDataPoint> component2() {
        return this.accelerometerData;
    }

    @NotNull
    public final List<AppLifecycleEvent> component3() {
        return this.appLifecycleEvents;
    }

    @NotNull
    public final BehavioralBiometricsSubmissionData copy(@NotNull List<SensorDataPoint> gyroscopeData, @NotNull List<SensorDataPoint> accelerometerData, @NotNull List<AppLifecycleEvent> appLifecycleEvents) {
        gyroscopeData.getClass();
        accelerometerData.getClass();
        appLifecycleEvents.getClass();
        return new BehavioralBiometricsSubmissionData(gyroscopeData, accelerometerData, appLifecycleEvents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BehavioralBiometricsSubmissionData)) {
            return false;
        }
        BehavioralBiometricsSubmissionData behavioralBiometricsSubmissionData = (BehavioralBiometricsSubmissionData) other;
        return Intrinsics.e(this.gyroscopeData, behavioralBiometricsSubmissionData.gyroscopeData) && Intrinsics.e(this.accelerometerData, behavioralBiometricsSubmissionData.accelerometerData) && Intrinsics.e(this.appLifecycleEvents, behavioralBiometricsSubmissionData.appLifecycleEvents);
    }

    @NotNull
    public final List<SensorDataPoint> getAccelerometerData() {
        return this.accelerometerData;
    }

    @NotNull
    public final List<AppLifecycleEvent> getAppLifecycleEvents() {
        return this.appLifecycleEvents;
    }

    @NotNull
    public final List<SensorDataPoint> getGyroscopeData() {
        return this.gyroscopeData;
    }

    public int hashCode() {
        return this.appLifecycleEvents.hashCode() + l.d(this.gyroscopeData.hashCode() * 31, 31, this.accelerometerData);
    }

    @NotNull
    public String toString() {
        List<SensorDataPoint> list = this.gyroscopeData;
        List<SensorDataPoint> list2 = this.accelerometerData;
        return a1.m(k.n(list, list2, "BehavioralBiometricsSubmissionData(gyroscopeData=", ", accelerometerData=", ", appLifecycleEvents="), this.appLifecycleEvents, ")");
    }
}

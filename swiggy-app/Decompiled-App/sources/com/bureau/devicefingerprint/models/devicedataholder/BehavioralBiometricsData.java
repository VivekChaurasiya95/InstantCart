package com.bureau.devicefingerprint.models.devicedataholder;

import com.bureau.base.models.AppLifecycleEvent;
import com.bureau.base.models.SensorDataPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\u0010\bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/BehavioralBiometricsData;", "", "gs", "", "Lcom/bureau/base/models/SensorDataPoint;", "am", "alc", "Lcom/bureau/base/models/AppLifecycleEvent;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAlc", "()Ljava/util/List;", "setAlc", "(Ljava/util/List;)V", "getAm", "setAm", "getGs", "setGs", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BehavioralBiometricsData {

    @NotNull
    private List<AppLifecycleEvent> alc;

    @NotNull
    private List<SensorDataPoint> am;

    @NotNull
    private List<SensorDataPoint> gs;

    public BehavioralBiometricsData(List list, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? EmptyList.f87280a : list2, (i2 & 4) != 0 ? EmptyList.f87280a : list3);
    }

    @NotNull
    public final List<AppLifecycleEvent> getAlc() {
        return this.alc;
    }

    @NotNull
    public final List<SensorDataPoint> getAm() {
        return this.am;
    }

    @NotNull
    public final List<SensorDataPoint> getGs() {
        return this.gs;
    }

    public final void setAlc(@NotNull List<AppLifecycleEvent> list) {
        list.getClass();
        this.alc = list;
    }

    public final void setAm(@NotNull List<SensorDataPoint> list) {
        list.getClass();
        this.am = list;
    }

    public final void setGs(@NotNull List<SensorDataPoint> list) {
        list.getClass();
        this.gs = list;
    }

    public BehavioralBiometricsData(@NotNull List<SensorDataPoint> list, @NotNull List<SensorDataPoint> list2, @NotNull List<AppLifecycleEvent> list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.gs = list;
        this.am = list2;
        this.alc = list3;
    }

    public BehavioralBiometricsData() {
        this(null, null, null, 7, null);
    }
}

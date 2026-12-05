package com.newrelic.agent.android.measurement;

import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public class BaseMeasurement implements Measurement {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private long endTime;
    private long exclusiveTime;
    private boolean finished;
    private String name;
    private String scope;
    private long startTime;
    private ThreadInfo threadInfo;
    private MeasurementType type;

    public BaseMeasurement(Measurement measurement) {
        setType(measurement.getType());
        setName(measurement.getName());
        setScope(measurement.getScope());
        setStartTime(measurement.getStartTime());
        setEndTime(measurement.getEndTime());
        setExclusiveTime(measurement.getExclusiveTime());
        setThreadInfo(measurement.getThreadInfo());
        this.finished = measurement.isFinished();
    }

    private boolean logIfFinished() {
        if (this.finished) {
            log.warn("BaseMeasuredActivity: cannot modify finished Activity");
        }
        return this.finished;
    }

    private void throwIfFinished() {
        if (this.finished) {
            throw new MeasurementException("Attempted to modify finished Measurement");
        }
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public double asDouble() {
        throw new UnsupportedOperationException();
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public void finish() {
        if (this.finished) {
            throw new MeasurementException("Finish called on already finished Measurement");
        }
        this.finished = true;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public long getEndTime() {
        return this.endTime;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public double getEndTimeInSeconds() {
        return this.endTime / 1000.0d;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public long getExclusiveTime() {
        return this.exclusiveTime;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public double getExclusiveTimeInSeconds() {
        return this.exclusiveTime / 1000.0d;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public String getName() {
        return this.name;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public String getScope() {
        return this.scope;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public long getStartTime() {
        return this.startTime;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public double getStartTimeInSeconds() {
        return this.startTime / 1000.0d;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public ThreadInfo getThreadInfo() {
        return this.threadInfo;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public MeasurementType getType() {
        return this.type;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public boolean isFinished() {
        return this.finished;
    }

    @Override // com.newrelic.agent.android.measurement.Measurement
    public boolean isInstantaneous() {
        return this.endTime == 0;
    }

    public void setEndTime(long j2) {
        if (logIfFinished()) {
            return;
        }
        long j3 = this.startTime;
        if (j2 >= j3) {
            this.endTime = j2;
            return;
        }
        AgentLog agentLog = log;
        StringBuilder sbS = w.s(j3, "Measurement end time must not precede start time - startTime: ", " endTime: ");
        sbS.append(j2);
        agentLog.error(sbS.toString());
    }

    public void setExclusiveTime(long j2) {
        if (logIfFinished()) {
            return;
        }
        this.exclusiveTime = j2;
    }

    public void setName(String str) {
        if (logIfFinished()) {
            return;
        }
        this.name = str;
    }

    public void setScope(String str) {
        if (logIfFinished()) {
            return;
        }
        this.scope = str;
    }

    public void setStartTime(long j2) {
        if (logIfFinished()) {
            return;
        }
        this.startTime = j2;
    }

    public void setThreadInfo(ThreadInfo threadInfo) {
        this.threadInfo = threadInfo;
    }

    public void setType(MeasurementType measurementType) {
        if (logIfFinished()) {
            return;
        }
        this.type = measurementType;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.type);
        String str = this.name;
        String str2 = this.scope;
        long j2 = this.startTime;
        long j3 = this.endTime;
        long j4 = this.exclusiveTime;
        String strValueOf2 = String.valueOf(this.threadInfo);
        boolean z = this.finished;
        StringBuilder sbW = w.w("BaseMeasurement{type=", strValueOf, ", name='", str, "', scope='");
        k.r(j2, str2, "', startTime=", sbW);
        l.C(j3, ", endTime=", ", exclusiveTime=", sbW);
        sbW.append(j4);
        sbW.append(", threadInfo=");
        sbW.append(strValueOf2);
        return a.q(sbW, ", finished=", z, "}");
    }

    public BaseMeasurement(MeasurementType measurementType) {
        setType(measurementType);
    }
}

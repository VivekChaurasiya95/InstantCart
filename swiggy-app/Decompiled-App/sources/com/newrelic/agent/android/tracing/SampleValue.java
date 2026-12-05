package com.newrelic.agent.android.tracing;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public class SampleValue {
    private boolean isDouble;
    private Double value = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    public SampleValue(double d2) {
        setValue(d2);
    }

    public Double asDouble() {
        return this.value;
    }

    public Long asLong() {
        return Long.valueOf(this.value.longValue());
    }

    public Number getValue() {
        return this.isDouble ? asDouble() : asLong();
    }

    public boolean isDouble() {
        return this.isDouble;
    }

    public void setDouble(boolean z) {
        this.isDouble = z;
    }

    public void setValue(long j2) {
        this.value = Double.valueOf(j2);
        this.isDouble = false;
    }

    public void setValue(double d2) {
        this.value = Double.valueOf(d2);
        this.isDouble = true;
    }

    public SampleValue(long j2) {
        setValue(j2);
    }
}

package com.amazonaws.waf.mobilesdk.publicmodel;

import android.os.Process;
import com.google.gson.annotations.SerializedName;
import lombok.Generated;

/* JADX INFO: loaded from: classes.dex */
public class values {
    public static int findFromException;
    public static int getValue;

    @SerializedName("challenge")
    valueOf SDKError;
    int e1;
    String valueOf;

    @SerializedName("challenge_type")
    isTokenNullOrEmpty.e1 values;

    public static int valueOf() {
        int i2 = findFromException;
        int i3 = i2 % 9174246;
        findFromException = i2 + 1;
        if (i3 != 0) {
            return getValue;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        getValue = elapsedCpuTime;
        return elapsedCpuTime;
    }

    @Generated
    public final valueOf SDKError() {
        return this.SDKError;
    }

    @Generated
    public final int e1() {
        return this.e1;
    }

    @Generated
    public final String findFromException() {
        return this.valueOf;
    }

    @Generated
    public final isTokenNullOrEmpty.e1 values() {
        return this.values;
    }

    @Generated
    public final void SDKError(String str) {
        this.valueOf = str;
    }
}

package com.newrelic.agent.android.aei;

import android.app.ApplicationExitInfo;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((ApplicationExitInfo) obj).getPid();
    }
}

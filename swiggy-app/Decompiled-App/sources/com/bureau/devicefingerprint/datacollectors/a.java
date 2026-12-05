package com.bureau.devicefingerprint.datacollectors;

import android.content.Context;
import android.media.AudioManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f15723a;

    public final int a() {
        try {
            Object systemService = this.f15723a.getSystemService("audio");
            if (systemService != null) {
                return ((AudioManager) systemService).getMode();
            }
            throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return HarvestErrorCodes.NSURLErrorBadURL;
        }
    }
}

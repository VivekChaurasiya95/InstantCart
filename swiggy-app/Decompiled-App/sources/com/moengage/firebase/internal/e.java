package com.moengage.firebase.internal;

import android.content.Context;
import com.moengage.core.internal.logger.g;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.moengage.core.internal.listeners.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f24619a = new e();
    public static final Object b = new Object();

    @Override // com.moengage.core.internal.listeners.a
    public final void a(Context context) {
        ScheduledExecutorService scheduledExecutorService;
        context.getClass();
        Lazy lazy = g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(16), 7);
        try {
            com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.storage.preference.a(21), 7);
            ScheduledExecutorService scheduledExecutorService2 = com.bumptech.glide.d.f14990g;
            if (scheduledExecutorService2 == null || scheduledExecutorService2.isShutdown() || (scheduledExecutorService = com.bumptech.glide.d.f14990g) == null) {
                return;
            }
            scheduledExecutorService.shutdownNow();
        } catch (Throwable th) {
            Lazy lazy2 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(21), 4);
        }
    }
}

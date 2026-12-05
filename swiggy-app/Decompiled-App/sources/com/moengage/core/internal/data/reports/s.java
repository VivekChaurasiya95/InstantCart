package com.moengage.core.internal.data.reports;

import android.content.Context;
import com.moengage.core.internal.model.t;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24047a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f24048c;

    public /* synthetic */ s(Context context, t tVar, int i2) {
        this.f24047a = i2;
        this.b = context;
        this.f24048c = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24047a;
        t tVar = this.f24048c;
        Context context = this.b;
        switch (i2) {
            case 0:
                ScheduledExecutorService scheduledExecutorService = r.f24046a;
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                r.b(applicationContext, tVar, ReportSyncTriggerPoint.APP_BACKGROUND, false);
                break;
            default:
                com.moengage.core.internal.h.d(context, tVar).a();
                break;
        }
    }
}

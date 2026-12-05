package com.moengage.core.internal.data.reports;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24029a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f24030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReportSyncTriggerPoint f24031d;

    public /* synthetic */ g(m mVar, Context context, ReportSyncTriggerPoint reportSyncTriggerPoint, int i2) {
        this.f24029a = i2;
        this.b = mVar;
        this.f24030c = context;
        this.f24031d = reportSyncTriggerPoint;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24029a;
        ReportSyncTriggerPoint reportSyncTriggerPoint = this.f24031d;
        Context context = this.f24030c;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.d(context, reportSyncTriggerPoint, com.google.android.play.core.appupdate.b.b);
                break;
            default:
                mVar.b(context, false);
                mVar.e(context, reportSyncTriggerPoint);
                break;
        }
    }
}

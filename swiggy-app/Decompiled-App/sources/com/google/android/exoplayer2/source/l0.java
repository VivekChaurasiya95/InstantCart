package com.google.android.exoplayer2.source;

import android.content.Context;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18622a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f18624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f18625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f18626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f18627g;

    public /* synthetic */ l0(com.android.volley.toolbox.d dVar, n0 n0Var, u uVar, c0 c0Var, IOException iOException, boolean z) {
        this.f18623c = dVar;
        this.f18624d = n0Var;
        this.f18625e = uVar;
        this.f18626f = c0Var;
        this.f18627g = iOException;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0063  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean zD;
        int i2 = this.f18622a;
        Object obj = this.f18627g;
        Object obj2 = this.f18626f;
        Object obj3 = this.f18625e;
        Object obj4 = this.f18624d;
        Object obj5 = this.f18623c;
        switch (i2) {
            case 0:
                com.android.volley.toolbox.d dVar = (com.android.volley.toolbox.d) obj5;
                ((n0) obj4).r(dVar.f14933a, (h0) dVar.f14934c, (u) obj3, (c0) obj2, (IOException) obj, this.b);
                break;
            default:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj5;
                com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) obj4;
                Context context = (Context) obj3;
                boolean z2 = this.b;
                ReportSyncTriggerPoint reportSyncTriggerPoint = (ReportSyncTriggerPoint) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.reports.n(tVar, 0 == true ? 1 : 0), 7);
                if (!ref$BooleanRef.f87424a) {
                    com.moengage.core.internal.data.reports.m mVarE = com.moengage.core.internal.h.e(tVar);
                    context.getClass();
                    try {
                        com.moengage.core.internal.logger.g.a(mVarE.f24040a.a(), 0, null, null, new com.moengage.core.internal.data.reports.h(mVarE, 2), 7);
                        mVarE.b(context, false);
                        zD = mVarE.d(context, reportSyncTriggerPoint, z2);
                    } catch (Throwable th) {
                        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.data.reports.h(mVarE, 2), 4);
                        zD = false;
                    }
                    z = zD;
                    break;
                }
                ref$BooleanRef.f87424a = z;
                com.google.android.play.core.integrity.d dVar2 = com.moengage.core.internal.debugger.crashtracker.c.f24075c;
                com.facebook.appevents.internal.e.t(context, tVar).b();
                countDownLatch.countDown();
                break;
        }
    }

    public /* synthetic */ l0(Ref$BooleanRef ref$BooleanRef, com.moengage.core.internal.model.t tVar, Context context, boolean z, ReportSyncTriggerPoint reportSyncTriggerPoint, CountDownLatch countDownLatch) {
        this.f18623c = ref$BooleanRef;
        this.f18624d = tVar;
        this.f18625e = context;
        this.b = z;
        this.f18626f = reportSyncTriggerPoint;
        this.f18627g = countDownLatch;
    }
}

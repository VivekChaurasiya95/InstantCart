package com.google.android.exoplayer2.audio;

import com.newrelic.agent.android.logging.LogReporter;
import in.juspay.hypersdk.services.HyperPaymentsServices;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17036a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17037c;

    public /* synthetic */ o(Object obj, long j2, int i2) {
        this.f17036a = i2;
        this.f17037c = obj;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17036a;
        long j2 = this.b;
        Object obj = this.f17037c;
        switch (i2) {
            case 0:
                com.google.android.exoplayer2.b0 b0Var = (com.google.android.exoplayer2.b0) ((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj).f69783c;
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar = b0Var.f17084a.r;
                com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                vVar.i(aVarG, 1010, new org.apache.commons.io.g(aVarG, j2, 2));
                break;
            case 1:
                ((LogReporter) obj).lambda$expire$6(j2);
                break;
            default:
                ((HyperPaymentsServices) obj).lambda$terminate$12(j2);
                break;
        }
    }
}

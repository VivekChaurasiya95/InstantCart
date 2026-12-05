package com.moengage.campaigns.core.internal.ulink;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.time.s;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23910a;
    public final /* synthetic */ long b;

    public /* synthetic */ c(long j2) {
        this.f23910a = 2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23910a;
        long j2 = this.b;
        switch (i2) {
            case 0:
                return w.h(j2, "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler scheduleRetry(): scheduling retry sync after ", " seconds");
            case 1:
                return l.k(j2, "PushBase_9.5.0_LocalRepositoryImpl isLatestNotification() : previousSentTime: ");
            default:
                return Long.valueOf(kotlin.time.f.f(s.b(j2)));
        }
    }

    public /* synthetic */ c(Object obj, long j2, int i2) {
        this.f23910a = i2;
        this.b = j2;
    }
}

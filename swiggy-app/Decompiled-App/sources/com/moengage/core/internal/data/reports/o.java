package com.moengage.core.internal.data.reports;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24043a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ o(boolean z, int i2) {
        this.f24043a = i2;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24043a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                return "Core_ReportsManager batchAndSyncData() : isAsync: " + z;
            default:
                return "PushBase_9.5.0_PermissionHandler checkNotificationPermissionState(): isNotificationEnabled = " + z;
        }
    }
}

package com.moengage.pushbase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24678a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24679c;

    public /* synthetic */ b(d dVar, boolean z, int i2) {
        this.f24678a = i2;
        this.b = dVar;
        this.f24679c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24678a;
        boolean z = this.f24679c;
        d dVar = this.b;
        switch (i2) {
            case 0:
                StringBuilder sb = new StringBuilder("PushBase_9.5.0_ConditionValidator shouldMakeNotificationPersistent() : should make notification persistent? ");
                dVar.getClass();
                sb.append(z);
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder("PushBase_9.5.0_ConditionValidator shouldDismissPreviousCampaign() : should previous campaign be dismissed? ");
                dVar.getClass();
                sb2.append(z);
                return sb2.toString();
        }
    }
}

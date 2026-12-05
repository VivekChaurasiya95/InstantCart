package com.moengage.pushbase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24688a;
    public final /* synthetic */ com.moengage.pushbase.internal.model.c b;

    public /* synthetic */ j(k kVar, com.moengage.pushbase.internal.model.c cVar, int i2) {
        this.f24688a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24688a;
        com.moengage.pushbase.internal.model.c cVar = this.b;
        switch (i2) {
            case 0:
                return "PushBase_9.5.0_NotificationHandler buildTemplate() : Template State: " + cVar;
            default:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Template State: " + cVar;
        }
    }
}

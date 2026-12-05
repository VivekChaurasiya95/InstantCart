package com.moengage.analytics.internal;

import com.moengage.core.internal.model.i;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23854a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(h hVar, i iVar) {
        this.f23854a = 0;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23854a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                return "Core_SessionHandler onEventTracked() : Will update last interaction time if required. Datapoint: " + iVar.f24341c;
            case 1:
                return z.c(new com.moengage.core.internal.model.logging.d("Event", com.moengage.core.internal.logger.e.b(i.Companion.serializer(), iVar)));
            default:
                return "Core_Notifier onEventTracked() : Even: " + iVar;
        }
    }

    public /* synthetic */ f(i iVar, int i2) {
        this.f23854a = i2;
        this.b = iVar;
    }
}

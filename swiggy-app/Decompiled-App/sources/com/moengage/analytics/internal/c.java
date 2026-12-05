package com.moengage.analytics.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23844a;
    public final /* synthetic */ com.moengage.core.internal.model.analytics.c b;

    public /* synthetic */ c(h hVar, com.moengage.core.internal.model.analytics.c cVar, int i2) {
        this.f23844a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23844a;
        com.moengage.core.internal.model.analytics.c cVar = this.b;
        switch (i2) {
            case 0:
                return "Core_SessionHandler updateSessionIfRequired() : New source: " + cVar;
            default:
                return "Core_SessionHandler updateUserSessionIfRequired() : Computed Source: " + cVar;
        }
    }
}

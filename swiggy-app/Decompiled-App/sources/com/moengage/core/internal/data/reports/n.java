package com.moengage.core.internal.data.reports;

import com.moengage.core.internal.model.t;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24042a;
    public final /* synthetic */ t b;

    public /* synthetic */ n(t tVar, int i2) {
        this.f24042a = i2;
        this.b = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24042a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                return "Core_ReportsManager syncDataForAllInstances() : Triggering sync for instance: " + tVar.f24462a.f24344a;
            case 1:
                return new com.moengage.pushbase.internal.k(tVar);
            default:
                return new com.moengage.richnotification.internal.d(tVar);
        }
    }
}

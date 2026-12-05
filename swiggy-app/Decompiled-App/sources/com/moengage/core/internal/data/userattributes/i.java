package com.moengage.core.internal.data.userattributes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24067a;
    public final /* synthetic */ com.moengage.core.internal.model.d b;

    public /* synthetic */ i(com.moengage.core.internal.model.d dVar) {
        this.f24067a = 2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24067a;
        com.moengage.core.internal.model.d dVar = this.b;
        switch (i2) {
            case 0:
                return "Core_UserIdentityHandler onUserAttributeTracked(): " + dVar;
            case 1:
                return androidx.camera.camera2.internal.l.v(new StringBuilder("Core_UserIdentityHandler onUserAttributeTracked(): "), dVar.f24217a, " can't be tracked as identifier at portfolio level");
            default:
                return "Core_Notifier onUserAttributeTracked() : " + dVar;
        }
    }

    public /* synthetic */ i(l lVar, com.moengage.core.internal.model.d dVar, int i2) {
        this.f24067a = i2;
        this.b = dVar;
    }
}

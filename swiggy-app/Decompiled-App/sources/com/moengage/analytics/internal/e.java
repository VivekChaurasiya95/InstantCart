package com.moengage.analytics.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23846a;
    public final /* synthetic */ h b;

    public /* synthetic */ e(h hVar, int i2) {
        this.f23846a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23846a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                return "Core_SessionHandler updateSessionIfRequired() : Current Session: " + hVar.f23860d;
            case 1:
                return "Core_SessionHandler updateSessionIfRequired() : Updated Session: " + hVar.f23860d;
            case 2:
                return "Core_SessionHandler createAndPersistNewSession() : " + hVar.f23860d;
            default:
                return "Core_SessionHandler onActivityStart() : Existing session: " + hVar.f23860d;
        }
    }
}

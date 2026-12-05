package com.swiggy.app.core.deviceid.lib;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26383a;
    public final /* synthetic */ kotlin.coroutines.j b;

    public /* synthetic */ i(kotlin.coroutines.j jVar, int i2) {
        this.f26383a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f26383a;
        kotlin.coroutines.j jVar = this.b;
        switch (i2) {
            case 0:
                com.fingerprintjs.android.fingerprint.a aVar = (com.fingerprintjs.android.fingerprint.a) obj;
                aVar.getClass();
                kotlin.k kVar = Result.b;
                jVar.resumeWith(aVar);
                break;
            default:
                String str = (String) obj;
                str.getClass();
                kotlin.k kVar2 = Result.b;
                jVar.resumeWith(str);
                break;
        }
        return Unit.f87273a;
    }
}

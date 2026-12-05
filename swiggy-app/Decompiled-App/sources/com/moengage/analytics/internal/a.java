package com.moengage.analytics.internal;

import com.moengage.core.config.s;
import com.moengage.core.internal.data.reports.m;
import com.moengage.core.internal.model.j;
import com.moengage.core.internal.model.t;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23842a;
    public final /* synthetic */ t b;

    public /* synthetic */ a(t tVar, int i2) {
        this.f23842a = i2;
        this.b = tVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23842a;
        t tVar = this.b;
        switch (i2) {
            case 0:
                return new b(tVar);
            case 1:
                return new com.moengage.campaigns.core.internal.ulink.g(tVar);
            case 2:
                return new com.moengage.core.internal.f(tVar);
            case 3:
                return new m(tVar);
            case 4:
                tVar.getClass();
                return new com.moengage.core.internal.user.deletion.a();
            case 5:
                return new com.moengage.core.internal.authorization.a(tVar);
            case 6:
                return "Core_EnvironmentHandler setupEnvironment() : Current Environment: " + tVar.b.b().f23978a;
            case 7:
                return "Core_InitialisationHandler initialiseSdk() : Max instance count reached, rejecting instance. App-id: " + tVar.f24462a.f24344a;
            case 8:
                return "Core_InitialisationHandler initialiseSdk() : InitConfig: ".concat(com.moengage.core.internal.logger.e.b(com.moengage.core.internal.initialisation.d.Companion.serializer(), tVar.b));
            case 9:
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                try {
                    com.moengage.core.internal.logger.b bVar = com.moengage.core.internal.logger.g.f24177d;
                    bVar.getClass();
                    if (com.google.android.play.core.appupdate.b.f22620c) {
                        com.moengage.core.internal.logger.a aVar = (com.moengage.core.internal.logger.a) com.moengage.core.internal.logger.g.f24176c.getF87262a();
                        aVar.getClass();
                        aVar.f24172a.add(bVar);
                    }
                    break;
                } catch (Throwable unused) {
                }
                Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                j jVar = tVar.f24462a;
                com.moengage.core.internal.initialisation.d dVar = tVar.b;
                String str = jVar.f24344a;
                Set<com.moengage.core.internal.logger.d> setB = x0.b(new com.moengage.core.internal.logger.f(dVar.c()));
                str.getClass();
                setB.getClass();
                com.moengage.core.internal.logger.g gVar = new com.moengage.core.internal.logger.g(str, setB);
                s sVarC = dVar.c();
                sVarC.getClass();
                try {
                    for (com.moengage.core.internal.logger.d dVar2 : setB) {
                        if (dVar2.b(sVarC.f23971a)) {
                            gVar.b.add(dVar2);
                        }
                    }
                } catch (Throwable unused2) {
                }
                return gVar;
            case 10:
                return new com.moengage.core.internal.executor.h(tVar.a(), new com.google.android.gms.common.util.concurrent.a(com.facebook.appevents.f.C(null, (String) tVar.f24465e.getF87262a()), 1));
            case 11:
                return new com.moengage.core.internal.state.b(tVar);
            case 12:
                return new com.moengage.firebase.internal.b(tVar);
            default:
                return new com.moengage.pushamp.internal.f(tVar);
        }
    }

    public /* synthetic */ a(Object obj, t tVar, int i2) {
        this.f23842a = i2;
        this.b = tVar;
    }
}

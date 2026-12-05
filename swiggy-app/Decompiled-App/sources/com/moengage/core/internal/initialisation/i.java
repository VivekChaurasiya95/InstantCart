package com.moengage.core.internal.initialisation;

import android.app.Application;
import android.content.Context;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import com.moengage.core.config.s;
import com.moengage.core.internal.lifecycle.m;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.j;
import com.moengage.core.internal.model.logging.RemoteLogSource;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.notifier.state.SdkTrackingState;
import com.moengage.core.internal.q;
import com.moengage.core.model.IntegrationPartner;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f24149a;

    public t a(d dVar, Application application) {
        synchronized (this.f24149a) {
            Context applicationContext = application.getApplicationContext();
            String str = dVar.f24133a;
            applicationContext.getClass();
            com.google.android.play.core.appupdate.b.f22620c = com.moengage.core.internal.utils.d.p(applicationContext);
            if (StringsKt.T(dVar.f24133a)) {
                throw new IllegalStateException("Workspace-Id is empty, MoEngage SDK cannot be initialised.");
            }
            boolean zS = com.moengage.core.internal.utils.d.s(dVar.b().f23978a);
            str.getClass();
            if (StringsKt.T(str)) {
                throw new IllegalStateException("App-id cannot be blank.");
            }
            dVar.f24133a = zS ? str.concat("_DEBUG") : str;
            t tVar = new t(new j(str, zS), dVar);
            if (!q.a(tVar)) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new com.moengage.analytics.internal.a(this, tVar, 7), 7);
                return null;
            }
            m.c(application);
            tVar.c().e(new com.moengage.core.internal.executor.e("INITIALISATION", true, new androidx.work.impl.i(this, applicationContext, tVar, application, 3)));
            int i2 = 8;
            tVar.c().d(new androidx.work.impl.d(i2, this, tVar, application));
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 3, null, null, new g(this, 10), 6);
                com.moengage.core.internal.logger.g.a(tVar.a(), 3, null, null, new com.moengage.analytics.internal.a(this, tVar, i2), 6);
                com.moengage.core.internal.logger.g.a(tVar.a(), 3, null, null, new g(this, 11), 6);
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new g(this, 12), 4);
            }
            return tVar;
        }
    }

    public void b(Context context, t tVar) {
        com.moengage.core.internal.logger.g gVarA = tVar.a();
        d dVar = tVar.b;
        com.moengage.core.internal.logger.g.a(gVarA, 3, null, null, new g(this, 14), 6);
        int i2 = 0;
        int i3 = 29;
        int i4 = 4;
        int i5 = 1;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new g(this, i4), 7);
            com.moengage.core.internal.remoteconfig.c cVarH = new com.moengage.pushbase.a(i3).H(context, tVar);
            com.moengage.core.internal.model.logging.c cVarK = com.moengage.core.internal.h.f(context, tVar).b.K();
            long jCurrentTimeMillis = System.currentTimeMillis();
            r rVar = com.moengage.core.internal.logger.e.f24174a;
            cVarK.getClass();
            boolean z = cVarK.b && cVarK.f24348c > jCurrentTimeMillis;
            int i6 = 5;
            if (z) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new g(this, i6), 7);
                cVarH = com.moengage.core.internal.remoteconfig.c.a(cVarH, new com.moengage.core.internal.model.remoteconfig.e(cVarK.f24347a, true));
            } else {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new g(this, 6), 7);
                com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
                com.moengage.core.internal.model.remoteconfig.e eVar = cVarH.f24498f;
                cVarF.b.d0(new com.moengage.core.internal.model.logging.c(-1L, eVar.f24444a, eVar.b));
            }
            tVar.d(cVarH);
            com.bumptech.glide.e.w(tVar).a(context, OperationBlocker.ACCOUNT_SUSPENDED);
            if (tVar.b().f24498f.b) {
                com.moengage.core.internal.logger.m mVar = com.moengage.core.internal.logger.m.f24194a;
                com.moengage.core.internal.logger.m.c(context, tVar, RemoteLogSource.REMOTE_CONFIG);
            }
            if (com.moengage.core.internal.h.f(context, tVar).b.Z()) {
                dVar.j(new s(5, true));
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new g(this, i4), 4);
        }
        try {
            p pVar = com.moengage.core.internal.global.a.f24112a;
            com.moengage.core.internal.global.a.f24114d = com.moengage.core.internal.utils.d.j(context);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new g(this, 2), 7);
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new g(this, 3), 4);
        }
        IntegrationPartner integrationPartner = dVar.f24141j;
        if (integrationPartner == null || (integrationPartner != IntegrationPartner.SEGMENT && integrationPartner != IntegrationPartner.M_PARTICLE)) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new g(this, i2), 7);
                com.moengage.core.internal.h.c(tVar).d(context, tVar.b().f24502j);
            } catch (Throwable th3) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th3, null, new g(this, i5), 4);
            }
        }
        com.moengage.pushbase.a aVar = new com.moengage.pushbase.a(28);
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.userattributes.f(aVar, 26), 7);
            com.google.android.play.core.integrity.d dVar2 = com.moengage.core.internal.featureusage.c.f24106e;
            com.moengage.core.internal.featureusage.c cVarX = kotlin.jvm.internal.m.x(context, tVar);
            String lowerCase = dVar.o.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Map mapB = o0.b(new Pair("initialisationConfigSource", lowerCase));
            mapB.getClass();
            cVarX.f24107a.c().f(new androidx.activity.d(15, cVarX, mapB));
        } catch (Throwable th4) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th4, null, new com.moengage.core.internal.data.userattributes.f(aVar, 26), 4);
        }
        LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.lifecycle.f(i3), 7);
        com.moengage.core.internal.notifier.state.b bVarF = com.moengage.core.internal.notifier.c.f(tVar);
        SdkTrackingState sdkTrackingState = SdkTrackingState.SDK_INITIALISED;
        com.moengage.core.internal.collection.impl.a aVar2 = new com.moengage.core.internal.collection.impl.a();
        String str = bVarF.f24483a.f24462a.f24344a;
        str.getClass();
        aVar2.f24003a.put("workspaceId", str);
        bVarF.a(new com.moengage.core.internal.notifier.action.a(sdkTrackingState, aVar2));
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new g(this, 7), 7);
            com.moengage.core.internal.h.a(tVar).f24509c.f24338a = true;
            com.moengage.core.internal.utils.d.v(new androidx.compose.animation.core.d(10, tVar, this));
        } catch (Throwable th5) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th5, null, new g(this, 8), 4);
        }
    }
}

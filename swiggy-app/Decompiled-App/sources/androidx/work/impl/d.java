package androidx.work.impl;

import android.app.Application;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.internal.AFi1aSDK;
import com.appsflyer.internal.AFj1sSDK;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.exception.NetworkRequestDisabledException;
import com.moengage.core.internal.model.logging.RemoteLogSource;
import com.moengage.core.model.AppStatus;
import com.moengage.core.model.IntegrationPartner;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12572a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12574d;

    public /* synthetic */ d(int i2, Object obj, Object obj2, Object obj3) {
        this.f12572a = i2;
        this.b = obj;
        this.f12573c = obj2;
        this.f12574d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object failure;
        boolean z = false;
        int i2 = 24;
        int i3 = 2;
        boolean zBooleanValue = true;
        switch (this.f12572a) {
            case 0:
                e eVar = (e) this.b;
                androidx.concurrent.futures.m mVar = (androidx.concurrent.futures.m) this.f12573c;
                c0 c0Var = (c0) this.f12574d;
                try {
                    zBooleanValue = ((Boolean) mVar.b.get()).booleanValue();
                    break;
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (eVar.f12587k) {
                    try {
                        androidx.work.impl.model.k kVarE = in.swiggy.android.feature.logout.a.E(c0Var.f12503a);
                        String str = kVarE.f12632a;
                        if (eVar.c(str) == c0Var) {
                            eVar.b(str);
                        }
                        androidx.work.r.e().a(e.f12577l, e.class.getSimpleName() + " " + str + " executed; reschedule = " + zBooleanValue);
                        Iterator it = eVar.f12586j.iterator();
                        while (it.hasNext()) {
                            ((a) it.next()).c(kVarE, zBooleanValue);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 1:
                ((e) ((androidx.work.impl.model.m) this.b).f12634a).h((k) this.f12573c, (androidx.work.impl.model.z) this.f12574d);
                return;
            case 2:
                ((AFj1sSDK) this.b).getMonetizationNetwork((AFi1aSDK) this.f12573c, (Runnable) this.f12574d);
                return;
            case 3:
                ((CrashlyticsCore) this.b).lambda$setCustomKey$5((String) this.f12573c, (String) this.f12574d);
                return;
            case 4:
                ((CrashlyticsCore) this.b).lambda$logException$1((Throwable) this.f12573c, (Map) this.f12574d);
                return;
            case 5:
                ConfigGetParameterHandler.lambda$callListeners$0((com.google.android.gms.common.util.a) this.b, (String) this.f12573c, (ConfigContainer) this.f12574d);
                return;
            case 6:
                com.moengage.campaigns.core.internal.ulink.g gVar = (com.moengage.campaigns.core.internal.ulink.g) this.b;
                Context context = (Context) this.f12573c;
                com.moengage.core.internal.model.meta.a aVar = (com.moengage.core.internal.model.meta.a) this.f12574d;
                com.moengage.core.internal.model.t tVar = gVar.f23916a;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(gVar, 26), 7);
                    com.google.android.play.core.integrity.d dVar = com.moengage.campaigns.core.internal.repository.b.f23898d;
                    androidx.work.impl.model.z zVar = com.moengage.firebase.a.r(context, tVar).b;
                    Context context2 = (Context) zVar.b;
                    String str2 = ((com.moengage.core.internal.model.t) zVar.f12686d).f24462a.f24344a;
                    context2.getClass();
                    str2.getClass();
                    com.moengage.core.internal.model.t tVarB = com.moengage.core.internal.q.b(str2);
                    if (tVarB != null) {
                        zBooleanValue = com.moengage.core.internal.h.f(context2, tVarB).b.N().f24338a;
                    }
                    if (zBooleanValue) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(gVar, 27), 7);
                        return;
                    }
                    String strA = gVar.a(aVar.f24355a);
                    if (strA == null) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.analytics.internal.d(gVar, 28), 7);
                        return;
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.navigation.internal.i(strA, 4, gVar), 7);
                    com.moengage.campaigns.core.internal.repository.b bVarR = com.moengage.firebase.a.r(context, tVar);
                    com.moengage.campaigns.core.internal.model.ulink.g gVar2 = new com.moengage.campaigns.core.internal.model.ulink.g(strA, System.currentTimeMillis(), new com.moengage.campaigns.core.internal.model.ulink.j(com.moengage.core.internal.utils.d.k()));
                    com.moengage.core.internal.model.t tVar2 = bVarR.f23900c;
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.a(bVarR, gVar2, 0), 7);
                    if (!com.bumptech.glide.e.w(tVar2).b) {
                        throw new NetworkRequestDisabledException("Account/SDK disabled.");
                    }
                    bVarR.b.b(com.facebook.appevents.c.J0(gVar2));
                    gVar.d(context);
                    return;
                } catch (Throwable th2) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.analytics.internal.d(gVar, 29), 4);
                    return;
                }
            case 7:
                com.moengage.core.internal.f fVar = (com.moengage.core.internal.f) this.b;
                Context context3 = (Context) this.f12573c;
                AppStatus appStatus = (AppStatus) this.f12574d;
                androidx.work.impl.model.j jVar = fVar.b;
                com.moengage.core.internal.model.t tVar3 = (com.moengage.core.internal.model.t) jVar.f12629a;
                context3.getClass();
                appStatus.getClass();
                try {
                    com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new androidx.compose.animation.core.d(8, jVar, appStatus), 7);
                    if (!com.bumptech.glide.e.L(tVar3)) {
                        com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new com.moengage.core.internal.data.c(jVar, i3), 7);
                        return;
                    }
                    com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context3, tVar3);
                    int i4 = com.moengage.core.internal.global.a.a(context3).f6494a;
                    int i5 = com.moengage.core.internal.data.d.f24011a[appStatus.ordinal()];
                    if (i5 == 1) {
                        jVar.E(context3, cVarF, i4);
                    } else {
                        if (i5 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        jVar.F(context3, cVarF, i4);
                    }
                    ((com.moengage.core.internal.model.database.a) cVarF.b.f7781e).f24296a.b(i4, "appVersion");
                    return;
                } catch (Throwable th3) {
                    com.moengage.core.internal.logger.g.a(tVar3.a(), 1, th3, null, new com.moengage.core.internal.data.c(jVar, 3), 4);
                    return;
                }
            case 8:
                com.moengage.core.internal.initialisation.i iVar = (com.moengage.core.internal.initialisation.i) this.b;
                com.moengage.core.internal.model.t tVar4 = (com.moengage.core.internal.model.t) this.f12573c;
                Application application = (Application) this.f12574d;
                try {
                    kotlin.k kVar = Result.b;
                    IntegrationPartner integrationPartner = tVar4.b.f24141j;
                    if (integrationPartner != null && (integrationPartner == IntegrationPartner.SEGMENT || integrationPartner == IntegrationPartner.M_PARTICLE)) {
                        z = true;
                    }
                    if (!z) {
                        com.moengage.core.internal.h.c(tVar4).b(application);
                    }
                    failure = Unit.f87273a;
                    break;
                } catch (Throwable th4) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th4);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    com.moengage.core.internal.logger.g.a(tVar4.a(), 1, thA, null, new com.moengage.core.internal.initialisation.g(iVar, 12), 4);
                    return;
                }
                return;
            case 9:
                androidx.compose.runtime.snapshots.x xVar = (androidx.compose.runtime.snapshots.x) this.b;
                Context context4 = (Context) this.f12573c;
                com.moengage.core.internal.model.a aVar2 = (com.moengage.core.internal.model.a) this.f12574d;
                context4.getClass();
                com.moengage.core.internal.model.t tVar5 = (com.moengage.core.internal.model.t) xVar.b;
                int i6 = 23;
                try {
                    com.moengage.core.internal.logger.g.a(tVar5.a(), 0, null, null, new com.moengage.core.internal.initialisation.g(xVar, i6), 7);
                    if (com.moengage.core.internal.h.a(tVar5).f24510d) {
                        return;
                    }
                    com.moengage.core.internal.logger.g.a(tVar5.a(), 0, null, null, new com.moengage.core.internal.initialisation.g(xVar, i2), 7);
                    com.google.android.play.core.integrity.d dVar2 = com.moengage.analytics.internal.h.f23857e;
                    com.facebook.appevents.j.v(context4, tVar5).d(aVar2);
                    ScheduledExecutorService scheduledExecutorService = com.moengage.core.internal.data.reports.r.f24046a;
                    com.moengage.core.internal.data.reports.r.b(context4, tVar5, ReportSyncTriggerPoint.APP_OPEN, true);
                    com.moengage.core.internal.h.a(tVar5).f24510d = true;
                    return;
                } catch (Throwable th5) {
                    com.moengage.core.internal.logger.g.a(tVar5.a(), 1, th5, null, new com.moengage.core.internal.initialisation.g(xVar, i6), 4);
                    return;
                }
            case 10:
                com.moengage.core.internal.model.t tVar6 = (com.moengage.core.internal.model.t) this.b;
                RemoteLogSource remoteLogSource = (RemoteLogSource) this.f12573c;
                Context context5 = (Context) this.f12574d;
                try {
                    synchronized (com.moengage.core.internal.logger.m.b) {
                        try {
                            com.moengage.core.internal.logger.g.a(tVar6.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(remoteLogSource, 6), 7);
                            int i7 = com.moengage.core.internal.logger.l.f24193a[remoteLogSource.ordinal()];
                            if (i7 == 1) {
                                com.moengage.core.internal.logger.m.f24194a.e(context5, tVar6);
                            } else {
                                if (i7 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                com.moengage.core.internal.logger.m.f24194a.d(context5, tVar6);
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    return;
                } catch (Throwable th7) {
                    com.moengage.core.internal.logger.g.a(tVar6.a(), 1, th7, null, new com.moengage.core.internal.lifecycle.f(24), 4);
                    return;
                }
            default:
                RecyclerView recyclerView = (RecyclerView) this.b;
                in.swiggy.android.mxn_common.bindingadapters.e eVar2 = (in.swiggy.android.mxn_common.bindingadapters.e) this.f12573c;
                Collection collection = (Collection) this.f12574d;
                if (recyclerView.getAdapter() == eVar2 && recyclerView.getTag(-201) == collection) {
                    try {
                        eVar2.C(collection);
                        eVar2.x();
                        return;
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("RecyclerViewBindingAdapters", e2);
                        return;
                    }
                }
                return;
        }
    }
}

package androidx.work.impl;

import android.content.Context;
import android.database.Cursor;
import androidx.work.WorkInfo$State;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.swiggylytics.Swiggylytics;
import in.swiggy.swiggylytics.core.impl.NonConfigEventStorage;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.metadata.DbEventMetadataTracker;
import in.swiggy.swiggylytics.core.models.nonConfig.NonConfigProperties;
import in.swiggy.swiggylytics.core.store.EventTable;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import in.swiggy.swiggylytics.core.utils.NetworkUtils;
import in.swiggy.swiggylytics.core.utils.StringUtils;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12429a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12430c;

    public /* synthetic */ b0(int i2, Object obj, Object obj2) {
        this.f12429a = i2;
        this.b = obj;
        this.f12430c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f12429a;
        NonConfigProperties nonConfigProperties = null;
        Object obj = this.f12430c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                a0 a0Var = (a0) obj2;
                c0 c0Var = (c0) obj;
                String str = c0Var.f12504c;
                androidx.work.impl.model.x xVar = c0Var.f12511j;
                boolean z = true;
                boolean z2 = false;
                if (a0Var instanceof y) {
                    androidx.work.p mVar = ((y) a0Var).f12823a;
                    WorkInfo$State workInfo$StateI = xVar.i(str);
                    c0Var.f12510i.C().f(str);
                    if (workInfo$StateI == null) {
                        z = false;
                    } else if (workInfo$StateI == WorkInfo$State.RUNNING) {
                        androidx.work.impl.model.s sVar = c0Var.f12503a;
                        String str2 = c0Var.f12514m;
                        if (mVar instanceof androidx.work.o) {
                            String str3 = d0.f12575a;
                            androidx.work.r.e().f(str3, "Worker result SUCCESS for " + str2);
                            if (sVar.d()) {
                                c0Var.c();
                            } else {
                                xVar.p(WorkInfo$State.SUCCEEDED, str);
                                androidx.work.g gVar = ((androidx.work.o) mVar).f12901a;
                                gVar.getClass();
                                xVar.o(str, gVar);
                                c0Var.f12508g.getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                androidx.work.impl.model.c cVar = c0Var.f12512k;
                                for (String str4 : cVar.g(str)) {
                                    if (xVar.i(str4) == WorkInfo$State.BLOCKED) {
                                        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                                        xVarA.n0(1, str4);
                                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) cVar.f12620a;
                                        workDatabase_Impl.b();
                                        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
                                        try {
                                            boolean z3 = cursorG.moveToFirst() && cursorG.getInt(0) != 0;
                                            cursorG.close();
                                            xVarA.k();
                                            if (z3) {
                                                androidx.work.r.e().f(d0.f12575a, "Setting status to enqueued for ".concat(str4));
                                                xVar.p(WorkInfo$State.ENQUEUED, str4);
                                                xVar.n(jCurrentTimeMillis, str4);
                                            }
                                        } catch (Throwable th) {
                                            cursorG.close();
                                            xVarA.k();
                                            throw th;
                                        }
                                    }
                                }
                            }
                        } else if (mVar instanceof androidx.work.n) {
                            String str5 = d0.f12575a;
                            androidx.work.r.e().f(str5, "Worker result RETRY for " + str2);
                            c0Var.b(-256);
                        } else {
                            String str6 = d0.f12575a;
                            androidx.work.r.e().f(str6, "Worker result FAILURE for " + str2);
                            if (sVar.d()) {
                                c0Var.c();
                            } else {
                                if (mVar == null) {
                                    mVar = new androidx.work.m();
                                }
                                c0Var.d(mVar);
                            }
                        }
                        z = false;
                    } else if (workInfo$StateI.isFinished()) {
                        z = false;
                    } else {
                        c0Var.b(-512);
                    }
                    z2 = z;
                } else if (a0Var instanceof x) {
                    c0Var.d(((x) a0Var).f12822a);
                } else {
                    if (!(a0Var instanceof z)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    int i3 = ((z) a0Var).f12824a;
                    WorkInfo$State workInfo$StateI2 = xVar.i(str);
                    if (workInfo$StateI2 == null || workInfo$StateI2.isFinished()) {
                        String str7 = d0.f12575a;
                        androidx.work.r.e().a(str7, "Status for " + str + " is " + workInfo$StateI2 + " ; not doing any work");
                        z = false;
                    } else {
                        String str8 = d0.f12575a;
                        androidx.work.r.e().a(str8, "Status for " + str + " is " + workInfo$StateI2 + "; not doing any work and rescheduling for later execution");
                        xVar.p(WorkInfo$State.ENQUEUED, str);
                        xVar.q(i3, str);
                        xVar.l(-1L, str);
                    }
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            case 1:
                androidx.work.impl.model.e eVar = (androidx.work.impl.model.e) obj2;
                com.facebook.j jVar = (com.facebook.j) obj;
                CountDownLatch countDownLatch = (CountDownLatch) eVar.f12623c;
                try {
                    eVar.b = jVar.call();
                    return null;
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 2:
                return ((FirebaseRemoteConfig) obj2).lambda$setConfigSettingsAsync$5((FirebaseRemoteConfigSettings) obj);
            case 3:
                return ((ConfigCacheClient) obj2).lambda$put$0((ConfigContainer) obj);
            case 4:
                com.facebook.appevents.internal.e.P(((in.swiggy.android.repositories.saveablecontexts.h) obj2).b, "xp_experiment.PRODUCTION", in.swiggy.android.tejas.commons.utils.a.a().c((in.swiggy.android.repositories.saveablecontexts.h) obj));
                return Unit.f87273a;
            case 5:
                Swiggylytics swiggylytics = (Swiggylytics) obj2;
                Context context = (Context) obj;
                Swiggylytics swiggylytics2 = Swiggylytics.f85391g;
                try {
                    String strA = IOUtils.a(context, "android_non_config_event_properties", "{\"max_in_memory\":100,\"retry_times\":2,\"background_batch_size\":50,\"batch_size\":15,\"reject_event_after_days\":1}");
                    if (!StringUtils.a(strA)) {
                        Gson gsonA = NetworkUtils.a();
                        nonConfigProperties = (NonConfigProperties) (gsonA == null ? gsonA.fromJson(strA, NonConfigProperties.class) : GsonInstrumentation.fromJson(gsonA, strA, NonConfigProperties.class));
                    }
                } catch (Exception unused) {
                }
                if (nonConfigProperties != null && Swiggylytics.f85392h != null) {
                    Swiggylytics.f85393i.onNext(nonConfigProperties);
                }
                SwiggylyticsCore swiggylyticsCore = swiggylytics.b;
                if (swiggylyticsCore != null) {
                    swiggylyticsCore.f85503c.l();
                }
                return new Object();
            default:
                NonConfigEventStorage.f85501c.x().s((EventTable[]) obj2);
                DbEventMetadataTracker.get().c(NonConfigEventStorage.f85500a, (ArrayList) obj);
                return new Object();
        }
    }
}

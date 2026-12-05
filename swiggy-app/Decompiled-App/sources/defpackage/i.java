package defpackage;

import android.os.Handler;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.v;
import androidx.camera.core.b0;
import androidx.compose.ui.platform.y;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.work.impl.model.o;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.r;
import com.amazon.android.apay.commonlibrary.instrumentationlib.logger.KuberMetricEventsLogger;
import com.amazonaws.waf.mobilesdk.j.SDKError;
import com.appsflyer.AFLogger;
import com.facebook.appevents.FlushReason;
import com.facebook.appevents.codeless.g;
import com.facebook.appevents.e;
import com.facebook.internal.k;
import com.facebook.internal.l;
import com.google.android.datatransport.runtime.scheduling.persistence.j;
import com.google.android.play.core.integrity.d;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.installations.FirebaseInstallations;
import com.moengage.core.internal.data.userattributes.f;
import com.moengage.core.internal.debugger.crashtracker.c;
import com.moengage.core.internal.h;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.harvest.HarvestTimer;
import com.newrelic.agent.android.harvest.Harvester;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.perfkit.startup.internal.a;
import in.swiggy.swiggylytics.core.utils.AppResume;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.g1;
import okhttp3.OkHttp;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27494a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f27494a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27494a;
        int i3 = 15;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((a) obj).invoke();
                return;
            case 1:
                ((androidx.compose.ui.platform.a) obj).b();
                return;
            case 2:
                y yVar = (y) obj;
                Trace.beginSection("measureAndLayout");
                try {
                    yVar.f8161a.u(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        yVar.e();
                        Trace.endSection();
                        yVar.F = false;
                        return;
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            case 3:
                View view = (View) obj;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 4:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) obj);
                return;
            case 5:
                g1 g1Var = (g1) obj;
                if (g1Var != null) {
                    g1Var.e(null);
                    return;
                }
                return;
            case 6:
                ((AtomicBoolean) obj).set(true);
                return;
            case 7:
                RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) obj;
                r rVar = remoteWorkManagerClient.f12858i;
                v vVar = remoteWorkManagerClient.f12857h;
                ((Handler) vVar.b).postDelayed(rVar, remoteWorkManagerClient.f12856g);
                return;
            case 8:
                KuberMetricEventsLogger.a((KuberMetricEventsLogger) obj);
                return;
            case 9:
                ((SDKError) obj).WAFConfiguration();
                return;
            case 10:
                AFLogger.getMediationNetwork((Function1) obj);
                return;
            case 11:
                FlushReason flushReason = (FlushReason) obj;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(e.class)) {
                    return;
                }
                try {
                    flushReason.getClass();
                    e.d(flushReason);
                    return;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, e.class);
                    return;
                }
            case 12:
                g gVar = (g) obj;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(g.class)) {
                    return;
                }
                try {
                    gVar.b();
                    return;
                } catch (Throwable th4) {
                    com.facebook.internal.instrument.crashshield.a.a(th4, g.class);
                    return;
                }
            case 13:
                k kVar = (k) obj;
                kVar.f16301a.b(l.b(kVar.b));
                return;
            case 14:
                o oVar = (o) obj;
                ((j) oVar.f12639e).r(new b0(oVar, i3));
                return;
            case 15:
                ((FirebaseInstallations) obj).lambda$getId$1();
                return;
            case 16:
                c cVar = (c) obj;
                try {
                    com.moengage.core.internal.logger.g.a(cVar.b.a(), 0, null, null, new f(cVar, 11), 7);
                    synchronized (cVar) {
                        if (!cVar.b.b().f24503k.f24429a) {
                            com.moengage.core.internal.logger.g.a(cVar.b.a(), 0, null, null, new f(cVar, 12), 7);
                            return;
                        }
                        d dVar = h.f24118a;
                        com.moengage.core.internal.repository.c cVarF = h.f(cVar.f24076a, cVar.b);
                        while (true) {
                            List listP = ((com.moengage.core.internal.repository.local.a) cVarF.b.b).p();
                            if (listP.isEmpty()) {
                                com.moengage.core.internal.logger.g.a(cVar.b.a(), 0, null, null, new f(cVar, 13), 7);
                                return;
                            }
                            List<com.moengage.core.internal.model.crashtracker.a> list = listP;
                            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                            for (com.moengage.core.internal.model.crashtracker.a aVar : list) {
                                arrayList.add(new com.moengage.core.internal.model.logging.e("crash", String.valueOf(System.currentTimeMillis()), new com.moengage.core.internal.model.logging.f("", c.a(aVar.a(), String.valueOf(aVar.c())), aVar.d())));
                            }
                            if (!cVarF.K(arrayList)) {
                                com.moengage.core.internal.logger.g.a(cVar.b.a(), 0, null, null, new f(cVar, 14), 7);
                                return;
                            } else {
                                cVarF.D(listP);
                                cVarF.v(listP);
                            }
                        }
                    }
                } catch (Throwable th5) {
                    com.moengage.core.internal.logger.g.a(cVar.b.a(), 1, th5, null, new f(cVar, i3), 4);
                    return;
                }
                break;
            case 17:
                ((ApplicationStateMonitor) obj).lambda$activityStarted$1();
                return;
            case 18:
                Harvester.lambda$checkAndResetSessionIfExpired$0((HarvestTimer) obj);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                OkHttp.INSTANCE.initialize(((in.swiggy.android.application.c) obj).f30184a);
                return;
            case 20:
                ((androidx.compose.foundation.relocation.f) obj).invoke();
                return;
            case 21:
                try {
                    FirebaseCrashlytics.getInstance().log((String) obj);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 22:
                in.swiggy.android.repositories.saveablecontexts.h.a((in.swiggy.android.repositories.saveablecontexts.h) obj);
                return;
            case 23:
                in.swiggy.android.utils.h hVar = (in.swiggy.android.utils.h) obj;
                if (hVar.b && hVar.f68026c) {
                    hVar.b = false;
                    Iterator it = hVar.f68028e.iterator();
                    while (it.hasNext()) {
                        try {
                            ((in.swiggy.android.utils.g) it.next()).a();
                        } catch (Exception unused2) {
                        }
                    }
                    return;
                }
                return;
            default:
                AppResume appResume = (AppResume) obj;
                if (!appResume.f85688a || !appResume.b) {
                    LogInstrumentation.i("in.swiggy.swiggylytics.core.utils.AppResume", "still foreground");
                    return;
                }
                appResume.f85688a = false;
                LogInstrumentation.i("in.swiggy.swiggylytics.core.utils.AppResume", "went background");
                Iterator it2 = appResume.f85690d.iterator();
                while (it2.hasNext()) {
                    try {
                        ((AppResume.ForegroundListener) it2.next()).a();
                    } catch (Exception e2) {
                        LogInstrumentation.e("in.swiggy.swiggylytics.core.utils.AppResume", "Listener threw exception!", e2);
                    }
                }
                return;
        }
    }
}

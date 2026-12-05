package in.swiggy.android;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.w1;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class SwiggyFCMListenerService extends FirebaseMessagingService implements in.swiggy.android.commonsFeature.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.networkutils.d f29245a;
    public dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f29246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f29247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f29248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f29249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f29250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f29251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f29252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f29253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f29254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f29255l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f29256m;
    public dagger.a n;
    public in.swiggy.android.aod.a o;
    public dagger.a p;
    public in.swiggy.android.commonsFeature.notification.b q;
    public IFeatureFlags r;
    public dagger.a s;

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        return new ComponentName(this, getClass());
    }

    @Override // in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext */
    public final Context getF30397e() {
        return this;
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        if (this.f29245a == null) {
            this.f29245a = new in.swiggy.android.networkutils.d();
        }
        return this.f29245a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        SwiggyApplication swiggyApplication = (SwiggyApplication) ((CommonAppApplication) getApplicationContext());
        swiggyApplication.getClass();
        w1 w1Var = (w1) swiggyApplication.u();
        this.b = dagger.internal.b.a(w1Var.N);
        this.f29246c = dagger.internal.b.a(w1Var.H3);
        this.f29247d = dagger.internal.b.a(w1Var.w);
        this.f29248e = dagger.internal.b.a(w1Var.Q);
        this.f29249f = (SharedPreferences) w1Var.f40459d.get();
        this.f29250g = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
        this.f29251h = dagger.internal.b.a(w1Var.u);
        this.f29252i = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        this.f29253j = dagger.internal.b.a(w1Var.f40461f);
        this.f29254k = dagger.internal.b.a(w1Var.O);
        this.f29255l = dagger.internal.b.a(w1Var.L2);
        this.f29256m = dagger.internal.b.a(w1Var.A7);
        this.n = dagger.internal.b.a(w1Var.C6);
        this.o = (in.swiggy.android.aod.a) w1Var.B7.get();
        this.p = dagger.internal.b.a(w1Var.V6);
        this.q = new in.swiggy.android.commonsFeature.notification.b((in.swiggy.android.commonsFeature.notification.a) w1Var.C7.get());
        this.r = (IFeatureFlags) w1Var.f40463h.get();
        this.s = dagger.internal.b.a(w1Var.B6);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(RemoteMessage remoteMessage) {
        boolean z;
        SwiggyFCMListenerService swiggyFCMListenerService;
        com.oplus.flashbacksdk.m mVar;
        in.swiggy.android.commons.utils.w.e("SwiggyFCMListenerService", remoteMessage.getData().toString());
        String string = remoteMessage.getData().toString();
        LinkedList linkedList = in.swiggy.android.apputils.x.f30428d;
        linkedList.add(0, string);
        if (linkedList.size() > 5) {
            linkedList.remove(linkedList.size() - 1);
        }
        in.swiggy.android.feature.notification.a.f49627a.add(remoteMessage.getData());
        Map<String, String> data = remoteMessage.getData();
        if (data.containsKey("af-uinstall-tracking")) {
            return;
        }
        try {
            if (in.swiggy.android.network.interceptors.v.t(((in.swiggy.android.dependencyconfig.a) this.f29251h.get()).f41462a, "enable_moengage_sdk", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                com.moengage.pushbase.a aVar = com.moengage.pushbase.a.b;
                if (aVar == null) {
                    synchronized (com.moengage.pushbase.a.class) {
                        try {
                            aVar = com.moengage.pushbase.a.b;
                            if (aVar == null) {
                                aVar = new com.moengage.pushbase.a(0);
                            }
                            com.moengage.pushbase.a.b = aVar;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                com.moengage.pushbase.a aVar2 = aVar;
                try {
                    if (data.containsKey("push_from") && "moengage".equals(data.get("push_from"))) {
                        if (!com.facebook.appevents.cloudbridge.c.E(null)) {
                            in.swiggy.android.feature.moengage.b.c((Application) getApplicationContext(), this.f29251h, (in.swiggy.android.analytics.interfaces.a) this.b.get(), null, (in.swiggy.android.commoninterfaces.d) this.f29253j.get());
                            in.swiggy.android.feature.moengage.b.f(this.f29252i, "SwiggyFCMListenerService");
                        }
                        if (com.moengage.firebase.a.b == null) {
                            synchronized (com.moengage.firebase.a.class) {
                                if (com.moengage.firebase.a.b == null) {
                                    com.moengage.firebase.a.b = new com.moengage.firebase.a(0);
                                }
                            }
                        }
                        com.moengage.firebase.a aVar3 = com.moengage.firebase.a.b;
                        aVar3.getClass();
                        aVar3.o(getApplicationContext(), data);
                        z = true;
                    } else {
                        z = false;
                    }
                } catch (Throwable th2) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th2, null, new com.moengage.pushamp.internal.d(aVar2, 5), 4);
                }
            } else {
                z = false;
            }
            in.swiggy.android.nudgeFramework.d dVar = com.facebook.appevents.iap.t.G() ? (in.swiggy.android.nudgeFramework.d) this.f29246c.get() : null;
            if (z || !in.swiggy.android.pushnotification.a.a(data)) {
                swiggyFCMListenerService = this;
            } else {
                swiggyFCMListenerService = this;
                in.swiggy.android.pushnotification.a.b(swiggyFCMListenerService, data, (in.swiggy.android.analytics.interfaces.a) this.b.get(), this.f29249f, new io.ktor.client.plugins.api.c((in.swiggy.android.notificationkit.utils.l) this.s.get(), getApplicationContext(), this.r), (in.swiggy.android.commonsFeature.notification.c) this.f29256m.get(), (in.swiggy.android.notificationkit.chatnotification.utils.a) this.n.get(), dVar);
            }
            if (in.swiggy.android.instamart_widgets.di.b.p(data)) {
                in.swiggy.android.instamart_widgets.di.b.K(swiggyFCMListenerService, data, (in.swiggy.android.dependencyconfig.a) swiggyFCMListenerService.f29251h.get(), swiggyFCMListenerService.f29250g, swiggyFCMListenerService.f29249f, (SwiggylyticsConfigManager) swiggyFCMListenerService.f29247d.get(), (Set) swiggyFCMListenerService.f29255l.get());
            }
            swiggyFCMListenerService.o.getClass();
            Boolean boolValueOf = Boolean.valueOf(data.containsKey("aodTitle"));
            Boolean bool = Boolean.TRUE;
            boolean z2 = boolValueOf.equals(bool) && Boolean.valueOf(data.containsKey("aodContent")).equals(bool);
            in.swiggy.android.aod.a aVar4 = swiggyFCMListenerService.o;
            if (z2) {
                aVar4.a(data);
            } else {
                aVar4.getClass();
                String str = data.get("category");
                if (Intrinsics.e(str != null ? Boolean.valueOf(str.equals("edm")) : null, bool)) {
                    in.swiggy.android.aod.a aVar5 = swiggyFCMListenerService.o;
                    aVar5.getClass();
                    try {
                        com.oplus.flashbacksdk.m mVar2 = aVar5.f30165d;
                        if (Intrinsics.e(mVar2 != null ? Boolean.valueOf(true ^ mVar2.b()) : null, bool) && (mVar = aVar5.f30165d) != null) {
                            mVar.a();
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("AODServiceImpl", e2);
                    }
                }
            }
            if (in.swiggy.android.feature.dynamicAppIcon.e.a(data)) {
                in.swiggy.android.feature.dynamicAppIcon.e.b(data, (in.swiggy.android.feature.dynamicAppIcon.d) swiggyFCMListenerService.p.get());
            }
            if (com.facebook.appevents.j.O(swiggyFCMListenerService.r.getValue("order_status_pn_force_refresh_parser_enforced"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                swiggyFCMListenerService.q.a(data);
            }
            org.slf4j.helpers.g.T(swiggyFCMListenerService, (in.swiggy.android.analytics.interfaces.a) swiggyFCMListenerService.b.get(), remoteMessage.getData(), z);
            swiggyFCMListenerService.f29252i.a("fcm_message_received", null);
        } catch (Throwable th3) {
            in.swiggy.android.commons.utils.w.l("SwiggyFCMListenerService", th3);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(String str) {
        super.onNewToken(str);
        com.facebook.appevents.internal.e.M(this, this.r);
        new Handler(Looper.getMainLooper()).post(new androidx.emoji.text.h(14, this, str));
    }
}

package com.mixpanel.android.sessionreplay;

import android.app.Application;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.appevents.iap.t;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.mixpanel.android.sessionreplay.sensitive_views.AutoMaskedView;
import defpackage.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f23629a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.mixpanel.android.sessionreplay.models.d f23630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f23631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f23632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.ktor.client.plugins.api.c f23633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.mixpanel.android.sessionreplay.services.a f23634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.mixpanel.android.sessionreplay.utils.a f23635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f23636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f23637j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f23638k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23639l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23640m;
    public final com.mixpanel.android.sessionreplay.tracking.h n;
    public final d o;
    public final g p;
    public final e q;
    public boolean r;
    public Timer s;
    public u1 t;

    /* JADX WARN: Type inference failed for: r10v1, types: [com.mixpanel.android.sessionreplay.d] */
    public h(Application application, String str, com.mixpanel.android.sessionreplay.models.d dVar) {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.INSTANCE.get());
        io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(14);
        boolean z = dVar.f23655a;
        Object systemService = application.getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        com.bumptech.glide.manager.a aVar = new com.bumptech.glide.manager.a();
        aVar.f15497c = connectivityManager;
        androidx.work.impl.constraints.d dVar2 = new androidx.work.impl.constraints.d(aVar, 2);
        NetworkRequest.Builder builderAddCapability = new NetworkRequest.Builder().addCapability(12);
        if (builderAddCapability != null) {
            connectivityManager.registerNetworkCallback(builderAddCapability.build(), dVar2);
        } else {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Failed to register network callback, isUsingWiFi will always be false");
        }
        com.mixpanel.android.sessionreplay.services.a aVar2 = new com.mixpanel.android.sessionreplay.services.a(str, z, aVar, lifecycleScope, cVar, dVar.b);
        com.mixpanel.android.sessionreplay.utils.a aVar3 = com.mixpanel.android.sessionreplay.utils.b.f23823a;
        lifecycleScope.getClass();
        this.f23629a = application;
        this.b = "2f9f8a1bdce68a32ac1c1aeb5944a78b";
        this.f23630c = dVar;
        this.f23631d = j.f23645a;
        this.f23632e = lifecycleScope;
        this.f23633f = cVar;
        this.f23634g = aVar2;
        this.f23635h = aVar3;
        this.f23636i = 500L;
        this.f23637j = 10L;
        this.n = new com.mixpanel.android.sessionreplay.tracking.h(application, this);
        this.o = new ViewTreeObserver.OnDrawListener() { // from class: com.mixpanel.android.sessionreplay.d
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                h hVar = this.f23624a;
                com.mixpanel.android.sessionreplay.tracking.g.f23808c.b = true;
                hVar.c();
            }
        };
        this.p = new g(this);
        e eVar = new e(this, 0);
        this.q = eVar;
        ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        String strConcat = "Initializing Session Replay with token: 2f9f8a1bdce68a32ac1c1aeb5944a78b, distinctId: ".concat(str);
        LogLevel logLevel = LogLevel.INFO;
        com.mixpanel.android.sessionreplay.logging.a.a(logLevel, strConcat);
        com.mixpanel.android.sessionreplay.logging.a.a(logLevel, "Session Replay Config: " + dVar);
        LinkedHashSet linkedHashSet = com.mixpanel.android.sessionreplay.sensitive_views.c.f23729a;
        com.mixpanel.android.sessionreplay.sensitive_views.c.c(dVar.f23658e);
        curtains.a.a().add(eVar);
        Iterator it = curtains.a.b().iterator();
        while (it.hasNext()) {
            d((View) it.next());
        }
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(new f(this));
        io.ktor.client.plugins.api.c cVar2 = this.f23633f;
        cVar2.getClass();
        com.mixpanel.android.sessionreplay.tracking.b bVar = new com.mixpanel.android.sessionreplay.tracking.b(cVar2);
        cVar2.b = bVar;
        bVar.f23801c = Executors.newSingleThreadExecutor();
        com.mixpanel.android.sessionreplay.tracking.c cVar3 = bVar.b;
        cVar3.getClass();
        cVar3.f23802a.add(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(h hVar, boolean z, ContinuationImpl continuationImpl) {
        MPSessionReplayInstance$captureScreenshot$1 mPSessionReplayInstance$captureScreenshot$1;
        Ref$BooleanRef ref$BooleanRef;
        String str;
        h hVar2;
        boolean z2;
        long j2;
        if (continuationImpl instanceof MPSessionReplayInstance$captureScreenshot$1) {
            mPSessionReplayInstance$captureScreenshot$1 = (MPSessionReplayInstance$captureScreenshot$1) continuationImpl;
            int i2 = mPSessionReplayInstance$captureScreenshot$1.f23605h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mPSessionReplayInstance$captureScreenshot$1.f23605h = i2 - Integer.MIN_VALUE;
            } else {
                mPSessionReplayInstance$captureScreenshot$1 = new MPSessionReplayInstance$captureScreenshot$1(hVar, continuationImpl);
            }
        } else {
            mPSessionReplayInstance$captureScreenshot$1 = new MPSessionReplayInstance$captureScreenshot$1(hVar, continuationImpl);
        }
        Object objA = mPSessionReplayInstance$captureScreenshot$1.f23603f;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = mPSessionReplayInstance$captureScreenshot$1.f23605h;
        if (i3 == 0) {
            l.b(objA);
            ref$BooleanRef = new Ref$BooleanRef();
            View view = (View) CollectionsKt.d0(curtains.a.b());
            if (view != null) {
                str = z ? CLConstants.MODE_INITIAL : "incremental";
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.mixpanel.android.sessionreplay.tracking.g gVar = com.mixpanel.android.sessionreplay.tracking.g.f23808c;
                mPSessionReplayInstance$captureScreenshot$1.f23599a = hVar;
                mPSessionReplayInstance$captureScreenshot$1.b = ref$BooleanRef;
                mPSessionReplayInstance$captureScreenshot$1.f23600c = str;
                mPSessionReplayInstance$captureScreenshot$1.f23601d = z;
                mPSessionReplayInstance$captureScreenshot$1.f23602e = jCurrentTimeMillis;
                mPSessionReplayInstance$captureScreenshot$1.f23605h = 1;
                objA = gVar.a(view, mPSessionReplayInstance$captureScreenshot$1);
                if (objA == obj) {
                    return obj;
                }
                hVar2 = hVar;
                z2 = z;
                j2 = jCurrentTimeMillis;
            }
            return Boolean.valueOf(ref$BooleanRef.f87424a);
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = mPSessionReplayInstance$captureScreenshot$1.f23602e;
        z2 = mPSessionReplayInstance$captureScreenshot$1.f23601d;
        str = mPSessionReplayInstance$captureScreenshot$1.f23600c;
        ref$BooleanRef = mPSessionReplayInstance$captureScreenshot$1.b;
        hVar2 = mPSessionReplayInstance$captureScreenshot$1.f23599a;
        l.b(objA);
        byte[] bArr = (byte[]) objA;
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(System.currentTimeMillis() - j2, "Captured ", str, " screenshot in ");
        sbO.append("ms");
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, sbO.toString());
        if (bArr != null) {
            com.mixpanel.android.sessionreplay.tracking.c cVar = com.mixpanel.android.sessionreplay.tracking.c.b;
            com.mixpanel.android.sessionreplay.models.e eVar = new com.mixpanel.android.sessionreplay.models.e(z2, bArr);
            cVar.getClass();
            for (com.mixpanel.android.sessionreplay.tracking.b bVar : cVar.f23802a) {
                bVar.getClass();
                ExecutorService executorService = bVar.f23801c;
                if (executorService == null) {
                    Intrinsics.l("eventSerialQueue");
                    throw null;
                }
                executorService.execute(new androidx.work.impl.utils.c(28, eVar, bVar));
            }
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            StringBuilder sbO2 = androidx.compose.ui.unit.a.o(System.currentTimeMillis() - j2, "Published ", str, " screenshot event in ");
            sbO2.append("ms");
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, sbO2.toString());
            ref$BooleanRef.f87424a = true;
        }
        hVar2.f23638k = System.currentTimeMillis();
        return Boolean.valueOf(ref$BooleanRef.f87424a);
    }

    public final void b(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            view.getViewTreeObserver().removeOnDrawListener(this.o);
        }
        Window windowA = curtains.h.a(view);
        if (windowA != null) {
            Lazy lazy = curtains.internal.f.f27337d;
            t.B(windowA).N().remove(this.p);
        }
    }

    public final void c() {
        long j2;
        if (this.f23640m && !this.f23639l) {
            boolean z = this.r;
            d0 d0Var = this.f23632e;
            if (!z) {
                this.f23639l = true;
                n.w(d0Var, null, null, new MPSessionReplayInstance$scheduleScreenshotCapture$1(this, null), 3);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f23638k;
            long j3 = this.f23636i;
            if (jCurrentTimeMillis >= j3) {
                j2 = this.f23637j;
            } else {
                j2 = j3 - jCurrentTimeMillis;
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, w.h(j2, "A screenshot will be captured in ", " millis"));
            }
            this.f23639l = true;
            u1 u1Var = this.t;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.t = n.w(d0Var, null, null, new MPSessionReplayInstance$scheduleScreenshotWithDelay$1(j2, this, null), 3);
        }
    }

    public final void d(View view) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            view.getViewTreeObserver().addOnDrawListener(this.o);
        }
        Window windowA = curtains.h.a(view);
        if (windowA != null) {
            Lazy lazy = curtains.internal.f.f27337d;
            t.B(windowA).N().add(this.p);
        }
        c();
    }

    public final void e(double d2) {
        if (this.f23640m) {
            return;
        }
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || new Random().nextDouble() * 100.0d > d2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Session replay recording not started due to sampling rate (" + d2 + "%)");
            return;
        }
        ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        LogLevel logLevel = LogLevel.INFO;
        com.mixpanel.android.sessionreplay.logging.a.a(logLevel, "Session replay recording started! Sampling rate: " + d2 + "%");
        this.f23640m = true;
        c();
        com.mixpanel.android.sessionreplay.services.a aVar = this.f23634g;
        aVar.c();
        Map mapB = o0.b(new Pair("$mp_replay_id", aVar.f23773k));
        this.f23631d.getClass();
        Application application = this.f23629a;
        application.getClass();
        com.mixpanel.android.sessionreplay.logging.a.a(logLevel, "Registering session replay");
        Intent intent = new Intent("com.mixpanel.properties.register");
        if (mapB != null) {
            intent.putExtra("data", new HashMap(mapB));
        }
        intent.setPackage(application.getPackageName());
        application.sendBroadcast(intent);
        com.mixpanel.android.sessionreplay.utils.a aVar2 = this.f23635h;
        aVar2.getClass();
        com.mixpanel.android.sessionreplay.utils.b.b = false;
        com.mixpanel.android.sessionreplay.utils.b.f23824c = false;
        JSONObject jSONObject = new JSONObject();
        com.mixpanel.android.sessionreplay.models.d dVar = this.f23630c;
        boolean z = dVar.f23655a;
        Set set = dVar.f23658e;
        jSONObject.put("Wi-Fi Only", z);
        jSONObject.put("Record Sessions Percent", d2);
        jSONObject.put("Mask All Text", set.contains(AutoMaskedView.Text));
        jSONObject.put("Mask All Images", set.contains(AutoMaskedView.Image));
        jSONObject.put("Mask All Web Views", set.contains(AutoMaskedView.Web));
        com.mixpanel.android.sessionreplay.utils.a.a(aVar2, "[SR] Started Recording", jSONObject);
    }

    public final void f() {
        this.f23640m = false;
        this.r = false;
        com.mixpanel.android.sessionreplay.services.a aVar = this.f23634g;
        u1 u1Var = aVar.f23770h;
        if (u1Var != null) {
            u1Var.e(null);
        }
        aVar.f23770h = null;
        this.f23631d.getClass();
        Application application = this.f23629a;
        application.getClass();
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Unregistering session replay");
        Intent intent = new Intent("com.mixpanel.properties.unregister");
        intent.putExtra("$mp_replay_id", "");
        intent.setPackage(application.getPackageName());
        application.sendBroadcast(intent);
        com.mixpanel.android.sessionreplay.tracking.g.f23808c.c();
        JSONObject jSONObject = new JSONObject();
        com.mixpanel.android.sessionreplay.models.d dVar = this.f23630c;
        boolean z = dVar.f23655a;
        Set set = dVar.f23658e;
        jSONObject.put("Wi-Fi Only", z);
        jSONObject.put("Auto Recording", dVar.f23656c);
        jSONObject.put("Auto Recording Sessions Percentage", dVar.f23657d);
        jSONObject.put("Mask All Text", set.contains(AutoMaskedView.Text));
        jSONObject.put("Mask All Images", set.contains(AutoMaskedView.Image));
        jSONObject.put("Mask All Web Views", set.contains(AutoMaskedView.Web));
        com.mixpanel.android.sessionreplay.utils.a aVar2 = this.f23635h;
        aVar2.getClass();
        jSONObject.put("Has Sensitive Views", com.mixpanel.android.sessionreplay.utils.b.b);
        jSONObject.put("Has Safe Views", com.mixpanel.android.sessionreplay.utils.b.f23824c);
        com.mixpanel.android.sessionreplay.utils.a.a(aVar2, "[SR] Stopped Recording", jSONObject);
    }
}

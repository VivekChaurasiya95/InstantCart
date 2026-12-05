package com.appsflyer.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.HandlerThread;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.d0;
import androidx.appcompat.widget.h3;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.analytics.v;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.l0;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.o0;
import com.google.android.exoplayer2.x1;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.mlkit.genai.common.GenAiException;
import com.mixpanel.android.mpmetrics.s;
import com.mixpanel.android.mpmetrics.t;
import com.mixpanel.android.mpmetrics.x;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.harvest.HarvestTimer;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.phonepe.intent.sdk.ui.TransactionActivity;
import com.swiggy.android.dw.schema.properties.a2;
import com.swiggy.android.dw.schema.properties.w1;
import com.swiggy.android.dw.schema.properties.z1;
import in.juspay.hyperqr.CameraStreamScanner;
import in.juspay.hyperqr.QrBridge;
import in.juspay.hypersdk.safe.Godel;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.clusterwidget.ClusterWidget;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14962a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f14962a = i2;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list;
        int i2 = this.f14962a;
        int i3 = 3;
        boolean z = true;
        Object obj = this.b;
        switch (i2) {
            case 0:
                AFd1uSDK.AFAdRevenueData((AFd1uSDK) obj);
                return;
            case 1:
                ((com.facebook.g) obj).a();
                return;
            case 2:
                com.facebook.appevents.suggestedevents.e eVar = (com.facebook.appevents.suggestedevents.e) obj;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.suggestedevents.e.class)) {
                    return;
                }
                try {
                    WeakReference weakReference = eVar.f16230a;
                    View viewA = com.facebook.appevents.internal.e.A((Activity) weakReference.get());
                    Activity activity = (Activity) weakReference.get();
                    if (viewA != null && activity != null) {
                        for (View view : com.facebook.appevents.suggestedevents.c.a(viewA)) {
                            if (!com.facebook.appevents.codeless.internal.d.b(view)) {
                                String strD = com.facebook.appevents.suggestedevents.c.d(view);
                                if (strD.length() > 0 && strD.length() <= 300) {
                                    HashSet hashSet = com.facebook.appevents.suggestedevents.f.f16232e;
                                    String localClassName = activity.getLocalClassName();
                                    localClassName.getClass();
                                    com.facebook.appevents.suggestedevents.a.b(view, viewA, localClassName);
                                }
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.suggestedevents.e.class);
                    return;
                }
            case 3:
                try {
                    l0.b((r1) obj);
                    return;
                } catch (ExoPlaybackException e2) {
                    com.google.android.exoplayer2.util.b.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    kotlinx.io.a.n(e2);
                    return;
                }
            case 4:
                ((x1) obj).d();
                return;
            case 5:
                v vVar = (v) obj;
                com.google.android.exoplayer2.analytics.a aVarA = vVar.a();
                vVar.i(aVarA, 1028, new com.google.android.exoplayer2.analytics.d(aVarA, i3));
                com.google.android.exoplayer2.util.k kVar = vVar.f16922f;
                CopyOnWriteArraySet<com.google.android.exoplayer2.util.j> copyOnWriteArraySet = (CopyOnWriteArraySet) kVar.f19719e;
                for (com.google.android.exoplayer2.util.j jVar : copyOnWriteArraySet) {
                    com.google.android.exoplayer2.util.i iVar = (com.google.android.exoplayer2.util.i) kVar.f19718d;
                    jVar.f19715d = true;
                    if (jVar.f19714c) {
                        iVar.f(jVar.f19713a, jVar.b.c());
                    }
                }
                copyOnWriteArraySet.clear();
                kVar.f19716a = true;
                return;
            case 6:
                ((com.google.android.exoplayer2.source.hls.l) obj).q();
                return;
            case 7:
                ((HandlerThread) obj).quit();
                return;
            case 8:
                ((com.google.android.exoplayer2.source.smoothstreaming.c) obj).w();
                return;
            case 9:
                int i4 = DefaultTimeBar.P;
                ((DefaultTimeBar) obj).d(false);
                return;
            case 10:
                ((o0) obj).m();
                return;
            case 11:
                com.google.android.exoplayer2.video.spherical.k kVar2 = (com.google.android.exoplayer2.video.spherical.k) obj;
                Surface surface = kVar2.f19894h;
                if (surface != null) {
                    Iterator it = kVar2.f19888a.iterator();
                    while (it.hasNext()) {
                        ((b0) it.next()).f17084a.S0(null);
                    }
                }
                SurfaceTexture surfaceTexture = kVar2.f19893g;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                kVar2.f19893g = null;
                kVar2.f19894h = null;
                return;
            case 12:
                ((UserMetadata) obj).serializeUserDataIfNeeded();
                return;
            case 13:
                t tVar = (t) obj;
                Lifecycle lifecycle = ProcessLifecycleOwner.get().getLifecycle();
                if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
                    tVar.n.set(true);
                    return;
                } else {
                    lifecycle.addObserver(new s(tVar, lifecycle));
                    return;
                }
            case 14:
                ((x) obj).c();
                return;
            case 15:
                com.mixpanel.android.sessionreplay.tracking.h hVar = (com.mixpanel.android.sessionreplay.tracking.h) obj;
                if (hVar.f23816f) {
                    hVar.f23816f = false;
                    Point point = hVar.f23815e;
                    if (point != null) {
                        float f2 = hVar.f23817g;
                        float f3 = hVar.f23814d;
                        Point point2 = new Point((int) (f2 / f3), (int) (hVar.f23818h / f3));
                        String str = ComposeSessionReplayConstants.CSS.RIGHT;
                        int i5 = point2.x - point.x;
                        int i6 = point2.y - point.y;
                        if (Math.abs(i5) > Math.abs(i6)) {
                            if (i5 <= 0) {
                                str = "left";
                            }
                        } else if (Math.abs(i6) > Math.abs(i5)) {
                            str = i6 > 0 ? "down" : "up";
                        }
                        com.mixpanel.android.sessionreplay.tracking.c.b.a(new com.mixpanel.android.sessionreplay.models.f(point, point2, true, str));
                    }
                    com.mixpanel.android.sessionreplay.h hVar2 = hVar.f23812a;
                    Timer timer = hVar2.s;
                    if (timer != null) {
                        timer.cancel();
                    }
                    hVar2.s = null;
                    return;
                }
                return;
            case 16:
                androidx.navigation.i iVar2 = (androidx.navigation.i) obj;
                String str2 = (String) iVar2.f10994d;
                String str3 = (String) iVar2.f10993c;
                try {
                    System.nanoTime();
                    InetAddress byName = InetAddress.getByName(str2);
                    if (!(byName.isLoopbackAddress() || byName.isAnyLocalAddress())) {
                        iVar2.b = false;
                        return;
                    }
                    String str4 = str2 + " is blocked";
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            InetAddress byName2 = InetAddress.getByName(str3);
                            if (!byName2.isLoopbackAddress() && !byName2.isAnyLocalAddress()) {
                                z = false;
                            }
                            if (z) {
                                str4 = str2 + " and " + str3 + " are blocked";
                            }
                        } catch (Exception unused2) {
                            str4 = str2 + " is blocked, backup check failed";
                        }
                        break;
                    }
                    iVar2.b = z;
                    if (!z) {
                        coil3.svg.internal.a.Z("MixpanelAPI.Message", "Primary host blocked, but backup host is available.");
                        return;
                    }
                    coil3.svg.internal.a.Z("MixpanelAPI.Message", "AdBlocker is enabled. ".concat(str4));
                    byName.getHostAddress();
                    new IOException(str4);
                    return;
                } catch (Exception e3) {
                    if (coil3.svg.internal.a.P(2)) {
                        LogInstrumentation.v("MixpanelAPI.Message", "Primary server blocked-check failed, not assuming blocked", e3);
                        return;
                    }
                    return;
                }
            case 17:
                com.moengage.core.internal.initialisation.b bVar = (com.moengage.core.internal.initialisation.b) obj;
                try {
                    throw null;
                } catch (Throwable th2) {
                    com.moengage.core.internal.logger.g.a(bVar.f24132a.a(), 1, th2, null, new com.moengage.campaigns.core.internal.repository.local.a(bVar, 29), 4);
                    return;
                }
            case 18:
                com.moengage.core.internal.logger.k kVar3 = (com.moengage.core.internal.logger.k) obj;
                try {
                    com.google.android.exoplayer2.text.pgs.c cVar = kVar3.f24192h;
                    LinkedBlockingQueue linkedBlockingQueue = kVar3.f24191g;
                    Boolean bool = Boolean.TRUE;
                    synchronized (cVar) {
                        cVar.b = bool;
                    }
                    while (!linkedBlockingQueue.isEmpty() && (list = (List) linkedBlockingQueue.poll()) != null) {
                        com.google.android.play.core.integrity.d dVar = com.moengage.core.internal.h.f24118a;
                        com.moengage.core.internal.h.f(kVar3.f24186a, kVar3.b).K(list);
                    }
                } catch (Throwable unused3) {
                }
                com.google.android.exoplayer2.text.pgs.c cVar2 = kVar3.f24192h;
                Boolean bool2 = Boolean.FALSE;
                synchronized (cVar2) {
                    cVar2.b = bool2;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj;
                com.moengage.core.internal.j.c((Context) aVar.b, (Bundle) aVar.f73384d);
                in.swiggy.android.widget.grid.meals.view.di.a.B((Bundle) aVar.f73384d);
                if (com.moengage.pushbase.internal.o.f24705a == null) {
                    synchronized (com.moengage.pushbase.internal.o.class) {
                        try {
                            com.moengage.pushbase.internal.o oVar = com.moengage.pushbase.internal.o.f24705a;
                            if (oVar == null) {
                                oVar = new com.moengage.pushbase.internal.o();
                            }
                            com.moengage.pushbase.internal.o.f24705a = oVar;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                com.moengage.core.internal.model.t tVarB = com.moengage.pushbase.internal.o.b((Bundle) aVar.f73384d);
                if (tVarB == null) {
                    return;
                }
                tVarB.c().e(new com.moengage.core.internal.executor.e("MOE_RICH_PUSH_INTENT_ACTION_TASK", false, new com.moengage.campaigns.core.internal.ulink.d(i3, tVarB, aVar)));
                return;
            case 20:
                ((ApplicationStateMonitor) obj).lambda$uiHidden$0();
                return;
            case 21:
                ((HarvestTimer) obj).tick();
                return;
            case 22:
                ((TransactionActivity) obj).qwsnv();
                return;
            case 23:
                h3 h3Var = (h3) obj;
                ArrayList<com.swiggy.android.dw.renderer.view.utils.a> arrayList = (ArrayList) h3Var.f713f;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((String) h3Var.f710c);
                for (com.swiggy.android.dw.renderer.view.utils.e eVar2 : (ArrayList) h3Var.f711d) {
                    a2 a2Var = eVar2.f25826c;
                    if (a2Var instanceof z1) {
                        h3Var.b(spannableStringBuilder, eVar2.f25825a, eVar2.b, ((z1) a2Var).b);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(Integer.valueOf(((com.swiggy.android.dw.renderer.view.utils.a) it2.next()).b));
                }
                for (com.swiggy.android.dw.renderer.view.utils.e eVar3 : (ArrayList) h3Var.f712e) {
                    if ((eVar3.f25826c instanceof w1) && !linkedHashSet.contains(Integer.valueOf(eVar3.f25825a))) {
                        spannableStringBuilder.setSpan(in.swiggy.android.widget.griddishfirst.view.di.a.j(((w1) eVar3.f25826c).b), eVar3.f25825a, eVar3.b, 33);
                    }
                }
                for (com.swiggy.android.dw.renderer.view.utils.a aVar2 : arrayList) {
                    Drawable drawable = aVar2.f25791a;
                    float intrinsicWidth = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
                    float f4 = aVar2.f25793d;
                    drawable.setBounds(0, 0, (int) (intrinsicWidth * f4), (int) f4);
                    spannableStringBuilder.setSpan(new com.swiggy.android.dw.renderer.view.utils.i(drawable, aVar2.f25794e, (int) aVar2.f25795f), aVar2.b, aVar2.f25792c, 33);
                }
                ((com.swiggy.android.dw.renderer.view.ui.view.j) h3Var.f709a).setText(spannableStringBuilder);
                return;
            case 24:
                CameraStreamScanner.releaseCameraResources$lambda$5((CameraStreamScanner) obj);
                return;
            case 25:
                QrBridge.stopScanning$lambda$8((QrBridge) obj);
                return;
            case 26:
                ((Godel) obj).resetWebView();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((d0) obj).remove();
                return;
            case 28:
                ((DynamicBottomBar) obj).setVisibility(0);
                return;
            default:
                ClusterWidget clusterWidget = (ClusterWidget) obj;
                boolean z2 = clusterWidget.f31089f;
                FrameLayout frameLayout = clusterWidget.f31094k;
                if (!z2) {
                    clusterWidget.f31092i = true;
                    return;
                }
                clusterWidget.l(frameLayout.getMeasuredHeight());
                clusterWidget.m();
                frameLayout.setVisibility(0);
                if (clusterWidget.f31091h) {
                    return;
                }
                frameLayout.setAlpha(1.0f);
                Iterator it3 = new a1(frameLayout).iterator();
                while (true) {
                    b1 b1Var = (b1) it3;
                    if (!b1Var.hasNext()) {
                        return;
                    } else {
                        ((View) b1Var.next()).setAlpha(1.0f);
                    }
                }
                break;
        }
    }

    public /* synthetic */ i(Object obj, int i2) {
        this.f14962a = i2;
        this.b = obj;
    }
}

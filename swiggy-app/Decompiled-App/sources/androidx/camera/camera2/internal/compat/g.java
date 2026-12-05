package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCaptureSession;
import android.util.Log;
import android.util.Size;
import android.view.ActionMode;
import android.view.Surface;
import android.view.View;
import androidx.appcompat.app.t0;
import androidx.camera.camera2.internal.f2;
import androidx.camera.core.impl.i0;
import androidx.camera.core.r1;
import androidx.camera.core.w;
import androidx.lifecycle.MutableLiveData;
import com.amazon.android.apay.commonlibrary.commonlib.manager.AppConfigManager;
import com.appsflyer.internal.AFa1tSDK;
import com.appsflyer.internal.AFd1uSDK;
import com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion;
import com.facebook.appevents.iap.InAppPurchaseUtils$IAPProductType;
import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.c1;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.n0;
import com.google.android.exoplayer2.source.rtsp.e0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.l0;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.ComplianceType;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.discovery.services.b0;
import java.lang.reflect.Proxy;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f968a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f970d;

    public /* synthetic */ g(androidx.camera.core.processing.d dVar, w wVar, androidx.concurrent.futures.j jVar) {
        this.f968a = 3;
        Map map = Collections.EMPTY_MAP;
        this.b = dVar;
        this.f969c = wVar;
        this.f970d = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zEquals;
        final int i2 = 0;
        final int i3 = 1;
        switch (this.f968a) {
            case 0:
                ((h) this.b).f971a.onSurfacePrepared((CameraCaptureSession) this.f969c, (Surface) this.f970d);
                return;
            case 1:
                t0 t0Var = (t0) this.b;
                androidx.camera.camera2.internal.o oVar = (androidx.camera.camera2.internal.o) this.f969c;
                com.google.common.util.concurrent.j jVar = (com.google.common.util.concurrent.j) this.f970d;
                Log.d("RequestMonitor", "RequestListener " + oVar + " done " + t0Var);
                ((List) t0Var.b).remove(jVar);
                return;
            case 2:
                com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) this.b;
                androidx.camera.core.impl.t0 t0Var2 = (androidx.camera.core.impl.t0) this.f969c;
                androidx.camera.core.impl.t0 t0Var3 = (androidx.camera.core.impl.t0) this.f970d;
                MutableLiveData mutableLiveData = (MutableLiveData) fVar.b;
                if (t0Var2 != null) {
                    mutableLiveData.removeObserver(t0Var2);
                }
                mutableLiveData.observeForever(t0Var3);
                return;
            case 3:
                androidx.camera.core.processing.d dVar = (androidx.camera.core.processing.d) this.b;
                w wVar = (w) this.f969c;
                Map map = Collections.EMPTY_MAP;
                androidx.concurrent.futures.j jVar2 = (androidx.concurrent.futures.j) this.f970d;
                try {
                    dVar.f1768a.e(wVar);
                    jVar2.b(null);
                    return;
                } catch (RuntimeException e2) {
                    jVar2.d(e2);
                    return;
                }
            case 4:
                androidx.camera.core.processing.d dVar2 = (androidx.camera.core.processing.d) this.b;
                Runnable runnable = (Runnable) this.f969c;
                Runnable runnable2 = (Runnable) this.f970d;
                if (dVar2.f1776j) {
                    runnable.run();
                    return;
                } else {
                    runnable2.run();
                    return;
                }
            case 5:
                ((org.jose4j.jwa.e) this.b).l((androidx.camera.core.processing.m) this.f969c, (Map.Entry) this.f970d);
                return;
            case 6:
                androidx.camera.core.processing.concurrent.e eVar = (androidx.camera.core.processing.concurrent.e) this.b;
                w wVar2 = (w) this.f969c;
                Map map2 = Collections.EMPTY_MAP;
                androidx.concurrent.futures.j jVar3 = (androidx.concurrent.futures.j) this.f970d;
                try {
                    eVar.f1753a.e(wVar2);
                    jVar3.b(null);
                    return;
                } catch (RuntimeException e3) {
                    jVar3.d(e3);
                    return;
                }
            case 7:
                androidx.camera.core.processing.concurrent.e eVar2 = (androidx.camera.core.processing.concurrent.e) this.b;
                Runnable runnable3 = (Runnable) this.f969c;
                Runnable runnable4 = (Runnable) this.f970d;
                if (eVar2.f1757f) {
                    runnable3.run();
                    return;
                } else {
                    runnable4.run();
                    return;
                }
            case 8:
                androidx.camera.view.r rVar = (androidx.camera.view.r) this.b;
                r1 r1Var = (r1) this.f969c;
                i0 i0Var = (i0) this.f970d;
                androidx.camera.view.q qVar = rVar.f2026f;
                qVar.a();
                if (qVar.f2023g) {
                    qVar.f2023g = false;
                    r1Var.c();
                    r1Var.f1867i.b(null);
                    return;
                }
                qVar.b = r1Var;
                qVar.f2020d = i0Var;
                Size size = r1Var.b;
                qVar.f2018a = size;
                qVar.f2022f = false;
                if (qVar.b()) {
                    return;
                }
                in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Wait for new Surface creation.");
                qVar.f2024h.f2025e.getHolder().setFixedSize(size.getWidth(), size.getHeight());
                return;
            case 9:
                androidx.compose.foundation.text.contextmenu.internal.h hVar = (androidx.compose.foundation.text.contextmenu.internal.h) this.b;
                androidx.compose.foundation.text.contextmenu.internal.f fVar2 = (androidx.compose.foundation.text.contextmenu.internal.f) this.f969c;
                androidx.compose.foundation.text.contextmenu.internal.g gVar = (androidx.compose.foundation.text.contextmenu.internal.g) this.f970d;
                ActionMode actionModeStartActionMode = hVar.f4612a.startActionMode(new androidx.compose.foundation.text.contextmenu.internal.p(fVar2), 1);
                Intrinsics.e(hVar.f4618h, actionModeStartActionMode);
                if (actionModeStartActionMode == null) {
                    gVar.close();
                    return;
                }
                return;
            case 10:
                androidx.emoji2.text.l lVar = (androidx.emoji2.text.l) this.b;
                in.swiggy.android.discovery.viewmodels.l lVar2 = (in.swiggy.android.discovery.viewmodels.l) this.f969c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f970d;
                try {
                    androidx.emoji2.text.s sVarZ = b0.z(lVar.f10583a);
                    if (sVarZ == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    androidx.emoji2.text.r rVar2 = (androidx.emoji2.text.r) sVarZ.f10596a;
                    synchronized (rVar2.f10590d) {
                        rVar2.f10592f = threadPoolExecutor;
                        break;
                    }
                    sVarZ.f10596a.a(new androidx.emoji2.text.k(lVar2, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    lVar2.C(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 11:
                androidx.fragment.app.k kVar = (androidx.fragment.app.k) this.b;
                View view = (View) this.f969c;
                androidx.fragment.app.f fVar3 = (androidx.fragment.app.f) this.f970d;
                kVar.f10740a.endViewTransition(view);
                fVar3.a();
                return;
            case 12:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
                androidx.concurrent.futures.j jVar4 = (androidx.concurrent.futures.j) this.f969c;
                Function0 function0 = (Function0) this.f970d;
                if (atomicBoolean.get()) {
                    return;
                }
                try {
                    jVar4.b(function0.invoke());
                    return;
                } catch (Throwable th2) {
                    jVar4.d(th2);
                    return;
                }
            case 13:
                AppConfigManager.a((AppConfigManager) this.b, (Context) this.f969c, (String) this.f970d);
                return;
            case 14:
                ((AFa1tSDK) this.b).d_((Context) this.f969c, (Intent) this.f970d);
                return;
            case 15:
                AFd1uSDK.getMediationNetwork((AFd1uSDK) this.b, (Throwable) this.f969c, (String) this.f970d);
                return;
            case 16:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion = (InAppPurchaseUtils$BillingClientVersion) this.f969c;
                Context context = (Context) this.f970d;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.f.class)) {
                    return;
                }
                try {
                    ((com.facebook.appevents.iap.g) ref$ObjectRef.f87429a).a(InAppPurchaseUtils$IAPProductType.SUBS, new com.facebook.appevents.iap.e(inAppPurchaseUtils$BillingClientVersion, context, 1));
                    return;
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.iap.f.class);
                    return;
                }
            case 17:
                com.facebook.appevents.iap.l lVar3 = (com.facebook.appevents.iap.l) this.b;
                InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType = (InAppPurchaseUtils$IAPProductType) this.f969c;
                Runnable runnable5 = (Runnable) this.f970d;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.l.class)) {
                    return;
                }
                try {
                    Class cls = lVar3.f16078f;
                    inAppPurchaseUtils$IAPProductType.getClass();
                    com.facebook.appevents.iap.t.F(lVar3.f16082j, lVar3.b, lVar3.d(), inAppPurchaseUtils$IAPProductType.getType(), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new com.facebook.appevents.iap.i(lVar3, inAppPurchaseUtils$IAPProductType, runnable5)));
                    return;
                } catch (Throwable th4) {
                    com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.iap.l.class);
                    return;
                }
            case 18:
                com.facebook.appevents.iap.m mVar = (com.facebook.appevents.iap.m) this.b;
                InAppPurchaseUtils$IAPProductType inAppPurchaseUtils$IAPProductType2 = (InAppPurchaseUtils$IAPProductType) this.f969c;
                Runnable runnable6 = (Runnable) this.f970d;
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.iap.m.class)) {
                    return;
                }
                try {
                    Class cls2 = mVar.o;
                    inAppPurchaseUtils$IAPProductType2.getClass();
                    com.facebook.appevents.iap.t.F(mVar.q, mVar.b, mVar.d(), mVar.g(inAppPurchaseUtils$IAPProductType2), Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new com.facebook.appevents.iap.k(mVar, new Object[]{inAppPurchaseUtils$IAPProductType2, runnable6}, i3)));
                    return;
                } catch (Throwable th5) {
                    com.facebook.internal.instrument.crashshield.a.a(th5, com.facebook.appevents.iap.m.class);
                    return;
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                c1 c1Var = (c1) this.b;
                l0 l0Var = (l0) this.f969c;
                h0 h0Var = (h0) this.f970d;
                com.google.android.exoplayer2.analytics.v vVar = c1Var.f17110c;
                ImmutableList immutableListK = l0Var.K();
                f2 f2Var = vVar.f16920d;
                o1 o1Var = vVar.f16923g;
                o1Var.getClass();
                f2Var.getClass();
                f2Var.b = ImmutableList.j(immutableListK);
                if (!immutableListK.isEmpty()) {
                    f2Var.f1070e = (h0) immutableListK.get(0);
                    h0Var.getClass();
                    f2Var.f1071f = h0Var;
                }
                if (((h0) f2Var.f1069d) == null) {
                    f2Var.f1069d = f2.J(o1Var, (ImmutableList) f2Var.b, (h0) f2Var.f1070e, (a2) f2Var.f1067a);
                }
                f2Var.n0(o1Var.A());
                return;
            case 20:
                in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar5 = (in.swiggy.android.widget.compact.item.v2.compose.factory.j) this.b;
                final o0 o0Var = (o0) this.f969c;
                final com.google.android.exoplayer2.decoder.g gVar2 = (com.google.android.exoplayer2.decoder.g) this.f970d;
                com.google.android.exoplayer2.b0 b0Var = (com.google.android.exoplayer2.b0) jVar5.f69783c;
                int i4 = x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar2 = b0Var.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG = vVar2.g();
                vVar2.i(aVarG, 1009, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.f
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj) {
                        int i5 = i2;
                        com.google.android.exoplayer2.decoder.g gVar3 = gVar2;
                        o0 o0Var2 = o0Var;
                        a aVar = aVarG;
                        c cVar = (c) obj;
                        switch (i5) {
                            case 0:
                                cVar.onAudioInputFormatChanged(aVar, o0Var2);
                                cVar.onAudioInputFormatChanged(aVar, o0Var2, gVar3);
                                cVar.onDecoderInputFormatChanged(aVar, 1, o0Var2);
                                break;
                            default:
                                cVar.onVideoInputFormatChanged(aVar, o0Var2);
                                cVar.onVideoInputFormatChanged(aVar, o0Var2, gVar3);
                                cVar.onDecoderInputFormatChanged(aVar, 2, o0Var2);
                                break;
                        }
                    }
                });
                return;
            case 21:
                com.android.volley.toolbox.d dVar3 = (com.android.volley.toolbox.d) this.b;
                ((n0) this.f969c).c(dVar3.f14933a, (h0) dVar3.f14934c, (c0) this.f970d);
                return;
            case 22:
                com.google.android.exoplayer2.source.rtsp.f fVar4 = (com.google.android.exoplayer2.source.rtsp.f) this.b;
                String str = (String) this.f969c;
                com.google.android.exoplayer2.source.rtsp.e eVar3 = (com.google.android.exoplayer2.source.rtsp.e) this.f970d;
                com.google.android.exoplayer2.source.rtsp.p pVar = (com.google.android.exoplayer2.source.rtsp.p) fVar4.f18717c.b;
                com.google.android.exoplayer2.source.rtsp.r rVar3 = pVar.f18771d;
                pVar.f18770c = str;
                e0 e0VarQ = eVar3.q();
                if (e0VarQ != null) {
                    rVar3.f18779d.f18762i.f18817c.put(Integer.valueOf(eVar3.c()), e0VarQ);
                    rVar3.v = true;
                }
                rVar3.j();
                return;
            case 23:
                com.google.android.exoplayer2.source.rtsp.v vVar3 = (com.google.android.exoplayer2.source.rtsp.v) this.b;
                byte[] bArr = (byte[]) this.f969c;
                vVar3.getClass();
                try {
                    vVar3.f18813a.write(bArr);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 24:
                in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.b;
                final o0 o0Var2 = (o0) this.f969c;
                final com.google.android.exoplayer2.decoder.g gVar3 = (com.google.android.exoplayer2.decoder.g) this.f970d;
                com.google.android.exoplayer2.b0 b0Var2 = (com.google.android.exoplayer2.b0) aVar.f73123c;
                int i5 = x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar4 = b0Var2.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG2 = vVar4.g();
                vVar4.i(aVarG2, 1017, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.f
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj) {
                        int i6 = i3;
                        com.google.android.exoplayer2.decoder.g gVar4 = gVar3;
                        o0 o0Var3 = o0Var2;
                        a aVar2 = aVarG2;
                        c cVar = (c) obj;
                        switch (i6) {
                            case 0:
                                cVar.onAudioInputFormatChanged(aVar2, o0Var3);
                                cVar.onAudioInputFormatChanged(aVar2, o0Var3, gVar4);
                                cVar.onDecoderInputFormatChanged(aVar2, 1, o0Var3);
                                break;
                            default:
                                cVar.onVideoInputFormatChanged(aVar2, o0Var3);
                                cVar.onVideoInputFormatChanged(aVar2, o0Var3, gVar4);
                                cVar.onDecoderInputFormatChanged(aVar2, 2, o0Var3);
                                break;
                        }
                    }
                });
                return;
            case 25:
                ((CrashlyticsCore) this.b).lambda$setInternalKey$7((String) this.f969c, (String) this.f970d);
                return;
            case 26:
                com.mixpanel.android.mpmetrics.l lVar4 = (com.mixpanel.android.mpmetrics.l) this.b;
                String str2 = (String) this.f969c;
                JSONObject jSONObject = (JSONObject) this.f970d;
                if (lVar4.f23522j.isEmpty()) {
                    return;
                }
                Iterator it = lVar4.f23522j.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str3 = (String) entry.getKey();
                    com.mixpanel.android.mpmetrics.n nVar = (com.mixpanel.android.mpmetrics.n) entry.getValue();
                    if (!lVar4.f23523k.contains(str3) && str2.equals(nVar.f23528e)) {
                        JSONObject jSONObject2 = nVar.f23529f;
                        if (jSONObject2 != null && jSONObject2.length() > 0) {
                            JSONObject jSONObject3 = nVar.f23529f;
                            if (jSONObject3 == null || jSONObject3.length() == 0) {
                                zEquals = true;
                            } else {
                                try {
                                    JSONObject jSONObject4 = new JSONObject();
                                    Iterator<String> itKeys = jSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        if (!next.equals("time") && !next.equals("distinct_id") && !next.startsWith("$")) {
                                            jSONObject4.put(next, jSONObject.get(next));
                                        }
                                    }
                                    zEquals = Boolean.TRUE.equals(new in.swiggy.android.track.views.c(4).b(JSONObjectInstrumentation.toString(jSONObject3), androidx.camera.core.c.x(jSONObject4)));
                                } catch (Exception e4) {
                                    coil3.svg.internal.a.x("MixpanelAPI.FirstTimeEventChecker", "Property filter evaluation failed: " + e4.getMessage(), e4);
                                    zEquals = false;
                                }
                            }
                            if (!zEquals) {
                                continue;
                            }
                        }
                        lVar4.f23523k.add(str3);
                        it.remove();
                        synchronized (lVar4.f23519g) {
                            try {
                                if (lVar4.f23520h == null) {
                                    lVar4.f23520h = new HashMap();
                                }
                                HashMap map3 = new HashMap(lVar4.f23520h);
                                map3.put(nVar.f23525a, nVar.f23530g);
                                lVar4.f23520h = Collections.unmodifiableMap(map3);
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                        lVar4.f23518f.execute(new androidx.work.impl.utils.c(26, lVar4, nVar));
                    }
                }
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                com.moengage.core.internal.b bVar = (com.moengage.core.internal.b) this.b;
                com.moengage.core.internal.model.t tVar = bVar.f23994a;
                Context context2 = (Context) this.f969c;
                ComplianceType complianceType = (ComplianceType) this.f970d;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.repository.local.a(bVar, 11), 7);
                    com.moengage.core.internal.h.f(context2, tVar).l(complianceType);
                    if (complianceType != ComplianceType.GDPR) {
                        com.google.android.play.core.integrity.d dVar4 = com.moengage.analytics.internal.h.f23857e;
                        com.moengage.analytics.internal.h hVarV = com.facebook.appevents.j.v(context2, tVar);
                        com.moengage.core.internal.logger.g.a(hVarV.b.a(), 0, null, null, new androidx.navigationevent.compose.c(hVarV, 19), 7);
                        hVarV.c();
                    }
                    if (com.moengage.core.internal.location.a.f24171a.getF87262a() == null) {
                        return;
                    } else {
                        throw new ClassCastException();
                    }
                } catch (Throwable th7) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th7, null, new com.moengage.campaigns.core.internal.repository.local.a(bVar, 11), 4);
                    return;
                }
            case 28:
                ((com.moengage.core.internal.data.userattributes.h) ((Lazy) ((androidx.work.impl.model.j) this.b).f12631d).getF87262a()).e((Context) this.f969c, (com.moengage.core.internal.model.d) this.f970d);
                return;
            default:
                com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) this.b;
                Context context3 = (Context) this.f969c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f970d;
                com.google.android.play.core.integrity.d dVar5 = com.moengage.pushamp.internal.g.f24635a;
                com.moengage.pushamp.internal.f fVarA = com.moengage.pushamp.internal.g.a(tVar2);
                context3.getClass();
                fVarA.f24633c.f(context3, false);
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ g(int i2, Object obj, Object obj2, Object obj3) {
        this.f968a = i2;
        this.b = obj;
        this.f969c = obj2;
        this.f970d = obj3;
    }

    public /* synthetic */ g(androidx.camera.core.processing.concurrent.e eVar, w wVar, androidx.concurrent.futures.j jVar) {
        this.f968a = 6;
        Map map = Collections.EMPTY_MAP;
        this.b = eVar;
        this.f969c = wVar;
        this.f970d = jVar;
    }
}

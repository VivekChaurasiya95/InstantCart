package com.moengage.pushbase.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.d0;
import androidx.camera.core.i0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.config.s;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.r;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.i;
import com.moengage.pushbase.internal.k;
import com.moengage.pushbase.internal.l;
import com.moengage.pushbase.internal.n;
import com.moengage.pushbase.internal.o;
import com.moengage.pushbase.internal.p;
import com.moengage.pushbase.model.PushService;
import com.newrelic.agent.android.activity.NamedActivity;
import com.newrelic.agent.android.harvest.HarvestTimer;
import com.newrelic.agent.android.measurement.MeasurementEngine;
import com.newrelic.agent.android.measurement.MeasurementPool;
import com.newrelic.agent.android.sessionReplay.viewMapper.ComposeImageThingy;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayImageViewThingy;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threedsui.view.activities.FallbackActivity;
import in.juspay.hypersdk.analytics.LogChannelExp;
import in.juspay.hypersdk.analytics.LogManager;
import in.juspay.hypersdk.analytics.LogPusherExp;
import in.juspay.hypersdk.analytics.LogSessioniser;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.services.SdkConfigService;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.android.view.appbar.CustomAppBarLayout;
import in.swiggy.android.view.appbar.CustomCollapsingToolBar;
import in.swiggy.android.widget.instamart.item.component.s0;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24661a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24663d;

    public /* synthetic */ d(int i2, Object obj, Object obj2, Object obj3) {
        this.f24661a = i2;
        this.b = obj;
        this.f24662c = obj2;
        this.f24663d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        Object failure;
        boolean z;
        Object failure2;
        in.swiggy.android.dls.imageloading.e eVar;
        String str = null;
        switch (this.f24661a) {
            case 0:
                PushClickDialogTracker.storePayload$lambda$17((t) this.b, (PushClickDialogTracker) this.f24662c, (Bundle) this.f24663d);
                return;
            case 1:
                k kVar = (k) this.b;
                Context context = (Context) this.f24662c;
                com.moengage.pushbase.model.b bVar = (com.moengage.pushbase.model.b) this.f24663d;
                t tVar = kVar.f24689a;
                g.a(tVar.a(), 0, null, null, new i(kVar, 16), 7);
                com.moengage.campaigns.core.internal.repository.util.a aVar = new com.moengage.campaigns.core.internal.repository.util.a(tVar, 1);
                Bundle bundle = (Bundle) bVar.f24754c;
                context.getClass();
                bundle.getClass();
                try {
                    g.a(tVar.a(), 0, null, null, new n(aVar, 10), 7);
                    if (bundle.containsKey("moe_sync") && (string = bundle.getString("moe_sync")) != null) {
                        JSONObject jSONObject = new JSONObject(string);
                        if (jSONObject.length() != 0 && jSONObject.has("type")) {
                            String string2 = jSONObject.getString("type");
                            g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(string2, 20, aVar), 7);
                            if (Intrinsics.e(string2, PaymentConstants.Category.CONFIG)) {
                                h.c(tVar).d(context, 3600000L);
                            } else if (Intrinsics.e(string2, "data")) {
                                ReportSyncTriggerPoint reportSyncTriggerPoint = ReportSyncTriggerPoint.PUSH_NOTIFICATION_SYNC_DATA;
                                reportSyncTriggerPoint.getClass();
                                r.b(context, tVar, reportSyncTriggerPoint, true);
                            }
                        }
                    }
                    break;
                } catch (Throwable th) {
                    g.a(tVar.a(), 1, th, null, new n(aVar, 11), 4);
                }
                boolean z2 = Boolean.parseBoolean(bundle.getString("moe_enable_logs", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
                com.google.android.play.core.integrity.d dVar = l.f24692a;
                t tVar2 = aVar.f23907a;
                androidx.appcompat.view.f fVar = l.c(context, tVar2).f24719a;
                Context context2 = (Context) fVar.f369c;
                t tVar3 = (t) fVar.b;
                tVar3.getClass();
                ((com.moengage.core.internal.model.database.a) h.f(context2, tVar3).b.f7781e).f24296a.putBoolean("enable_logs", z2);
                if (z2) {
                    tVar2.b.j(new s(5, true));
                    return;
                }
                return;
            case 2:
                d0.a((Context) this.b, (com.moengage.pushbase.model.d) this.f24663d, ((k) this.f24662c).f24689a);
                return;
            case 3:
                t tVar4 = (t) this.b;
                Context context3 = (Context) this.f24662c;
                Intent intent = (Intent) this.f24663d;
                com.moengage.campaigns.core.internal.repository.util.a aVar2 = new com.moengage.campaigns.core.internal.repository.util.a(tVar4, 1);
                try {
                    if (com.bumptech.glide.e.K(tVar4)) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            aVar2.b(context3, extras);
                            intent.removeExtra("moe_template_meta");
                            intent.removeExtra("shownOffline");
                            intent.removeExtra("moe_push_source");
                            intent.removeExtra("from_appOpen");
                            intent.removeExtra("moe_cid_attr");
                        }
                    } else {
                        g.a(tVar4.a(), 0, null, null, new n(aVar2, 8), 7);
                    }
                    return;
                } catch (Throwable th2) {
                    g.a(tVar4.a(), 1, th2, null, new n(aVar2, 9), 4);
                    return;
                }
            case 4:
                l.b((t) this.b).e((Context) this.f24662c, (Bundle) this.f24663d);
                return;
            case 5:
                Set set = (Set) this.b;
                String str2 = (String) this.f24662c;
                PushService pushService = (PushService) this.f24663d;
                try {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        try {
                            str2.getClass();
                            pushService.getClass();
                            throw null;
                        } catch (Throwable th3) {
                            Lazy lazy = g.f24176c;
                            com.moengage.firebase.a.q(1, th3, null, new p(2), 4);
                        }
                    }
                    return;
                } catch (Throwable th4) {
                    Lazy lazy2 = g.f24176c;
                    com.moengage.firebase.a.q(1, th4, null, new p(2), 4);
                    return;
                }
            case 6:
                FragmentActivity fragmentActivity = (FragmentActivity) this.b;
                com.google.android.gms.dynamic.d dVar2 = (com.google.android.gms.dynamic.d) this.f24662c;
                Bundle bundle2 = (Bundle) this.f24663d;
                if (o.f24705a == null) {
                    synchronized (o.class) {
                        try {
                            o oVar = o.f24705a;
                            if (oVar == null) {
                                oVar = new o();
                            }
                            o.f24705a = oVar;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
                t tVar5 = (t) dVar2.b;
                o.e(fragmentActivity, tVar5, new com.moengage.pushbase.internal.d(tVar5, 1).i(bundle2), 0L);
                return;
            case 7:
                ((HarvestTimer) this.b).lambda$tickNow$1((HarvestTimer) this.f24662c, (Runnable) this.f24663d);
                return;
            case 8:
                ((MeasurementEngine) this.b).lambda$startActivity$0((NamedActivity) this.f24662c, (MeasurementPool) this.f24663d);
                return;
            case 9:
                ComposeImageThingy.m250dispatchImageExtraction$lambda0((ComposeImageThingy) this.b, (Bitmap) this.f24662c, (String) this.f24663d);
                return;
            case 10:
                ((SessionReplayImageViewThingy) this.b).lambda$getImageFromImageView$0((Bitmap) this.f24662c, (String) this.f24663d);
                return;
            case 11:
                FallbackActivity fallbackActivity = (FallbackActivity) this.b;
                String str3 = (String) this.f24662c;
                JSONObject jSONObject2 = (JSONObject) this.f24663d;
                int i2 = FallbackActivity.r;
                WebView webView = fallbackActivity.f25298i;
                if (webView != null) {
                    StringBuilder sb = new StringBuilder("javascript:");
                    JSONObject jSONObject3 = fallbackActivity.f25299j;
                    sb.append(jSONObject3 != null ? jSONObject3.optString(str3) : null);
                    sb.append('(');
                    sb.append(jSONObject2);
                    sb.append(')');
                    String string3 = sb.toString();
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(string3);
                    return;
                }
                return;
            case 12:
                LogManager.Companion.registerSavedWorkspaces$lambda$0((Context) this.b, (SdkConfigService) this.f24662c, (JSONObject) this.f24663d);
                return;
            case 13:
                ((LogPusherExp) this.b).lambda$clearBacklog$0((String) this.f24662c, (LogChannelExp) this.f24663d);
                return;
            case 14:
                ((LogPusherExp) this.b).lambda$addLogLines$3((String) this.f24662c, (String) this.f24663d);
                return;
            case 15:
                ((LogSessioniser) this.b).lambda$addLogLine$4((JSONObject) this.f24662c, (String) this.f24663d);
                return;
            case 16:
                SwiggyEditText swiggyEditText = (SwiggyEditText) this.b;
                Context context4 = (Context) this.f24662c;
                IBinder iBinder = (IBinder) this.f24663d;
                swiggyEditText.requestFocus();
                Editable text = swiggyEditText.getText();
                swiggyEditText.setSelection(text != null ? text.length() : 0);
                if (context4 == null || iBinder == null) {
                    return;
                }
                Object systemService = context4.getSystemService("input_method");
                systemService.getClass();
                ((InputMethodManager) systemService).toggleSoftInput(2, 0);
                return;
            case 17:
                ((i0) this.b).F((ExecutorService) this.f24662c, (androidx.camera.core.imagecapture.k) this.f24663d);
                return;
            case 18:
                Lifecycle lifecycle = (Lifecycle) this.b;
                SwiggyEditText swiggyEditText2 = (SwiggyEditText) this.f24662c;
                String str4 = (String) this.f24663d;
                if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
                    swiggyEditText2.announceForAccessibility(str4);
                    return;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) this.b;
                String str5 = (String) this.f24662c;
                Context context5 = (Context) this.f24663d;
                try {
                    kotlin.k kVar2 = Result.b;
                    swiggyLynxWebView.evaluateJavascript(str5, null);
                    failure = Unit.f87273a;
                    break;
                } catch (Throwable th6) {
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th6);
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    w.l("DMLiveRouter", thA);
                    context5.getClass();
                    com.bumptech.glide.d.H(context5, new in.swiggy.android.notificationkit.pushnotification.h("portal_bridge", thA.getMessage()));
                    return;
                }
                return;
            case 20:
                Lifecycle lifecycle2 = (Lifecycle) this.b;
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) this.f24662c;
                View view = (View) this.f24663d;
                int i3 = FoodDiscoveryFragment.m2;
                if (lifecycle2.getState().isAtLeast(Lifecycle.State.RESUMED) && !((y) foodDiscoveryFragment.u1()).x6 && view.isAttachedToWindow()) {
                    y yVar = (y) foodDiscoveryFragment.u1();
                    yVar.getClass();
                    if (yVar.Q5() && yVar.S4().y.b) {
                        Integer num = yVar.u;
                        int iIntValue = num != null ? num.intValue() : 0;
                        if (yVar.f50974m.c()) {
                            in.swiggy.android.mndutils.theming.f.a(yVar.K4());
                        }
                        in.swiggy.android.clusterwidget.masthead.i iVarS4 = yVar.S4();
                        iVarS4.getClass();
                        if (((Boolean) iVarS4.p.invoke()).booleanValue()) {
                            iVarS4.O = view;
                            iVarS4.H = -iIntValue;
                            if (iIntValue == 0) {
                                iVarS4.I = 0;
                            }
                            iVarS4.x();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((in.swiggy.android.food.utils.k) this.b).g((RecyclerView) this.f24662c, (View) this.f24663d);
                return;
            case 22:
                RecyclerView recyclerView = (RecyclerView) this.b;
                in.swiggy.android.instamart_widgets_kit.bindingadapters.l lVar = (in.swiggy.android.instamart_widgets_kit.bindingadapters.l) this.f24662c;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = (in.swiggy.android.widget.instamart.item.kit.interfaces.c) this.f24663d;
                if (recyclerView.getTag(in.swiggy.android.instamart_widgets_kit.c.cross_sell_switch_scroll_request) != lVar) {
                    return;
                }
                lVar.a(false);
                synchronized (cVar) {
                    z = cVar.b;
                }
                if (z) {
                    return;
                }
                if (!recyclerView.s) {
                    cVar.a();
                    return;
                }
                Object tag = recyclerView.getTag(-201);
                ArrayList arrayList = tag instanceof ArrayList ? (ArrayList) tag : null;
                if (arrayList == null) {
                    cVar.a();
                    return;
                }
                Iterator it2 = arrayList.iterator();
                int i4 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) it2.next();
                        in.swiggy.android.instamart_widgets_kit.crossitems.a aVar4 = aVar3 instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a ? (in.swiggy.android.instamart_widgets_kit.crossitems.a) aVar3 : null;
                        if ((aVar4 != null ? aVar4.K() : null) != cVar) {
                            i4++;
                        }
                    } else {
                        i4 = -1;
                    }
                }
                if (i4 < 0) {
                    cVar.a();
                    return;
                }
                synchronized (cVar) {
                    if (!cVar.b) {
                        cVar.f74434f = false;
                        cVar.f74435g = true;
                    }
                    break;
                }
                in.swiggy.android.instamart_widgets_kit.bindingadapters.f.h(recyclerView, i4);
                return;
            case 23:
                MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) this.b;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f24662c;
                Function0 function0 = (Function0) this.f24663d;
                LinkedHashMap linkedHashMap = menuFragmentV4.c2;
                Object obj = ref$ObjectRef.f87429a;
                if (obj == null) {
                    Intrinsics.l("task");
                    throw null;
                }
                linkedHashMap.remove((Runnable) obj);
                function0.invoke();
                return;
            case 24:
                in.swiggy.android.perfkit.jankstats.internal.i iVar = (in.swiggy.android.perfkit.jankstats.internal.i) this.b;
                String str6 = (String) this.f24662c;
                Activity activity = (Activity) this.f24663d;
                iVar.f61904l.remove(str6);
                if (!iVar.f61903k.contains(str6) || activity.isDestroyed()) {
                    return;
                }
                try {
                    kotlin.k kVar4 = Result.b;
                    iVar.t(activity);
                    failure2 = Unit.f87273a;
                    break;
                } catch (Throwable th7) {
                    kotlin.k kVar5 = Result.b;
                    failure2 = new Result.Failure(th7);
                }
                Throwable thA2 = Result.a(failure2);
                if (thA2 != null) {
                    iVar.q("reconciliation_failed", PerfkitLogLevel.ERROR, "Screen reconciliation failed safely", activity.getClass().getSimpleName(), thA2);
                    return;
                }
                return;
            case 25:
                ImageView imageView = (ImageView) this.b;
                String str7 = (String) this.f24662c;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = (BucketKey$BucketKeyValue) this.f24663d;
                try {
                    imageView.setTag("ALREADY_POSTED");
                    in.swiggy.android.widgetlist.menufooter.di.a.C(imageView, str7, bucketKey$BucketKeyValue);
                    return;
                } catch (Exception e2) {
                    w.l("TrackOrderBindingAdapters", e2);
                    try {
                        kotlin.k kVar6 = Result.b;
                        imageView.setTag(null);
                        return;
                    } catch (Throwable th8) {
                        kotlin.k kVar7 = Result.b;
                        new Result.Failure(th8);
                        return;
                    }
                }
            case 26:
                in.swiggy.android.track.v4.service.l lVar2 = (in.swiggy.android.track.v4.service.l) this.b;
                FrameLayout frameLayout = (FrameLayout) this.f24662c;
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) this.f24663d;
                TrackOrderFragmentV4 trackOrderFragmentV4 = lVar2.f67267c;
                if (!trackOrderFragmentV4.isAdded() || trackOrderFragmentV4.getView() == null) {
                    return;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationOnScreen(iArr);
                orderTrackingStatusCardView.getMiniMapHolder().getLocationOnScreen(iArr2);
                frameLayout.setTranslationX(iArr2[0] - iArr[0]);
                frameLayout.setTranslationY(iArr2[1] - iArr[1]);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ImageView imageView2 = (ImageView) this.b;
                CriticalCommsWidgetView criticalCommsWidgetView = (CriticalCommsWidgetView) this.f24662c;
                in.swiggy.android.dls.imageloading.e eVar2 = (in.swiggy.android.dls.imageloading.e) this.f24663d;
                if (imageView2 == criticalCommsWidgetView.f67864a.G) {
                    in.swiggy.android.track.v4.data.criticalcomms.model.f fVar2 = criticalCommsWidgetView.f67865c;
                    if (fVar2 != null && (eVar = fVar2.b) != null) {
                        str = eVar.f45173a;
                    }
                    if (Intrinsics.e(str, eVar2.f45173a)) {
                        criticalCommsWidgetView.f67871i = true;
                        ImageView imageView3 = criticalCommsWidgetView.f67864a.G;
                        imageView3.getClass();
                        imageView3.setVisibility(8);
                        FrameLayout frameLayout2 = criticalCommsWidgetView.f67864a.H;
                        frameLayout2.getClass();
                        frameLayout2.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) this.b;
                CustomCollapsingToolBar customCollapsingToolBar = (CustomCollapsingToolBar) this.f24662c;
                in.swiggy.android.searchresults.shimmer.a aVar5 = (in.swiggy.android.searchresults.shimmer.a) this.f24663d;
                int i5 = CustomAppBarLayout.o;
                customAppBarLayout.f68188c = customCollapsingToolBar.getBottom() - customCollapsingToolBar.getPaddingTop();
                aVar5.invoke();
                return;
            default:
                s0.p((DlsTextView) this.b, (String) this.f24662c, (String) this.f24663d);
                return;
        }
    }
}

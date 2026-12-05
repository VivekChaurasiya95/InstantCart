package com.moengage.campaigns.core.internal.ulink;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.webkit.WebView;
import android.widget.PopupWindow;
import androidx.appcompat.app.d0;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.graphics.v0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.z;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.h0;
import androidx.navigation.l;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.m;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.h;
import com.moengage.core.internal.i;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.n;
import com.moengage.pushbase.internal.o;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import com.newrelic.agent.android.sessionReplay.capture.Debouncer;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threedsui.view.activities.FallbackActivity;
import in.juspay.hyperqr.CameraStreamScanner;
import in.juspay.hyperqr.QrBridge;
import in.juspay.hypersdk.analytics.LogPusher;
import in.juspay.hypersdk.analytics.LogPusherExp;
import in.juspay.hypersdk.analytics.LogSessioniser;
import in.juspay.hypersdk.analytics.LogSessioniserExp;
import in.juspay.hypersdk.safe.JuspayWebView;
import in.juspay.hypersdk.services.HyperPaymentsServices;
import in.juspay.hypersmshandler.SmsConsentHandler;
import in.juspay.hypersmshandler.SmsReceiver;
import in.juspay.hyperupi.UPIBridge;
import in.juspay.hyperupi.commonLibrary.v18.CL18;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.databinding.b2;
import java.util.Queue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23911a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23912c;

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f23911a = i2;
        this.f23912c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:96:0x02dc A[Catch: all -> 0x02e2, TryCatch #3 {all -> 0x02e2, blocks: (B:94:0x02d8, B:96:0x02dc, B:99:0x02e4), top: B:162:0x02d8 }] */
    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, JSONException, InterruptedException {
        Bundle bundleI;
        o oVar;
        StatusBarNotification statusBarNotification = null;
        int i2 = 3;
        int i3 = 0;
        int i4 = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        switch (this.f23911a) {
            case 0:
                ((g) this.f23912c).d((Context) this.b);
                return;
            case 1:
                com.moengage.core.internal.b bVar = (com.moengage.core.internal.b) this.f23912c;
                Context context = (Context) this.b;
                t tVar = bVar.f23994a;
                tVar.getClass();
                if (com.bumptech.glide.e.w(tVar).b(OperationBlocker.USER_STATE_CONTEXT_INVALID)) {
                    com.google.android.play.core.integrity.d dVar = h.f24118a;
                    com.moengage.core.internal.storage.preference.c cVar = ((com.moengage.core.internal.model.database.a) h.f(context, tVar).b.f7781e).f24296a;
                    String string = JSONObjectInstrumentation.toString(in.swiggy.android.widget.list.label.di.a.m());
                    string.getClass();
                    cVar.putString("device_identifier_tracking_preference", string);
                    return;
                }
                return;
            case 2:
                m mVar = (m) this.f23912c;
                androidx.activity.compose.g gVar = (androidx.activity.compose.g) this.b;
                try {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.executor.b(mVar, c2 == true ? 1 : 0), 7);
                    ExecutorService executorService = (ExecutorService) ((Lazy) mVar.f12634a).getF87262a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    boolean zAwaitTermination = executorService.awaitTermination(5L, timeUnit);
                    boolean zAwaitTermination2 = ((ExecutorService) ((Lazy) mVar.b).getF87262a()).awaitTermination(5L, timeUnit);
                    if (!zAwaitTermination || !zAwaitTermination2) {
                        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.executor.b(mVar, 2), 7);
                    }
                    break;
                } catch (Throwable th) {
                    try {
                        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.executor.b(mVar, i2), 4);
                    } finally {
                        gVar.invoke();
                    }
                    break;
                }
                return;
            case 3:
                t tVar2 = (t) this.f23912c;
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) this.b;
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(aVar, 24), 7);
                String str = (String) aVar.f73383c;
                int i5 = 28;
                if (!str.equals("action_progress_update")) {
                    if (str.equals("action_timer_on_expiry")) {
                        Context context2 = (Context) aVar.b;
                        Bundle bundle = (Bundle) aVar.f73384d;
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(aVar, i5), 7);
                        String string2 = bundle.getString("displayName");
                        if (string2 == null || (bundleI = in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.I(context2, tVar2, bundle.getString("gcm_campaign_id"))) == null) {
                            return;
                        }
                        v0.c(context2, bundle, tVar2);
                        String strT = d0.t(bundleI);
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(i2, aVar, strT, string2), 7);
                        if (StringsKt.T(strT)) {
                            return;
                        }
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.i(i3), 7);
                        if (Build.VERSION.SDK_INT == 24) {
                            d0.H(context2, strT);
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("templateName", string2);
                        jSONObject.put("cardId", -1);
                        jSONObject.put("widgetId", -1);
                        String string3 = JSONObjectInstrumentation.toString(jSONObject);
                        string3.getClass();
                        bundleI.putString("moe_template_meta", string3);
                        o oVar2 = o.f24705a;
                        if (oVar2 == null) {
                            synchronized (o.class) {
                                try {
                                    oVar2 = o.f24705a;
                                    if (oVar2 == null) {
                                        oVar2 = new o();
                                    }
                                    o.f24705a = oVar2;
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new n(oVar2, c3 == true ? 1 : 0), 7);
                        d0.m(context2, tVar2, bundleI, false);
                        return;
                    }
                    return;
                }
                Context context3 = (Context) aVar.b;
                Bundle bundle2 = (Bundle) aVar.f73384d;
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(aVar, 27), 7);
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(25, aVar, bundle2), 7);
                Bundle bundleI2 = in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a.I(context3, tVar2, bundle2.getString("gcm_campaign_id"));
                if (bundleI2 == null) {
                    return;
                }
                String strT2 = d0.t(bundleI2);
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(strT2, i5, aVar), 7);
                if (StringsKt.T(strT2)) {
                    return;
                }
                Object systemService = context3.getSystemService("notification");
                systemService.getClass();
                StatusBarNotification[] activeNotifications = ((NotificationManager) systemService).getActiveNotifications();
                activeNotifications.getClass();
                int length = activeNotifications.length;
                while (i3 < length) {
                    StatusBarNotification statusBarNotification2 = activeNotifications[i3];
                    if (Intrinsics.e(statusBarNotification2.getTag(), strT2)) {
                        statusBarNotification = statusBarNotification2;
                        if (statusBarNotification != null) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(strT2, 29, aVar), 7);
                            v0.c(context3, bundle2, tVar2);
                            return;
                        }
                        bundleI2.putBoolean("moe_re_notify", true);
                        oVar = o.f24705a;
                        if (oVar == null) {
                            synchronized (o.class) {
                                try {
                                    oVar = o.f24705a;
                                    if (oVar == null) {
                                        oVar = new o();
                                    }
                                    o.f24705a = oVar;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        oVar.c(context3, bundleI2);
                        return;
                    }
                    i3++;
                }
                if (statusBarNotification != null) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a(strT2, 29, aVar), 7);
                    v0.c(context3, bundle2, tVar2);
                    return;
                }
                bundleI2.putBoolean("moe_re_notify", true);
                oVar = o.f24705a;
                if (oVar == null) {
                    synchronized (o.class) {
                        oVar = o.f24705a;
                        if (oVar == null) {
                            oVar = new o();
                        }
                        o.f24705a = oVar;
                    }
                }
                oVar.c(context3, bundleI2);
                return;
            case 4:
                NavigationController.lambda$invoke$1((l) this.f23912c, (androidx.compose.runtime.m) this.b);
                return;
            case 5:
                NavigationController.lambda$navigate$default$0((String) this.f23912c, (h0) this.b, null);
                return;
            case 6:
                ((Debouncer) this.f23912c).lambda$debounce$0((Runnable) this.b);
                return;
            case 7:
                FallbackActivity fallbackActivity = (FallbackActivity) this.f23912c;
                String str2 = (String) this.b;
                int i6 = FallbackActivity.r;
                WebView webView = fallbackActivity.f25298i;
                if (webView != null) {
                    StringBuilder sb = new StringBuilder("javascript:");
                    JSONObject jSONObject2 = fallbackActivity.f25299j;
                    sb.append(jSONObject2 != null ? jSONObject2.optString(str2) : null);
                    sb.append("()");
                    String string4 = sb.toString();
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(string4);
                    return;
                }
                return;
            case 8:
                CameraStreamScanner.startCamera$lambda$4((CameraStreamScanner) this.f23912c, (androidx.camera.core.impl.utils.futures.b) this.b);
                return;
            case 9:
                QrBridge.toggleFlash$lambda$12((QrBridge) this.f23912c, (String) this.b);
                return;
            case 10:
                ((LogPusher) this.f23912c).lambda$addLogsToPersistedQueue$0((JSONObject) this.b);
                return;
            case 11:
                ((LogPusher) this.f23912c).lambda$addLogsFromSessioniser$1((Queue) this.b);
                return;
            case 12:
                ((LogPusher) this.f23912c).lambda$addLogLines$2((Iterable) this.b);
                return;
            case 13:
                ((LogPusherExp) this.f23912c).lambda$addLogsToPersistedQueue$2((JSONObject) this.b);
                return;
            case 14:
                ((LogSessioniser) this.f23912c).lambda$sessioniseLogs$5((JSONObject) this.b);
                return;
            case 15:
                ((LogSessioniserExp) this.f23912c).lambda$addLogLine$1((JSONObject) this.b);
                return;
            case 16:
                ((JuspayWebView) this.f23912c).lambda$addJsToWebView$0((String) this.b);
                return;
            case 17:
                ((HyperPaymentsServices) this.f23912c).lambda$uncaughtException$13((Throwable) this.b);
                return;
            case 18:
                ((HyperPaymentsServices) this.f23912c).lambda$process$10((FragmentActivity) this.b);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((HyperPaymentsServices) this.f23912c).lambda$setupJuspayServices$2((JSONObject) this.b);
                return;
            case 20:
                SmsReceiver.a((SmsReceiver) this.f23912c, (SmsConsentHandler) this.b);
                return;
            case 21:
                UPIBridge.getLocationDetails$lambda$13((UPIBridge) this.f23912c, (String) this.b);
                return;
            case 22:
                CL18.isUpiLiteSupported$lambda$6((CL18) this.f23912c, (String) this.b);
                return;
            case 23:
                View view = (View) this.f23912c;
                androidx.appcompat.view.menu.d dVar2 = (androidx.appcompat.view.menu.d) this.b;
                PopupWindow popupWindow = in.swiggy.android.g.b;
                if (popupWindow != null && popupWindow.isShowing()) {
                    view.getViewTreeObserver().addOnGlobalLayoutListener(dVar2);
                    return;
                }
                PopupWindow popupWindow2 = in.swiggy.android.g.b;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                    return;
                }
                return;
            case 24:
                in.swiggy.android.listingkit.rv.b bVar2 = (in.swiggy.android.listingkit.rv.b) this.f23912c;
                RecyclerView recyclerView = (RecyclerView) this.b;
                bVar2.f(recyclerView);
                recyclerView.l(bVar2);
                recyclerView.j(bVar2);
                return;
            case 25:
                in.swiggy.android.activityservices.impl.quickOverlayAnimation.i iVar = (in.swiggy.android.activityservices.impl.quickOverlayAnimation.i) this.f23912c;
                View view2 = (View) this.b;
                iVar.f29909c.H.f10142e.setVisibility(8);
                iVar.b.l2.f(false);
                view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                QuickOverlayActivity quickOverlayActivity = iVar.f29908a;
                quickOverlayActivity.getWindow().setStatusBarColor(0);
                quickOverlayActivity.getWindow().getDecorView().setSystemUiVisibility(0);
                return;
            case 26:
                CardView cardView = (CardView) this.f23912c;
                final b2 b2Var = (b2) this.b;
                cardView.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(new DecelerateInterpolator(1.5f)).setDuration(150L).withEndAction(new Runnable() { // from class: in.swiggy.android.activityservices.impl.quickOverlayAnimation.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        CardView cardView2 = b2Var.w;
                        cardView2.getClass();
                        kotlin.sequences.m mVarA = kotlin.sequences.o.a(new QuickOverlayUtility$children$1(cardView2, null));
                        while (mVarA.hasNext()) {
                            View view3 = (View) mVarA.next();
                            view3.setAlpha(0.95f);
                            view3.animate().alpha(1.0f).setDuration(150L).setInterpolator(new DecelerateInterpolator()).start();
                        }
                    }
                }).start();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f23912c;
                View view3 = (View) this.b;
                if (ref$BooleanRef.f87424a) {
                    return;
                }
                ref$BooleanRef.f87424a = true;
                view3.getClass();
                com.swiggy.gandalf.widgets.v2.h.g(view3.animate().scaleX(1.05f).scaleY(1.05f).setDuration(100L)).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view3, i2)).withStartAction(new in.swiggy.android.bottombar.c(view3, i3, c4 == true ? 1 : 0)).start();
                return;
            case 28:
                in.swiggy.android.clusterwidget.masthead.i iVar2 = (in.swiggy.android.clusterwidget.masthead.i) this.f23912c;
                View view4 = (View) this.b;
                if (iVar2.y.b && view4.isAttachedToWindow()) {
                    z.a(view4, new in.swiggy.android.clusterwidget.masthead.h(view4, iVar2, view4, i4));
                    return;
                }
                return;
            default:
                ((in.swiggy.android.discovery.usecases.t) this.f23912c).invoke(Integer.valueOf(((ConstraintLayout) this.b).getHeight()));
                return;
        }
    }
}

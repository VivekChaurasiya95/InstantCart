package com.moengage.pushbase.internal;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.appcompat.app.d0;
import com.moengage.core.internal.model.t;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import defpackage.w;
import kotlin.Lazy;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0015¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/moengage/pushbase/internal/MoEPushWorker;", "Landroid/app/IntentService;", "<init>", "()V", "Landroid/os/Bundle;", "extras", "Lcom/moengage/core/internal/model/t;", "sdkInstance", "", "dismissNotification", "(Landroid/os/Bundle;Lcom/moengage/core/internal/model/t;)V", "handleNotificationCleared", "Landroid/content/Intent;", "intent", "onHandleIntent", "(Landroid/content/Intent;)V", "", "tag", "Ljava/lang/String;", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MoEPushWorker extends IntentService {

    @NotNull
    private final String tag;

    public MoEPushWorker() {
        super("RegistrationIntentService");
        this.tag = "PushBase_9.5.0_MoEPushWorker";
    }

    private final void dismissNotification(Bundle extras, t sdkInstance) throws JSONException {
        com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new h(this, 0), 7);
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        d0.m(applicationContext, sdkInstance, extras, false);
        JSONArray jSONArrayO = d0.o(extras);
        if (jSONArrayO.length() == 0) {
            return;
        }
        JSONObject jSONObject = jSONArrayO.getJSONObject(0);
        jSONObject.getClass();
        jSONObject.getString("name").getClass();
        String string = jSONObject.getString("value");
        string.getClass();
        Context applicationContext2 = getApplicationContext();
        applicationContext2.getClass();
        d0.H(applicationContext2, string);
        Context applicationContext3 = getApplicationContext();
        applicationContext3.getClass();
        try {
            androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
            aVar.a(extras.getString("gcm_campaign_id"), "gcm_campaign_id");
            com.facebook.appevents.ml.g.m(extras, aVar, sdkInstance);
            String str = "MOE_NOTIFICATION_DISMISSED";
            String str2 = sdkInstance.f24462a.f24344a;
            str2.getClass();
            t tVarB = com.moengage.core.internal.q.b(str2);
            if (tVarB != null) {
                tVarB.c().e(new com.moengage.core.internal.executor.e("TRACK_EVENT", false, new androidx.work.impl.i(tVarB, applicationContext3, str, aVar, 2)));
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(sdkInstance.a(), 1, th, null, new n(16), 4);
        }
        RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
        Context applicationContext4 = getApplicationContext();
        applicationContext4.getClass();
        com.moengage.pushbase.internal.richnotification.a.a(applicationContext4, extras, sdkInstance);
        extras.putString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, "dismiss_button");
        k kVarB = l.b(sdkInstance);
        Context applicationContext5 = getApplicationContext();
        applicationContext5.getClass();
        kVarB.i(applicationContext5, extras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String dismissNotification$lambda$2(MoEPushWorker moEPushWorker) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushWorker.tag, " dismissNotification() : ");
    }

    private final void handleNotificationCleared(Bundle extras, t sdkInstance) {
        com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new h(this, 2), 7);
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        d0.m(applicationContext, sdkInstance, extras, false);
        extras.putString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, "swipe");
        k kVarB = l.b(sdkInstance);
        Context applicationContext2 = getApplicationContext();
        applicationContext2.getClass();
        kVarB.i(applicationContext2, extras);
        RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
        Context applicationContext3 = getApplicationContext();
        applicationContext3.getClass();
        com.moengage.pushbase.internal.richnotification.a.a(applicationContext3, extras, sdkInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleNotificationCleared$lambda$3(MoEPushWorker moEPushWorker) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushWorker.tag, " handleNotificationCleared() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onHandleIntent$lambda$0(MoEPushWorker moEPushWorker, String str) {
        return w.p(new StringBuilder(), moEPushWorker.tag, " onHandleIntent() : Action: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onHandleIntent$lambda$1(MoEPushWorker moEPushWorker) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushWorker.tag, " onHandleIntent() : ");
    }

    @Override // android.app.IntentService
    @kotlin.d
    public void onHandleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            Bundle extras = intent.getExtras();
            if (extras != null && !extras.isEmpty()) {
                in.swiggy.android.widget.grid.meals.view.di.a.B(extras);
                if (o.f24705a == null) {
                    synchronized (o.class) {
                        try {
                            o oVar = o.f24705a;
                            if (oVar == null) {
                                oVar = new o();
                            }
                            o.f24705a = oVar;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                t tVarB = o.b(extras);
                if (tVarB == null) {
                    return;
                }
                com.moengage.core.internal.utils.d.u(tVarB.a(), this.tag, extras);
                String action = intent.getAction();
                if (action == null) {
                    return;
                }
                com.moengage.core.internal.logger.g.a(tVarB.a(), 0, null, null, new androidx.activity.compose.g(28, this, action), 7);
                if (action.equals("ACTION_NOTIFICATION_CLEARED")) {
                    handleNotificationCleared(extras, tVarB);
                } else if (action.equals("ACTION_NOTIFICATION_CLOSE_CLICK")) {
                    dismissNotification(extras, tVarB);
                }
            }
        } catch (Throwable th2) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new h(this, 1), 4);
        }
    }
}

package com.moengage.pushbase.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.appcompat.app.d0;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moengage/pushbase/internal/MoEPushReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "tag", "", "onReceive", "", LogCategory.CONTEXT, "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "handleNotificationDismiss", "extras", "Landroid/os/Bundle;", "handleNotification", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MoEPushReceiver extends BroadcastReceiver {

    @NotNull
    private final String tag = "PushBase_9.5.0_MoEPushReceiver";

    private final void handleNotification(Context context, Bundle extras) {
        o oVar;
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new f(this, 3), 7);
        o oVar2 = o.f24705a;
        if (oVar2 == null) {
            synchronized (o.class) {
                try {
                    oVar = o.f24705a;
                    if (oVar == null) {
                        oVar = new o();
                    }
                    o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            oVar2 = oVar;
        }
        oVar2.c(context, extras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleNotification$lambda$6(MoEPushReceiver moEPushReceiver) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushReceiver.tag, " handleNotification() : ");
    }

    private final void handleNotificationDismiss(Context context, Bundle extras) {
        String string = extras.getString("gcm_campaign_id", "");
        string.getClass();
        String string2 = extras.getString("nId", "");
        if (string2 == null || StringsKt.T(string2)) {
            string2 = d0.u(string);
        }
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new g(this, string2, 1), 7);
        if (StringsKt.T(string2)) {
            return;
        }
        d0.H(context, string2);
        com.moengage.firebase.a.q(0, null, null, new g(this, string2, 2), 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleNotificationDismiss$lambda$4(MoEPushReceiver moEPushReceiver, String str) {
        return w.p(new StringBuilder(), moEPushReceiver.tag, " handleNotificationDismiss() : Will try to dismiss notification, Notification Tag: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleNotificationDismiss$lambda$5(MoEPushReceiver moEPushReceiver, String str) {
        return w.p(new StringBuilder(), moEPushReceiver.tag, " handleNotificationDismiss() : Notification dismissed for Tag: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onReceive$lambda$0(MoEPushReceiver moEPushReceiver) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushReceiver.tag, " onReceive() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onReceive$lambda$1(MoEPushReceiver moEPushReceiver, String str) {
        return w.p(new StringBuilder(), moEPushReceiver.tag, " onReceive() : Action: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onReceive$lambda$2(MoEPushReceiver moEPushReceiver) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushReceiver.tag, " onReceive() : Not a valid action type.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onReceive$lambda$3(MoEPushReceiver moEPushReceiver) {
        return androidx.camera.camera2.internal.l.v(new StringBuilder(), moEPushReceiver.tag, " onReceive() : ");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        context.getClass();
        intent.getClass();
        int i2 = 1;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            int i3 = 0;
            com.moengage.firebase.a.q(0, null, null, new f(this, i3), 7);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                return;
            }
            String action = intent.getAction();
            com.moengage.firebase.a.q(0, null, null, new g(this, action, i3), 7);
            if (action != null && !StringsKt.T(action)) {
                com.moengage.core.internal.utils.d.t(extras, this.tag);
                if (action.equals("MOE_ACTION_NOTIFICATION_AUTO_DISMISS")) {
                    handleNotificationDismiss(context, extras);
                } else if (action.equals("MOE_ACTION_SHOW_NOTIFICATION")) {
                    handleNotification(context, extras);
                } else {
                    com.moengage.firebase.a.q(0, null, null, new f(this, i2), 7);
                }
            }
        } catch (Exception e2) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, e2, null, new f(this, 2), 4);
        }
    }
}

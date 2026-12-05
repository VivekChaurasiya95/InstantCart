package com.moengage.pushbase.internal;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.d0;
import androidx.core.app.z;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.exceptions.PermissionMissingError;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.activities.PushClickDialogTracker;
import com.moengage.pushbase.activities.PushTracker;
import com.moengage.pushbase.push.PushMessageListener;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.List;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24689a;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f24690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PushMessageListener f24691d;

    public k(t tVar) {
        this.f24689a = tVar;
        this.f24690c = new d(tVar, 0);
        this.f24691d = l.a(tVar).f24717a;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x019a  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x0218  */
    /* JADX WARN: Code duplicated, block: B:61:0x024e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0263  */
    public final z a(Context context, com.moengage.pushbase.model.d dVar, androidx.appcompat.view.f fVar, Intent intent) {
        t tVar;
        t tVar2;
        Throwable th;
        Intent intent2;
        com.moengage.pushbase.model.a aVar;
        String str;
        long j2;
        com.moengage.pushbase.model.d dVar2 = (com.moengage.pushbase.model.d) fVar.f370d;
        t tVar3 = (t) fVar.b;
        Context context2 = (Context) fVar.f369c;
        t tVar4 = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar4.a(), 0, null, null, new i(this, 8), 7);
        Bundle bundle = (Bundle) dVar.f24754c;
        boolean z = bundle.getBoolean("moe_re_notify", false);
        if (!z) {
            PushMessageListener pushMessageListener = this.f24691d;
            pushMessageListener.getClass();
            context.getClass();
            com.moengage.core.internal.logger.g.a(pushMessageListener.f24769a.a(), 0, null, null, new com.moengage.pushbase.push.a(pushMessageListener, 2), 7);
        }
        com.moengage.pushbase.internal.model.e eVar = (com.moengage.pushbase.internal.model.e) fVar.f371e;
        if (!d0.z(context2, dVar2.f24759g)) {
            dVar2.f24759g = "moe_default_channel";
        }
        z zVar = new z(context2, dVar2.f24759g);
        CharSequence charSequence = eVar.f24702a;
        CharSequence charSequence2 = eVar.f24703c;
        zVar.f9692e = z.d(charSequence);
        zVar.h(eVar.b);
        if (!StringsKt.T(charSequence2)) {
            zVar.f9700m = z.d(charSequence2);
        }
        int i2 = tVar3.b.f().b.f23948a;
        Notification notification = zVar.C;
        if (i2 != -1) {
            notification.icon = i2;
        }
        fVar.g0(zVar);
        int i3 = tVar3.b.f().b.f23949c;
        if (i3 != -1) {
            zVar.v = context2.getResources().getColor(i3);
        }
        List list = dVar2.f24761i;
        if (!list.isEmpty()) {
            try {
                com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new com.moengage.pushamp.internal.d(fVar, 22), 7);
                int i4 = 0;
                for (int size = list.size(); i4 < size; size = size) {
                    com.moengage.pushbase.internal.model.a aVar2 = (com.moengage.pushbase.internal.model.a) list.get(i4);
                    JSONObject jSONObject = aVar2.f24695c;
                    if (jSONObject != null) {
                        tVar = tVar3;
                        try {
                            boolean zEquals = "remindLater".equals(jSONObject.getString("name"));
                            Bundle bundle2 = (Bundle) dVar2.f24754c;
                            if (zEquals) {
                                try {
                                    bundle2.getClass();
                                    intent2 = new Intent(context2, (Class<?>) PushClickDialogTracker.class);
                                    intent2.setFlags(268468224);
                                    intent2.putExtras(bundle2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    tVar2 = tVar4;
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.d(fVar, 23), 4);
                                    if (!h(context, dVar)) {
                                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 10), 7);
                                        fVar.s(zVar);
                                    }
                                    aVar = dVar2.f24762j;
                                    if (aVar.f24728g != -1) {
                                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(fVar, 20), 7);
                                        j2 = aVar.f24728g * 1000;
                                        if (Build.VERSION.SDK_INT < 26) {
                                            int iN = com.moengage.core.internal.utils.d.n();
                                            Intent intent3 = new Intent(context2, (Class<?>) MoEPushReceiver.class);
                                            intent3.putExtra("gcm_campaign_id", (String) dVar2.f24753a);
                                            intent3.putExtra("nId", aVar.f24733l);
                                            intent3.setAction("MOE_ACTION_NOTIFICATION_AUTO_DISMISS");
                                            PendingIntent pendingIntentH = com.moengage.core.internal.utils.d.h(context2, iN, intent3);
                                            Object systemService = context2.getSystemService("alarm");
                                            systemService.getClass();
                                            ((AlarmManager) systemService).set(0, j2, pendingIntentH);
                                        } else {
                                            zVar.A = j2 - System.currentTimeMillis();
                                        }
                                    }
                                    Intent intent4 = new Intent(context2, (Class<?>) MoEPushWorker.class);
                                    intent4.putExtras((Bundle) dVar2.f24754c);
                                    intent4.setAction("ACTION_NOTIFICATION_CLEARED");
                                    notification.deleteIntent = com.moengage.core.internal.utils.d.i(context2, com.moengage.core.internal.utils.d.n() | GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, intent4);
                                    zVar.f9694g = com.moengage.core.internal.utils.d.g(context2, com.moengage.core.internal.utils.d.n(), intent);
                                    if (!z) {
                                        bundle.putLong("moe_notification_posted_time", System.currentTimeMillis());
                                    }
                                    notification.when = bundle.getLong("moe_notification_posted_time");
                                    zVar.D = z;
                                    str = dVar.f24762j.f24732k;
                                    if (str != null) {
                                        zVar.q = str;
                                    }
                                    return zVar;
                                }
                            } else {
                                intent2 = d0.v(context2, bundle2);
                            }
                            intent2.putExtra("moe_action_id", aVar2.b);
                            JSONObject jSONObject2 = aVar2.f24695c;
                            tVar2 = tVar4;
                            try {
                                JSONArray jSONArray = new JSONArray();
                                jSONArray.put(jSONObject2);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("actions", jSONArray);
                                intent2.putExtra("moe_action", JSONObjectInstrumentation.toString(jSONObject3));
                                zVar.b.add(new androidx.core.app.t(0, aVar2.f24694a, com.moengage.core.internal.utils.d.g(context2, com.moengage.core.internal.utils.d.n(), intent2)));
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.d(fVar, 23), 4);
                                if (!h(context, dVar)) {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 10), 7);
                                    fVar.s(zVar);
                                }
                                aVar = dVar2.f24762j;
                                if (aVar.f24728g != -1) {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(fVar, 20), 7);
                                    j2 = aVar.f24728g * 1000;
                                    if (Build.VERSION.SDK_INT < 26) {
                                        int iN2 = com.moengage.core.internal.utils.d.n();
                                        Intent intent5 = new Intent(context2, (Class<?>) MoEPushReceiver.class);
                                        intent5.putExtra("gcm_campaign_id", (String) dVar2.f24753a);
                                        intent5.putExtra("nId", aVar.f24733l);
                                        intent5.setAction("MOE_ACTION_NOTIFICATION_AUTO_DISMISS");
                                        PendingIntent pendingIntentH2 = com.moengage.core.internal.utils.d.h(context2, iN2, intent5);
                                        Object systemService2 = context2.getSystemService("alarm");
                                        systemService2.getClass();
                                        ((AlarmManager) systemService2).set(0, j2, pendingIntentH2);
                                    } else {
                                        zVar.A = j2 - System.currentTimeMillis();
                                    }
                                }
                                Intent intent6 = new Intent(context2, (Class<?>) MoEPushWorker.class);
                                intent6.putExtras((Bundle) dVar2.f24754c);
                                intent6.setAction("ACTION_NOTIFICATION_CLEARED");
                                notification.deleteIntent = com.moengage.core.internal.utils.d.i(context2, com.moengage.core.internal.utils.d.n() | GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, intent6);
                                zVar.f9694g = com.moengage.core.internal.utils.d.g(context2, com.moengage.core.internal.utils.d.n(), intent);
                                if (!z) {
                                    bundle.putLong("moe_notification_posted_time", System.currentTimeMillis());
                                }
                                notification.when = bundle.getLong("moe_notification_posted_time");
                                zVar.D = z;
                                str = dVar.f24762j.f24732k;
                                if (str != null) {
                                    zVar.q = str;
                                }
                                return zVar;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            tVar2 = tVar4;
                            th = th;
                            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.pushamp.internal.d(fVar, 23), 4);
                            if (!h(context, dVar)) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 10), 7);
                                fVar.s(zVar);
                            }
                            aVar = dVar2.f24762j;
                            if (aVar.f24728g != -1) {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(fVar, 20), 7);
                                j2 = aVar.f24728g * 1000;
                                if (Build.VERSION.SDK_INT < 26) {
                                    int iN3 = com.moengage.core.internal.utils.d.n();
                                    Intent intent7 = new Intent(context2, (Class<?>) MoEPushReceiver.class);
                                    intent7.putExtra("gcm_campaign_id", (String) dVar2.f24753a);
                                    intent7.putExtra("nId", aVar.f24733l);
                                    intent7.setAction("MOE_ACTION_NOTIFICATION_AUTO_DISMISS");
                                    PendingIntent pendingIntentH3 = com.moengage.core.internal.utils.d.h(context2, iN3, intent7);
                                    Object systemService3 = context2.getSystemService("alarm");
                                    systemService3.getClass();
                                    ((AlarmManager) systemService3).set(0, j2, pendingIntentH3);
                                } else {
                                    zVar.A = j2 - System.currentTimeMillis();
                                }
                            }
                            Intent intent8 = new Intent(context2, (Class<?>) MoEPushWorker.class);
                            intent8.putExtras((Bundle) dVar2.f24754c);
                            intent8.setAction("ACTION_NOTIFICATION_CLEARED");
                            notification.deleteIntent = com.moengage.core.internal.utils.d.i(context2, com.moengage.core.internal.utils.d.n() | GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, intent8);
                            zVar.f9694g = com.moengage.core.internal.utils.d.g(context2, com.moengage.core.internal.utils.d.n(), intent);
                            if (!z) {
                                bundle.putLong("moe_notification_posted_time", System.currentTimeMillis());
                            }
                            notification.when = bundle.getLong("moe_notification_posted_time");
                            zVar.D = z;
                            str = dVar.f24762j.f24732k;
                            if (str != null) {
                                zVar.q = str;
                            }
                            return zVar;
                        }
                    } else {
                        tVar = tVar3;
                        tVar2 = tVar4;
                    }
                    i4++;
                    list = list;
                    tVar3 = tVar;
                    tVar4 = tVar2;
                }
            } catch (Throwable th5) {
                th = th5;
                tVar = tVar3;
            }
        }
        tVar = tVar3;
        tVar2 = tVar4;
        if (!h(context, dVar)) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 10), 7);
            fVar.s(zVar);
        }
        aVar = dVar2.f24762j;
        if (aVar.f24728g != -1) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(fVar, 20), 7);
            j2 = aVar.f24728g * 1000;
            if (Build.VERSION.SDK_INT < 26) {
                int iN4 = com.moengage.core.internal.utils.d.n();
                Intent intent9 = new Intent(context2, (Class<?>) MoEPushReceiver.class);
                intent9.putExtra("gcm_campaign_id", (String) dVar2.f24753a);
                intent9.putExtra("nId", aVar.f24733l);
                intent9.setAction("MOE_ACTION_NOTIFICATION_AUTO_DISMISS");
                PendingIntent pendingIntentH4 = com.moengage.core.internal.utils.d.h(context2, iN4, intent9);
                Object systemService4 = context2.getSystemService("alarm");
                systemService4.getClass();
                ((AlarmManager) systemService4).set(0, j2, pendingIntentH4);
            } else {
                zVar.A = j2 - System.currentTimeMillis();
            }
        }
        Intent intent10 = new Intent(context2, (Class<?>) MoEPushWorker.class);
        intent10.putExtras((Bundle) dVar2.f24754c);
        intent10.setAction("ACTION_NOTIFICATION_CLEARED");
        notification.deleteIntent = com.moengage.core.internal.utils.d.i(context2, com.moengage.core.internal.utils.d.n() | GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, intent10);
        zVar.f9694g = com.moengage.core.internal.utils.d.g(context2, com.moengage.core.internal.utils.d.n(), intent);
        if (!z) {
            bundle.putLong("moe_notification_posted_time", System.currentTimeMillis());
        }
        notification.when = bundle.getLong("moe_notification_posted_time");
        zVar.D = z;
        str = dVar.f24762j.f24732k;
        if (str != null) {
            zVar.q = str;
        }
        return zVar;
    }

    public final com.moengage.pushbase.internal.model.c b(Context context, com.moengage.pushbase.model.d dVar, z zVar, Intent intent) {
        com.moengage.pushbase.internal.model.c cVar;
        Bundle bundle = (Bundle) dVar.f24754c;
        t tVar = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 0), 7);
        RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
        com.moengage.pushbase.internal.model.b bVar = new com.moengage.pushbase.internal.model.b(dVar, zVar, intent);
        context.getClass();
        RichNotificationHandlerImpl richNotificationHandlerImpl2 = com.moengage.pushbase.internal.richnotification.a.f24722a;
        if (richNotificationHandlerImpl2 == null || (cVar = richNotificationHandlerImpl2.buildTemplate(context, bVar, tVar)) == null) {
            cVar = new com.moengage.pushbase.internal.model.c(7, false, false);
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new j(this, cVar, 0), 7);
        d dVar2 = this.f24690c;
        dVar2.getClass();
        t tVar2 = dVar2.f24681a;
        boolean z = d0.A(dVar, tVar2) && dVar2.h(cVar) && (cVar.b || Build.VERSION.SDK_INT < 31);
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new b(dVar2, z, 0), 7);
        if (z) {
            zVar.j(2, true);
        }
        if (dVar2.h(cVar) && !bundle.getBoolean("moe_re_notify", false)) {
            androidx.compose.ui.graphics.layer.a aVar = new androidx.compose.ui.graphics.layer.a(2);
            aVar.a((String) dVar.f24753a, "gcm_campaign_id");
            com.facebook.appevents.ml.g.m(bundle, aVar, tVar);
            aVar.f7128a = false;
            com.moengage.core.internal.j.j(context, tVar, "MOE_NOTIFICATION_SHOWN", aVar);
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006f A[PHI: r2 r11
  0x006f: PHI (r2v3 com.moengage.pushbase.model.d) = (r2v1 com.moengage.pushbase.model.d), (r2v8 com.moengage.pushbase.model.d), (r2v1 com.moengage.pushbase.model.d) binds: [B:25:0x0094, B:14:0x0060, B:18:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x006f: PHI (r11v5 android.database.Cursor) = (r11v4 android.database.Cursor), (r11v10 android.database.Cursor), (r11v10 android.database.Cursor) binds: [B:25:0x0094, B:14:0x0060, B:18:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public final void c(Context context, com.moengage.pushbase.model.d dVar) {
        Throwable th;
        Cursor cursorB;
        Bundle bundle;
        RichNotificationHandlerImpl richNotificationHandlerImpl;
        t tVar = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 4), 7);
        com.moengage.pushbase.model.a aVar = dVar.f24762j;
        if (aVar.f24733l == null) {
            return;
        }
        com.moengage.pushbase.internal.repository.d dVarC = l.c(context, tVar);
        String str = aVar.f24733l;
        str.getClass();
        androidx.appcompat.view.f fVar = dVarC.f24719a;
        com.moengage.pushbase.model.d dVarL = null;
        try {
            if (!StringsKt.T(str)) {
                try {
                    cursorB = ((com.moengage.core.internal.model.database.a) fVar.f370d).b.b("CAMPAIGNLIST", new com.google.android.gms.cloudmessaging.l(new String[]{FirebaseAnalytics.Param.CAMPAIGN_ID}, new androidx.work.impl.model.e(12, "notification_id =?", new String[]{str}), "sent_time DESC", 0, 44));
                    if (cursorB != null) {
                        try {
                            if (cursorB.moveToFirst()) {
                                String string = cursorB.getString(cursorB.getColumnIndexOrThrow(FirebaseAnalytics.Param.CAMPAIGN_ID));
                                string.getClass();
                                dVarL = fVar.L(string);
                            } else if (cursorB != null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.moengage.core.internal.logger.g.a(((t) fVar.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 6), 4);
                                if (cursorB != null) {
                                    cursorB.close();
                                }
                            } catch (Throwable th3) {
                                if (cursorB == null) {
                                    throw th3;
                                }
                                cursorB.close();
                                throw th3;
                            }
                        }
                        cursorB.close();
                    } else if (cursorB != null) {
                        cursorB.close();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    cursorB = null;
                    com.moengage.core.internal.logger.g.a(((t) fVar.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 6), 4);
                    if (cursorB != null) {
                        cursorB.close();
                    }
                    if (dVarL != null) {
                        bundle = (Bundle) dVarL.f24754c;
                        RichNotificationHandlerImpl richNotificationHandlerImpl2 = com.moengage.pushbase.internal.richnotification.a.f24722a;
                        bundle.getClass();
                        richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
                        if (richNotificationHandlerImpl != null) {
                            richNotificationHandlerImpl.cancelAlarm(context, tVar, bundle);
                        }
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(29), 7);
                        d0.c(context, tVar, bundle, bundle.getInt("snooze_alarm_id"));
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(25), 7);
                        d0.c(context, tVar, bundle, bundle.getInt("remind_later_alarm_id"));
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
        if (dVarL != null) {
            bundle = (Bundle) dVarL.f24754c;
            RichNotificationHandlerImpl richNotificationHandlerImpl3 = com.moengage.pushbase.internal.richnotification.a.f24722a;
            bundle.getClass();
            richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
            if (richNotificationHandlerImpl != null) {
                richNotificationHandlerImpl.cancelAlarm(context, tVar, bundle);
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(29), 7);
            d0.c(context, tVar, bundle, bundle.getInt("snooze_alarm_id"));
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(25), 7);
            d0.c(context, tVar, bundle, bundle.getInt("remind_later_alarm_id"));
        }
    }

    public final Intent d(Context context, com.moengage.pushbase.model.d dVar) {
        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new a(this, dVar, 6), 7);
        Intent intent = new Intent(context, (Class<?>) PushTracker.class);
        intent.setAction("" + System.currentTimeMillis());
        intent.setFlags(268435456);
        intent.putExtras((Bundle) dVar.f24754c);
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x03fc A[Catch: all -> 0x0203, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:80:0x01f8, B:110:0x02fc, B:130:0x035c, B:139:0x0398, B:157:0x03fc, B:162:0x040b, B:163:0x0415, B:155:0x03e7), top: B:166:0x0012, inners: #2 }] */
    public final void e(Context context, Bundle bundle) {
        Throwable th;
        String str;
        String str2;
        com.moengage.pushbase.a aVar;
        context.getClass();
        bundle.getClass();
        synchronized (this.b) {
            String str3 = null;
            try {
                int i2 = 19;
                com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new i(this, 19), 7);
                PermissionMissingError permissionMissingError = new PermissionMissingError("Push permission missing to display the notification");
                boolean zH = false;
                zH = false;
                if (com.google.android.play.core.appupdate.b.f22620c && !com.moengage.core.internal.utils.d.r(context)) {
                    com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(permissionMissingError, 0));
                }
                com.moengage.pushbase.a aVar2 = com.moengage.pushbase.a.b;
                if (aVar2 == null) {
                    synchronized (com.moengage.pushbase.a.class) {
                        try {
                            aVar = com.moengage.pushbase.a.b;
                            if (aVar == null) {
                                aVar = new com.moengage.pushbase.a(zH ? 1 : 0);
                            }
                            com.moengage.pushbase.a.b = aVar;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    aVar2 = aVar;
                }
                if (!aVar2.C(bundle)) {
                    throw new IllegalStateException("Not a MoEngage payload, will not process.");
                }
                d dVar = this.f24690c;
                t tVar = dVar.f24681a;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(dVar, i2), 7);
                if (!com.bumptech.glide.e.w(tVar).b) {
                    throw new IllegalStateException("Cannot show notification in current SDK state.");
                }
                String string = bundle.getString("moe_app_id", null);
                boolean z = this.f24689a.f24462a.b;
                if (string == null || StringsKt.T(string) || ((!x.p(string, "_DEBUG", false) || !z) && (x.p(string, "_DEBUG", false) || z))) {
                    throw new IllegalStateException("Campaign not suitable for currently set environment.");
                }
                com.moengage.pushbase.model.b bVarS = d0.s(bundle, this.f24689a);
                this.f24689a.c().f(new com.moengage.pushbase.activities.d(1, this, context, bVarS));
                if (this.f24690c.f(context, bVarS)) {
                    throw new IllegalStateException("Campaign already shown, cannot show campaign again.");
                }
                if (bVarS instanceof com.moengage.pushbase.model.f) {
                    f(context, (com.moengage.pushbase.model.f) bVarS);
                    return;
                }
                com.moengage.pushbase.model.d dVar2 = (com.moengage.pushbase.model.d) bVarS;
                String str4 = dVar2.f24762j.f24730i;
                try {
                    Bundle bundle2 = (Bundle) dVar2.f24754c;
                    bundle2.getClass();
                    if ("gcm_silentNotification".equals(bundle2.getString("gcm_notificationType"))) {
                        new com.moengage.core.internal.initialisation.b(this.f24689a, 4).a(context, true);
                        throw new IllegalStateException("Cannot show campaign, silent push");
                    }
                    if (!this.f24690c.e(dVar2)) {
                        throw new IllegalStateException("Cannot show notification, either payload is invalid or not enough meta data to show campaign.");
                    }
                    if (dVar2.f24762j.f24733l != null) {
                        c(context, dVar2);
                        d dVar3 = this.f24690c;
                        dVar3.getClass();
                        String str5 = dVar2.f24762j.f24733l;
                        if (str5 != null && !StringsKt.T(str5)) {
                            com.google.android.play.core.integrity.d dVar4 = l.f24692a;
                            if (l.c(context, dVar3.f24681a).b(dVar2.f24762j.f24733l) > ((com.moengage.pushbase.model.c) dVar2.b).f24755a) {
                                throw new IllegalStateException(("Notification with " + dVar2.f24762j.f24733l + " is not latest, ignoring.").toString());
                            }
                        }
                    }
                    com.google.android.play.core.integrity.d dVar5 = l.f24692a;
                    this.f24691d = l.a(this.f24689a).f24717a;
                    com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new i(this, 7), 7);
                    Bundle bundle3 = (Bundle) dVar2.f24754c;
                    bundle3.getClass();
                    if (!bundle3.getBoolean("moe_re_notify", false)) {
                        com.moengage.core.internal.utils.d.v(new androidx.compose.foundation.gestures.h(12, this, context, dVar2));
                    }
                    if (!this.f24691d.a(context, bundle)) {
                        throw new IllegalStateException("Application does not want to display the notification, ignoring.");
                    }
                    boolean z2 = bundle.getBoolean("moe_re_notify", false);
                    com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.core.internal.data.reports.q(this, z2, 3), 7);
                    if (!z2) {
                        bundle.putLong("MOE_MSG_RECEIVED_TIME", System.currentTimeMillis());
                    }
                    if (dVar2.f24762j.f24724c && !z2) {
                        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new i(this, 21), 7);
                        t tVar2 = this.f24689a;
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 6), 7);
                        com.facebook.appevents.ml.g.H(context, this.f24689a, (Bundle) dVar2.f24754c, false);
                        d0.a(context, dVar2, tVar2);
                        n(context, dVar2, true, null);
                        if (str4 != null) {
                            new e(this.f24689a).a(str4);
                        }
                        return;
                    }
                    g(context, dVar2);
                    String str6 = (String) dVar2.f24753a;
                    String strU = dVar2.f24762j.f24733l;
                    if (strU == null || StringsKt.T(strU)) {
                        strU = d0.u(str6);
                    }
                    n(context, dVar2, false, strU);
                    Intent intentD = d(context, dVar2);
                    androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(context, dVar2, this.f24689a);
                    boolean zH2 = h(context, dVar2);
                    z zVarA = a(context, dVar2, fVar, intentD);
                    PushMessageListener pushMessageListener = this.f24691d;
                    pushMessageListener.getClass();
                    com.moengage.core.internal.logger.g.a(pushMessageListener.f24769a.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(2, pushMessageListener, dVar2), 7);
                    Notification notificationB = zVarA.b();
                    notificationB.getClass();
                    PushMessageListener pushMessageListener2 = this.f24691d;
                    pushMessageListener2.getClass();
                    com.moengage.core.internal.logger.g.a(pushMessageListener2.f24769a.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(pushMessageListener2, bundle, zH, 3), 7);
                    m(context, fVar, dVar2);
                    if ((!dVar2.f24762j.f24725d || !z2) && !zH2) {
                        d0.E(context, notificationB, strU);
                    }
                    l(context, dVar2, zH2);
                    if (!zH2) {
                        j(context, bundle);
                    }
                    if (this.f24690c.g(context, dVar2)) {
                        com.moengage.pushbase.internal.model.c cVarB = b(context, dVar2, zVarA, intentD);
                        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new j(this, cVarB, 1), 7);
                        zH = this.f24690c.h(cVarB);
                        if (!cVarB.f24697a && zH2) {
                            com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 25), 7);
                            fVar.s(zVarA);
                        }
                        if (z2 && !cVarB.f24698c) {
                            com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 26), 7);
                            if (str4 != null) {
                                new e(this.f24689a).a(str4);
                            }
                            return;
                        }
                    } else if (zH2) {
                        fVar.s(zVarA);
                    }
                    if (!zH && (((str = dVar2.f24758f) != null && !StringsKt.T(str)) || ((str2 = dVar2.f24763k) != null && !StringsKt.T(str2)))) {
                        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 27), 7);
                        fVar.u(zVarA);
                        zH = true;
                    }
                    if (!zH && !zH2) {
                        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 28), 7);
                        if (str4 != null) {
                            new e(this.f24689a).a(str4);
                        }
                        return;
                    }
                    if (!zH2) {
                        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 29), 7);
                        zVarA.D = true;
                    }
                    Notification notificationB2 = zVarA.b();
                    notificationB2.getClass();
                    d0.E(context, notificationB2, strU);
                    if (zH2) {
                        j(context, bundle);
                    }
                    if (str4 != null) {
                        new e(this.f24689a).a(str4);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str4;
                    try {
                        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 1, th, null, new i(this, 20), 4);
                        if (str3 != null) {
                            new e(this.f24689a).a(str3);
                        }
                    } catch (Throwable th4) {
                        if (str3 != null) {
                            new e(this.f24689a).a(str3);
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                com.moengage.core.internal.logger.g.a(this.f24689a.a(), 1, th, null, new i(this, 20), 4);
                if (str3 != null) {
                    new e(this.f24689a).a(str3);
                }
            }
        }
    }

    public final void f(Context context, com.moengage.pushbase.model.f fVar) {
        t tVar = this.f24689a;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 2), 7);
            com.facebook.appevents.ml.g.H(context, tVar, (Bundle) fVar.f24754c, false);
            l.c(context, tVar).d(((com.moengage.pushbase.model.c) fVar.b).f24755a, (String) fVar.f24753a, null);
            com.moengage.core.internal.utils.d.v(new androidx.compose.foundation.gestures.h(10, this, context, fVar));
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new i(this, 3), 4);
        }
    }

    public final void g(Context context, com.moengage.pushbase.model.d dVar) {
        if (dVar.f24762j.f24729h) {
            return;
        }
        d dVar2 = this.f24690c;
        dVar2.getClass();
        context.getClass();
        t tVar = dVar2.f24681a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(26, dVar2, dVar), 7);
        boolean zEquals = l.c(context, tVar).f24719a.I().equals((String) dVar.f24753a);
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(dVar2, !zEquals, 1), 7);
        if (zEquals) {
            return;
        }
        t tVar2 = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 11), 7);
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new i(this, 15), 7);
        androidx.appcompat.view.f fVar = l.c(context, tVar2).f24719a;
        String string = ((com.moengage.core.internal.model.database.a) fVar.f370d).f24296a.getString("PREF_LAST_SHOWN_NOTIFICATION_TAG", "");
        String str = string != null ? string : "";
        if (StringsKt.T(str)) {
            return;
        }
        d0.H(context, str);
        com.moengage.pushbase.model.d dVarL = fVar.L(fVar.I());
        if (dVarL != null) {
            RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
            com.moengage.pushbase.internal.richnotification.a.a(context, (Bundle) dVarL.f24754c, tVar2);
        }
    }

    public final boolean h(Context context, com.moengage.pushbase.model.d dVar) {
        NotificationChannel notificationChannel;
        if (!this.f24689a.b.f().b.f23953g) {
            return false;
        }
        String str = dVar.f24759g;
        Object systemService = context.getSystemService("notification");
        systemService.getClass();
        return Build.VERSION.SDK_INT >= 26 && (notificationChannel = ((NotificationManager) systemService).getNotificationChannel(str)) != null && notificationChannel.getImportance() == 4;
    }

    public final void i(Context context, Bundle bundle) {
        context.getClass();
        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 24), 7);
        com.moengage.core.internal.utils.d.v(new androidx.activity.compose.g(this, context, bundle));
    }

    public final void j(Context context, Bundle bundle) {
        com.moengage.core.internal.logger.g.a(this.f24689a.a(), 0, null, null, new i(this, 5), 7);
        bundle.getClass();
        if (bundle.getBoolean("moe_re_notify", false)) {
            return;
        }
        com.moengage.core.internal.utils.d.v(new androidx.compose.foundation.gestures.h(11, this, context, bundle));
    }

    public final void k(Bundle bundle, FragmentActivity fragmentActivity) {
        t tVar = this.f24689a;
        bundle.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 9), 7);
            l.a(tVar).f24717a.b(bundle, fragmentActivity);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 17), 7);
            new com.google.android.material.internal.l(tVar, 10).y(bundle, fragmentActivity);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new i(this, 18), 4);
        }
    }

    public final void l(Context context, com.moengage.pushbase.model.d dVar, boolean z) {
        t tVar = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 12), 7);
        Bundle bundle = (Bundle) dVar.f24754c;
        if (!bundle.getBoolean("moe_re_notify", false)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 13), 7);
            tVar.c().f(new com.moengage.pushbase.activities.d(2, context, this, dVar));
            com.facebook.appevents.ml.g.H(context, tVar, bundle, z);
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 14), 7);
    }

    public final void m(Context context, androidx.appcompat.view.f fVar, com.moengage.pushbase.model.d dVar) {
        t tVar = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new i(this, 1), 7);
        com.moengage.pushbase.model.a aVar = dVar.f24762j;
        String str = aVar.f24732k;
        if (str != null) {
            if (tVar.b.f().b.f23950d || aVar.f24729h) {
                Context context2 = (Context) fVar.f369c;
                com.moengage.pushbase.model.d dVar2 = (com.moengage.pushbase.model.d) fVar.f370d;
                z zVar = new z(context2, dVar2.f24759g);
                zVar.q = dVar2.f24762j.f24732k;
                zVar.r = true;
                int i2 = ((t) fVar.b).b.f().b.f23948a;
                if (i2 != -1) {
                    zVar.C.icon = i2;
                }
                fVar.g0(zVar);
                Notification notificationB = zVar.b();
                notificationB.getClass();
                d0.E(context, notificationB, str);
            }
        }
    }

    public final void n(Context context, com.moengage.pushbase.model.d dVar, boolean z, String str) {
        t tVar = this.f24689a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, dVar, 7), 7);
        com.moengage.pushbase.internal.repository.d dVarC = l.c(context, tVar);
        boolean z2 = ((Bundle) dVar.f24754c).getBoolean("moe_re_notify", false);
        String str2 = (String) dVar.f24753a;
        if (!z2) {
            dVarC.d(((com.moengage.pushbase.model.c) dVar.b).f24755a, str2, dVar.f24762j.f24733l);
        }
        if (z) {
            return;
        }
        ((com.moengage.core.internal.model.database.a) dVarC.f24719a.f370d).f24296a.putString("PREF_LAST_SHOWN_CAMPAIGN_ID", str2);
        if (str != null) {
            androidx.appcompat.view.f fVar = dVarC.f24719a;
            str.getClass();
            ((com.moengage.core.internal.model.database.a) fVar.f370d).f24296a.putString("PREF_LAST_SHOWN_NOTIFICATION_TAG", str);
        }
    }
}

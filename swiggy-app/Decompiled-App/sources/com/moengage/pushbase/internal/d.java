package com.moengage.pushbase.internal;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.exceptions.ConfigurationMismatchError;
import com.moengage.core.exceptions.ModuleMissingError;
import com.moengage.core.internal.model.t;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24681a;

    public d(t tVar, int i2) {
        switch (i2) {
            case 1:
                tVar.getClass();
                this.f24681a = tVar;
                break;
            default:
                this.f24681a = tVar;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static JSONObject a(JSONObject jSONObject) throws JSONException {
        String str;
        Object obj;
        JSONObject jSONObject2;
        String str2;
        int iHashCode;
        Object string;
        JSONObject jSONObject3;
        String string2 = jSONObject.getString("action_tag");
        if (string2 != null && (str = (String) com.moengage.pushbase.internal.repository.a.f24716a.get(string2)) != null) {
            String str3 = "Invalid Payload";
            switch (str.hashCode()) {
                case -1349088399:
                    if (!str.equals(ComposeSessionReplayConstants.Modes.CUSTOM)) {
                        return null;
                    }
                    JSONObject jSONObjectP = com.appsflyer.internal.k.p("name", ComposeSessionReplayConstants.Modes.CUSTOM);
                    jSONObjectP.put("value", jSONObject.getString("custom_payload"));
                    return jSONObjectP;
                case -897610266:
                    if (!str.equals("snooze")) {
                        return null;
                    }
                    JSONObject jSONObjectP2 = com.appsflyer.internal.k.p("name", "snooze");
                    String string3 = jSONObject.getString("value");
                    string3.getClass();
                    jSONObjectP2.put("value", Integer.parseInt(string3));
                    return jSONObjectP2;
                case -717304697:
                    if (!str.equals("remindLater")) {
                        return null;
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("remindAfterHours", jSONObject.optInt("value_today", -1));
                    jSONObject4.put("remindTomorrowAt", jSONObject.optInt("value_tomorrow", -1));
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("name", "remindLater");
                    jSONObject5.put("kvPairs", jSONObject4);
                    return jSONObject5;
                case 3045982:
                    if (!str.equals("call")) {
                        return null;
                    }
                    JSONObject jSONObjectP3 = com.appsflyer.internal.k.p("name", "call");
                    String string4 = jSONObject.getString("value");
                    string4.getClass();
                    jSONObjectP3.put("value", StringsKt.u0(string4).toString());
                    return jSONObjectP3;
                case 3059573:
                    if (!str.equals("copy")) {
                        return null;
                    }
                    JSONObject jSONObjectP4 = com.appsflyer.internal.k.p("name", "copy");
                    jSONObjectP4.put("value", jSONObject.getString("value"));
                    return jSONObjectP4;
                case 109400031:
                    if (!str.equals(FirebaseAnalytics.Event.SHARE)) {
                        return null;
                    }
                    JSONObject jSONObjectP5 = com.appsflyer.internal.k.p("name", FirebaseAnalytics.Event.SHARE);
                    jSONObjectP5.put("value", jSONObject.getString(FirebaseAnalytics.Param.CONTENT));
                    return jSONObjectP5;
                case 110621003:
                    if (!str.equals("track")) {
                        return null;
                    }
                    JSONObject jSONObjectP6 = com.appsflyer.internal.k.p("name", "track");
                    String string5 = jSONObject.getString("action_tag");
                    if (string5 == null) {
                        com.google.gson.internal.c.t("Invalid Payload");
                        return null;
                    }
                    if (string5.equals("m_track")) {
                        obj = LoggingConstants.THREE_DS_EVENT;
                    } else {
                        if (!string5.equals("m_set")) {
                            com.google.gson.internal.c.t("Invalid Payload");
                            return null;
                        }
                        obj = "userAttribute";
                    }
                    jSONObjectP6.put("type", obj);
                    if (obj.equals(LoggingConstants.THREE_DS_EVENT)) {
                        jSONObjectP6.put("value", jSONObject.getString("track"));
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("valueOf", jSONObject.getString("valueOf"));
                        jSONObjectP6.put("kvPairs", jSONObject6);
                        return jSONObjectP6;
                    }
                    if (!obj.equals("userAttribute")) {
                        com.google.gson.internal.c.t("Invalid track type");
                        return null;
                    }
                    jSONObjectP6.put("value", jSONObject.getString("set"));
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("valueOf", jSONObject.getString("value"));
                    jSONObjectP6.put("kvPairs", jSONObject7);
                    return jSONObjectP6;
                case 2102494577:
                    if (str.equals("navigate")) {
                        if (!jSONObject.has("uri")) {
                            if (!jSONObject.has(PaymentConstants.Event.SCREEN)) {
                                str3 = "Invalid Payload";
                                jSONObject2 = null;
                                str2 = null;
                            } else if (jSONObject.has("extras")) {
                                JSONObject jSONObject8 = jSONObject.getJSONObject("extras");
                                jSONObject2 = null;
                                str3 = "Invalid Payload";
                                str2 = (jSONObject8.length() == 1 && jSONObject8.has("gcm_webUrl")) ? "richLanding" : "screenName";
                            } else {
                                str2 = "screenName";
                            }
                            if (str2 != null) {
                                com.google.gson.internal.c.t(str3);
                                return jSONObject2;
                            }
                            iHashCode = str2.hashCode();
                            if (iHashCode != -417556201) {
                                if (iHashCode != 628280070) {
                                    if (iHashCode != 1778710939 && str2.equals("richLanding")) {
                                        string = jSONObject.getJSONObject("extras").getString("gcm_webUrl");
                                    } else {
                                        string = jSONObject2;
                                    }
                                } else if (str2.equals("deepLink")) {
                                    string = jSONObject.getString("uri");
                                } else {
                                    string = jSONObject2;
                                }
                            } else if (str2.equals("screenName")) {
                                string = jSONObject.getString(PaymentConstants.Event.SCREEN);
                            } else {
                                string = jSONObject2;
                            }
                            if (string != null) {
                                com.google.gson.internal.c.t(str3);
                                return jSONObject2;
                            }
                            jSONObject3 = new JSONObject();
                            jSONObject3.put("name", "navigate");
                            jSONObject3.put("type", str2);
                            jSONObject3.put("value", string);
                            if (jSONObject.has("extras") && !"richLanding".equals(str2)) {
                                JSONObject jSONObject9 = jSONObject.getJSONObject("extras");
                                jSONObject9.getClass();
                                jSONObject3.put("kvPairs", jSONObject9);
                            }
                            return jSONObject3;
                        }
                        str2 = "deepLink";
                        jSONObject2 = null;
                        if (str2 != null) {
                            com.google.gson.internal.c.t(str3);
                            return jSONObject2;
                        }
                        iHashCode = str2.hashCode();
                        if (iHashCode != -417556201) {
                            if (iHashCode != 628280070) {
                                if (iHashCode != 1778710939) {
                                    string = jSONObject2;
                                } else {
                                    string = jSONObject.getJSONObject("extras").getString("gcm_webUrl");
                                }
                            } else if (str2.equals("deepLink")) {
                                string = jSONObject2;
                            } else {
                                string = jSONObject.getString("uri");
                            }
                        } else if (str2.equals("screenName")) {
                            string = jSONObject2;
                        } else {
                            string = jSONObject.getString(PaymentConstants.Event.SCREEN);
                        }
                        if (string != null) {
                            com.google.gson.internal.c.t(str3);
                            return jSONObject2;
                        }
                        jSONObject3 = new JSONObject();
                        jSONObject3.put("name", "navigate");
                        jSONObject3.put("type", str2);
                        jSONObject3.put("value", string);
                        if (jSONObject.has("extras")) {
                            JSONObject jSONObject10 = jSONObject.getJSONObject("extras");
                            jSONObject10.getClass();
                            jSONObject3.put("kvPairs", jSONObject10);
                        }
                        return jSONObject3;
                    }
                default:
                    return null;
            }
        }
        return null;
    }

    public static com.moengage.pushbase.model.c b(Bundle bundle) {
        HashMap map;
        bundle.getClass();
        String string = bundle.getString("moe_cid_attr");
        if (!"gcm_silentNotification".equals(bundle.getString("gcm_notificationType")) && string == null) {
            defpackage.e.f("Missing mandatory key moe_cid_attr for non-silent notification");
            return null;
        }
        if (string == null || string.length() == 0) {
            string = "{}";
        }
        JSONObject jSONObject = new JSONObject(string);
        long jOptLong = jSONObject.optLong("sent_epoch_time", -1L);
        if (jSONObject.length() == 0) {
            map = new HashMap();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject.get(next));
                } catch (Throwable th) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.preference.a(12), 4);
                }
            }
            map = linkedHashMap;
        }
        return new com.moengage.pushbase.model.c(jOptLong, map);
    }

    public static com.moengage.pushbase.model.e c(Bundle bundle) {
        String string = bundle.getString("gcm_title", "");
        string.getClass();
        String string2 = bundle.getString("gcm_alert", "");
        string2.getClass();
        String string3 = bundle.getString("gcm_subtext", "");
        string3.getClass();
        return new com.moengage.pushbase.model.e(string, string2, string3, 0);
    }

    public static com.moengage.pushbase.model.e d(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject(bundle.getString("moeFeatures")).getJSONObject("richPush");
        String strOptString = jSONObject.optString(EntityTileTextContainer.TITLE, "");
        strOptString.getClass();
        String strOptString2 = jSONObject.optString(Constants.SessionReplay.OFFLINE_KEY_BODY, "");
        strOptString2.getClass();
        String strOptString3 = jSONObject.optString(in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, "");
        strOptString3.getClass();
        return new com.moengage.pushbase.model.e(strOptString, strOptString2, strOptString3, 0);
    }

    public boolean e(com.moengage.pushbase.model.d dVar) {
        t tVar = this.f24681a;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, dVar, 4), 7);
        String str = (String) dVar.f24753a;
        com.moengage.pushbase.model.e eVar = dVar.f24757e;
        if (StringsKt.T(str) || StringsKt.T(eVar.b) || StringsKt.T(eVar.f24767c)) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 15), 7);
            return false;
        }
        com.moengage.core.internal.initialisation.d dVar2 = tVar.b;
        dVar2.getClass();
        ConfigurationMismatchError configurationMismatchError = new ConfigurationMismatchError("Small icon is required for displaying push notification");
        if (com.google.android.play.core.appupdate.b.f22620c && dVar2.f().b.f23948a == -1) {
            com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(configurationMismatchError, 0));
        }
        if (dVar2.f().b.f23948a != -1) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new a(this, dVar, 5), 7);
            return true;
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushamp.internal.d(this, 16), 7);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0078 A[PHI: r7
  0x0078: PHI (r7v3 android.database.Cursor) = (r7v2 android.database.Cursor), (r7v4 android.database.Cursor) binds: [B:19:0x0093, B:15:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    public boolean f(Context context, final com.moengage.pushbase.model.b bVar) {
        boolean z;
        context.getClass();
        t tVar = this.f24681a;
        final int i2 = 0;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.pushbase.internal.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                com.moengage.pushbase.model.b bVar2 = bVar;
                switch (i3) {
                    case 0:
                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Checking if campaign is shown, campaign-id: ".concat((String) bVar2.f24753a);
                    case 1:
                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign already shown, ignoring. campaign-id: ".concat((String) bVar2.f24753a);
                    default:
                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign is not shown yet, will try to show, campaign-id: ".concat((String) bVar2.f24753a);
                }
            }
        }, 7);
        com.moengage.pushbase.internal.repository.d dVarC = l.c(context, tVar);
        Bundle bundle = (Bundle) bVar.f24754c;
        bundle.getClass();
        if (!bundle.getBoolean("moe_re_notify", false)) {
            String str = (String) bVar.f24753a;
            androidx.appcompat.view.f fVar = dVarC.f24719a;
            final int i3 = 1;
            Cursor cursorB = null;
            try {
                if (!StringsKt.T(str)) {
                    cursorB = ((com.moengage.core.internal.model.database.a) fVar.f370d).b.b("CAMPAIGNLIST", new com.google.android.gms.cloudmessaging.l(new String[]{FirebaseAnalytics.Param.CAMPAIGN_ID}, new androidx.work.impl.model.e(12, "campaign_id =? ", new String[]{str}), null, 0, 60));
                    if (cursorB != null && cursorB.moveToFirst()) {
                        cursorB.close();
                        z = true;
                    } else if (cursorB != null) {
                        cursorB.close();
                    }
                    if (z) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.pushbase.internal.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i4 = i3;
                                com.moengage.pushbase.model.b bVar2 = bVar;
                                switch (i4) {
                                    case 0:
                                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Checking if campaign is shown, campaign-id: ".concat((String) bVar2.f24753a);
                                    case 1:
                                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign already shown, ignoring. campaign-id: ".concat((String) bVar2.f24753a);
                                    default:
                                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign is not shown yet, will try to show, campaign-id: ".concat((String) bVar2.f24753a);
                                }
                            }
                        }, 7);
                        return true;
                    }
                }
            } catch (Throwable th) {
                try {
                    com.moengage.core.internal.logger.g.a(((t) fVar.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 14), 4);
                    if (cursorB != null) {
                        cursorB.close();
                    }
                } catch (Throwable th2) {
                    if (cursorB != null) {
                        cursorB.close();
                    }
                    throw th2;
                }
            }
            z = false;
            if (z) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new Function0(this) { // from class: com.moengage.pushbase.internal.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        com.moengage.pushbase.model.b bVar2 = bVar;
                        switch (i4) {
                            case 0:
                                return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Checking if campaign is shown, campaign-id: ".concat((String) bVar2.f24753a);
                            case 1:
                                return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign already shown, ignoring. campaign-id: ".concat((String) bVar2.f24753a);
                            default:
                                return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign is not shown yet, will try to show, campaign-id: ".concat((String) bVar2.f24753a);
                        }
                    }
                }, 7);
                return true;
            }
        }
        com.moengage.core.internal.logger.g gVarA = tVar.a();
        final int i4 = 2;
        com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, new Function0(this) { // from class: com.moengage.pushbase.internal.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                com.moengage.pushbase.model.b bVar2 = bVar;
                switch (i5) {
                    case 0:
                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Checking if campaign is shown, campaign-id: ".concat((String) bVar2.f24753a);
                    case 1:
                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign already shown, ignoring. campaign-id: ".concat((String) bVar2.f24753a);
                    default:
                        return "PushBase_9.5.0_ConditionValidator isCampaignAlreadyShown() : Campaign is not shown yet, will try to show, campaign-id: ".concat((String) bVar2.f24753a);
                }
            }
        }, 7);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public boolean g(Context context, com.moengage.pushbase.model.d dVar) {
        boolean z;
        RichNotificationHandlerImpl richNotificationHandlerImpl;
        context.getClass();
        boolean z2 = dVar.f24762j.f24725d;
        t tVar = this.f24681a;
        if (!z2 || (richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a) == null) {
            z = false;
        } else {
            if (richNotificationHandlerImpl != null ? richNotificationHandlerImpl.isTemplateSupported(context, dVar, tVar) : false) {
                z = true;
            } else {
                z = false;
            }
        }
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.q(this, z, 1), 7);
        ModuleMissingError moduleMissingError = new ModuleMissingError("Rich Notification module is missing which is required to display the push template");
        a aVar = new a(dVar, 3);
        if (com.google.android.play.core.appupdate.b.f22620c && !((Boolean) aVar.invoke()).booleanValue()) {
            com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(moduleMissingError, 0));
        }
        return z;
    }

    public boolean h(com.moengage.pushbase.internal.model.c cVar) {
        boolean z = cVar.f24697a || cVar.b;
        com.moengage.core.internal.logger.g.a(this.f24681a.a(), 0, null, null, new com.moengage.core.internal.data.reports.q(this, z, 2), 7);
        return z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public com.moengage.pushbase.model.d i(android.os.Bundle r39) {
        /*
            Method dump skipped, instruction units count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moengage.pushbase.internal.d.i(android.os.Bundle):com.moengage.pushbase.model.d");
    }
}

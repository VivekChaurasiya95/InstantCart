package in.swiggy.android.pushnotification;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.core.app.a1;
import com.google.android.gms.common.api.internal.e0;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyFCMListenerService;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.addresskit.models.IacPnPayload;
import in.swiggy.android.addresskit.models.NudgeActions;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsFeature.notification.ScreenStatus;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.notificationkit.chatnotification.processor.ChatNotificationProcessor$smartChoicesPNData$choiceListType$1;
import in.swiggy.android.notificationkit.processors.CashbackPushNotificationProcessor$getCashbackCTADetails$ctaListType$1;
import in.swiggy.android.notificationkit.processors.b;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$DismissSource;
import in.swiggy.android.notificationkit.pushnotification.g;
import in.swiggy.android.notificationkit.utils.e;
import in.swiggy.android.nudgeFramework.d;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.oldapi.models.autopay.AutoPayCTADetails;
import in.swiggy.android.tejas.oldapi.models.cashback.CashbackCTADetails;
import in.swiggy.android.tejas.oldapi.models.usercomms.ChatNotificationSmartChoices;
import in.swiggy.android.utils.h;
import io.ktor.client.plugins.api.c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.k;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.r;
import okio.b0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final boolean a(Map map) {
        CharSequence charSequence = (CharSequence) map.get("pushFrom");
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        return "kabootar".equalsIgnoreCase((String) map.get("pushFrom"));
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0455  */
    /* JADX WARN: Code duplicated, block: B:176:0x0466  */
    /* JADX WARN: Code duplicated, block: B:178:0x046c  */
    /* JADX WARN: Code duplicated, block: B:248:0x062f A[PHI: r0 r1 r5 r8 r11 r17 r18 r21 r22 r23 r24 r48
  0x062f: PHI (r0v51 java.lang.String) = (r0v16 java.lang.String), (r0v58 java.lang.String) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r1v17 in.swiggy.android.analytics.interfaces.a) = (r1v11 in.swiggy.android.analytics.interfaces.a), (r1v21 in.swiggy.android.analytics.interfaces.a) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r5v18 java.lang.String) = (r5v3 java.lang.String), (r5v20 java.lang.String) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r8v14 android.content.SharedPreferences) = (r8v3 android.content.SharedPreferences), (r8v16 android.content.SharedPreferences) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r11v7 java.lang.Object) = (r11v5 java.lang.Object), (r11v8 java.lang.Object) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r17v3 java.lang.String) = (r17v1 java.lang.String), (r17v5 java.lang.String) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r18v3 java.lang.String) = (r18v1 java.lang.String), (r18v4 java.lang.String) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r21v6 java.lang.String) = (r21v0 java.lang.String), (r21v10 java.lang.String) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r22v4 int) = (r22v1 int), (r22v5 int) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r23v3 android.content.Intent) = (r23v0 android.content.Intent), (r23v6 android.content.Intent) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r24v8 java.lang.Object) = (r24v2 java.lang.Object), (r24v9 java.lang.Object) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]
  0x062f: PHI (r48v3 java.lang.String) = (r48v1 java.lang.String), (r48v5 java.lang.String) binds: [B:259:0x064e, B:247:0x062d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:254:0x0644  */
    /* JADX WARN: Code duplicated, block: B:258:0x064d  */
    /* JADX WARN: Code duplicated, block: B:260:0x0650  */
    /* JADX WARN: Code duplicated, block: B:262:0x0659  */
    /* JADX WARN: Code duplicated, block: B:265:0x0664  */
    /* JADX WARN: Code duplicated, block: B:268:0x0675  */
    /* JADX WARN: Code duplicated, block: B:269:0x0685  */
    /* JADX WARN: Code duplicated, block: B:271:0x068e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:272:0x0690  */
    /* JADX WARN: Code duplicated, block: B:277:0x06af A[LOOP:5: B:275:0x06a9->B:277:0x06af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:280:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:281:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:283:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:285:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:287:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:288:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:289:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:293:0x0708  */
    /* JADX WARN: Code duplicated, block: B:295:0x0712  */
    /* JADX WARN: Code duplicated, block: B:296:0x0715  */
    /* JADX WARN: Code duplicated, block: B:298:0x0725  */
    /* JADX WARN: Code duplicated, block: B:303:0x0741  */
    /* JADX WARN: Code duplicated, block: B:305:0x0749  */
    /* JADX WARN: Code duplicated, block: B:306:0x074c  */
    /* JADX WARN: Code duplicated, block: B:310:0x0778  */
    /* JADX WARN: Code duplicated, block: B:313:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:316:0x07de  */
    /* JADX WARN: Code duplicated, block: B:318:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:323:0x0802  */
    /* JADX WARN: Code duplicated, block: B:327:0x0810  */
    /* JADX WARN: Code duplicated, block: B:329:0x0816  */
    /* JADX WARN: Code duplicated, block: B:331:0x0824 A[PHI: r28
  0x0824: PHI (r28v8 boolean) = (r28v6 boolean), (r28v9 boolean) binds: [B:330:0x0822, B:326:0x080d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:332:0x0829  */
    /* JADX WARN: Code duplicated, block: B:336:0x083e A[LOOP:7: B:334:0x0838->B:336:0x083e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:339:0x0898  */
    /* JADX WARN: Code duplicated, block: B:340:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:343:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:347:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:348:0x08d4 A[Catch: Exception -> 0x090c, TryCatch #2 {Exception -> 0x090c, blocks: (B:345:0x08cc, B:348:0x08d4, B:350:0x08f5), top: B:428:0x08cc }] */
    /* JADX WARN: Code duplicated, block: B:350:0x08f5 A[Catch: Exception -> 0x090c, TRY_LEAVE, TryCatch #2 {Exception -> 0x090c, blocks: (B:345:0x08cc, B:348:0x08d4, B:350:0x08f5), top: B:428:0x08cc }] */
    /* JADX WARN: Code duplicated, block: B:364:0x0945  */
    /* JADX WARN: Code duplicated, block: B:367:0x094a  */
    /* JADX WARN: Code duplicated, block: B:368:0x094d  */
    /* JADX WARN: Code duplicated, block: B:371:0x0961  */
    /* JADX WARN: Code duplicated, block: B:372:0x0970  */
    /* JADX WARN: Code duplicated, block: B:373:0x0977  */
    /* JADX WARN: Code duplicated, block: B:376:0x098a  */
    /* JADX WARN: Code duplicated, block: B:379:0x0995  */
    /* JADX WARN: Code duplicated, block: B:383:0x099e  */
    /* JADX WARN: Code duplicated, block: B:385:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:470:0x07f2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:348:0x08d4, please report this as an issue */
    public static final void b(SwiggyFCMListenerService swiggyFCMListenerService, Map map, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences, c cVar, in.swiggy.android.commonsFeature.notification.c cVar2, in.swiggy.android.notificationkit.chatnotification.utils.a aVar2, d dVar) {
        int iFloorMod;
        SwiggyFCMListenerService swiggyFCMListenerService2;
        String str;
        String str2;
        String str3;
        String strJ;
        String str4;
        String str5;
        int i2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Bundle bundle;
        CharSequence charSequence;
        String str11;
        Intent intent;
        String str12;
        String str13;
        Object obj;
        SharedPreferences sharedPreferences2;
        Object obj2;
        in.swiggy.android.analytics.interfaces.a aVar3;
        CharSequence charSequence2;
        boolean z;
        String str14;
        String str15;
        String str16;
        String str17;
        int i3;
        String str18;
        boolean z2;
        String str19;
        String str20;
        Intent intent2;
        boolean z3;
        boolean z4;
        String str21;
        CharSequence charSequence3;
        boolean z5;
        List<String> listJ;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Bundle bundle2;
        in.swiggy.android.notificationkit.models.a aVar4;
        String str22;
        Boolean boolValueOf;
        String str23;
        String str24;
        Bundle bundle3;
        String str25;
        String name;
        String str26;
        Set<String> stringSet;
        CharSequence charSequence4;
        String str27;
        CashbackCTADetails cashbackCTADetails;
        String str28;
        AutoPayCTADetails autoPayCTADetails;
        Iterable iterable;
        String str29;
        String string;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        Object failure;
        IacPnPayload iacPnPayload;
        Bundle bundle4;
        ChatNotificationSmartChoices chatNotificationSmartChoices;
        String str30;
        String str31;
        String strOptString5;
        String string2;
        Long lS0;
        String str32;
        String string3;
        Long lS1;
        aVar.getClass();
        sharedPreferences.getClass();
        cVar2.getClass();
        aVar2.getClass();
        if (a(map)) {
            if (c(map) && cVar2.f32077a == ScreenStatus.ACTIVE) {
                return;
            }
            if ("live-notification".equalsIgnoreCase((String) map.get("type")) && (str32 = (String) map.get("action")) != null && "cancel".equalsIgnoreCase(str32)) {
                Context context = swiggyFCMListenerService;
                String str33 = (String) map.get("notification_id");
                if ((str33 != null ? StringsKt.s0(10, str33) : null) == null) {
                    return;
                }
                e eVar = e.f60449a;
                String str34 = (String) map.get("notification_id");
                int iFloorMod2 = (str34 == null || (string3 = StringsKt.u0(str34).toString()) == null || (lS1 = StringsKt.s0(10, string3)) == null) ? 131 : ((int) Math.floorMod(lS1.longValue(), 2147482647L)) + 1000;
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                String str35 = (String) map.get("category");
                String str36 = str35 == null ? "live-notification" : str35;
                String str37 = (String) map.get("channel_id");
                com.bumptech.glide.d.H(applicationContext, new g(str36, str37 == null ? "" : str37, iFloorMod2, LiveUpdateTracker$DismissSource.BACKEND, (String) map.get("widgetVariant")));
                Context applicationContext2 = context.getApplicationContext();
                if (applicationContext2 != null) {
                    context = applicationContext2;
                }
                try {
                    new a1(context).b.cancel(null, iFloorMod2);
                    return;
                } catch (Exception e2) {
                    w.l("LiveUpdateMgr", e2);
                    return;
                } finally {
                    eVar.d(context, iFloorMod2);
                }
            }
            String str38 = (String) map.get("landingActivity");
            if (str38 != null && str38.equals("s2s_upi") && h.b(swiggyFCMListenerService.getApplicationContext()).b) {
                return;
            }
            String string4 = (String) map.get(EntityTileTextContainer.TITLE);
            String string5 = (String) map.get(Constants.SessionReplay.OFFLINE_KEY_BODY);
            String str39 = (String) map.get("imageId");
            String str40 = (String) map.get("category");
            String str41 = (String) map.get("sound");
            if ("live-notification".equalsIgnoreCase((String) map.get("type"))) {
                String str42 = (String) map.get("notification_id");
                iFloorMod = (str42 == null || (string2 = StringsKt.u0(str42).toString()) == null || (lS0 = StringsKt.s0(10, string2)) == null) ? 131 : ((int) Math.floorMod(lS0.longValue(), 2147482647L)) + 1000;
            } else {
                iFloorMod = 131;
            }
            String str43 = (String) map.get("conversationId");
            if (str39 == null || str39.length() == 0) {
                swiggyFCMListenerService2 = swiggyFCMListenerService;
                str = str43;
                str2 = EntityTileTextContainer.TITLE;
                str3 = Constants.SessionReplay.OFFLINE_KEY_BODY;
                strJ = str39;
                str4 = "category";
            } else {
                str3 = Constants.SessionReplay.OFFLINE_KEY_BODY;
                str = str43;
                str2 = EntityTileTextContainer.TITLE;
                str4 = "category";
                strJ = in.swiggy.android.commons.utils.imageutil.g.j(swiggyFCMListenerService, str39, 0, 0, false, false, true, null, false, false, 1856);
                swiggyFCMListenerService2 = swiggyFCMListenerService;
            }
            String str44 = strJ;
            Intent intent3 = new Intent(swiggyFCMListenerService2, (Class<?>) DeepLinkActivity.class);
            if (Intrinsics.e(map.get(str4), "chat-with-direct-reply")) {
                List<String> listJ2 = a0.j(EntityTileTextContainer.TITLE, Constants.SessionReplay.OFFLINE_KEY_BODY, "landingActivity", "conversationId", "conversationType", "messageId", "sound", "metaInfo", "category");
                listJ2.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (String str45 : listJ2) {
                    CharSequence charSequence5 = (CharSequence) linkedHashMap3.get(str45);
                    if (charSequence5 == null || charSequence5.length() == 0) {
                        linkedHashMap3.put(str45, map.get(str45));
                    }
                }
                try {
                    Type type = new ChatNotificationProcessor$smartChoicesPNData$choiceListType$1().getType();
                    String str46 = (String) map.get("choices");
                    chatNotificationSmartChoices = str46 == null ? null : new ChatNotificationSmartChoices((List) m.t().b(str46, type));
                } catch (Exception e3) {
                    w.l("ChatNotificationProcessor", e3);
                }
                aVar2.f60330g = chatNotificationSmartChoices;
                String str47 = (String) map.get(str2);
                if (str47 == null) {
                    str47 = "";
                }
                String str48 = (String) map.get(str3);
                if (str48 == null) {
                    str48 = str;
                }
                String str49 = (String) map.get("conversationId");
                if (str49 != null) {
                    aVar2.g(str48, str47, str49, true);
                }
                String str50 = (String) map.get("metaInfo");
                if (str50 == null || str50.length() == 0) {
                    str30 = str;
                    str31 = str30;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(str50);
                        strOptString5 = jSONObject.optString("messageId");
                        strOptString5.getClass();
                        try {
                            String strOptString6 = jSONObject.optString("id");
                            strOptString6.getClass();
                            try {
                                aVar2.f60328e = strOptString6;
                                aVar2.f60329f = strOptString5;
                                str31 = strOptString6;
                                str30 = strOptString5;
                            } catch (Exception e4) {
                                e = e4;
                                String str51 = strOptString6;
                                w.l("ChatNotificationProcessor", e);
                                str30 = strOptString5;
                                str31 = str51;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        strOptString5 = str51;
                    }
                }
                aVar.a(aVar.f(9999, "notification", "impression-decx-chat-pn", str30, str31));
                Bundle bundle5 = new Bundle();
                for (Map.Entry entry : linkedHashMap3.entrySet()) {
                    bundle5.putString((String) entry.getKey(), (String) entry.getValue());
                }
                aVar2.f60332i = bundle5;
                if (str != null) {
                    aVar2.f(str, true);
                    return;
                }
                return;
            }
            String str52 = str3;
            if (Intrinsics.e(map.get(str4), "smart-nudges-iac-event-pn")) {
                List<String> listJ3 = a0.j("imageId", str2, str52, r1, str4);
                listJ3.getClass();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (String str53 : listJ3) {
                    CharSequence charSequence6 = (CharSequence) linkedHashMap4.get(str53);
                    if (charSequence6 == null || charSequence6.length() == 0) {
                        linkedHashMap4.put(str53, map.get(str53));
                    }
                }
                String str54 = (String) map.get("target_address_id");
                if (str54 == null) {
                    iacPnPayload = null;
                } else {
                    String str55 = (String) map.get("trigger_name");
                    String str56 = str55 == null ? str51 : str55;
                    String str57 = (String) map.get("landingActivity");
                    if (str57 == null) {
                        str57 = str51;
                    }
                    in.swiggy.android.addresskit.models.c cVar3 = new in.swiggy.android.addresskit.models.c(str56, str54, str57);
                    r rVar = t.f32023a;
                    aVar.a(aVar.f(9999, "notification", "push_notification_received", str54, rVar.d(b0.f(rVar.b, q.c(in.swiggy.android.addresskit.models.c.class)), cVar3)));
                    try {
                        k kVar = Result.b;
                        String str58 = (String) map.get("nudge_actions");
                        if (str58 == null) {
                            str58 = APIConstants.AUTHENTICATION_INFO_VALUE;
                        }
                        e0 e0Var = rVar.b;
                        kotlin.reflect.m mVar = KTypeProjection.f87500c;
                        kotlin.jvm.internal.a0 a0VarC = q.c(NudgeActions.class);
                        mVar.getClass();
                        failure = (List) rVar.b(str58, b0.f(e0Var, q.d(List.class, kotlin.reflect.m.a(a0VarC))));
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure = new Result.Failure(th);
                    }
                    Object obj3 = EmptyList.f87280a;
                    if (failure instanceof Result.Failure) {
                        failure = obj3;
                    }
                    iacPnPayload = new IacPnPayload(str54, (List) failure, str56);
                }
                if (iacPnPayload == null) {
                    bundle4 = null;
                } else {
                    bundle4 = new Bundle();
                    for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                        bundle4.putString((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    bundle4.putParcelable("iac_address_edit_payload", iacPnPayload);
                    if (dVar != null) {
                        dVar.c();
                    }
                }
                if (bundle4 != null) {
                    intent3.putExtras(bundle4);
                    cVar.c0(string4, string5, intent3, str44, str40, iFloorMod, str41);
                    return;
                }
                return;
            }
            String str59 = (String) map.get("metaInfo");
            int iOptInt = 0;
            if (str59 == null || str59.length() == 0) {
                str5 = str51;
                i2 = 0;
                str6 = str5;
                str7 = str6;
                str8 = str7;
                str9 = str8;
                str10 = str9;
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(str59);
                    if (x.q(jSONObject2.optString("silentNotification"), "true", true)) {
                        return;
                    }
                    str5 = str51;
                    try {
                        strOptString2 = jSONObject2.optString(EntityTileTextContainer.EVENT_NAME, str5);
                        strOptString2.getClass();
                        try {
                            strOptString3 = jSONObject2.optString("messageId", str5);
                            strOptString3.getClass();
                            try {
                                iOptInt = jSONObject2.optInt("orderId", 0);
                                try {
                                    strOptString = jSONObject2.optString("id", str5);
                                    strOptString.getClass();
                                    try {
                                        strOptString4 = jSONObject2.optString("order_id", str5);
                                        strOptString4.getClass();
                                        try {
                                            String strOptString7 = jSONObject2.optString(AnalyticsAttribute.USER_ID_ATTRIBUTE, str5);
                                            strOptString7.getClass();
                                            i2 = iOptInt;
                                            str10 = strOptString2;
                                            str8 = strOptString3;
                                            str9 = strOptString;
                                            str7 = strOptString7;
                                            str6 = strOptString4;
                                        } catch (Exception e7) {
                                            e = e7;
                                            w.l("KabootarPushNotificationHandler", e);
                                            i2 = iOptInt;
                                            str6 = strOptString4;
                                            str10 = strOptString2;
                                            str8 = strOptString3;
                                            str9 = strOptString;
                                            str7 = str5;
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        strOptString4 = str5;
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    strOptString = str5;
                                    strOptString4 = strOptString;
                                    w.l("KabootarPushNotificationHandler", e);
                                    i2 = iOptInt;
                                    str6 = strOptString4;
                                    str10 = strOptString2;
                                    str8 = strOptString3;
                                    str9 = strOptString;
                                    str7 = str5;
                                    bundle = new Bundle();
                                    bundle.putString("launchSource", "pn");
                                    bundle.putBoolean("from_notification", true);
                                    bundle.putString("messageId", str8);
                                    bundle.putInt("orderId", i2);
                                    bundle.putString("order_id", str6);
                                    if (c(map)) {
                                        bundle.putBoolean("track_order_status_pn", true);
                                    }
                                    charSequence = (CharSequence) map.get("conversationId");
                                    if (charSequence != null) {
                                        str11 = str7;
                                        intent = intent3;
                                        str12 = "order_id";
                                        str13 = "-";
                                        obj = "orderId";
                                        sharedPreferences2 = sharedPreferences;
                                        obj2 = "notificationType";
                                        aVar3 = aVar;
                                        charSequence2 = (CharSequence) map.get(obj2);
                                        if (charSequence2 != null) {
                                            z = true;
                                        } else {
                                            z = true;
                                        }
                                        if (z) {
                                            str17 = str8;
                                        } else {
                                            str14 = (String) map.get(obj2);
                                            if (str14 == null) {
                                                str14 = str5;
                                            }
                                            str15 = (String) map.get("triggerId");
                                            if (str15 == null) {
                                                str15 = str5;
                                            }
                                            str16 = (String) map.get("orderJobId");
                                            if (str14.equals("NPS")) {
                                                str17 = str8;
                                                aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                                            } else {
                                                str17 = str8;
                                                if (str14.equals("NI")) {
                                                    if (str16 == null) {
                                                        str16 = str13;
                                                    }
                                                    aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                                                }
                                            }
                                        }
                                    } else {
                                        str11 = str7;
                                        intent = intent3;
                                        str12 = "order_id";
                                        str13 = "-";
                                        obj = "orderId";
                                        sharedPreferences2 = sharedPreferences;
                                        obj2 = "notificationType";
                                        aVar3 = aVar;
                                        charSequence2 = (CharSequence) map.get(obj2);
                                        if (charSequence2 != null) {
                                            z = true;
                                        } else {
                                            z = true;
                                        }
                                        if (z) {
                                            str14 = (String) map.get(obj2);
                                            if (str14 == null) {
                                                str14 = str5;
                                            }
                                            str15 = (String) map.get("triggerId");
                                            if (str15 == null) {
                                                str15 = str5;
                                            }
                                            str16 = (String) map.get("orderJobId");
                                            if (str14.equals("NPS")) {
                                                str17 = str8;
                                                aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                                            } else {
                                                str17 = str8;
                                                if (str14.equals("NI")) {
                                                    if (str16 == null) {
                                                        str16 = str13;
                                                    }
                                                    aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                                                }
                                            }
                                        } else {
                                            str17 = str8;
                                        }
                                    }
                                    i3 = iFloorMod;
                                    str18 = string5;
                                    for (Map.Entry entry3 : map.entrySet()) {
                                        bundle.putString((String) entry3.getKey(), (String) entry3.getValue());
                                    }
                                    if (str10.length() > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        if (Intrinsics.e(map.get(str4), "order-status-update")) {
                                            string = bundle.getString(str12);
                                            if (string == null) {
                                                str29 = str5;
                                            } else {
                                                str29 = string;
                                            }
                                        } else {
                                            str29 = str17;
                                        }
                                        aVar3.a(aVar3.f(9999, "notification", str10, str29, str9));
                                    }
                                    Type type2 = in.swiggy.android.notificationkit.processors.a.f60401a;
                                    if (Intrinsics.e(map.get(str4), "pay-on-delivery")) {
                                        str28 = (String) map.get("cta_list");
                                        if (str28 == null) {
                                            autoPayCTADetails = null;
                                        } else {
                                            iterable = (List) m.t().b(str28, in.swiggy.android.notificationkit.processors.a.f60401a);
                                            if (iterable == null) {
                                                iterable = EmptyList.f87280a;
                                            }
                                            autoPayCTADetails = new AutoPayCTADetails(CollectionsKt.S(iterable));
                                        }
                                        bundle.putParcelable("autopayData", autoPayCTADetails);
                                    }
                                    if (Intrinsics.e(map.get(str4), ImItemTransformer.CBCC_CASHBACK)) {
                                        str27 = (String) map.get("cta_list");
                                        if (str27 == null) {
                                            cashbackCTADetails = null;
                                        } else {
                                            Object objB = m.t().b(str27, new CashbackPushNotificationProcessor$getCashbackCTADetails$ctaListType$1().getType());
                                            objB.getClass();
                                            cashbackCTADetails = new CashbackCTADetails((List) objB);
                                        }
                                        bundle.putParcelable("cashbackData", cashbackCTADetails);
                                    }
                                    if (Intrinsics.e(map.get(str4), "delivery-instruction-editaddress-pn")) {
                                        bundle.putString("address", String.valueOf((Address) m.u().a((String) map.get("address"), Address.class)));
                                        bundle.putString("source", "deeplink");
                                    }
                                    if (Intrinsics.e(map.get(obj2), "RATING_RESOLUTION")) {
                                        listJ = a0.j("rest_id", EntityTileTextContainer.RX_NAME, "restaurantImage", "orderId", "croutonBody", "deeplink_url", "isGratified", "user_id", "notificationType");
                                        linkedHashMap = new LinkedHashMap(map);
                                        linkedHashMap.put("user_id", str11);
                                        listJ.getClass();
                                        linkedHashMap2 = new LinkedHashMap();
                                        for (String str60 : listJ) {
                                            charSequence4 = (CharSequence) linkedHashMap2.get(str60);
                                            if (charSequence4 != null) {
                                            }
                                            linkedHashMap2.put(str60, linkedHashMap.get(str60));
                                        }
                                        if (linkedHashMap2.containsKey("restaurantImage")) {
                                            if (linkedHashMap2.containsKey("restaurantImage")) {
                                                z4 = true;
                                            } else {
                                                z4 = true;
                                                if (linkedHashMap2.size() < listJ.size() - 1) {
                                                    bundle3 = null;
                                                    z3 = false;
                                                }
                                            }
                                            bundle2 = new Bundle();
                                            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                                                bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                                            }
                                            String str61 = (String) linkedHashMap.get("rest_id");
                                            String str62 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                                            String str63 = (String) linkedHashMap.get("restaurantImage");
                                            String str64 = (String) linkedHashMap.get(obj);
                                            String str65 = (String) linkedHashMap.get("croutonBody");
                                            String str66 = (String) linkedHashMap.get("deeplink_url");
                                            str22 = (String) linkedHashMap.get("isGratified");
                                            if (str22 != null) {
                                                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            aVar4 = new in.swiggy.android.notificationkit.models.a(str61, str62, str63, str64, str65, str66, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                                            if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                                                try {
                                                    if (str25.length() != 0) {
                                                        str26 = "bad_food_order_data_" + str25;
                                                        com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                                        stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                                        if (stringSet != null) {
                                                            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(stringSet);
                                                            linkedHashSetH0.add(str26);
                                                            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                                                            editorEdit.getClass();
                                                            editorEdit.putStringSet("bad_food_order_data_list", linkedHashSetH0);
                                                            editorEdit.apply();
                                                        }
                                                    }
                                                    z3 = false;
                                                } catch (Exception e10) {
                                                    if (b.class.isAnonymousClass()) {
                                                        z3 = false;
                                                        name = b.class.getName();
                                                        if (name.length() > 23) {
                                                            name = name.substring(name.length() - 23, name.length());
                                                        }
                                                    } else {
                                                        name = b.class.getSimpleName();
                                                        z3 = false;
                                                        if (name.length() > 23) {
                                                            name = name.substring(0, 23);
                                                        }
                                                    }
                                                    w.l(name, e10);
                                                }
                                            } else {
                                                z3 = false;
                                            }
                                            str23 = aVar4.f60376j;
                                            if (str23 == null) {
                                                str24 = str13;
                                            } else {
                                                str24 = str23;
                                            }
                                            aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                                            bundle3 = bundle2;
                                        } else {
                                            if (linkedHashMap2.containsKey("restaurantImage")) {
                                                z4 = true;
                                                if (linkedHashMap2.size() < listJ.size() - 1) {
                                                    bundle3 = null;
                                                    z3 = false;
                                                }
                                            } else {
                                                z4 = true;
                                            }
                                            bundle2 = new Bundle();
                                            while (r0.hasNext()) {
                                                bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                                            }
                                            String str67 = (String) linkedHashMap.get("rest_id");
                                            String str68 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                                            String str69 = (String) linkedHashMap.get("restaurantImage");
                                            String str610 = (String) linkedHashMap.get(obj);
                                            String str611 = (String) linkedHashMap.get("croutonBody");
                                            String str612 = (String) linkedHashMap.get("deeplink_url");
                                            str22 = (String) linkedHashMap.get("isGratified");
                                            if (str22 != null) {
                                                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            aVar4 = new in.swiggy.android.notificationkit.models.a(str67, str68, str69, str610, str611, str612, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                                            if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                                                z3 = false;
                                            } else {
                                                if (str25.length() != 0) {
                                                    str26 = "bad_food_order_data_" + str25;
                                                    com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                                    stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                                    if (stringSet != null) {
                                                        LinkedHashSet linkedHashSetH1 = CollectionsKt.H0(stringSet);
                                                        linkedHashSetH1.add(str26);
                                                        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                                                        editorEdit2.getClass();
                                                        editorEdit2.putStringSet("bad_food_order_data_list", linkedHashSetH1);
                                                        editorEdit2.apply();
                                                    }
                                                }
                                                z3 = false;
                                            }
                                            str23 = aVar4.f60376j;
                                            if (str23 == null) {
                                                str24 = str13;
                                            } else {
                                                str24 = str23;
                                            }
                                            aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                                            bundle3 = bundle2;
                                        }
                                        if (bundle3 != null) {
                                            intent2 = intent;
                                            intent2.putExtras(bundle3);
                                            str19 = string4;
                                            str20 = str44;
                                            cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                                        } else {
                                            str19 = string4;
                                            str20 = str44;
                                            intent2 = intent;
                                        }
                                    } else {
                                        str19 = string4;
                                        str20 = str44;
                                        intent2 = intent;
                                        z3 = false;
                                        z4 = true;
                                    }
                                    str21 = (String) map.get("toolTipData");
                                    if (str21 != null) {
                                        bundle.putString("toolTipData", str21);
                                    }
                                    charSequence3 = (CharSequence) map.get("deeplink_url");
                                    if (charSequence3 != null) {
                                        z5 = z4;
                                    } else {
                                        z5 = z4;
                                    }
                                    if (!z5) {
                                        intent2.setData(Uri.parse((String) map.get("deeplink_url")));
                                    }
                                    intent2.putExtras(bundle);
                                    cVar.c0(str19, str18, intent2, str20, str40, i3, str41);
                                }
                            } catch (Exception e11) {
                                e = e11;
                                iOptInt = 0;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            strOptString = str5;
                            strOptString3 = strOptString;
                            strOptString4 = strOptString3;
                            w.l("KabootarPushNotificationHandler", e);
                            i2 = iOptInt;
                            str6 = strOptString4;
                            str10 = strOptString2;
                            str8 = strOptString3;
                            str9 = strOptString;
                            str7 = str5;
                            bundle = new Bundle();
                            bundle.putString("launchSource", "pn");
                            bundle.putBoolean("from_notification", true);
                            bundle.putString("messageId", str8);
                            bundle.putInt("orderId", i2);
                            bundle.putString("order_id", str6);
                            if (c(map)) {
                                bundle.putBoolean("track_order_status_pn", true);
                            }
                            charSequence = (CharSequence) map.get("conversationId");
                            if (charSequence != null) {
                                str11 = str7;
                                intent = intent3;
                                str12 = "order_id";
                                str13 = "-";
                                obj = "orderId";
                                sharedPreferences2 = sharedPreferences;
                                obj2 = "notificationType";
                                aVar3 = aVar;
                                charSequence2 = (CharSequence) map.get(obj2);
                                if (charSequence2 != null) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    str14 = (String) map.get(obj2);
                                    if (str14 == null) {
                                        str14 = str5;
                                    }
                                    str15 = (String) map.get("triggerId");
                                    if (str15 == null) {
                                        str15 = str5;
                                    }
                                    str16 = (String) map.get("orderJobId");
                                    if (str14.equals("NPS")) {
                                        str17 = str8;
                                        aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                                    } else {
                                        str17 = str8;
                                        if (str14.equals("NI")) {
                                            if (str16 == null) {
                                                str16 = str13;
                                            }
                                            aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                                        }
                                    }
                                } else {
                                    str17 = str8;
                                }
                            } else {
                                str11 = str7;
                                intent = intent3;
                                str12 = "order_id";
                                str13 = "-";
                                obj = "orderId";
                                sharedPreferences2 = sharedPreferences;
                                obj2 = "notificationType";
                                aVar3 = aVar;
                                charSequence2 = (CharSequence) map.get(obj2);
                                if (charSequence2 != null) {
                                    z = true;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    str14 = (String) map.get(obj2);
                                    if (str14 == null) {
                                        str14 = str5;
                                    }
                                    str15 = (String) map.get("triggerId");
                                    if (str15 == null) {
                                        str15 = str5;
                                    }
                                    str16 = (String) map.get("orderJobId");
                                    if (str14.equals("NPS")) {
                                        str17 = str8;
                                        aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                                    } else {
                                        str17 = str8;
                                        if (str14.equals("NI")) {
                                            if (str16 == null) {
                                                str16 = str13;
                                            }
                                            aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                                        }
                                    }
                                } else {
                                    str17 = str8;
                                }
                            }
                            i3 = iFloorMod;
                            str18 = string5;
                            while (r2.hasNext()) {
                                bundle.putString((String) entry3.getKey(), (String) entry3.getValue());
                            }
                            if (str10.length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                if (Intrinsics.e(map.get(str4), "order-status-update")) {
                                    string = bundle.getString(str12);
                                    if (string == null) {
                                        str29 = str5;
                                    } else {
                                        str29 = string;
                                    }
                                } else {
                                    str29 = str17;
                                }
                                aVar3.a(aVar3.f(9999, "notification", str10, str29, str9));
                            }
                            Type type3 = in.swiggy.android.notificationkit.processors.a.f60401a;
                            if (Intrinsics.e(map.get(str4), "pay-on-delivery")) {
                                str28 = (String) map.get("cta_list");
                                if (str28 == null) {
                                    autoPayCTADetails = null;
                                } else {
                                    iterable = (List) m.t().b(str28, in.swiggy.android.notificationkit.processors.a.f60401a);
                                    if (iterable == null) {
                                        iterable = EmptyList.f87280a;
                                    }
                                    autoPayCTADetails = new AutoPayCTADetails(CollectionsKt.S(iterable));
                                }
                                bundle.putParcelable("autopayData", autoPayCTADetails);
                            }
                            if (Intrinsics.e(map.get(str4), ImItemTransformer.CBCC_CASHBACK)) {
                                str27 = (String) map.get("cta_list");
                                if (str27 == null) {
                                    cashbackCTADetails = null;
                                } else {
                                    Object objB2 = m.t().b(str27, new CashbackPushNotificationProcessor$getCashbackCTADetails$ctaListType$1().getType());
                                    objB2.getClass();
                                    cashbackCTADetails = new CashbackCTADetails((List) objB2);
                                }
                                bundle.putParcelable("cashbackData", cashbackCTADetails);
                            }
                            if (Intrinsics.e(map.get(str4), "delivery-instruction-editaddress-pn")) {
                                bundle.putString("address", String.valueOf((Address) m.u().a((String) map.get("address"), Address.class)));
                                bundle.putString("source", "deeplink");
                            }
                            if (Intrinsics.e(map.get(obj2), "RATING_RESOLUTION")) {
                                listJ = a0.j("rest_id", EntityTileTextContainer.RX_NAME, "restaurantImage", "orderId", "croutonBody", "deeplink_url", "isGratified", "user_id", "notificationType");
                                linkedHashMap = new LinkedHashMap(map);
                                linkedHashMap.put("user_id", str11);
                                listJ.getClass();
                                linkedHashMap2 = new LinkedHashMap();
                                while (r5.hasNext()) {
                                    charSequence4 = (CharSequence) linkedHashMap2.get(str60);
                                    if (charSequence4 != null) {
                                    }
                                    linkedHashMap2.put(str60, linkedHashMap.get(str60));
                                }
                                if (linkedHashMap2.containsKey("restaurantImage")) {
                                    if (linkedHashMap2.containsKey("restaurantImage")) {
                                        z4 = true;
                                        if (linkedHashMap2.size() < listJ.size() - 1) {
                                            bundle3 = null;
                                            z3 = false;
                                        }
                                    } else {
                                        z4 = true;
                                    }
                                    bundle2 = new Bundle();
                                    while (r0.hasNext()) {
                                        bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                                    }
                                    String str613 = (String) linkedHashMap.get("rest_id");
                                    String str614 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                                    String str615 = (String) linkedHashMap.get("restaurantImage");
                                    String str616 = (String) linkedHashMap.get(obj);
                                    String str617 = (String) linkedHashMap.get("croutonBody");
                                    String str618 = (String) linkedHashMap.get("deeplink_url");
                                    str22 = (String) linkedHashMap.get("isGratified");
                                    if (str22 != null) {
                                        boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    aVar4 = new in.swiggy.android.notificationkit.models.a(str613, str614, str615, str616, str617, str618, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                                    if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                                        z3 = false;
                                    } else {
                                        if (str25.length() != 0) {
                                            str26 = "bad_food_order_data_" + str25;
                                            com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                            stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                            if (stringSet != null) {
                                                LinkedHashSet linkedHashSetH2 = CollectionsKt.H0(stringSet);
                                                linkedHashSetH2.add(str26);
                                                SharedPreferences.Editor editorEdit3 = sharedPreferences2.edit();
                                                editorEdit3.getClass();
                                                editorEdit3.putStringSet("bad_food_order_data_list", linkedHashSetH2);
                                                editorEdit3.apply();
                                            }
                                        }
                                        z3 = false;
                                    }
                                    str23 = aVar4.f60376j;
                                    if (str23 == null) {
                                        str24 = str13;
                                    } else {
                                        str24 = str23;
                                    }
                                    aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                                    bundle3 = bundle2;
                                } else {
                                    if (linkedHashMap2.containsKey("restaurantImage")) {
                                        z4 = true;
                                        if (linkedHashMap2.size() < listJ.size() - 1) {
                                            bundle3 = null;
                                            z3 = false;
                                        }
                                    } else {
                                        z4 = true;
                                    }
                                    bundle2 = new Bundle();
                                    while (r0.hasNext()) {
                                        bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                                    }
                                    String str619 = (String) linkedHashMap.get("rest_id");
                                    String str6110 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                                    String str6111 = (String) linkedHashMap.get("restaurantImage");
                                    String str6112 = (String) linkedHashMap.get(obj);
                                    String str6113 = (String) linkedHashMap.get("croutonBody");
                                    String str6114 = (String) linkedHashMap.get("deeplink_url");
                                    str22 = (String) linkedHashMap.get("isGratified");
                                    if (str22 != null) {
                                        boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    aVar4 = new in.swiggy.android.notificationkit.models.a(str619, str6110, str6111, str6112, str6113, str6114, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                                    if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                                        z3 = false;
                                    } else {
                                        if (str25.length() != 0) {
                                            str26 = "bad_food_order_data_" + str25;
                                            com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                            stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                            if (stringSet != null) {
                                                LinkedHashSet linkedHashSetH3 = CollectionsKt.H0(stringSet);
                                                linkedHashSetH3.add(str26);
                                                SharedPreferences.Editor editorEdit4 = sharedPreferences2.edit();
                                                editorEdit4.getClass();
                                                editorEdit4.putStringSet("bad_food_order_data_list", linkedHashSetH3);
                                                editorEdit4.apply();
                                            }
                                        }
                                        z3 = false;
                                    }
                                    str23 = aVar4.f60376j;
                                    if (str23 == null) {
                                        str24 = str13;
                                    } else {
                                        str24 = str23;
                                    }
                                    aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                                    bundle3 = bundle2;
                                }
                                if (bundle3 != null) {
                                    intent2 = intent;
                                    intent2.putExtras(bundle3);
                                    str19 = string4;
                                    str20 = str44;
                                    cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                                } else {
                                    str19 = string4;
                                    str20 = str44;
                                    intent2 = intent;
                                }
                            } else {
                                str19 = string4;
                                str20 = str44;
                                intent2 = intent;
                                z3 = false;
                                z4 = true;
                            }
                            str21 = (String) map.get("toolTipData");
                            if (str21 != null) {
                                bundle.putString("toolTipData", str21);
                            }
                            charSequence3 = (CharSequence) map.get("deeplink_url");
                            if (charSequence3 != null) {
                                z5 = z4;
                            } else {
                                z5 = z4;
                            }
                            if (!z5) {
                                intent2.setData(Uri.parse((String) map.get("deeplink_url")));
                            }
                            intent2.putExtras(bundle);
                            cVar.c0(str19, str18, intent2, str20, str40, i3, str41);
                        }
                    } catch (Exception e13) {
                        e = e13;
                        strOptString = str5;
                        strOptString2 = strOptString;
                        strOptString3 = strOptString2;
                        strOptString4 = strOptString3;
                        w.l("KabootarPushNotificationHandler", e);
                        i2 = iOptInt;
                        str6 = strOptString4;
                        str10 = strOptString2;
                        str8 = strOptString3;
                        str9 = strOptString;
                        str7 = str5;
                        bundle = new Bundle();
                        bundle.putString("launchSource", "pn");
                        bundle.putBoolean("from_notification", true);
                        bundle.putString("messageId", str8);
                        bundle.putInt("orderId", i2);
                        bundle.putString("order_id", str6);
                        if (c(map)) {
                            bundle.putBoolean("track_order_status_pn", true);
                        }
                        charSequence = (CharSequence) map.get("conversationId");
                        if (charSequence != null) {
                            str11 = str7;
                            intent = intent3;
                            str12 = "order_id";
                            str13 = "-";
                            obj = "orderId";
                            sharedPreferences2 = sharedPreferences;
                            obj2 = "notificationType";
                            aVar3 = aVar;
                            charSequence2 = (CharSequence) map.get(obj2);
                            if (charSequence2 != null) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (z) {
                                str14 = (String) map.get(obj2);
                                if (str14 == null) {
                                    str14 = str5;
                                }
                                str15 = (String) map.get("triggerId");
                                if (str15 == null) {
                                    str15 = str5;
                                }
                                str16 = (String) map.get("orderJobId");
                                if (str14.equals("NPS")) {
                                    str17 = str8;
                                    aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                                } else {
                                    str17 = str8;
                                    if (str14.equals("NI")) {
                                        if (str16 == null) {
                                            str16 = str13;
                                        }
                                        aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                                    }
                                }
                            } else {
                                str17 = str8;
                            }
                        } else {
                            str11 = str7;
                            intent = intent3;
                            str12 = "order_id";
                            str13 = "-";
                            obj = "orderId";
                            sharedPreferences2 = sharedPreferences;
                            obj2 = "notificationType";
                            aVar3 = aVar;
                            charSequence2 = (CharSequence) map.get(obj2);
                            if (charSequence2 != null) {
                                z = true;
                            } else {
                                z = true;
                            }
                            if (z) {
                                str14 = (String) map.get(obj2);
                                if (str14 == null) {
                                    str14 = str5;
                                }
                                str15 = (String) map.get("triggerId");
                                if (str15 == null) {
                                    str15 = str5;
                                }
                                str16 = (String) map.get("orderJobId");
                                if (str14.equals("NPS")) {
                                    str17 = str8;
                                    aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                                } else {
                                    str17 = str8;
                                    if (str14.equals("NI")) {
                                        if (str16 == null) {
                                            str16 = str13;
                                        }
                                        aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                                    }
                                }
                            } else {
                                str17 = str8;
                            }
                        }
                        i3 = iFloorMod;
                        str18 = string5;
                        while (r2.hasNext()) {
                            bundle.putString((String) entry3.getKey(), (String) entry3.getValue());
                        }
                        if (str10.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (Intrinsics.e(map.get(str4), "order-status-update")) {
                                string = bundle.getString(str12);
                                if (string == null) {
                                    str29 = str5;
                                } else {
                                    str29 = string;
                                }
                            } else {
                                str29 = str17;
                            }
                            aVar3.a(aVar3.f(9999, "notification", str10, str29, str9));
                        }
                        Type type4 = in.swiggy.android.notificationkit.processors.a.f60401a;
                        if (Intrinsics.e(map.get(str4), "pay-on-delivery")) {
                            str28 = (String) map.get("cta_list");
                            if (str28 == null) {
                                autoPayCTADetails = null;
                            } else {
                                iterable = (List) m.t().b(str28, in.swiggy.android.notificationkit.processors.a.f60401a);
                                if (iterable == null) {
                                    iterable = EmptyList.f87280a;
                                }
                                autoPayCTADetails = new AutoPayCTADetails(CollectionsKt.S(iterable));
                            }
                            bundle.putParcelable("autopayData", autoPayCTADetails);
                        }
                        if (Intrinsics.e(map.get(str4), ImItemTransformer.CBCC_CASHBACK)) {
                            str27 = (String) map.get("cta_list");
                            if (str27 == null) {
                                cashbackCTADetails = null;
                            } else {
                                Object objB3 = m.t().b(str27, new CashbackPushNotificationProcessor$getCashbackCTADetails$ctaListType$1().getType());
                                objB3.getClass();
                                cashbackCTADetails = new CashbackCTADetails((List) objB3);
                            }
                            bundle.putParcelable("cashbackData", cashbackCTADetails);
                        }
                        if (Intrinsics.e(map.get(str4), "delivery-instruction-editaddress-pn")) {
                            bundle.putString("address", String.valueOf((Address) m.u().a((String) map.get("address"), Address.class)));
                            bundle.putString("source", "deeplink");
                        }
                        if (Intrinsics.e(map.get(obj2), "RATING_RESOLUTION")) {
                            listJ = a0.j("rest_id", EntityTileTextContainer.RX_NAME, "restaurantImage", "orderId", "croutonBody", "deeplink_url", "isGratified", "user_id", "notificationType");
                            linkedHashMap = new LinkedHashMap(map);
                            linkedHashMap.put("user_id", str11);
                            listJ.getClass();
                            linkedHashMap2 = new LinkedHashMap();
                            while (r5.hasNext()) {
                                charSequence4 = (CharSequence) linkedHashMap2.get(str60);
                                if (charSequence4 != null) {
                                }
                                linkedHashMap2.put(str60, linkedHashMap.get(str60));
                            }
                            if (linkedHashMap2.containsKey("restaurantImage")) {
                                if (linkedHashMap2.containsKey("restaurantImage")) {
                                    z4 = true;
                                    if (linkedHashMap2.size() < listJ.size() - 1) {
                                        bundle3 = null;
                                        z3 = false;
                                    }
                                } else {
                                    z4 = true;
                                }
                                bundle2 = new Bundle();
                                while (r0.hasNext()) {
                                    bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                                }
                                String str6115 = (String) linkedHashMap.get("rest_id");
                                String str6116 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                                String str6117 = (String) linkedHashMap.get("restaurantImage");
                                String str6118 = (String) linkedHashMap.get(obj);
                                String str6119 = (String) linkedHashMap.get("croutonBody");
                                String str61110 = (String) linkedHashMap.get("deeplink_url");
                                str22 = (String) linkedHashMap.get("isGratified");
                                if (str22 != null) {
                                    boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                                } else {
                                    boolValueOf = null;
                                }
                                aVar4 = new in.swiggy.android.notificationkit.models.a(str6115, str6116, str6117, str6118, str6119, str61110, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                                if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                                    z3 = false;
                                } else {
                                    if (str25.length() != 0) {
                                        str26 = "bad_food_order_data_" + str25;
                                        com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                        stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                        if (stringSet != null) {
                                            LinkedHashSet linkedHashSetH4 = CollectionsKt.H0(stringSet);
                                            linkedHashSetH4.add(str26);
                                            SharedPreferences.Editor editorEdit5 = sharedPreferences2.edit();
                                            editorEdit5.getClass();
                                            editorEdit5.putStringSet("bad_food_order_data_list", linkedHashSetH4);
                                            editorEdit5.apply();
                                        }
                                    }
                                    z3 = false;
                                }
                                str23 = aVar4.f60376j;
                                if (str23 == null) {
                                    str24 = str13;
                                } else {
                                    str24 = str23;
                                }
                                aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                                bundle3 = bundle2;
                            } else {
                                if (linkedHashMap2.containsKey("restaurantImage")) {
                                    z4 = true;
                                    if (linkedHashMap2.size() < listJ.size() - 1) {
                                        bundle3 = null;
                                        z3 = false;
                                    }
                                } else {
                                    z4 = true;
                                }
                                bundle2 = new Bundle();
                                while (r0.hasNext()) {
                                    bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                                }
                                String str61111 = (String) linkedHashMap.get("rest_id");
                                String str61112 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                                String str61113 = (String) linkedHashMap.get("restaurantImage");
                                String str61114 = (String) linkedHashMap.get(obj);
                                String str61115 = (String) linkedHashMap.get("croutonBody");
                                String str61116 = (String) linkedHashMap.get("deeplink_url");
                                str22 = (String) linkedHashMap.get("isGratified");
                                if (str22 != null) {
                                    boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                                } else {
                                    boolValueOf = null;
                                }
                                aVar4 = new in.swiggy.android.notificationkit.models.a(str61111, str61112, str61113, str61114, str61115, str61116, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                                if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                                    z3 = false;
                                } else {
                                    if (str25.length() != 0) {
                                        str26 = "bad_food_order_data_" + str25;
                                        com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                        stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                        if (stringSet != null) {
                                            LinkedHashSet linkedHashSetH5 = CollectionsKt.H0(stringSet);
                                            linkedHashSetH5.add(str26);
                                            SharedPreferences.Editor editorEdit6 = sharedPreferences2.edit();
                                            editorEdit6.getClass();
                                            editorEdit6.putStringSet("bad_food_order_data_list", linkedHashSetH5);
                                            editorEdit6.apply();
                                        }
                                    }
                                    z3 = false;
                                }
                                str23 = aVar4.f60376j;
                                if (str23 == null) {
                                    str24 = str13;
                                } else {
                                    str24 = str23;
                                }
                                aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                                bundle3 = bundle2;
                            }
                            if (bundle3 != null) {
                                intent2 = intent;
                                intent2.putExtras(bundle3);
                                str19 = string4;
                                str20 = str44;
                                cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                            } else {
                                str19 = string4;
                                str20 = str44;
                                intent2 = intent;
                            }
                        } else {
                            str19 = string4;
                            str20 = str44;
                            intent2 = intent;
                            z3 = false;
                            z4 = true;
                        }
                        str21 = (String) map.get("toolTipData");
                        if (str21 != null) {
                            bundle.putString("toolTipData", str21);
                        }
                        charSequence3 = (CharSequence) map.get("deeplink_url");
                        if (charSequence3 != null) {
                            z5 = z4;
                        } else {
                            z5 = z4;
                        }
                        if (!z5) {
                            intent2.setData(Uri.parse((String) map.get("deeplink_url")));
                        }
                        intent2.putExtras(bundle);
                        cVar.c0(str19, str18, intent2, str20, str40, i3, str41);
                    }
                } catch (Exception e14) {
                    e = e14;
                    str5 = str51;
                }
            }
            bundle = new Bundle();
            bundle.putString("launchSource", "pn");
            bundle.putBoolean("from_notification", true);
            bundle.putString("messageId", str8);
            bundle.putInt("orderId", i2);
            bundle.putString("order_id", str6);
            if (c(map)) {
                bundle.putBoolean("track_order_status_pn", true);
            }
            charSequence = (CharSequence) map.get("conversationId");
            if (charSequence != null || charSequence.length() == 0) {
                str11 = str7;
                intent = intent3;
                str12 = "order_id";
                str13 = "-";
                obj = "orderId";
                sharedPreferences2 = sharedPreferences;
                obj2 = "notificationType";
                aVar3 = aVar;
                charSequence2 = (CharSequence) map.get(obj2);
                if (charSequence2 != null || charSequence2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str14 = (String) map.get(obj2);
                    if (str14 == null) {
                        str14 = str5;
                    }
                    str15 = (String) map.get("triggerId");
                    if (str15 == null) {
                        str15 = str5;
                    }
                    str16 = (String) map.get("orderJobId");
                    if (str14.equals("NPS")) {
                        str17 = str8;
                        aVar3.a(aVar3.f(i2, "nps", "impression-nps-notification-received", str8, "-"));
                    } else {
                        str17 = str8;
                        if (str14.equals("NI")) {
                            if (str16 == null) {
                                str16 = str13;
                            }
                            aVar3.a(aVar3.q("store-track", "impression-ni-notification-received", str16, str15, "-"));
                        }
                    }
                }
                i3 = iFloorMod;
                str18 = string5;
                while (r2.hasNext()) {
                    bundle.putString((String) entry3.getKey(), (String) entry3.getValue());
                }
                if (str10.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (Intrinsics.e(map.get(str4), "order-status-update")) {
                        string = bundle.getString(str12);
                        if (string == null) {
                            str29 = str5;
                        } else {
                            str29 = string;
                        }
                    } else {
                        str29 = str17;
                    }
                    aVar3.a(aVar3.f(9999, "notification", str10, str29, str9));
                }
                Type type5 = in.swiggy.android.notificationkit.processors.a.f60401a;
                if (Intrinsics.e(map.get(str4), "pay-on-delivery")) {
                    str28 = (String) map.get("cta_list");
                    if (str28 == null) {
                        autoPayCTADetails = null;
                    } else {
                        iterable = (List) m.t().b(str28, in.swiggy.android.notificationkit.processors.a.f60401a);
                        if (iterable == null) {
                            iterable = EmptyList.f87280a;
                        }
                        autoPayCTADetails = new AutoPayCTADetails(CollectionsKt.S(iterable));
                    }
                    bundle.putParcelable("autopayData", autoPayCTADetails);
                }
                if (Intrinsics.e(map.get(str4), ImItemTransformer.CBCC_CASHBACK)) {
                    str27 = (String) map.get("cta_list");
                    if (str27 == null) {
                        cashbackCTADetails = null;
                    } else {
                        Object objB4 = m.t().b(str27, new CashbackPushNotificationProcessor$getCashbackCTADetails$ctaListType$1().getType());
                        objB4.getClass();
                        cashbackCTADetails = new CashbackCTADetails((List) objB4);
                    }
                    bundle.putParcelable("cashbackData", cashbackCTADetails);
                }
                if (Intrinsics.e(map.get(str4), "delivery-instruction-editaddress-pn")) {
                    bundle.putString("address", String.valueOf((Address) m.u().a((String) map.get("address"), Address.class)));
                    bundle.putString("source", "deeplink");
                }
                if (Intrinsics.e(map.get(obj2), "RATING_RESOLUTION")) {
                    listJ = a0.j("rest_id", EntityTileTextContainer.RX_NAME, "restaurantImage", "orderId", "croutonBody", "deeplink_url", "isGratified", "user_id", "notificationType");
                    linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put("user_id", str11);
                    listJ.getClass();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r5.hasNext()) {
                        charSequence4 = (CharSequence) linkedHashMap2.get(str60);
                        if (charSequence4 != null || charSequence4.length() == 0) {
                            linkedHashMap2.put(str60, linkedHashMap.get(str60));
                        }
                    }
                    if (linkedHashMap2.containsKey("restaurantImage") || linkedHashMap2.size() >= listJ.size()) {
                        if (linkedHashMap2.containsKey("restaurantImage")) {
                            z4 = true;
                            if (linkedHashMap2.size() < listJ.size() - 1) {
                            }
                            if (bundle3 != null) {
                                intent2 = intent;
                                intent2.putExtras(bundle3);
                                str19 = string4;
                                str20 = str44;
                                cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                            } else {
                                str19 = string4;
                                str20 = str44;
                                intent2 = intent;
                            }
                        } else {
                            z4 = true;
                        }
                        bundle2 = new Bundle();
                        while (r0.hasNext()) {
                            bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                        }
                        String str61117 = (String) linkedHashMap.get("rest_id");
                        String str61118 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                        String str61119 = (String) linkedHashMap.get("restaurantImage");
                        String str611110 = (String) linkedHashMap.get(obj);
                        String str611111 = (String) linkedHashMap.get("croutonBody");
                        String str611112 = (String) linkedHashMap.get("deeplink_url");
                        str22 = (String) linkedHashMap.get("isGratified");
                        if (str22 != null) {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                        } else {
                            boolValueOf = null;
                        }
                        aVar4 = new in.swiggy.android.notificationkit.models.a(str61117, str61118, str61119, str611110, str611111, str611112, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                        if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE) && (str25 = aVar4.f60370d) != null) {
                            if (str25.length() != 0) {
                                str26 = "bad_food_order_data_" + str25;
                                com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                                stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                                if (stringSet != null) {
                                    LinkedHashSet linkedHashSetH6 = CollectionsKt.H0(stringSet);
                                    linkedHashSetH6.add(str26);
                                    SharedPreferences.Editor editorEdit7 = sharedPreferences2.edit();
                                    editorEdit7.getClass();
                                    editorEdit7.putStringSet("bad_food_order_data_list", linkedHashSetH6);
                                    editorEdit7.apply();
                                }
                            }
                        }
                        z3 = false;
                        str23 = aVar4.f60376j;
                        if (str23 == null) {
                            str24 = str13;
                        } else {
                            str24 = str23;
                        }
                        aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                        bundle3 = bundle2;
                        if (bundle3 != null) {
                            intent2 = intent;
                            intent2.putExtras(bundle3);
                            str19 = string4;
                            str20 = str44;
                            cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                        } else {
                            str19 = string4;
                            str20 = str44;
                            intent2 = intent;
                        }
                    } else {
                        z4 = true;
                    }
                    bundle3 = null;
                    z3 = false;
                    if (bundle3 != null) {
                        intent2 = intent;
                        intent2.putExtras(bundle3);
                        str19 = string4;
                        str20 = str44;
                        cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                    } else {
                        str19 = string4;
                        str20 = str44;
                        intent2 = intent;
                    }
                } else {
                    str19 = string4;
                    str20 = str44;
                    intent2 = intent;
                    z3 = false;
                    z4 = true;
                }
                str21 = (String) map.get("toolTipData");
                if (str21 != null) {
                    bundle.putString("toolTipData", str21);
                }
                charSequence3 = (CharSequence) map.get("deeplink_url");
                if (charSequence3 != null || StringsKt.T(charSequence3)) {
                    z5 = z4;
                } else {
                    z5 = z3;
                }
                if (!z5) {
                    intent2.setData(Uri.parse((String) map.get("deeplink_url")));
                }
                intent2.putExtras(bundle);
                cVar.c0(str19, str18, intent2, str20, str40, i3, str41);
            }
            String str70 = (String) map.get("conversationId");
            long jCurrentTimeMillis = System.currentTimeMillis();
            CharSequence charSequence7 = (CharSequence) map.get("orderId");
            String str71 = (charSequence7 == null || charSequence7.length() == 0) ? str5 : (String) map.get("orderId");
            CharSequence charSequence8 = (CharSequence) map.get("conversationType");
            if (charSequence8 != null && charSequence8.length() != 0) {
                bundle.putString("conversationType", (String) map.get("conversationType"));
            }
            CharSequence charSequence9 = (CharSequence) map.get("messageCreatedAt");
            if (charSequence9 != null && charSequence9.length() != 0) {
                String str72 = (String) map.get("messageCreatedAt");
                jCurrentTimeMillis = str72 != null ? Long.parseLong(str72) : System.currentTimeMillis();
            }
            String str73 = str8;
            str13 = "-";
            String str74 = str71;
            str11 = str7;
            obj = "orderId";
            obj2 = "notificationType";
            aVar3 = aVar;
            intent = intent3;
            str12 = "order_id";
            str8 = str73;
            aVar3.a(aVar3.f(1, "notification", "chat-notification-received", str70, str73));
            in.swiggy.android.feature.chatbubble.a.f(jCurrentTimeMillis, str70, false);
            in.swiggy.android.feature.chatbubble.v2.manager.b bVar = in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a;
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47915m = false;
            if (Settings.canDrawOverlays(swiggyFCMListenerService2) && h.b(swiggyFCMListenerService2.getApplicationContext()).b) {
                in.swiggy.android.feature.chatbubble.v2.manager.b.c();
            }
            i.Companion.getClass();
            if (i.u0.length() > 0 && x.q(i.u0, str70, true)) {
                return;
            }
            if (string4 == null || string4.length() == 0) {
                string4 = swiggyFCMListenerService2.getString(in.swiggy.android.commonapp.m.help_support_title);
            }
            sharedPreferences2 = sharedPreferences;
            in.swiggy.android.tejas.oldapi.models.help.i iVar = (in.swiggy.android.tejas.oldapi.models.help.i) m.t().a(sharedPreferences2.getString("unread_layer_conversations", str5), in.swiggy.android.tejas.oldapi.models.help.i.class);
            if (((iVar != null ? iVar.unReadConversations : null) != null ? iVar.unReadConversations.size() : 0) > 1) {
                string5 = swiggyFCMListenerService2.getString(in.swiggy.android.commonapp.m.unread_msgs_from_swiggy);
            }
            Context applicationContext3 = swiggyFCMListenerService2.getApplicationContext();
            applicationContext3.getClass();
            dagger.a aVar5 = ((CommonAppApplication) applicationContext3).f29220f;
            if (aVar5 == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            Object obj4 = aVar5.get();
            obj4.getClass();
            ((f) ((in.swiggy.android.repositories.interfaces.a) obj4)).S.onNext(Boolean.TRUE);
            if (v.t(sharedPreferences2, "flag_show_unread_message_count", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                in.swiggy.android.tejas.oldapi.models.help.i iVar2 = (in.swiggy.android.tejas.oldapi.models.help.i) m.t().a(sharedPreferences2.getString("unread_layer_conversations", str5), in.swiggy.android.tejas.oldapi.models.help.i.class);
                if (iVar2 == null) {
                    iVar2 = new in.swiggy.android.tejas.oldapi.models.help.i();
                    iVar2.unReadConversations = new ArrayList<>();
                    in.swiggy.android.tejas.oldapi.models.help.i.a aVar6 = new in.swiggy.android.tejas.oldapi.models.help.i.a();
                    aVar6.conversationId = str70;
                    aVar6.orderId = str74;
                    aVar6.unread = 1;
                    iVar2.unReadConversations.add(aVar6);
                } else if (iVar2.unReadConversations != null) {
                    int i4 = 0;
                    while (i4 < iVar2.unReadConversations.size()) {
                        if (x.q(iVar2.unReadConversations.get(i4).conversationId, str70, true)) {
                            iVar2.unReadConversations.get(i4).unread++;
                            break;
                        }
                        i4++;
                    }
                    if (i4 == iVar2.unReadConversations.size()) {
                        in.swiggy.android.tejas.oldapi.models.help.i.a aVar7 = new in.swiggy.android.tejas.oldapi.models.help.i.a();
                        aVar7.conversationId = str70;
                        aVar7.orderId = str74;
                        aVar7.unread = 1;
                        iVar2.unReadConversations.add(aVar7);
                    }
                }
                com.facebook.appevents.internal.e.P(sharedPreferences2, "unread_layer_conversations", m.t().c(iVar2));
            }
            iFloorMod = 130;
            str17 = str8;
            i3 = iFloorMod;
            str18 = string5;
            while (r2.hasNext()) {
                bundle.putString((String) entry3.getKey(), (String) entry3.getValue());
            }
            if (str10.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (Intrinsics.e(map.get(str4), "order-status-update")) {
                    string = bundle.getString(str12);
                    if (string == null) {
                        str29 = str5;
                    } else {
                        str29 = string;
                    }
                } else {
                    str29 = str17;
                }
                aVar3.a(aVar3.f(9999, "notification", str10, str29, str9));
            }
            Type type6 = in.swiggy.android.notificationkit.processors.a.f60401a;
            if (Intrinsics.e(map.get(str4), "pay-on-delivery")) {
                str28 = (String) map.get("cta_list");
                if (str28 == null) {
                    autoPayCTADetails = null;
                } else {
                    iterable = (List) m.t().b(str28, in.swiggy.android.notificationkit.processors.a.f60401a);
                    if (iterable == null) {
                        iterable = EmptyList.f87280a;
                    }
                    autoPayCTADetails = new AutoPayCTADetails(CollectionsKt.S(iterable));
                }
                bundle.putParcelable("autopayData", autoPayCTADetails);
            }
            if (Intrinsics.e(map.get(str4), ImItemTransformer.CBCC_CASHBACK)) {
                str27 = (String) map.get("cta_list");
                if (str27 == null) {
                    cashbackCTADetails = null;
                } else {
                    Object objB5 = m.t().b(str27, new CashbackPushNotificationProcessor$getCashbackCTADetails$ctaListType$1().getType());
                    objB5.getClass();
                    cashbackCTADetails = new CashbackCTADetails((List) objB5);
                }
                bundle.putParcelable("cashbackData", cashbackCTADetails);
            }
            if (Intrinsics.e(map.get(str4), "delivery-instruction-editaddress-pn")) {
                bundle.putString("address", String.valueOf((Address) m.u().a((String) map.get("address"), Address.class)));
                bundle.putString("source", "deeplink");
            }
            if (Intrinsics.e(map.get(obj2), "RATING_RESOLUTION")) {
                listJ = a0.j("rest_id", EntityTileTextContainer.RX_NAME, "restaurantImage", "orderId", "croutonBody", "deeplink_url", "isGratified", "user_id", "notificationType");
                linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("user_id", str11);
                listJ.getClass();
                linkedHashMap2 = new LinkedHashMap();
                while (r5.hasNext()) {
                    charSequence4 = (CharSequence) linkedHashMap2.get(str60);
                    if (charSequence4 != null) {
                    }
                    linkedHashMap2.put(str60, linkedHashMap.get(str60));
                }
                if (linkedHashMap2.containsKey("restaurantImage")) {
                    if (linkedHashMap2.containsKey("restaurantImage")) {
                        z4 = true;
                        if (linkedHashMap2.size() < listJ.size() - 1) {
                            bundle3 = null;
                            z3 = false;
                        }
                    } else {
                        z4 = true;
                    }
                    bundle2 = new Bundle();
                    while (r0.hasNext()) {
                        bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                    }
                    String str611113 = (String) linkedHashMap.get("rest_id");
                    String str611114 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                    String str611115 = (String) linkedHashMap.get("restaurantImage");
                    String str611116 = (String) linkedHashMap.get(obj);
                    String str611117 = (String) linkedHashMap.get("croutonBody");
                    String str611118 = (String) linkedHashMap.get("deeplink_url");
                    str22 = (String) linkedHashMap.get("isGratified");
                    if (str22 != null) {
                        boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                    } else {
                        boolValueOf = null;
                    }
                    aVar4 = new in.swiggy.android.notificationkit.models.a(str611113, str611114, str611115, str611116, str611117, str611118, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                    if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                        z3 = false;
                    } else {
                        if (str25.length() != 0) {
                            str26 = "bad_food_order_data_" + str25;
                            com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                            stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                            if (stringSet != null) {
                                LinkedHashSet linkedHashSetH7 = CollectionsKt.H0(stringSet);
                                linkedHashSetH7.add(str26);
                                SharedPreferences.Editor editorEdit8 = sharedPreferences2.edit();
                                editorEdit8.getClass();
                                editorEdit8.putStringSet("bad_food_order_data_list", linkedHashSetH7);
                                editorEdit8.apply();
                            }
                        }
                        z3 = false;
                    }
                    str23 = aVar4.f60376j;
                    if (str23 == null) {
                        str24 = str13;
                    } else {
                        str24 = str23;
                    }
                    aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                    bundle3 = bundle2;
                } else {
                    if (linkedHashMap2.containsKey("restaurantImage")) {
                        z4 = true;
                        if (linkedHashMap2.size() < listJ.size() - 1) {
                            bundle3 = null;
                            z3 = false;
                        }
                    } else {
                        z4 = true;
                    }
                    bundle2 = new Bundle();
                    while (r0.hasNext()) {
                        bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                    }
                    String str611119 = (String) linkedHashMap.get("rest_id");
                    String str6111110 = (String) linkedHashMap.get(EntityTileTextContainer.RX_NAME);
                    String str6111111 = (String) linkedHashMap.get("restaurantImage");
                    String str6111112 = (String) linkedHashMap.get(obj);
                    String str6111113 = (String) linkedHashMap.get("croutonBody");
                    String str6111114 = (String) linkedHashMap.get("deeplink_url");
                    str22 = (String) linkedHashMap.get("isGratified");
                    if (str22 != null) {
                        boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str22));
                    } else {
                        boolValueOf = null;
                    }
                    aVar4 = new in.swiggy.android.notificationkit.models.a(str611119, str6111110, str6111111, str6111112, str6111113, str6111114, boolValueOf, (String) linkedHashMap.get("user_id"), (String) linkedHashMap.get("notificationSubType"));
                    if (Intrinsics.e(aVar4.f60373g, Boolean.TRUE)) {
                        z3 = false;
                    } else {
                        if (str25.length() != 0) {
                            str26 = "bad_food_order_data_" + str25;
                            com.facebook.appevents.internal.e.P(sharedPreferences2, str26, in.swiggy.android.tejas.commons.utils.a.a().c(aVar4));
                            stringSet = sharedPreferences2.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
                            if (stringSet != null) {
                                LinkedHashSet linkedHashSetH8 = CollectionsKt.H0(stringSet);
                                linkedHashSetH8.add(str26);
                                SharedPreferences.Editor editorEdit9 = sharedPreferences2.edit();
                                editorEdit9.getClass();
                                editorEdit9.putStringSet("bad_food_order_data_list", linkedHashSetH8);
                                editorEdit9.apply();
                            }
                        }
                        z3 = false;
                    }
                    str23 = aVar4.f60376j;
                    if (str23 == null) {
                        str24 = str13;
                    } else {
                        str24 = str23;
                    }
                    aVar3.a(aVar3.f(9999, "notification", "restaurant_rating_note", aVar4.f60370d, str24));
                    bundle3 = bundle2;
                }
                if (bundle3 != null) {
                    intent2 = intent;
                    intent2.putExtras(bundle3);
                    str19 = string4;
                    str20 = str44;
                    cVar.c0(str19, str18, intent, str20, str40, i3, str41);
                } else {
                    str19 = string4;
                    str20 = str44;
                    intent2 = intent;
                }
            } else {
                str19 = string4;
                str20 = str44;
                intent2 = intent;
                z3 = false;
                z4 = true;
            }
            str21 = (String) map.get("toolTipData");
            if (str21 != null) {
                bundle.putString("toolTipData", str21);
            }
            charSequence3 = (CharSequence) map.get("deeplink_url");
            if (charSequence3 != null) {
                z5 = z4;
            } else {
                z5 = z4;
            }
            if (!z5) {
                intent2.setData(Uri.parse((String) map.get("deeplink_url")));
            }
            intent2.putExtras(bundle);
            cVar.c0(str19, str18, intent2, str20, str40, i3, str41);
        }
    }

    public static boolean c(Map map) {
        CharSequence charSequence;
        CharSequence charSequence2 = (CharSequence) map.get("metaInfo");
        return ((charSequence2 != null && !StringsKt.T(charSequence2)) || (charSequence = (CharSequence) map.get("show_on_track_screen")) == null || StringsKt.T(charSequence)) ? false : true;
    }
}

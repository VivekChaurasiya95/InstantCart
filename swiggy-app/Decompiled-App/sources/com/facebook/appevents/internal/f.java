package com.facebook.appevents.internal;

import android.content.Context;
import com.facebook.LoggingBehavior;
import com.facebook.internal.r;
import com.facebook.internal.x;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Pair;
import kotlin.collections.p0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f16157a = p0.e(new Pair(AppEventsLoggerUtility$GraphAPIActivityType.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), new Pair(AppEventsLoggerUtility$GraphAPIActivityType.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    public static final JSONObject a(AppEventsLoggerUtility$GraphAPIActivityType appEventsLoggerUtility$GraphAPIActivityType, com.facebook.internal.c cVar, String str, boolean z, Context context) throws JSONException {
        appEventsLoggerUtility$GraphAPIActivityType.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(LoggingConstants.THREE_DS_EVENT, f16157a.get(appEventsLoggerUtility$GraphAPIActivityType));
        if (!com.facebook.appevents.a.f15940c) {
            LogInstrumentation.w("a", "initStore should have been called before calling setUserID");
            com.facebook.appevents.a.a();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = com.facebook.appevents.a.f15939a;
        reentrantReadWriteLock.readLock().lock();
        try {
            String str2 = com.facebook.appevents.a.b;
            reentrantReadWriteLock.readLock().unlock();
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            x.z0(jSONObject, cVar, str, z, context);
            try {
                x.A0(context, jSONObject);
            } catch (Exception e2) {
                com.moengage.pushbase.a aVar = r.f16328d;
                com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e2.toString());
            }
            JSONObject jSONObjectT = x.T();
            if (jSONObjectT != null) {
                Iterator<String> itKeys = jSONObjectT.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectT.get(next));
                }
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } catch (Throwable th) {
            com.facebook.appevents.a.f15939a.readLock().unlock();
            throw th;
        }
    }
}

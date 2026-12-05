package com.payu.crashlogger;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class a extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f25099a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(JSONObject jSONObject, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f25099a = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new a(this.f25099a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((a) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Context context = d.b;
        if (context != null) {
            JSONObject jSONObject = this.f25099a;
            String strR = e.r(context);
            if (strR == null || strR.length() == 0) {
                jSONObject = new JSONObject();
            } else {
                try {
                    String strR2 = e.r(context);
                    String string = "b5df90d6741a4136914f1f83a996409a";
                    try {
                        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        if (bundle != null) {
                            string = bundle.getString(context.getString(b.payu_sentry_key), "b5df90d6741a4136914f1f83a996409a");
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        LogInstrumentation.v(AgentHealth.DEFAULT_KEY, String.valueOf(e2.getMessage()));
                        string = "";
                    }
                    jSONObject = com.payu.otpparser.d.z(strR2, string, jSONObject);
                } catch (Exception unused) {
                }
            }
            ReentrantLock reentrantLock = d.f25103d;
            reentrantLock.lock();
            if (jSONObject != null) {
                try {
                    if (jSONObject.has("contexts")) {
                        e.m("context---");
                        JSONArray jSONArray = d.f25105f;
                        jSONArray.put(jSONObject);
                        e.m("SharedPreference  JSON Array Cache Size:" + jSONArray.length());
                        in.swiggy.android.web.intentChooser.a aVarD = in.swiggy.android.web.intentChooser.a.f68552d.d(context);
                        synchronized (aVarD) {
                            try {
                                String string2 = JSONArrayInstrumentation.toString(jSONArray);
                                string2.getClass();
                                SharedPreferences.Editor editor = (SharedPreferences.Editor) aVarD.f68555c;
                                if (editor != null) {
                                    editor.putString("KEY_PAYU_LOGS", string2);
                                }
                                SharedPreferences.Editor editor2 = (SharedPreferences.Editor) aVarD.f68555c;
                                if (editor2 != null) {
                                    editor2.commit();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            reentrantLock.unlock();
        }
        return Unit.f87273a;
    }
}

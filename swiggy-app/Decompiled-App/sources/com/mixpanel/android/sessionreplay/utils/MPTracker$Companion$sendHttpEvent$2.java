package com.mixpanel.android.sessionreplay.utils;

import com.mixpanel.android.sessionreplay.h;
import com.mixpanel.android.sessionreplay.i;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.utils.MPTracker$Companion$sendHttpEvent$2", f = "MPTracker.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
@Instrumented
final class MPTracker$Companion$sendHttpEvent$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f23820a;
    public final /* synthetic */ JSONObject b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPTracker$Companion$sendHttpEvent$2(String str, JSONObject jSONObject, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f23820a = str;
        this.b = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MPTracker$Companion$sendHttpEvent$2(this.f23820a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MPTracker$Companion$sendHttpEvent$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            i iVar = i.f23641a;
            h hVar = i.b;
            String str = hVar != null ? hVar.b : null;
            String str2 = this.f23820a;
            JSONObject jSONObject = this.b;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(LoggingConstants.THREE_DS_EVENT, str2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("distinct_id", str);
            jSONObject3.put("Project Token", str);
            jSONObject3.put(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "5d9d3df08d1c34a272abf23d892820bf");
            jSONObject3.put("mp_lib", "android-sr");
            jSONObject3.put("$lib_version", "1.0.5");
            h hVar2 = i.b;
            jSONObject3.put("Replay ID", hVar2 != null ? hVar2.f23634g.f23773k : null);
            jSONObject3.put("mp_internal", true);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                next.getClass();
                String str3 = next;
                jSONObject3.put(str3, jSONObject.get(str3));
            }
            jSONObject2.put("properties", jSONObject3);
            String string = JSONObjectInstrumentation.toString(jSONObject2);
            string.getClass();
            String str4 = "data=" + URLEncoder.encode(string, "UTF-8");
            URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL("https://api.mixpanel.com/track").openConnection());
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty(Constants.Network.CONTENT_LENGTH_HEADER, String.valueOf(str4.length()));
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            outputStreamWriter.write(str4);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.DEBUG, "Mixpanel tracking successful");
            } else {
                ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, "Mixpanel tracking failed: " + responseCode + " " + httpURLConnection.getResponseMessage());
            }
            httpURLConnection.disconnect();
        } catch (Exception e2) {
            ArrayList arrayList3 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("HTTP request error: ", e2.getMessage()));
        }
        return Unit.f87273a;
    }
}

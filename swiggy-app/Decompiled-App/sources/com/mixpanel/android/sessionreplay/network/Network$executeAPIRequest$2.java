package com.mixpanel.android.sessionreplay.network;

import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import defpackage.w;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.network.Network$executeAPIRequest$2", f = "Network.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "Lkotlin/Result;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Result;"}, k = 3, mv = {2, 0, 0})
@Instrumented
final class Network$executeAPIRequest$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Result<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f23709a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f23710c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Network$executeAPIRequest$2(c cVar, a aVar, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f23709a = cVar;
        this.b = aVar;
        this.f23710c = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new Network$executeAPIRequest$2(this.f23709a, this.b, this.f23710c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Network$executeAPIRequest$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        a aVar = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        try {
            URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(c.a(this.f23709a, aVar).openConnection());
            uRLConnectionOpenConnection.getClass();
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(aVar.b.name());
            Long l2 = aVar.f23719f;
            if (l2 != null) {
                int iLongValue = (int) l2.longValue();
                httpURLConnection.setConnectTimeout(iLongValue);
                httpURLConnection.setReadTimeout(iLongValue);
            }
            for (Map.Entry entry : aVar.f23718e.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            byte[] bArr = aVar.f23716c;
            if (bArr != null) {
                httpURLConnection.setDoOutput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bArr);
                    outputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(outputStream, th);
                        throw th2;
                    }
                }
            }
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            LogLevel logLevel = LogLevel.DEBUG;
            com.mixpanel.android.sessionreplay.logging.a.a(logLevel, "Fetching URL");
            String string = httpURLConnection.getURL().toString();
            string.getClass();
            com.mixpanel.android.sessionreplay.logging.a.a(logLevel, string);
            if (httpURLConnection.getResponseCode() == 200) {
                failure = ((Result) this.f23710c.invoke(httpURLConnection)).f87264a;
            } else {
                String strS = com.facebook.appevents.cloudbridge.c.S(new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream())));
                k kVar = Result.b;
                failure = new Result.Failure(new Exception("Error: " + httpURLConnection.getResponseCode() + " - " + strS));
            }
        } catch (Exception e2) {
            ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Error in network request: ", e2.getMessage()));
            k kVar2 = Result.b;
            failure = new Result.Failure(e2);
        }
        return new Result(failure);
    }
}

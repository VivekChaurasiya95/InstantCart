package com.bureau.analytics;

import androidx.concurrent.futures.q;
import com.bureau.base.Environment;
import com.bureau.network.RetroFitInstance;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/bureau/analytics/AnalyticsService;", "", "", EntityTileTextContainer.EVENT_NAME, "Lcom/google/gson/JsonObject;", "jsonObject", "", "pushEvents", "Lcom/bureau/base/Environment;", PaymentConstants.ENV, "<init>", "(Lcom/bureau/base/Environment;)V", "analytics_release"}, k = 1, mv = {1, 6, 0})
@Instrumented
public final class AnalyticsService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Environment f15622a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f15624d;

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.analytics.AnalyticsService$pushEvents$1", f = "AnalyticsService.kt", l = {26}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15625a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f15626c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ JsonObject f15627d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, JsonObject jsonObject, d dVar) {
            super(2, dVar);
            this.f15626c = str;
            this.f15627d = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return AnalyticsService.this.new a(this.f15626c, this.f15627d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15625a;
            if (i2 == 0) {
                l.b(obj);
                this.f15625a = 1;
                if (AnalyticsService.this.a(this.f15626c, this.f15627d, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.analytics.AnalyticsService", f = "AnalyticsService.kt", l = {38}, m = "sendInstrumentationData")
    public final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15628a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15629c;

        public b(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15628a = obj;
            this.f15629c |= Integer.MIN_VALUE;
            return AnalyticsService.this.a(null, null, this);
        }
    }

    public static final class c extends Lambda implements Function0<com.bureau.analytics.a> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return (com.bureau.analytics.a) RetroFitInstance.INSTANCE.getRetrofitInstance(AnalyticsService.this.f15623c).create(com.bureau.analytics.a.class);
        }
    }

    public AnalyticsService(@NotNull Environment environment) {
        environment.getClass();
        this.f15622a = environment;
        this.b = n.a((CoroutineContext) new com.bureau.base.coroutines.a().b.getF87262a());
        this.f15623c = environment == Environment.ENV_PRODUCTION ? "https://bfp.prd.bureau.id/" : "https://bfp.stg.bureau.id/";
        this.f15624d = LazyKt.lazy(new c());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(String str, JsonObject jsonObject, ContinuationImpl continuationImpl) {
        b bVar;
        if (continuationImpl instanceof b) {
            bVar = (b) continuationImpl;
            int i2 = bVar.f15629c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.f15629c = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuationImpl);
            }
        } else {
            bVar = new b(continuationImpl);
        }
        Object obj = bVar.f15628a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = bVar.f15629c;
        try {
            if (i3 == 0) {
                l.b(obj);
                String str2 = this.f15622a == Environment.ENV_PRODUCTION ? "ODA5MjVhMjktN2U0Yi00N2I4LWI0ZDMtN2YyZmMyZDY5ZTU3OmEzZjEyZWFkLWI0OWEtNDdkNi05Mzg4LTRiYzkzZWM3N2RhNQ==" : "MzNiNTQ0N2ItZGU2My00MTZjLTgzYTMtYjdhNTk5ZTVmYjU1OjFhZGQwMjAxLWZiODEtNDJjOS1hMzNiLTcxN2Y1ZWVkNWVmNg==";
                Object f87262a = this.f15624d.getF87262a();
                f87262a.getClass();
                AnalyticsEvents analyticsEvents = new AnalyticsEvents(z.c(new EventData(str, jsonObject)));
                String strConcat = "Basic ".concat(str2);
                bVar.f15629c = 1;
                if (((com.bureau.analytics.a) f87262a).a(analyticsEvents, strConcat, bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
        } catch (Throwable th) {
            LogInstrumentation.e("AnalyticsService", "Error sending instrumentation data: " + th.getMessage(), th);
        }
        return Unit.f87273a;
    }

    public final void pushEvents(@NotNull String eventName, @NotNull JsonObject jsonObject) {
        eventName.getClass();
        jsonObject.getClass();
        n.w(this.b, null, null, new a(eventName, jsonObject, null), 3);
    }
}

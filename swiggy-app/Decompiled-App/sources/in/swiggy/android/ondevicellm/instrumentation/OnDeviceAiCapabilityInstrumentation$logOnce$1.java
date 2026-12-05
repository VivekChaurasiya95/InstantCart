package in.swiggy.android.ondevicellm.instrumentation;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.ondevicellm.instrumentation.OnDeviceAiCapabilityInstrumentation$logOnce$1", f = "OnDeviceAiCapabilityInstrumentation.kt", l = {53, 54, 55}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OnDeviceAiCapabilityInstrumentation$logOnce$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61159a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ISwiggylyticsInstrumentationEventSender f61160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f61161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f61162e;

    /* JADX INFO: renamed from: in.swiggy.android.ondevicellm.instrumentation.OnDeviceAiCapabilityInstrumentation$logOnce$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.ondevicellm.instrumentation.OnDeviceAiCapabilityInstrumentation$logOnce$1$1", f = "OnDeviceAiCapabilityInstrumentation.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ISwiggylyticsInstrumentationEventSender f61163a;
        public final /* synthetic */ Map b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SharedPreferences f61164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f61165d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ISwiggylyticsInstrumentationEventSender iSwiggylyticsInstrumentationEventSender, Map map, SharedPreferences sharedPreferences, String str, d dVar) {
            super(2, dVar);
            this.f61163a = iSwiggylyticsInstrumentationEventSender;
            this.b = map;
            this.f61164c = sharedPreferences;
            this.f61165d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f61163a, this.b, this.f61164c, this.f61165d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f61163a.a("on_device_ai_capability_snapshot", this.b);
            this.f61164c.edit().putBoolean(this.f61165d, true).apply();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDeviceAiCapabilityInstrumentation$logOnce$1(Context context, ISwiggylyticsInstrumentationEventSender iSwiggylyticsInstrumentationEventSender, SharedPreferences sharedPreferences, String str, d dVar) {
        super(2, dVar);
        this.b = context;
        this.f61160c = iSwiggylyticsInstrumentationEventSender;
        this.f61161d = sharedPreferences;
        this.f61162e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new OnDeviceAiCapabilityInstrumentation$logOnce$1(this.b, this.f61160c, this.f61161d, this.f61162e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnDeviceAiCapabilityInstrumentation$logOnce$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r3, r9) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f61159a;
        if (i2 == 0) {
            l.b(obj);
            this.f61159a = 1;
            if (n.l(5000L, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            Map map = (Map) obj;
            e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f61160c, map, this.f61161d, this.f61162e, null);
            this.f61159a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        ConcurrentHashMap.KeySetView keySetView = a.f61166a;
        Context applicationContext = this.b.getApplicationContext();
        applicationContext.getClass();
        this.f61159a = 2;
        obj = a.a(applicationContext, this);
        if (obj != coroutineSingletons) {
            Map map2 = (Map) obj;
            e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = m.f88127a;
            AnonymousClass1 anonymousClass2 = new AnonymousClass1(this.f61160c, map2, this.f61161d, this.f61162e, null);
            this.f61159a = 3;
        }
        return coroutineSingletons;
    }
}

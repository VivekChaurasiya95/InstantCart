package in.swiggy.android.commonsui.inflater;

import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.inflater.SwiggyAsyncLayoutInflater$inflate$1", f = "SwiggyAsyncLayoutInflater.kt", l = {92, 94}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyAsyncLayoutInflater$inflate$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32283a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f32285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f32286e;

    /* JADX INFO: renamed from: in.swiggy.android.commonsui.inflater.SwiggyAsyncLayoutInflater$inflate$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.inflater.SwiggyAsyncLayoutInflater$inflate$1$1", f = "SwiggyAsyncLayoutInflater.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    @Instrumented
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f32287a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function1 f32288c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i2, View view, Function1 function1, d dVar) {
            super(2, dVar);
            this.f32287a = i2;
            this.b = view;
            this.f32288c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f32287a, this.b, this.f32288c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            View view = this.b;
            LogInstrumentation.d("SwiggyAsyncLayoutInflater", "Background inflation completed for layoutId: " + this.f32287a + ", success: " + (view != null));
            this.f32288c.invoke(view);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyAsyncLayoutInflater$inflate$1(c cVar, int i2, ViewGroup viewGroup, Function1 function1, d dVar) {
        super(2, dVar);
        this.b = cVar;
        this.f32284c = i2;
        this.f32285d = viewGroup;
        this.f32286e = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new SwiggyAsyncLayoutInflater$inflate$1(this.b, this.f32284c, this.f32285d, this.f32286e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyAsyncLayoutInflater$inflate$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (kotlinx.coroutines.n.D(r1, r5, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f32283a;
        int i3 = this.f32284c;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        a aVar = (a) this.b.f32294c.getF87262a();
        this.f32283a = 1;
        aVar.getClass();
        obj = n.D(o0.f88175a, new BackgroundInflater$inflate$2(aVar, i3, this.f32285d, null), this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = m.f88127a;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i3, (View) obj, this.f32286e, null);
        this.f32283a = 2;
    }
}

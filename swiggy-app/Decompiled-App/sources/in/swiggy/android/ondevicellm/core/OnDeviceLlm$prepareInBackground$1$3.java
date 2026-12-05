package in.swiggy.android.ondevicellm.core;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.ondevicellm.core.OnDeviceLlm$prepareInBackground$1$3", f = "OnDeviceLlm.kt", l = {47, 47}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class OnDeviceLlm$prepareInBackground$1$3 extends SuspendLambda implements Function2<d0, d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f61073a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f61075d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        OnDeviceLlm$prepareInBackground$1$3 onDeviceLlm$prepareInBackground$1$3 = new OnDeviceLlm$prepareInBackground$1$3(2, dVar);
        onDeviceLlm$prepareInBackground$1$3.f61075d = obj;
        return onDeviceLlm$prepareInBackground$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnDeviceLlm$prepareInBackground$1$3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        Object obj2;
        int i2;
        Object obj3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f61074c;
        try {
            if (i3 == 0) {
                l.b(obj);
                k kVar = Result.b;
                c cVarA = a.f61098a.a();
                this.f61075d = null;
                i2 = 0;
                this.b = 0;
                this.f61074c = 1;
                obj = cVarA.a(600000L, this);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                i2 = this.b;
                l.b(obj);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj3 = this.f61073a;
                l.b(obj);
            }
            obj = obj3;
            failure = (Boolean) obj;
            failure.getClass();
            k kVar2 = Result.b;
            obj2 = Boolean.FALSE;
            if (failure instanceof Result.Failure) {
                failure = obj2;
            }
            Boolean bool = (Boolean) failure;
            a.f61100d.set(bool.booleanValue());
            return bool;
            if (((Boolean) obj).booleanValue()) {
                a aVar = a.f61098a;
                this.f61075d = null;
                this.f61073a = obj;
                this.b = i2;
                this.f61074c = 2;
                if (aVar.c(this) != coroutineSingletons) {
                    obj3 = obj;
                    obj = obj3;
                }
                return coroutineSingletons;
            }
            failure = (Boolean) obj;
            failure.getClass();
            k kVar3 = Result.b;
        } catch (Throwable th) {
            k kVar4 = Result.b;
            failure = new Result.Failure(th);
        }
        obj2 = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj2;
        }
        Boolean bool2 = (Boolean) failure;
        a.f61100d.set(bool2.booleanValue());
        return bool2;
    }
}

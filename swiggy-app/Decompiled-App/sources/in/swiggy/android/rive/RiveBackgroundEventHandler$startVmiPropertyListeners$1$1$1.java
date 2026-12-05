package in.swiggy.android.rive;

import app.rive.runtime.kotlin.core.ViewModelInstance;
import app.rive.runtime.kotlin.core.ViewModelTriggerProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.RiveBackgroundEventHandler$startVmiPropertyListeners$1$1$1", f = "RiveBackgroundEventHandler.kt", l = {51}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RiveBackgroundEventHandler$startVmiPropertyListeners$1$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62898a;
    public final /* synthetic */ ViewModelInstance b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f62900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RiveBackgroundEventHandler$startVmiPropertyListeners$1$1$1(ViewModelInstance viewModelInstance, String str, j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = viewModelInstance;
        this.f62899c = str;
        this.f62900d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RiveBackgroundEventHandler$startVmiPropertyListeners$1$1$1(this.b, this.f62899c, this.f62900d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RiveBackgroundEventHandler$startVmiPropertyListeners$1$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ViewModelTriggerProperty triggerProperty;
        String str = this.f62899c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62898a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            try {
                triggerProperty = this.b.getTriggerProperty(str);
            } catch (Exception unused) {
                triggerProperty = null;
            }
            if (triggerProperty == null) {
                return Unit.f87273a;
            }
            ViewModelTriggerProperty.TriggerUnit triggerUnit = (ViewModelTriggerProperty.TriggerUnit) triggerProperty.getValueFlow().getValue();
            p0 valueFlow = triggerProperty.getValueFlow();
            i iVar = new i(triggerUnit, this.f62900d, str);
            this.f62898a = 1;
            if (valueFlow.collect(iVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}

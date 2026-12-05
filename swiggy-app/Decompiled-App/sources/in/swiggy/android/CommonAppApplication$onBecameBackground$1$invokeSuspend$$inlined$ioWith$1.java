package in.swiggy.android;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.CommonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1", f = "CommonAppApplication.kt", l = {66}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class CommonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29233a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CommonAppApplication f29234c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1(CommonAppApplication commonAppApplication, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29234c = commonAppApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CommonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1 commonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1 = new CommonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1(this.f29234c, dVar);
        commonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1.b = obj;
        return commonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommonAppApplication$onBecameBackground$1$invokeSuspend$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29233a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CommonAppApplication commonAppApplication = this.f29234c;
            dagger.a aVar = commonAppApplication.H;
            if (aVar == null) {
                Intrinsics.l("appIconController");
                throw null;
            }
            in.swiggy.android.feature.dynamicAppIcon.d dVar = (in.swiggy.android.feature.dynamicAppIcon.d) aVar.get();
            Activity activityM = commonAppApplication.m();
            this.b = null;
            this.f29233a = 1;
            if (dVar.j(activityM, true, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}

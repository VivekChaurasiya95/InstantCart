package in.swiggy.android;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.CommonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1", f = "CommonAppApplication.kt", l = {66, 67, 68}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
public final class CommonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29229a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CommonAppApplication f29230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1(CommonAppApplication commonAppApplication, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29230c = commonAppApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CommonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1 commonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1 = new CommonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1(this.f29230c, dVar);
        commonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1.b = obj;
        return commonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommonAppApplication$initSdksInBackGroundThread$1$3$invokeSuspend$$inlined$ioWith$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        if (r10.s(r2, r9) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        dagger.a aVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f29229a;
        CommonAppApplication commonAppApplication = this.f29230c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar2 = commonAppApplication.H;
            if (aVar2 == null) {
                Intrinsics.l("appIconController");
                throw null;
            }
            in.swiggy.android.feature.dynamicAppIcon.d dVar = (in.swiggy.android.feature.dynamicAppIcon.d) aVar2.get();
            this.b = null;
            this.f29231d = 0;
            this.f29229a = 1;
            if (dVar.q(this) != coroutineSingletons) {
                i2 = 0;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            i2 = this.f29231d;
            kotlin.l.b(obj);
        } else if (i3 == 2) {
            i2 = this.f29231d;
            kotlin.l.b(obj);
            aVar = commonAppApplication.H;
            if (aVar != null) {
                Intrinsics.l("appIconController");
                throw null;
            }
            in.swiggy.android.feature.dynamicAppIcon.d dVar2 = (in.swiggy.android.feature.dynamicAppIcon.d) aVar.get();
            Context applicationContext = commonAppApplication.getApplicationContext();
            applicationContext.getClass();
            this.b = null;
            this.f29231d = i2;
            this.f29229a = 3;
        } else {
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        dagger.a aVar3 = commonAppApplication.H;
        if (aVar3 == null) {
            Intrinsics.l("appIconController");
            throw null;
        }
        in.swiggy.android.feature.dynamicAppIcon.d dVar3 = (in.swiggy.android.feature.dynamicAppIcon.d) aVar3.get();
        Activity activityM = commonAppApplication.m();
        this.b = null;
        this.f29231d = i2;
        this.f29229a = 2;
        if (dVar3.j(activityM, false, this) != coroutineSingletons) {
            aVar = commonAppApplication.H;
            if (aVar != null) {
                Intrinsics.l("appIconController");
                throw null;
            }
            in.swiggy.android.feature.dynamicAppIcon.d dVar4 = (in.swiggy.android.feature.dynamicAppIcon.d) aVar.get();
            Context applicationContext2 = commonAppApplication.getApplicationContext();
            applicationContext2.getClass();
            this.b = null;
            this.f29231d = i2;
            this.f29229a = 3;
        }
        return coroutineSingletons;
    }
}

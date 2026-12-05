package in.swiggy.android.cappingsdk.periodic.sdk;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.cappingsdk.periodic.sdk.PeriodicCappingSDKImpl$track$1", f = "PeriodicCappingSDKImpl.kt", l = {44, 49}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PeriodicCappingSDKImpl$track$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f31004a;
    public in.swiggy.android.cappingsdk.periodic.data.models.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.cappingsdk.periodic.data.models.d f31005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cappingsdk.periodic.data.models.d f31008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f31009g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicCappingSDKImpl$track$1(in.swiggy.android.cappingsdk.periodic.data.models.d dVar, a aVar, d dVar2) {
        super(2, dVar2);
        this.f31008f = dVar;
        this.f31009g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new PeriodicCappingSDKImpl$track$1(this.f31008f, this.f31009g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PeriodicCappingSDKImpl$track$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        a aVar;
        in.swiggy.android.cappingsdk.periodic.data.models.d dVar;
        int i2;
        Object objA;
        in.swiggy.android.cappingsdk.periodic.data.models.d dVar2;
        a aVar2;
        in.swiggy.android.cappingsdk.periodic.data.models.d dVar3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f31007e;
        if (i3 == 0) {
            l.b(obj);
            aVar = this.f31009g;
            in.swiggy.android.cappingsdk.periodic.usecases.c cVar = (in.swiggy.android.cappingsdk.periodic.usecases.c) aVar.f31016e.getF87262a();
            this.f31004a = aVar;
            dVar = this.f31008f;
            this.b = dVar;
            this.f31005c = dVar;
            i2 = 0;
            this.f31006d = 0;
            this.f31007e = 1;
            objA = cVar.a(dVar, this);
            if (objA != coroutineSingletons) {
                dVar2 = dVar;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            int i4 = this.f31006d;
            dVar2 = this.f31005c;
            dVar = this.b;
            a aVar3 = this.f31004a;
            l.b(obj);
            objA = obj;
            aVar = aVar3;
            i2 = i4;
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dVar3 = this.b;
            aVar2 = this.f31004a;
            l.b(obj);
        }
        ((in.swiggy.android.cappingsdk.core.d) aVar2.f31017f.getF87262a()).a("periodic tracking:" + dVar3);
        return Unit.f87273a;
        if (((Boolean) objA).booleanValue()) {
            ((in.swiggy.android.cappingsdk.core.d) aVar.f31017f.getF87262a()).a("periodic isReset for widgetId: " + dVar2.f30977a + " & entityId: " + dVar2.b);
        }
        in.swiggy.android.cappingsdk.periodic.usecases.e eVar = (in.swiggy.android.cappingsdk.periodic.usecases.e) aVar.f31014c.getF87262a();
        this.f31004a = aVar;
        this.b = dVar;
        this.f31005c = null;
        this.f31006d = i2;
        this.f31007e = 2;
        if (eVar.a(dVar, this) != coroutineSingletons) {
            aVar2 = aVar;
            dVar3 = dVar;
            ((in.swiggy.android.cappingsdk.core.d) aVar2.f31017f.getF87262a()).a("periodic tracking:" + dVar3);
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}

package in.swiggy.android.reels.fragment;

import in.swiggy.android.fragments.p004dynamicwidget.k;
import in.swiggy.android.reels.model.j;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.reels.fragment.ReelsViewModel$makeApiCall$1$3$1", f = "ReelsViewModel.kt", l = {364}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReelsViewModel$makeApiCall$1$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f62449a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f62451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelsViewModel$makeApiCall$1$3$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62451d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReelsViewModel$makeApiCall$1$3$1(this.f62451d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReelsViewModel$makeApiCall$1$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        f fVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62450c;
        if (i2 == 0) {
            l.b(obj);
            e eVar2 = this.f62451d;
            f fVar2 = eVar2.I;
            if (fVar2 != null) {
                dagger.a aVar = eVar2.t;
                if (aVar == null) {
                    Intrinsics.l("dynamicWidgetDataManger");
                    throw null;
                }
                k kVar = (k) aVar.get();
                this.f62449a = eVar2;
                this.b = fVar2;
                this.f62450c = 1;
                Object objA = kVar.a(fVar2, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objA;
                eVar = eVar2;
                fVar = fVar2;
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fVar = this.b;
        eVar = this.f62449a;
        l.b(obj);
        if (((Boolean) obj).booleanValue()) {
            eVar.R3(new j(fVar));
        }
        return Unit.f87273a;
    }
}

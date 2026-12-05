package in.swiggy.android.menupage.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1", f = "MenuFragmentViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56865a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f56866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f56867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1(kotlin.coroutines.d dVar, long j2, s sVar) {
        super(2, dVar);
        this.f56866c = j2;
        this.f56867d = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1 menuFragmentViewModel$setShowSnackBar$$inlined$launch$1 = new MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1(dVar, this.f56866c, this.f56867d);
        menuFragmentViewModel$setShowSnackBar$$inlined$launch$1.b = obj;
        return menuFragmentViewModel$setShowSnackBar$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f56865a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b = null;
            this.f56865a = 1;
            if (kotlinx.coroutines.n.l(this.f56866c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.f56867d.M2.f(false);
        return Unit.f87273a;
    }
}

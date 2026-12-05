package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.model.request.TablePinRequestBody;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$fetchTablePinFirstTimeUserAndShowMenu$1", f = "DoDigitalMenuViewModel.kt", l = {1230}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$fetchTablePinFirstTimeUserAndShowMenu$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46327a;
    public final /* synthetic */ e0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$fetchTablePinFirstTimeUserAndShowMenu$1(e0 e0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$fetchTablePinFirstTimeUserAndShowMenu$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$fetchTablePinFirstTimeUserAndShowMenu$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46327a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            e0 e0Var = this.b;
            in.swiggy.android.dodigitalmenu.usecase.l lVar = e0Var.f46397g;
            String str = e0Var.n2;
            String str2 = e0Var.o2;
            lVar.getClass();
            str.getClass();
            str2.getClass();
            in.swiggy.android.dodigitalmenu.repository.a aVar = lVar.f46263a;
            TablePinRequestBody tablePinRequestBody = new TablePinRequestBody(str, str2);
            boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
            in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
            kotlinx.coroutines.flow.n nVarD = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, zG ? bVar.i(tablePinRequestBody) : bVar.r(tablePinRequestBody), null, aVar.f46053k, null, aVar.f46054l, null, 86);
            d0 d0Var = new d0(e0Var, 3);
            this.f46327a = 1;
            Object objCollect = nVarD.collect(new in.swiggy.android.dodigitalmenu.usecase.b(d0Var, 1), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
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

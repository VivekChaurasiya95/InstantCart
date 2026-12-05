package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.model.request.VerifyPinRequestBody;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.TablePinBottomSheetViewModel$validatePin$3", f = "TablePinBottomSheetViewModel.kt", l = {94}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TablePinBottomSheetViewModel$validatePin$3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46374a;
    public final /* synthetic */ s0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46375c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TablePinBottomSheetViewModel$validatePin$3(s0 s0Var, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = s0Var;
        this.f46375c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TablePinBottomSheetViewModel$validatePin$3(this.b, this.f46375c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TablePinBottomSheetViewModel$validatePin$3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46374a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            s0 s0Var = this.b;
            in.swiggy.android.dodigitalmenu.usecase.l lVar = s0Var.b;
            String str = s0Var.f46497i;
            String str2 = s0Var.f46498j;
            lVar.getClass();
            str.getClass();
            str2.getClass();
            String str3 = this.f46375c;
            str3.getClass();
            in.swiggy.android.dodigitalmenu.repository.a aVar = lVar.f46263a;
            VerifyPinRequestBody verifyPinRequestBody = new VerifyPinRequestBody(str, str2, str3);
            boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
            in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
            kotlinx.coroutines.flow.n nVarD = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, zG ? bVar.s(verifyPinRequestBody) : bVar.m(verifyPinRequestBody), null, aVar.f46055m, null, aVar.n, null, 86);
            k kVar = new k(s0Var, str3, 1);
            this.f46374a = 1;
            Object objCollect = nVarD.collect(new in.swiggy.android.dodigitalmenu.usecase.b(kVar, 5), this);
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

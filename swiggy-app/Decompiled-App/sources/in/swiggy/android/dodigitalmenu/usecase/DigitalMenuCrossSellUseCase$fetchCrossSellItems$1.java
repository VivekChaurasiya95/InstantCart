package in.swiggy.android.dodigitalmenu.usecase;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dodigitalmenu.model.request.CrossSellRequestBody;
import in.swiggy.android.dodigitalmenu.viewmodel.b0;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.usecase.DigitalMenuCrossSellUseCase$fetchCrossSellItems$1", f = "DigitalMenuCrossSellUseCase.kt", l = {PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DigitalMenuCrossSellUseCase$fetchCrossSellItems$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46214a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f46216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f46217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuCrossSellUseCase$fetchCrossSellItems$1(f fVar, String str, String str2, b0 b0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f46215c = str;
        this.f46216d = str2;
        this.f46217e = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DigitalMenuCrossSellUseCase$fetchCrossSellItems$1(this.b, this.f46215c, this.f46216d, this.f46217e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DigitalMenuCrossSellUseCase$fetchCrossSellItems$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46214a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            f fVar = this.b;
            in.swiggy.android.dodigitalmenu.repository.a aVar = fVar.f46245a;
            String str = this.f46215c;
            str.getClass();
            String str2 = this.f46216d;
            str2.getClass();
            in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) aVar.s;
            String strValueOf = String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.f85061a);
            String strValueOf2 = String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.b);
            CrossSellRequestBody crossSellRequestBody = new CrossSellRequestBody(str, str2);
            boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
            in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
            n nVarD = r.d(r.INSTANCE, zG ? bVar.g(strValueOf, strValueOf2, crossSellRequestBody) : bVar.j(strValueOf, strValueOf2, crossSellRequestBody), aVar.f46045c, aVar.f46047e, aVar.f46046d, aVar.f46048f, null, 66);
            com.bureau.base.extensions.a aVar2 = new com.bureau.base.extensions.a(11, fVar, this.f46217e);
            this.f46214a = 1;
            if (nVarD.collect(aVar2, this) == coroutineSingletons) {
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

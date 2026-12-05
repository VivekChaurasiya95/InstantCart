package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuActivityViewModel$loadMenuConfig$1$config$1", f = "DoDigitalMenuActivityViewModel.kt", l = {90}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuActivityViewModel$loadMenuConfig$1$config$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46305a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46306c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuActivityViewModel$loadMenuConfig$1$config$1(l lVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f46306c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuActivityViewModel$loadMenuConfig$1$config$1(this.b, this.f46306c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuActivityViewModel$loadMenuConfig$1$config$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46305a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f46305a = 1;
            l lVar = this.b;
            in.swiggy.android.mndutils.m mVar = lVar.f46436d;
            mVar.getClass();
            String str = this.f46306c;
            str.getClass();
            in.swiggy.android.dodigitalmenu.repository.a aVar = (in.swiggy.android.dodigitalmenu.repository.a) mVar.b;
            boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
            in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
            Object objCollect = new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n(new com.bureau.base.extensions.b(in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, zG ? bVar.h(str) : bVar.e(str), null, aVar.f46049g, null, aVar.f46050h, null, 86), mVar, 1), in.swiggy.android.commons.utils.f.b().R0()), new DoDigitalMenuActivityViewModel$fetchMenuConfig$2(lVar, str, null), 1).collect(new k(lVar, str, 0), this);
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

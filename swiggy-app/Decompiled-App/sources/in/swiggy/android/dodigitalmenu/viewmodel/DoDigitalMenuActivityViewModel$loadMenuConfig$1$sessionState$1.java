package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuActivityViewModel$loadMenuConfig$1$sessionState$1", f = "DoDigitalMenuActivityViewModel.kt", l = {89}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/dodigitalmenu/model/response/i;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/dodigitalmenu/model/response/i;"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuActivityViewModel$loadMenuConfig$1$sessionState$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super in.swiggy.android.dodigitalmenu.model.response.i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46307a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46308c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuActivityViewModel$loadMenuConfig$1$sessionState$1(l lVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lVar;
        this.f46308c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuActivityViewModel$loadMenuConfig$1$sessionState$1(this.b, this.f46308c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuActivityViewModel$loadMenuConfig$1$sessionState$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46307a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        in.swiggy.android.dodigitalmenu.lda.d dVar = this.b.f46438f;
        this.f46307a = 1;
        Object objB = dVar.b(this.f46308c, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}

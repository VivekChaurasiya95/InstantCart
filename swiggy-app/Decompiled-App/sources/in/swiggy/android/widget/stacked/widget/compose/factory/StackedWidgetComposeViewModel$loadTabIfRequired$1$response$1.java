package in.swiggy.android.widget.stacked.widget.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stacked.widget.compose.factory.StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1", f = "StackedWidgetComposeViewModel.kt", l = {519}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f78356a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f78357c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1(d dVar, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dVar;
        this.f78357c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1(this.b, this.f78357c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedWidgetComposeViewModel$loadTabIfRequired$1$response$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f78356a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        d dVar = this.b;
        n nVarE = dVar.f78374i.e(dVar.f78375j.a(this.f78357c), dVar.f78368c, null, dVar.f78376k.c());
        this.f78356a = 1;
        Object objK = i.k(nVarE, this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}

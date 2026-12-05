package in.swiggy.android.imshoppinglist.viewmodels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.viewmodels.ShoppingListResultsFragmentViewModel$loadMoreItems$1$2$1", f = "ShoppingListResultsFragmentViewModel.kt", l = {287}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class ShoppingListResultsFragmentViewModel$loadMoreItems$1$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53348a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53349c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListResultsFragmentViewModel$loadMoreItems$1$2$1(i iVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f53349c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListResultsFragmentViewModel$loadMoreItems$1$2$1(this.b, this.f53349c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListResultsFragmentViewModel$loadMoreItems$1$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53348a;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        String str = this.f53349c;
        str.getClass();
        this.f53348a = 1;
        Object objR3 = i.R3(this.b, str, this);
        return objR3 == coroutineSingletons ? coroutineSingletons : objR3;
    }
}
